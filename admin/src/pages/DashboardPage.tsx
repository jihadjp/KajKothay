import React, { useEffect, useState } from 'react';
import { ApiClient } from '../api/client';
import { StatCard } from '../components/StatCard';
import { StatusBadge } from '../components/StatusBadge';
import {
  FileText,
  CheckCircle2,
  Clock,
  AlertTriangle,
  Calendar,
  Activity,
  RotateCcw,
} from 'lucide-react';

export const DashboardPage: React.FC = () => {
  const [stats, setStats] = useState<any>(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  const fetchStats = async () => {
    setLoading(true);
    setError(null);
    try {
      const res = await ApiClient.get('/admin/dashboard/stats');
      setStats(res.data);
    } catch (err: any) {
      setError(err.message || 'Failed to fetch dashboard metrics');
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchStats();
  }, []);

  if (loading) {
    return (
      <div className="p-8 text-center text-slate-500 flex flex-col items-center justify-center min-h-[400px]">
        <div className="w-8 h-8 border-4 border-teal-600 border-t-transparent rounded-full animate-spin mb-3"></div>
        <p>Loading real-time dashboard statistics...</p>
      </div>
    );
  }

  if (error) {
    return (
      <div className="p-6 bg-rose-50 border border-rose-200 rounded-xl text-rose-700 flex items-center justify-between">
        <div>
          <h4 className="font-semibold text-lg">Error Loading Dashboard</h4>
          <p className="text-sm">{error}</p>
        </div>
        <button
          onClick={fetchStats}
          className="flex items-center gap-1.5 px-4 py-2 bg-rose-600 text-white text-sm font-medium rounded-lg hover:bg-rose-700 transition"
        >
          <RotateCcw size={16} />
          Retry
        </button>
      </div>
    );
  }

  const counts = stats?.statusCounts || {};
  const deadlines = stats?.upcomingDeadlines || [];
  const activities = stats?.recentActivities || [];

  return (
    <div className="space-y-6">
      <div className="flex items-center justify-between">
        <div>
          <h2 className="text-2xl font-bold text-slate-900">Dashboard Overview</h2>
          <p className="text-sm text-slate-500">Live service metrics and verification activity log</p>
        </div>
        <button
          onClick={fetchStats}
          className="flex items-center gap-1.5 px-3 py-1.5 bg-white border border-slate-300 text-slate-700 hover:bg-slate-50 rounded-lg text-sm font-medium transition shadow-sm"
        >
          <RotateCcw size={14} /> Refresh Data
        </button>
      </div>

      {/* Metrics Grid */}
      <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4">
        <StatCard
          title="Total Services"
          value={counts.TOTAL || 0}
          icon={<FileText size={20} />}
          accentColor="border-teal-600"
          description="Total database entries"
        />
        <StatCard
          title="Verified Services"
          value={counts.VERIFIED || 0}
          icon={<CheckCircle2 size={20} />}
          accentColor="border-emerald-500"
          description="Officially approved content"
        />
        <StatCard
          title="Pending Review"
          value={counts.PENDING_REVIEW || 0}
          icon={<Clock size={20} />}
          accentColor="border-amber-500"
          description="Awaiting reviewer decision"
        />
        <StatCard
          title="Needs Update"
          value={counts.NEEDS_UPDATE || 0}
          icon={<AlertTriangle size={20} />}
          accentColor="border-blue-500"
          description="Requires editor revision"
        />
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
        {/* Review Deadlines */}
        <div className="bg-white rounded-xl shadow-sm border border-slate-200 p-5">
          <div className="flex items-center gap-2 mb-4 text-slate-900 font-bold text-base">
            <Calendar size={18} className="text-[#087F70]" />
            <h3>Upcoming Review Deadlines</h3>
          </div>
          {deadlines.length === 0 ? (
            <p className="text-sm text-slate-500 py-4 text-center">No upcoming review deadlines.</p>
          ) : (
            <div className="divide-y divide-slate-100">
              {deadlines.map((item: any) => (
                <div key={item.id} className="py-3 flex items-center justify-between">
                  <div>
                    <p className="text-sm font-semibold text-slate-900">{item.title_en}</p>
                    <p className="text-xs text-slate-500">{item.title_bn} — Code: {item.code}</p>
                  </div>
                  <div className="text-right">
                    <span className="text-xs font-mono text-amber-700 bg-amber-50 px-2 py-1 rounded border border-amber-200">
                      {item.next_review_at ? new Date(item.next_review_at).toLocaleDateString() : 'N/A'}
                    </span>
                  </div>
                </div>
              ))}
            </div>
          )}
        </div>

        {/* Recent Verification Activity */}
        <div className="bg-white rounded-xl shadow-sm border border-slate-200 p-5">
          <div className="flex items-center gap-2 mb-4 text-slate-900 font-bold text-base">
            <Activity size={18} className="text-[#087F70]" />
            <h3>Recent Verification Log</h3>
          </div>
          {activities.length === 0 ? (
            <p className="text-sm text-slate-500 py-4 text-center">No recent verification activities recorded.</p>
          ) : (
            <div className="divide-y divide-slate-100">
              {activities.map((act: any) => (
                <div key={act.id} className="py-3">
                  <div className="flex items-center justify-between">
                    <span className="text-xs font-semibold text-slate-700">{act.reviewer_name}</span>
                    <span className="text-xs text-slate-400">{new Date(act.created_at).toLocaleString()}</span>
                  </div>
                  <p className="text-sm font-medium text-slate-900 mt-0.5">{act.service_title}</p>
                  <div className="flex items-center gap-2 mt-1">
                    <StatusBadge status={act.previous_status} />
                    <span className="text-xs text-slate-400">→</span>
                    <StatusBadge status={act.new_status} />
                  </div>
                </div>
              ))}
            </div>
          )}
        </div>
      </div>
    </div>
  );
};
