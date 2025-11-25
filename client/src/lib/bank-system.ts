import { create } from 'zustand';
import { format } from 'date-fns';

// Mirroring the Java Assignment Domain Model
export type AccountType = 'SAVINGS' | 'INVESTMENT' | 'CHEQUE';

export interface Customer {
  id: number;
  firstName: string;
  lastName: string;
  address: string;
  email: string;
  company?: string; // For Cheque accounts
  companyAddress?: string; // For Cheque accounts
}

export interface Transaction {
  id: number;
  accountId: number;
  type: 'DEPOSIT' | 'WITHDRAWAL' | 'INTEREST' | 'TRANSFER';
  amount: number;
  date: string;
  description: string;
}

export interface Account {
  id: number;
  accountNumber: number;
  customerId: number;
  type: AccountType;
  balance: number;
  branch: string;
  createdAt: string;
  interestRate: number; // 0.05% or 5%
}

interface BankState {
  currentUser: Customer | null;
  accounts: Account[];
  transactions: Transaction[];
  
  // Actions
  login: (userId: number) => void;
  createAccount: (type: AccountType, initialDeposit: number) => void;
  deposit: (accountId: number, amount: number) => void;
  withdraw: (accountId: number, amount: number) => void;
  applyInterest: () => void;
}

// Mock Initial Data
const MOCK_USER: Customer = {
  id: 101,
  firstName: "Alex",
  lastName: "Demo",
  address: "123 Innovation Drive, Tech City",
  email: "alex.demo@example.com",
  company: "TechCorp Inc.",
  companyAddress: "456 Business Park"
};

const INITIAL_ACCOUNTS: Account[] = [
  {
    id: 1,
    accountNumber: 100000001,
    customerId: 101,
    type: 'SAVINGS',
    balance: 15000.50,
    branch: 'Main Branch',
    createdAt: new Date(2025, 0, 15).toISOString(),
    interestRate: 0.0005 // 0.05%
  },
  {
    id: 2,
    accountNumber: 200000001,
    customerId: 101,
    type: 'INVESTMENT',
    balance: 50000.00,
    branch: 'Main Branch',
    createdAt: new Date(2025, 2, 10).toISOString(),
    interestRate: 0.05 // 5%
  },
  {
    id: 3,
    accountNumber: 300000001,
    customerId: 101,
    type: 'CHEQUE',
    balance: 2500.00,
    branch: 'Downtown Branch',
    createdAt: new Date(2025, 5, 20).toISOString(),
    interestRate: 0.0
  }
];

const INITIAL_TRANSACTIONS: Transaction[] = [
  { id: 1, accountId: 1, type: 'DEPOSIT', amount: 15000.50, date: new Date(2025, 0, 15).toISOString(), description: 'Initial Deposit' },
  { id: 2, accountId: 2, type: 'DEPOSIT', amount: 50000.00, date: new Date(2025, 2, 10).toISOString(), description: 'Investment Capital' },
  { id: 3, accountId: 3, type: 'DEPOSIT', amount: 3000.00, date: new Date(2025, 5, 20).toISOString(), description: 'Salary Credit' },
  { id: 4, accountId: 3, type: 'WITHDRAWAL', amount: 500.00, date: new Date(2025, 5, 21).toISOString(), description: 'ATM Withdrawal' },
];

export const useBankStore = create<BankState>((set, get) => ({
  currentUser: MOCK_USER,
  accounts: INITIAL_ACCOUNTS,
  transactions: INITIAL_TRANSACTIONS,

  login: (userId: number) => set({ currentUser: MOCK_USER }), 

  createAccount: (type: AccountType, initialDeposit: number) => set((state: BankState) => {
    const newId = Math.max(0, ...state.accounts.map((a: Account) => a.id)) + 1;
    const newAccountNumber = parseInt(`${type === 'SAVINGS' ? 1 : type === 'INVESTMENT' ? 2 : 3}000000${newId}`);
    
    const newAccount: Account = {
      id: newId,
      accountNumber: newAccountNumber,
      customerId: state.currentUser!.id,
      type,
      balance: initialDeposit,
      branch: 'Online',
      createdAt: new Date().toISOString(),
      interestRate: type === 'SAVINGS' ? 0.0005 : type === 'INVESTMENT' ? 0.05 : 0
    };

    const initialTx: Transaction = {
      id: Math.max(0, ...state.transactions.map((t: Transaction) => t.id)) + 1,
      accountId: newId,
      type: 'DEPOSIT',
      amount: initialDeposit,
      date: new Date().toISOString(),
      description: 'Opening Deposit'
    };

    return {
      accounts: [...state.accounts, newAccount],
      transactions: [initialTx, ...state.transactions]
    };
  }),

  deposit: (accountId: number, amount: number) => set((state: BankState) => {
    const account = state.accounts.find((a: Account) => a.id === accountId);
    if (!account) return state;

    const updatedAccounts = state.accounts.map((a: Account) => 
      a.id === accountId ? { ...a, balance: a.balance + amount } : a
    );

    const newTx: Transaction = {
      id: Math.max(0, ...state.transactions.map((t: Transaction) => t.id)) + 1,
      accountId,
      type: 'DEPOSIT',
      amount,
      date: new Date().toISOString(),
      description: 'Deposit'
    };

    return {
      accounts: updatedAccounts,
      transactions: [newTx, ...state.transactions]
    };
  }),

  withdraw: (accountId: number, amount: number) => set((state: BankState) => {
    const account = state.accounts.find((a: Account) => a.id === accountId);
    if (!account) return state;
    if (account.type === 'SAVINGS') {
      alert("Withdrawals are not allowed from Savings Accounts.");
      return state;
    }
    if (account.balance < amount) {
      alert("Insufficient funds.");
      return state;
    }

    const updatedAccounts = state.accounts.map((a: Account) => 
      a.id === accountId ? { ...a, balance: a.balance - amount } : a
    );

    const newTx: Transaction = {
      id: Math.max(0, ...state.transactions.map((t: Transaction) => t.id)) + 1,
      accountId,
      type: 'WITHDRAWAL',
      amount,
      date: new Date().toISOString(),
      description: 'Withdrawal'
    };

    return {
      accounts: updatedAccounts,
      transactions: [newTx, ...state.transactions]
    };
  }),

  applyInterest: () => set((state: BankState) => {
    const newTransactions: Transaction[] = [];
    const currentMaxId = Math.max(0, ...state.transactions.map((t: Transaction) => t.id));
    
    const updatedAccounts = state.accounts.map((account: Account) => {
      if (account.interestRate > 0) {
        const interest = account.balance * account.interestRate;
        newTransactions.push({
          id: currentMaxId + newTransactions.length + 1,
          accountId: account.id,
          type: 'INTEREST',
          amount: interest,
          date: new Date().toISOString(),
          description: `Monthly Interest (${account.interestRate * 100}%)`
        });
        return { ...account, balance: account.balance + interest };
      }
      return account;
    });

    return {
      accounts: updatedAccounts,
      transactions: [...newTransactions, ...state.transactions]
    };
  })
}));
