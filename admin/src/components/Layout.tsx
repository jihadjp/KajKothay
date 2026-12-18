import React from 'react';
import { useAuth } from '../context/AuthContext';
import {
  LayoutDashboard,
  FileText,
  CheckCircle2,
  Building2,
  AlertTriangle,
  LogOut,
  User,
  ShieldCheck,
} from 'lucide-react';

interface LayoutProps {
  children: React.ReactNode;
  activeTab: string;
  setActiveTab: (tab: string) => void;
}

export const Layout: React.FC<LayoutProps> = ({ children, activeTab, setActiveTab }) => {
  const { user, logout } = useAuth();

  const menuItems = [
    { id: 'dashboard', label: 'Dashboard', icon: <LayoutDashboard size={18} /> },
    { id: 'services', label: 'Service Management', icon: <FileText size={18} /> },
    { id: 'verification', label: 'Verification Queue', icon: <CheckCircle2 size={18} /> },
    { id: 'offices', label: 'Office Directory', icon: <Building2 size={18} /> },
    { id: 'quality', label: 'Quality & Audit', icon: <AlertTriangle size={18} /> },
  ];

  return (
    <div className="min-h-screen bg-[#F5F8F7] flex flex-col font-sans">
      {/* Top Navbar */}
      <header className="bg-[#087F70] text-white shadow-md">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 h-16 flex items-center justify-between">
          <div className="flex items-center gap-3">
            <div className="bg-white/10 p-2 rounded-lg text-white">
              <ShieldCheck size={24} />
            </div>
            <div>
              <h1 className="text-lg font-bold tracking-tight">KajKothay Admin</h1>
              <p className="text-xs text-teal-100">Citizen Service Verification Portal</p>
            </div>
          </div>

          <div className="flex items-center gap-4">
            <div className="flex items-center gap-2 text-sm bg-teal-800/40 px-3 py-1.5 rounded-full border border-teal-600/50">
              <User size={16} />
              <span className="font-medium">{user?.fullName || 'Administrator'}</span>
              <span className="bg-teal-900 text-teal-200 text-xs px-2 py-0.5 rounded font-mono">
                {user?.roles?.[0] || 'ADMIN'}
              </span>
            </div>

            <button
              onClick={logout}
              className="flex items-center gap-1.5 text-sm bg-teal-700 hover:bg-teal-800 px-3 py-1.5 rounded-lg transition"
            >
              <LogOut size={16} />
              <span>Logout</span>
            </button>
          </div>
        </div>
      </header>

      {/* Main Content Area */}
      <div className="flex-1 max-w-7xl w-full mx-auto px-4 sm:px-6 lg:px-8 py-6 flex gap-6">
        {/* Navigation Sidebar */}
        <aside className="w-64 bg-white rounded-xl shadow-sm border border-slate-200 p-4 shrink-0 h-fit">
          <nav className="space-y-1">
            {menuItems.map((item) => (
              <button
                key={item.id}
                onClick={() => setActiveTab(item.id)}
                className={`w-full flex items-center gap-3 px-3 py-2.5 rounded-lg text-sm font-medium transition ${
                  activeTab === item.id
                    ? 'bg-[#087F70] text-white shadow-sm'
                    : 'text-slate-700 hover:bg-slate-100 hover:text-slate-900'
                }`}
              >
                {item.icon}
                <span>{item.label}</span>
              </button>
            ))}
          </nav>
        </aside>

        {/* Page Content Viewport */}
        <main className="flex-1 min-w-0">{children}</main>
      </div>

      {/* Footer */}
      <footer className="bg-white border-t border-slate-200 py-4 text-center text-xs text-slate-500">
        KajKothay Citizen Navigation System — Independent Information Platform
      </footer>
    </div>
  );
};
