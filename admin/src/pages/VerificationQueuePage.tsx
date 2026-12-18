import React, { useEffect, useState } from 'react';
import { ApiClient } from '../api/client';
import { StatusBadge } from '../components/StatusBadge';
import { CheckCircle2, XCircle, Clock, FileText, ExternalLink } from 'lucide-react';

export const VerificationQueuePage: React.FC = () => {
  const [pendingServices, setPendingServices] = useState<any[]>([]);
  const [selectedService, setSelectedService] = useState<any | null>(null);
  const [comments, setComments] = useState('');
  const [loading, setLoading] = useState(true);
  const [actionLoading, setActionLoading] = useState(false);
  const [message, setMessage] = useState<string | null>(null);

  const fetchPending = async () => {
    setLoading(true);
    try {
      const res = await ApiClient.get('/services?status=PENDING_REVIEW');
      const list = res.data || [];
      setPendingServices(list);
      if (list.length > 0 && !selectedService) {
        loadDetail(list[0].id);
      }
    } catch (err) {
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const loadDetail = async (id: number) => {
    try {
      const res = await ApiClient.get(`/services/detail?id=${id}`);
      setSelectedService(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  useEffect(() => {
    fetchPending();
  }, []);

  const handleVerify = async (newStatus: 'VERIFIED' | 'REJECTED' | 'NEEDS_UPDATE') => {
    if (!selectedService) return;
    if (newStatus === 'REJECTED' && !comments.trim()) {
      setMessage('Error: Rejection requires a mandatory comment explaining the reason.');
      return;
    }

    setActionLoading(true);
    setMessage(null);

    try {
      await ApiClient.post('/admin/services/verify', {
        serviceId: selectedService.id,
        status: newStatus,
        comments: comments.trim(),
      });

      setMessage(`Success: Service status updated to ${newStatus}`);
      setComments('');
      setSelectedService(null);
      fetchPending();
    } catch (err: any) {
      setMessage(`Error: ${err.message}`);
    } finally {
      setActionLoading(false);
    }
  };

  return (
    <div className="space-y-6">
      <div>
        <h2 className="text-2xl font-bold text-slate-900">Service Verification Queue</h2>
        <p className="text-sm text-slate-500">Review pending entries, check sources, and approve or reject submissions</p>
      </div>

      {message && (
        <div
          className={`p-4 rounded-lg text-sm font-medium ${
            message.startsWith('Error')
              ? 'bg-rose-50 border border-rose-200 text-rose-700'
              : 'bg-emerald-50 border border-emerald-200 text-emerald-700'
          }`}
        >
          {message}
        </div>
      )}

      <div className="grid grid-cols-1 lg:grid-cols-3 gap-6">
        {/* Left: Pending List */}
        <div className="bg-white rounded-xl shadow-sm border border-slate-200 p-4">
          <h3 className="text-sm font-bold text-slate-900 mb-3 flex items-center gap-2">
            <Clock size={16} className="text-amber-500" /> Pending Submissions ({pendingServices.length})
          </h3>

          {loading ? (
            <p className="text-xs text-slate-400 py-4 text-center">Loading queue...</p>
          ) : pendingServices.length === 0 ? (
            <p className="text-xs text-slate-400 py-6 text-center">No services currently pending review.</p>
          ) : (
            <div className="space-y-2">
              {pendingServices.map((srv) => (
                <button
                  key={srv.id}
                  onClick={() => loadDetail(srv.id)}
                  className={`w-full text-left p-3 rounded-lg border transition ${
                    selectedService?.id === srv.id
                      ? 'bg-teal-50 border-[#087F70]'
                      : 'bg-slate-50 border-slate-200 hover:bg-slate-100'
                  }`}
                >
                  <p className="font-semibold text-xs text-slate-900">{srv.title_en}</p>
                  <p className="text-xs text-slate-500">{srv.title_bn}</p>
                  <div className="flex items-center justify-between mt-2">
                    <span className="text-[10px] font-mono text-teal-800">{srv.code}</span>
                    <StatusBadge status={srv.status} />
                  </div>
                </button>
              ))}
            </div>
          )}
        </div>

        {/* Right: Service Detail & Decision Panel */}
        <div className="lg:col-span-2 space-y-4">
          {selectedService ? (
            <div className="bg-white rounded-xl shadow-sm border border-slate-200 p-6 space-y-6">
              <div className="border-b border-slate-200 pb-4">
                <div className="flex items-center justify-between">
                  <span className="text-xs font-mono bg-slate-100 px-2.5 py-1 rounded text-slate-700">
                    Code: {selectedService.code}
                  </span>
                  <StatusBadge status={selectedService.status} />
                </div>
                <h3 className="text-xl font-bold text-slate-900 mt-2">{selectedService.title_en}</h3>
                <h4 className="text-sm font-medium text-slate-600">{selectedService.title_bn}</h4>
              </div>

              {/* Service Info */}
              <div className="grid grid-cols-2 gap-4 text-xs">
                <div>
                  <span className="text-slate-400 block">Category:</span>
                  <span className="font-semibold text-slate-800">{selectedService.category_en || 'General'}</span>
                </div>
                <div>
                  <span className="text-slate-400 block">Responsible Authority:</span>
                  <span className="font-semibold text-slate-800">{selectedService.responsible_authority || 'N/A'}</span>
                </div>
                <div>
                  <span className="text-slate-400 block">Official Application URL:</span>
                  {selectedService.official_url ? (
                    <a
                      href={selectedService.official_url}
                      target="_blank"
                      rel="noreferrer"
                      className="text-teal-700 hover:underline flex items-center gap-1 font-semibold"
                    >
                      {selectedService.official_url} <ExternalLink size={12} />
                    </a>
                  ) : (
                    <span className="text-slate-500">None provided</span>
                  )}
                </div>
                <div>
                  <span className="text-slate-400 block">Processing Time:</span>
                  <span className="font-semibold text-slate-800">
                    {selectedService.processing_time_en} ({selectedService.processing_time_bn})
                  </span>
                </div>
              </div>

              {/* Description Comparison */}
              <div className="space-y-2">
                <h4 className="text-xs font-bold text-slate-700 uppercase">Service Description</h4>
                <div className="p-3 bg-slate-50 rounded-lg text-xs text-slate-800 space-y-2">
                  <p><strong>EN:</strong> {selectedService.description_en || 'N/A'}</p>
                  <p><strong>BN:</strong> {selectedService.description_bn || 'N/A'}</p>
                </div>
              </div>

              {/* Reviewer Comments Form */}
              <div className="pt-4 border-t border-slate-200 space-y-3">
                <label className="block text-xs font-semibold text-slate-700 uppercase">
                  Reviewer Decision Comments
                </label>
                <textarea
                  rows={3}
                  placeholder="Provide approval notes or mandatory rejection reason..."
                  value={comments}
                  onChange={(e) => setComments(e.target.value)}
                  className="w-full p-3 bg-slate-50 border border-slate-300 rounded-lg text-xs text-slate-900 outline-none"
                />

                <div className="flex items-center justify-end gap-3 pt-2">
                  <button
                    onClick={() => handleVerify('REJECTED')}
                    disabled={actionLoading}
                    className="flex items-center gap-1.5 px-4 py-2 bg-rose-600 hover:bg-rose-700 text-white font-medium text-xs rounded-lg transition shadow-sm"
                  >
                    <XCircle size={16} /> Reject Submission
                  </button>

                  <button
                    onClick={() => handleVerify('VERIFIED')}
                    disabled={actionLoading}
                    className="flex items-center gap-1.5 px-4 py-2 bg-emerald-600 hover:bg-emerald-700 text-white font-medium text-xs rounded-lg transition shadow-sm"
                  >
                    <CheckCircle2 size={16} /> Approve & Publish (VERIFIED)
                  </button>
                </div>
              </div>
            </div>
          ) : (
            <div className="bg-white rounded-xl shadow-sm border border-slate-200 p-8 text-center text-slate-400 flex flex-col items-center justify-center min-h-[300px]">
              <FileText size={40} className="mb-2 text-slate-300" />
              <p>Select a pending service from the left list to review its details.</p>
            </div>
          )}
        </div>
      </div>
    </div>
  );
};
