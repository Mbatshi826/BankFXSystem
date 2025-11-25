import { useBankStore, AccountType, Account } from '@/lib/bank-system';
import Layout from '@/components/Layout';
import { Card, CardContent, CardHeader, CardTitle, CardDescription, CardFooter } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { Input } from '@/components/ui/input';
import { Label } from '@/components/ui/label';
import { Select, SelectContent, SelectItem, SelectTrigger, SelectValue } from '@/components/ui/select';
import { Dialog, DialogContent, DialogDescription, DialogFooter, DialogHeader, DialogTitle, DialogTrigger } from '@/components/ui/dialog';
import { TrendingUp, Wallet, CreditCard, Plus, ArrowUpRight, ArrowDownLeft } from 'lucide-react';
import { useState } from 'react';
import { useToast } from '@/hooks/use-toast';

export default function Accounts() {
  const { accounts, createAccount, deposit, withdraw, applyInterest } = useBankStore();
  const { toast } = useToast();
  const [isCreateOpen, setIsCreateOpen] = useState(false);
  const [isTransactOpen, setIsTransactOpen] = useState(false);
  const [selectedAccount, setSelectedAccount] = useState<number | null>(null);
  const [transactionType, setTransactionType] = useState<'DEPOSIT' | 'WITHDRAWAL'>('DEPOSIT');

  // Form States
  const [newAccountType, setNewAccountType] = useState<string>('SAVINGS');
  const [initialDeposit, setInitialDeposit] = useState<string>('500');
  const [transactAmount, setTransactAmount] = useState<string>('');

  const handleCreateAccount = () => {
    const amount = parseFloat(initialDeposit);
    if (newAccountType === 'INVESTMENT' && amount < 500) {
      toast({
        title: "Error",
        description: "Investment accounts require a minimum initial deposit of P500.00",
        variant: "destructive"
      });
      return;
    }
    
    createAccount(newAccountType as AccountType, amount);
    setIsCreateOpen(false);
    toast({
      title: "Success",
      description: `New ${newAccountType} account opened successfully.`,
    });
  };

  const handleTransaction = () => {
    if (!selectedAccount || !transactAmount) return;
    const amount = parseFloat(transactAmount);
    
    if (transactionType === 'DEPOSIT') {
      deposit(selectedAccount, amount);
      toast({ title: "Deposit Successful", description: `P ${amount} deposited.` });
    } else {
      const account = accounts.find((a: Account) => a.id === selectedAccount);
      if (account?.type === 'SAVINGS') {
        toast({ title: "Error", description: "Cannot withdraw from Savings Account", variant: "destructive" });
        return;
      }
      if (account && account.balance < amount) {
        toast({ title: "Error", description: "Insufficient funds", variant: "destructive" });
        return;
      }
      withdraw(selectedAccount, amount);
      toast({ title: "Withdrawal Successful", description: `P ${amount} withdrawn.` });
    }
    setIsTransactOpen(false);
    setTransactAmount('');
  };

  const handleInterest = () => {
    applyInterest();
    toast({
      title: "Interest Applied",
      description: "Monthly interest has been credited to all eligible accounts.",
    });
  };

  return (
    <Layout>
      <div className="flex flex-col md:flex-row justify-between items-start md:items-center gap-4">
        <div>
          <h2 className="text-3xl font-bold tracking-tight">Accounts</h2>
          <p className="text-muted-foreground mt-1">Manage your savings, investments, and daily banking.</p>
        </div>
        <div className="flex gap-2">
          <Button variant="outline" onClick={handleInterest} className="gap-2">
            <TrendingUp className="w-4 h-4" />
            Simulate Interest
          </Button>
          
          <Dialog open={isCreateOpen} onOpenChange={setIsCreateOpen}>
            <DialogTrigger asChild>
              <Button className="gap-2 shadow-lg shadow-primary/20">
                <Plus className="w-4 h-4" />
                Open Account
              </Button>
            </DialogTrigger>
            <DialogContent>
              <DialogHeader>
                <DialogTitle>Open New Account</DialogTitle>
                <DialogDescription>Choose the type of account you wish to open.</DialogDescription>
              </DialogHeader>
              <div className="space-y-4 py-4">
                <div className="space-y-2">
                  <Label>Account Type</Label>
                  <Select value={newAccountType} onValueChange={setNewAccountType}>
                    <SelectTrigger>
                      <SelectValue />
                    </SelectTrigger>
                    <SelectContent>
                      <SelectItem value="SAVINGS">Savings Account (0.05% Interest)</SelectItem>
                      <SelectItem value="INVESTMENT">Investment Account (5.0% Interest)</SelectItem>
                      <SelectItem value="CHEQUE">Cheque Account</SelectItem>
                    </SelectContent>
                  </Select>
                </div>
                <div className="space-y-2">
                  <Label>Initial Deposit (BWP)</Label>
                  <Input 
                    type="number" 
                    value={initialDeposit} 
                    onChange={e => setInitialDeposit(e.target.value)} 
                  />
                  {newAccountType === 'INVESTMENT' && (
                    <p className="text-xs text-muted-foreground">Minimum BWP 500.00 required for Investment accounts.</p>
                  )}
                </div>
              </div>
              <DialogFooter>
                <Button variant="outline" onClick={() => setIsCreateOpen(false)}>Cancel</Button>
                <Button onClick={handleCreateAccount}>Open Account</Button>
              </DialogFooter>
            </DialogContent>
          </Dialog>
        </div>
      </div>

      <div className="grid gap-6 md:grid-cols-2 lg:grid-cols-3">
        {accounts.map((account: Account) => (
          <Card key={account.id} className="flex flex-col justify-between border-t-4 border-t-primary shadow-sm hover:shadow-md transition-shadow">
            <CardHeader>
              <div className="flex justify-between items-start">
                <div className={`p-3 rounded-xl mb-4 ${
                  account.type === 'INVESTMENT' ? 'bg-emerald-100 text-emerald-700 dark:bg-emerald-900/20 dark:text-emerald-400' :
                  account.type === 'SAVINGS' ? 'bg-blue-100 text-blue-700 dark:bg-blue-900/20 dark:text-blue-400' :
                  'bg-slate-100 text-slate-700 dark:bg-slate-800 dark:text-slate-400'
                }`}>
                  {account.type === 'INVESTMENT' ? <TrendingUp className="w-6 h-6" /> :
                   account.type === 'SAVINGS' ? <Wallet className="w-6 h-6" /> :
                   <CreditCard className="w-6 h-6" />}
                </div>
                <Button variant="ghost" size="icon" className="h-8 w-8">
                  <CreditCard className="w-4 h-4" />
                </Button>
              </div>
              <CardTitle>{account.type} Account</CardTitle>
              <CardDescription className="font-mono text-xs">
                {account.accountNumber}
              </CardDescription>
            </CardHeader>
            <CardContent>
              <div className="space-y-1">
                <p className="text-3xl font-bold font-mono-nums">
                  P {account.balance.toLocaleString('en-BW', { minimumFractionDigits: 2 })}
                </p>
                <div className="flex items-center gap-2 text-xs text-muted-foreground">
                  <span>Interest: {(account.interestRate * 100).toFixed(2)}%</span>
                  <span>•</span>
                  <span>{account.branch}</span>
                </div>
              </div>
            </CardContent>
            <CardFooter className="pt-4 border-t bg-muted/20 gap-2">
              <Dialog open={isTransactOpen && selectedAccount === account.id} onOpenChange={(open) => {
                setIsTransactOpen(open);
                if (!open) setSelectedAccount(null);
              }}>
                <DialogTrigger asChild>
                  <Button 
                    variant="outline" 
                    className="flex-1 gap-2" 
                    onClick={() => {
                      setSelectedAccount(account.id);
                      setTransactionType('DEPOSIT');
                    }}
                  >
                    <ArrowDownLeft className="w-4 h-4 text-emerald-500" />
                    Deposit
                  </Button>
                </DialogTrigger>
                
                <DialogContent>
                  <DialogHeader>
                    <DialogTitle>{transactionType === 'DEPOSIT' ? 'Deposit Funds' : 'Withdraw Funds'}</DialogTitle>
                    <DialogDescription>
                      {transactionType === 'DEPOSIT' 
                        ? `Add funds to your ${account.type} account.`
                        : `Withdraw funds from your ${account.type} account.`}
                    </DialogDescription>
                  </DialogHeader>
                  
                  <div className="flex gap-2 p-1 bg-muted rounded-lg mb-4">
                    <Button 
                      variant={transactionType === 'DEPOSIT' ? 'default' : 'ghost'} 
                      className="flex-1"
                      onClick={() => setTransactionType('DEPOSIT')}
                    >
                      Deposit
                    </Button>
                    <Button 
                      variant={transactionType === 'WITHDRAWAL' ? 'default' : 'ghost'} 
                      className="flex-1"
                      onClick={() => setTransactionType('WITHDRAWAL')}
                      disabled={account.type === 'SAVINGS'}
                    >
                      Withdraw
                    </Button>
                  </div>

                  {account.type === 'SAVINGS' && transactionType === 'WITHDRAWAL' && (
                    <div className="p-3 bg-destructive/10 text-destructive text-sm rounded-md mb-4">
                      Withdrawals are not permitted from Savings Accounts.
                    </div>
                  )}

                  <div className="space-y-2">
                    <Label>Amount (BWP)</Label>
                    <Input 
                      type="number" 
                      value={transactAmount} 
                      onChange={e => setTransactAmount(e.target.value)}
                      placeholder="0.00"
                    />
                  </div>

                  <DialogFooter className="mt-4">
                    <Button variant="outline" onClick={() => setIsTransactOpen(false)}>Cancel</Button>
                    <Button onClick={handleTransaction} disabled={transactionType === 'WITHDRAWAL' && account.type === 'SAVINGS'}>
                      Confirm {transactionType === 'DEPOSIT' ? 'Deposit' : 'Withdrawal'}
                    </Button>
                  </DialogFooter>
                </DialogContent>
              </Dialog>

              <Button 
                variant="outline" 
                className="flex-1 gap-2"
                onClick={() => {
                  setSelectedAccount(account.id);
                  setTransactionType('WITHDRAWAL');
                  setIsTransactOpen(true);
                }}
                disabled={account.type === 'SAVINGS'}
              >
                <ArrowUpRight className="w-4 h-4 text-red-500" />
                Withdraw
              </Button>
            </CardFooter>
          </Card>
        ))}
      </div>
    </Layout>
  );
}
