import React, { useEffect, useState } from 'react';
import { ApiClient } from '../api/client';
import { StatusBadge } from '../components/StatusBadge';
import { ArrowLeft, Save, Send } from 'lucide-react';

interface ServiceFormPageProps {
  serviceId?: number | null;
  onBack: () => void;
}

export const ServiceFormPage: React.FC<ServiceFormPageProps> = ({ serviceId, onBack }) => {
  const [categories, setCategories] = useState<any[]>([]);
  const [titleBn, setTitleBn] = useState('');
  const [titleEn, setTitleEn] = useState('');
  const [code, setCode] = useState('');
  const [categoryId, setCategoryId] = useState('');
  const [descBn, setDescBn] = useState('');
  const [descEn, setDescEn] = useState('');
  const [authority, setAuthority] = useState('');
  const [officialUrl, setOfficialUrl] = useState('');
  const [procTimeBn, setProcTimeBn] = useState('');
  const [procTimeEn, setProcTimeEn] = useState('');
  const [status, setStatus] = useState('DRAFT');
  const [loading, setLoading] = useState(false);
  const [saving, setSaving] = useState(false);
  const [message, setMessage] = useState<string | null>(null);

  useEffect(() => {
    ApiClient.get('/categories').then((res) => setCategories(res.data || []));

    if (serviceId) {
      setLoading(true);
      ApiClient.get(`/services/detail?id=${serviceId}`)
        .then((res) => {
          const srv = res.data;
          if (srv) {
            setTitleBn(srv.title_bn || '');
            setTitleEn(srv.title_en || '');
            setCode(srv.code || '');
            setCategoryId(srv.category_id ? String(srv.category_id) : '');
            setDescBn(srv.description_bn || '');
            setDescEn(srv.description_en || '');
            setAuthority(srv.responsible_authority || '');
            setOfficialUrl(srv.official_url || '');
            setProcTimeBn(srv.processing_time_bn || '');
            setProcTimeEn(srv.processing_time_en || '');
            setStatus(srv.status || 'DRAFT');
          }
        })
        .finally(() => setLoading(false));
    }
  }, [serviceId]);

  const handleSubmit = async (e: React.FormEvent, targetStatus: string) => {
    e.preventDefault();
    setSaving(true);
    setMessage(null);

    const payload = {
      code: code || `srv_${Date.now()}`,
      titleBn,
      titleEn,
      descriptionBn: descBn,
      descriptionEn: descEn,
      categoryId: categoryId ? parseInt(categoryId) : null,
      responsibleAuthority: authority,
      officialUrl,
      processingTimeBn: procTimeBn,
      processingTimeEn: procTimeEn,
      status: targetStatus,
    };

    try {
      if (serviceId) {
        // Update
        await ApiClient.post('/admin/services', { ...payload, id: serviceId });
        setMessage(`Service updated successfully with status ${targetStatus}`);
      } else {
        // Create
        await ApiClient.post('/admin/services', payload);
        setMessage(`Service created successfully with status ${targetStatus}`);
      }
    } catch (err: any) {
      setMessage(`Error: ${err.message}`);
    } finally {
      setSaving(false);
    }
  };

  if (loading) {
    return <div className="p-8 text-center text-slate-500">Loading service details...</div>;
  }

  return (
    <div className="space-y-6 max-w-4xl mx-auto">
      <div className="flex items-center justify-between">
        <button
          onClick={onBack}
          className="flex items-center gap-1.5 text-sm text-slate-600 hover:text-slate-900 font-medium"
        >
          <ArrowLeft size={16} /> Back to Services List
        </button>

        <div className="flex items-center gap-2">
          <StatusBadge status={status} />
        </div>
      </div>

      <div className="bg-white rounded-xl shadow-sm border border-slate-200 p-6">
        <h2 className="text-xl font-bold text-slate-900 mb-6">
          {serviceId ? 'Edit Government Service Entry' : 'Create New Government Service Entry'}
        </h2>

        {message && (
          <div
            className={`mb-6 p-4 rounded-lg text-sm font-medium ${
              message.startsWith('Error')
                ? 'bg-rose-50 border border-rose-200 text-rose-700'
                : 'bg-emerald-50 border border-emerald-200 text-emerald-700'
            }`}
          >
            {message}
          </div>
        )}

        <form onSubmit={(e) => handleSubmit(e, 'DRAFT')} className="space-y-6">
          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div>
              <label className="block text-xs font-semibold text-slate-700 uppercase mb-1">
                Service Code
              </label>
              <input
                type="text"
                placeholder="e.g. birth_reg"
                value={code}
                onChange={(e) => setCode(e.target.value)}
                required
                className="w-full px-3 py-2 bg-slate-50 border border-slate-300 rounded-lg text-sm text-slate-900 outline-none"
              />
            </div>

            <div>
              <label className="block text-xs font-semibold text-slate-700 uppercase mb-1">
                Category
              </label>
              <select
                value={categoryId}
                onChange={(e) => setCategoryId(e.target.value)}
                className="w-full px-3 py-2 bg-slate-50 border border-slate-300 rounded-lg text-sm text-slate-900 outline-none"
              >
                <option value="">Select Category</option>
                {categories.map((cat) => (
                  <option key={cat.id} value={cat.id}>
                    {cat.name_en} ({cat.name_bn})
                  </option>
                ))}
              </select>
            </div>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div>
              <label className="block text-xs font-semibold text-slate-700 uppercase mb-1">
                Title (English) *
              </label>
              <input
                type="text"
                value={titleEn}
                onChange={(e) => setTitleEn(e.target.value)}
                required
                className="w-full px-3 py-2 bg-slate-50 border border-slate-300 rounded-lg text-sm text-slate-900 outline-none"
              />
            </div>

            <div>
              <label className="block text-xs font-semibold text-slate-700 uppercase mb-1">
                Title (Bengali) *
              </label>
              <input
                type="text"
                value={titleBn}
                onChange={(e) => setTitleBn(e.target.value)}
                required
                className="w-full px-3 py-2 bg-slate-50 border border-slate-300 rounded-lg text-sm text-slate-900 outline-none"
              />
            </div>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div>
              <label className="block text-xs font-semibold text-slate-700 uppercase mb-1">
                Description (English)
              </label>
              <textarea
                rows={3}
                value={descEn}
                onChange={(e) => setDescEn(e.target.value)}
                className="w-full px-3 py-2 bg-slate-50 border border-slate-300 rounded-lg text-sm text-slate-900 outline-none"
              />
            </div>

            <div>
              <label className="block text-xs font-semibold text-slate-700 uppercase mb-1">
                Description (Bengali)
              </label>
              <textarea
                rows={3}
                value={descBn}
                onChange={(e) => setDescBn(e.target.value)}
                className="w-full px-3 py-2 bg-slate-50 border border-slate-300 rounded-lg text-sm text-slate-900 outline-none"
              />
            </div>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div>
              <label className="block text-xs font-semibold text-slate-700 uppercase mb-1">
                Responsible Authority
              </label>
              <input
                type="text"
                value={authority}
                onChange={(e) => setAuthority(e.target.value)}
                placeholder="e.g. Election Commission Bangladesh"
                className="w-full px-3 py-2 bg-slate-50 border border-slate-300 rounded-lg text-sm text-slate-900 outline-none"
              />
            </div>

            <div>
              <label className="block text-xs font-semibold text-slate-700 uppercase mb-1">
                Official Application URL
              </label>
              <input
                type="url"
                value={officialUrl}
                onChange={(e) => setOfficialUrl(e.target.value)}
                placeholder="https://..."
                className="w-full px-3 py-2 bg-slate-50 border border-slate-300 rounded-lg text-sm text-slate-900 outline-none"
              />
            </div>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div>
              <label className="block text-xs font-semibold text-slate-700 uppercase mb-1">
                Processing Time (English)
              </label>
              <input
                type="text"
                value={procTimeEn}
                onChange={(e) => setProcTimeEn(e.target.value)}
                placeholder="e.g. 7-15 Working Days"
                className="w-full px-3 py-2 bg-slate-50 border border-slate-300 rounded-lg text-sm text-slate-900 outline-none"
              />
            </div>

            <div>
              <label className="block text-xs font-semibold text-slate-700 uppercase mb-1">
                Processing Time (Bengali)
              </label>
              <input
                type="text"
                value={procTimeBn}
                onChange={(e) => setProcTimeBn(e.target.value)}
                placeholder="e.g. ৭-১৫ কার্যদিবস"
                className="w-full px-3 py-2 bg-slate-50 border border-slate-300 rounded-lg text-sm text-slate-900 outline-none"
              />
            </div>
          </div>

          <div className="pt-4 border-t border-slate-200 flex justify-end gap-3">
            <button
              type="submit"
              disabled={saving}
              className="flex items-center gap-1.5 px-4 py-2 bg-slate-600 hover:bg-slate-700 text-white font-medium text-sm rounded-lg transition"
            >
              <Save size={16} /> Save as DRAFT
            </button>

            <button
              type="button"
              disabled={saving}
              onClick={(e) => handleSubmit(e, 'PENDING_REVIEW')}
              className="flex items-center gap-1.5 px-4 py-2 bg-[#087F70] hover:bg-[#066358] text-white font-medium text-sm rounded-lg shadow-sm transition"
            >
              <Send size={16} /> Submit for Review
            </button>
          </div>
        </form>
      </div>
    </div>
  );
};
