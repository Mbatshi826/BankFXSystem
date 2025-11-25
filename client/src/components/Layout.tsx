import React from 'react';
import { Link, useLocation } from 'wouter';
import { 
  LayoutDashboard, 
  CreditCard, 
  ArrowRightLeft, 
  Settings, 
  LogOut, 
  Landmark 
} from 'lucide-react';
import { cn } from '@/lib/utils';

export default function Layout({ children }: { children: React.ReactNode }) {
  const [location] = useLocation();

  const navItems = [
    { icon: LayoutDashboard, label: "Dashboard", href: "/" },
    { icon: CreditCard, label: "Accounts", href: "/accounts" },
    { icon: ArrowRightLeft, label: "Transactions", href: "/transactions" },
    // { icon: Settings, label: "Settings", href: "/settings" },
  ];

  return (
    <div className="flex h-screen w-full bg-background">
      {/* Sidebar */}
      <aside className="w-64 bg-sidebar border-r border-sidebar-border flex flex-col text-sidebar-foreground hidden md:flex">
        <div className="p-6 flex items-center gap-3 border-b border-sidebar-border/50">
          <div className="p-2 bg-primary rounded-lg">
            <Landmark className="w-6 h-6 text-primary-foreground" />
          </div>
          <div>
            <h1 className="font-bold text-lg leading-none">CSE202 Bank</h1>
            <span className="text-xs text-sidebar-foreground/60">Secure Banking</span>
          </div>
        </div>

        <nav className="flex-1 p-4 space-y-2">
          {navItems.map((item) => (
            <Link key={item.href} href={item.href}>
              <a className={cn(
                "flex items-center gap-3 px-4 py-3 rounded-md transition-all duration-200 group",
                location === item.href 
                  ? "bg-sidebar-primary text-sidebar-primary-foreground font-medium shadow-lg shadow-sidebar-primary/20" 
                  : "hover:bg-sidebar-accent hover:text-sidebar-accent-foreground text-sidebar-foreground/80"
              )}>
                <item.icon className="w-5 h-5" />
                {item.label}
              </a>
            </Link>
          ))}
        </nav>

        <div className="p-4 border-t border-sidebar-border/50">
          <button className="flex items-center gap-3 px-4 py-3 w-full rounded-md hover:bg-destructive/10 hover:text-destructive transition-colors text-sidebar-foreground/60">
            <LogOut className="w-5 h-5" />
            Sign Out
          </button>
        </div>
      </aside>

      {/* Main Content */}
      <main className="flex-1 overflow-y-auto">
        <header className="h-16 border-b bg-card/50 backdrop-blur-sm sticky top-0 z-10 px-6 flex items-center justify-between md:justify-end">
          <div className="md:hidden flex items-center gap-2 font-bold text-lg">
            <Landmark className="w-6 h-6 text-primary" />
            CSE202 Bank
          </div>
          <div className="flex items-center gap-4">
            <div className="flex items-center gap-3 pl-4 border-l">
              <div className="w-8 h-8 rounded-full bg-primary/10 flex items-center justify-center text-primary font-bold text-sm">
                AD
              </div>
              <div className="text-sm hidden sm:block">
                <p className="font-medium leading-none">Alex Demo</p>
                <p className="text-muted-foreground text-xs">Customer ID: 101</p>
              </div>
            </div>
          </div>
        </header>
        <div className="p-6 md:p-8 max-w-7xl mx-auto space-y-8">
          {children}
        </div>
      </main>
    </div>
  );
}
