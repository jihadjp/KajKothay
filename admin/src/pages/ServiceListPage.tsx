import React, { useEffect, useState } from 'react';
import { ApiClient } from '../api/client';
import { StatusBadge } from '../components/StatusBadge';
import { Search, Plus, ExternalLink, Filter } from 'lucide-react';

interface ServiceListPageProps {
  onSelectService: (id: number) => void;
  onCreateService: () => void;
}

export const ServiceListPage: React.FC<ServiceListPageProps> = ({ onSelectService, onCreateService }) => {
  const [services, setServices] = useState<any[]>([]);
  const [categories, setCategories] = useState<any[]>([]);
  const [search, setSearch] = useState('');
  const [selectedStatus, setSelectedStatus] = useState('');
  const [selectedCategory, setSelectedCategory] = useState('');
  const [loading, setLoading] = useState(true);

  const fetchData = async () => {
    setLoading(true);
    try {
      const params = new URLSearchParams();
      if (search) params.append('search', search);
      if (selectedStatus) params.append('status', selectedStatus);
      if (selectedCategory) params.append('category_id', selectedCategory);

      const [srvRes, catRes] = await Promise.all([
        ApiClient.get(`/services?${params.toString()}`),
        ApiClient.get('/categories'),
      ]);

      setServices(srvRes.data || []);
      setCategories(catRes.data || []);
    } catch (err) {
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchData();
  }, [selectedStatus, selectedCategory]);

  const handleSearchSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    fetchData();
  };

  return (
    <div className="space-y-6">
      <div className="flex flex-col sm:flex-row sm:items-center justify-between gap-4">
        <div>
          <h2 className="text-2xl font-bold text-slate-900">Service Management</h2>
          <p className="text-sm text-slate-500">View, search, create, and manage government service catalog</p>
        </div>

        <button
          onClick={onCreateService}
          className="flex items-center gap-2 px-4 py-2 bg-[#087F70] hover:bg-[#066358] text-white font-medium text-sm rounded-lg shadow-sm transition shrink-0"
        >
          <Plus size={16} />
          Create New Service
        </button>
      </div>

      {/* Filters & Search */}
      <div className="bg-white p-4 rounded-xl shadow-sm border border-slate-200 flex flex-col md:flex-row gap-3">
        <form onSubmit={handleSearchSubmit} className="flex-1 relative">
          <input
            type="text"
            placeholder="Search by Bengali/English title..."
            value={search}
            onChange={(e) => setSearch(e.target.value)}
            className="w-full pl-10 pr-4 py-2 bg-slate-50 border border-slate-300 rounded-lg text-sm text-slate-900 focus:ring-2 focus:ring-[#087F70] focus:border-transparent outline-none"
          />
          <Search size={18} className="absolute left-3 top-2.5 text-slate-400" />
        </form>

        <div className="flex items-center gap-2">
          <Filter size={16} className="text-slate-400 shrink-0" />
          <select
            value={selectedStatus}
            onChange={(e) => setSelectedStatus(e.target.value)}
            className="bg-slate-50 border border-slate-300 rounded-lg px-3 py-2 text-sm text-slate-700 outline-none"
          >
            <option value="">All Statuses</option>
            <option value="VERIFIED">VERIFIED</option>
            <option value="DRAFT">DRAFT</option>
            <option value="PENDING_REVIEW">PENDING_REVIEW</option>
            <option value="NEEDS_UPDATE">NEEDS_UPDATE</option>
            <option value="REJECTED">REJECTED</option>
            <option value="ARCHIVED">ARCHIVED</option>
          </select>

          <select
            value={selectedCategory}
            onChange={(e) => setSelectedCategory(e.target.value)}
            className="bg-slate-50 border border-slate-300 rounded-lg px-3 py-2 text-sm text-slate-700 outline-none"
          >
            <option value="">All Categories</option>
            {categories.map((cat) => (
              <option key={cat.id} value={cat.id}>
                {cat.name_en} ({cat.name_bn})
              </option>
            ))}
          </select>
        </div>
      </div>

      {/* Services Table */}
      <div className="bg-white rounded-xl shadow-sm border border-slate-200 overflow-hidden">
        {loading ? (
          <div className="p-8 text-center text-slate-500">Loading services...</div>
        ) : services.length === 0 ? (
          <div className="p-8 text-center text-slate-500">No services found matching filters.</div>
        ) : (
          <div className="overflow-x-auto">
            <table className="w-full text-left border-collapse text-sm">
              <thead>
                <tr className="bg-slate-50 border-b border-slate-200 text-xs font-semibold text-slate-500 uppercase tracking-wider">
                  <th className="py-3 px-4">Code</th>
                  <th className="py-3 px-4">Service Title (BN / EN)</th>
                  <th className="py-3 px-4">Category</th>
                  <th className="py-3 px-4">Status</th>
                  <th className="py-3 px-4">Authority</th>
                  <th className="py-3 px-4 text-right">Actions</th>
                </tr>
              </thead>
              <tbody className="divide-y divide-slate-100">
                {services.map((srv) => (
                  <tr key={srv.id} className="hover:bg-slate-50 transition">
                    <td className="py-3 px-4 font-mono text-xs font-semibold text-teal-800">{srv.code}</td>
                    <td className="py-3 px-4">
                      <p className="font-semibold text-slate-900">{srv.title_en}</p>
                      <p className="text-xs text-slate-500">{srv.title_bn}</p>
                    </td>
                    <td className="py-3 px-4 text-slate-600">{srv.category_en || 'General'}</td>
                    <td className="py-3 px-4">
                      <StatusBadge status={srv.status} />
                    </td>
                    <td className="py-3 px-4 text-slate-500 text-xs">{srv.responsible_authority || 'N/A'}</td>
                    <td className="py-3 px-4 text-right">
                      <button
                        onClick={() => onSelectService(srv.id)}
                        className="inline-flex items-center gap-1 text-xs font-medium text-[#087F70] hover:text-[#066358] bg-teal-50 px-2.5 py-1 rounded border border-teal-200"
                      >
                        <ExternalLink size={14} /> View / Edit
                      </button>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}
      </div>
    </div>
  );
};
