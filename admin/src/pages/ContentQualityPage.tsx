import React, { useEffect, useState } from 'react';
import { ApiClient } from '../api/client';
import { AlertTriangle, Globe, Clock, ShieldAlert } from 'lucide-react';

export const ContentQualityPage: React.FC = () => {
  const [services, setServices] = useState<any[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    ApiClient.get('/services?status=VERIFIED')
      .then((res) => setServices(res.data || []))
      .finally(() => setLoading(false));
  }, []);

  const missingSources = services.filter((s) => !s.official_url);
  const incompleteTranslations = services.filter((s) => !s.description_bn || !s.description_en);
  const overdueReviews = services.filter(
    (s) => s.next_review_at && new Date(s.next_review_at).getTime() < Date.now()
  );

  return (
    <div className="space-y-6">
      <div>
        <h2 className="text-2xl font-bold text-slate-900">Content Quality & Audit Monitoring</h2>
        <p className="text-sm text-slate-500">Track data integrity, missing sources, and review deadlines</p>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
        <div className="bg-white p-5 rounded-xl border border-slate-200 shadow-sm flex items-center gap-4">
          <div className="p-3 bg-amber-50 text-amber-600 rounded-lg">
            <Globe size={24} />
          </div>
          <div>
            <p className="text-xs font-semibold text-slate-500 uppercase">Missing Official URLs</p>
            <h3 className="text-2xl font-bold text-slate-900">{missingSources.length}</h3>
          </div>
        </div>

        <div className="bg-white p-5 rounded-xl border border-slate-200 shadow-sm flex items-center gap-4">
          <div className="p-3 bg-rose-50 text-rose-600 rounded-lg">
            <Clock size={24} />
          </div>
          <div>
            <p className="text-xs font-semibold text-slate-500 uppercase">Overdue Verification Reviews</p>
            <h3 className="text-2xl font-bold text-slate-900">{overdueReviews.length}</h3>
          </div>
        </div>

        <div className="bg-white p-5 rounded-xl border border-slate-200 shadow-sm flex items-center gap-4">
          <div className="p-3 bg-blue-50 text-blue-600 rounded-lg">
            <AlertTriangle size={24} />
          </div>
          <div>
            <p className="text-xs font-semibold text-slate-500 uppercase">Incomplete Translations</p>
            <h3 className="text-2xl font-bold text-slate-900">{incompleteTranslations.length}</h3>
          </div>
        </div>
      </div>

      {/* Quality Issues List */}
      <div className="bg-white rounded-xl border border-slate-200 shadow-sm p-6 space-y-4">
        <h3 className="text-base font-bold text-slate-900 flex items-center gap-2">
          <ShieldAlert size={20} className="text-[#087F70]" /> Data Hygiene Flagged Records
        </h3>

        {loading ? (
          <p className="text-sm text-slate-500 py-4 text-center">Auditing database records...</p>
        ) : services.length === 0 ? (
          <p className="text-sm text-slate-500 py-4 text-center">All verified entries meet content quality standards.</p>
        ) : (
          <div className="divide-y divide-slate-100">
            {services.map((srv) => {
              const issues: string[] = [];
              if (!srv.official_url) issues.push('Missing Official Source URL');
              if (!srv.description_bn) issues.push('Missing Bengali Description');
              if (!srv.description_en) issues.push('Missing English Description');
              if (!srv.responsible_authority) issues.push('Missing Responsible Authority');

              if (issues.length === 0) return null;

              return (
                <div key={srv.id} className="py-3 flex items-center justify-between">
                  <div>
                    <p className="text-sm font-bold text-slate-900">{srv.title_en} ({srv.title_bn})</p>
                    <div className="flex flex-wrap gap-1.5 mt-1">
                      {issues.map((iss, idx) => (
                        <span key={idx} className="bg-rose-50 text-rose-700 text-[10px] px-2 py-0.5 rounded border border-rose-200 font-semibold">
                          {iss}
                        </span>
                      ))}
                    </div>
                  </div>
                  <span className="text-xs font-mono text-slate-500">{srv.code}</span>
                </div>
              );
            })}
          </div>
        )}
      </div>
    </div>
  );
};
