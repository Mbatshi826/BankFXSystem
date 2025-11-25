import { useBankStore, Account, Transaction } from '@/lib/bank-system';
import Layout from '@/components/Layout';
import { Card, CardContent, CardHeader, CardTitle, CardDescription } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { ArrowUpRight, ArrowDownLeft, Wallet, TrendingUp, Building2, Plus, CreditCard } from 'lucide-react';
import { format } from 'date-fns';
import { Link } from 'wouter';

export default function Dashboard() {
  const { accounts, transactions, currentUser } = useBankStore();

  const totalBalance = accounts.reduce((sum: number, acc: Account) => sum + acc.balance, 0);
  const recentTransactions = transactions.slice(0, 5);

  return (
    <Layout>
      <div className="flex flex-col md:flex-row justify-between items-start md:items-center gap-4">
        <div>
          <h2 className="text-3xl font-bold tracking-tight">Welcome back, {currentUser?.firstName}</h2>
          <p className="text-muted-foreground mt-1">Here's an overview of your financial portfolio.</p>
        </div>
        <Link href="/accounts">
          <Button className="gap-2 shadow-lg shadow-primary/20">
            <Plus className="w-4 h-4" />
            Open New Account
          </Button>
        </Link>
      </div>

      {/* Overview Cards */}
      <div className="grid gap-4 md:grid-cols-2 lg:grid-cols-4">
        <Card className="border-l-4 border-l-primary shadow-sm hover:shadow-md transition-shadow">
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium text-muted-foreground">Total Balance</CardTitle>
            <Wallet className="h-4 w-4 text-primary" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold font-mono-nums">
              P {totalBalance.toLocaleString('en-BW', { minimumFractionDigits: 2 })}
            </div>
            <p className="text-xs text-muted-foreground mt-1">Across {accounts.length} accounts</p>
          </CardContent>
        </Card>

        <Card className="shadow-sm hover:shadow-md transition-shadow">
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium text-muted-foreground">Investment Value</CardTitle>
            <TrendingUp className="h-4 w-4 text-emerald-500" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold font-mono-nums">
              P {accounts.filter((a: Account) => a.type === 'INVESTMENT').reduce((s: number, a: Account) => s + a.balance, 0).toLocaleString('en-BW', { minimumFractionDigits: 2 })}
            </div>
            <p className="text-xs text-emerald-600 font-medium mt-1">+5.0% Monthly Return</p>
          </CardContent>
        </Card>
        
        <Card className="shadow-sm hover:shadow-md transition-shadow">
          <CardHeader className="flex flex-row items-center justify-between space-y-0 pb-2">
            <CardTitle className="text-sm font-medium text-muted-foreground">Savings</CardTitle>
            <Building2 className="h-4 w-4 text-blue-400" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold font-mono-nums">
              P {accounts.filter((a: Account) => a.type === 'SAVINGS').reduce((s: number, a: Account) => s + a.balance, 0).toLocaleString('en-BW', { minimumFractionDigits: 2 })}
            </div>
            <p className="text-xs text-muted-foreground mt-1">0.05% Interest Rate</p>
          </CardContent>
        </Card>
      </div>

      {/* Main Content Grid */}
      <div className="grid gap-8 md:grid-cols-7">
        
        {/* Account List */}
        <div className="col-span-4 space-y-6">
          <div className="flex items-center justify-between">
            <h3 className="text-lg font-semibold">Your Accounts</h3>
            <Link href="/accounts">
              <Button variant="ghost" size="sm" className="text-primary">View All</Button>
            </Link>
          </div>
          
          <div className="space-y-4">
            {accounts.map((account: Account) => (
              <Card key={account.id} className="group hover:border-primary/50 transition-all cursor-pointer">
                <CardContent className="p-6 flex items-center justify-between">
                  <div className="flex items-center gap-4">
                    <div className={`p-3 rounded-xl ${
                      account.type === 'INVESTMENT' ? 'bg-emerald-100 text-emerald-700 dark:bg-emerald-900/20 dark:text-emerald-400' :
                      account.type === 'SAVINGS' ? 'bg-blue-100 text-blue-700 dark:bg-blue-900/20 dark:text-blue-400' :
                      'bg-slate-100 text-slate-700 dark:bg-slate-800 dark:text-slate-400'
                    }`}>
                      {account.type === 'INVESTMENT' ? <TrendingUp className="w-6 h-6" /> :
                       account.type === 'SAVINGS' ? <Wallet className="w-6 h-6" /> :
                       <CreditCard className="w-6 h-6" />}
                    </div>
                    <div>
                      <p className="font-semibold text-foreground">{account.type} Account</p>
                      <p className="text-sm text-muted-foreground font-mono-nums tracking-tight">
                        **** {account.accountNumber.toString().slice(-4)}
                      </p>
                    </div>
                  </div>
                  <div className="text-right">
                    <p className="text-lg font-bold font-mono-nums">P {account.balance.toLocaleString('en-BW', { minimumFractionDigits: 2 })}</p>
                    <p className="text-xs text-muted-foreground">{account.branch}</p>
                  </div>
                </CardContent>
              </Card>
            ))}
          </div>
        </div>

        {/* Recent Transactions */}
        <div className="col-span-3 space-y-6">
          <div className="flex items-center justify-between">
            <h3 className="text-lg font-semibold">Recent Activity</h3>
            <Link href="/transactions">
              <Button variant="ghost" size="sm">View All</Button>
            </Link>
          </div>

          <Card className="h-fit">
            <CardContent className="p-0">
              <div className="divide-y">
                {recentTransactions.map((tx: Transaction) => (
                  <div key={tx.id} className="p-4 flex items-center justify-between hover:bg-muted/50 transition-colors">
                    <div className="flex items-center gap-3">
                      <div className={`p-2 rounded-full ${
                        tx.type === 'DEPOSIT' || tx.type === 'INTEREST' 
                          ? 'bg-emerald-100 text-emerald-600 dark:bg-emerald-900/20' 
                          : 'bg-red-100 text-red-600 dark:bg-red-900/20'
                      }`}>
                        {tx.type === 'DEPOSIT' || tx.type === 'INTEREST' 
                          ? <ArrowDownLeft className="w-4 h-4" /> 
                          : <ArrowUpRight className="w-4 h-4" />}
                      </div>
                      <div>
                        <p className="text-sm font-medium">{tx.description}</p>
                        <p className="text-xs text-muted-foreground">{format(new Date(tx.date), 'MMM dd, yyyy')}</p>
                      </div>
                    </div>
                    <span className={`text-sm font-bold font-mono-nums ${
                       tx.type === 'DEPOSIT' || tx.type === 'INTEREST' ? 'text-emerald-600' : 'text-foreground'
                    }`}>
                      {tx.type === 'DEPOSIT' || tx.type === 'INTEREST' ? '+' : '-'}
                      P {tx.amount.toLocaleString('en-BW', { minimumFractionDigits: 2 })}
                    </span>
                  </div>
                ))}
              </div>
            </CardContent>
          </Card>
        </div>
      </div>
    </Layout>
  );
}
