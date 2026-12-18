import React, { useEffect, useState } from 'react';
import { ApiClient } from '../api/client';
import { Building2, MapPin, Phone, Mail, Plus } from 'lucide-react';

export const OfficeManagementPage: React.FC = () => {
  const [offices, setOffices] = useState<any[]>([]);
  const [divisions, setDivisions] = useState<any[]>([]);
  const [loading, setLoading] = useState(true);
  const [showModal, setShowModal] = useState(false);
  const [nameBn, setNameBn] = useState('');
  const [nameEn, setNameEn] = useState('');
  const [phone, setPhone] = useState('');
  const [email, setEmail] = useState('');
  const [addrBn, setAddrBn] = useState('');
  const [addrEn, setAddrEn] = useState('');
  const [divId, setDivId] = useState('');

  const fetchOffices = async () => {
    setLoading(true);
    try {
      const [offRes, divRes] = await Promise.all([
        ApiClient.get('/offices'),
        ApiClient.get('/locations/divisions'),
      ]);
      setOffices(offRes.data || []);
      setDivisions(divRes.data || []);
    } catch (err) {
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchOffices();
  }, []);

  const handleCreateOffice = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      await ApiClient.post('/admin/offices', {
        nameBn,
        nameEn,
        phone,
        email,
        addressBn: addrBn,
        addressEn: addrEn,
        divisionId: divId ? parseInt(divId) : null,
      });

      setShowModal(false);
      setNameBn('');
      setNameEn('');
      setPhone('');
      setEmail('');
      setAddrBn('');
      setAddrEn('');
      fetchOffices();
    } catch (err: any) {
      alert(`Error: ${err.message}`);
    }
  };

  return (
    <div className="space-y-6">
      <div className="flex items-center justify-between">
        <div>
          <h2 className="text-2xl font-bold text-slate-900">Government Office Directory</h2>
          <p className="text-sm text-slate-500">Manage government office locations, contacts, and opening hours</p>
        </div>

        <button
          onClick={() => setShowModal(true)}
          className="flex items-center gap-2 px-4 py-2 bg-[#087F70] hover:bg-[#066358] text-white font-medium text-sm rounded-lg shadow-sm transition"
        >
          <Plus size={16} /> Add New Office
        </button>
      </div>

      {loading ? (
        <div className="p-8 text-center text-slate-500">Loading office directory...</div>
      ) : (
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          {offices.map((off) => (
            <div key={off.id} className="bg-white rounded-xl shadow-sm border border-slate-200 p-5 space-y-3">
              <div className="flex items-start gap-3">
                <div className="p-2.5 bg-teal-50 text-[#087F70] rounded-lg shrink-0">
                  <Building2 size={20} />
                </div>
                <div>
                  <h3 className="font-bold text-slate-900 text-base">{off.name_en}</h3>
                  <h4 className="text-xs text-slate-500">{off.name_bn}</h4>
                </div>
              </div>

              <div className="space-y-1.5 text-xs text-slate-600 pt-2 border-t border-slate-100">
                <div className="flex items-center gap-2">
                  <MapPin size={14} className="text-slate-400 shrink-0" />
                  <span>{off.address_en || off.address_bn}</span>
                </div>
                {off.phone && (
                  <div className="flex items-center gap-2">
                    <Phone size={14} className="text-slate-400 shrink-0" />
                    <span>{off.phone}</span>
                  </div>
                )}
                {off.email && (
                  <div className="flex items-center gap-2">
                    <Mail size={14} className="text-slate-400 shrink-0" />
                    <span>{off.email}</span>
                  </div>
                )}
              </div>
            </div>
          ))}
        </div>
      )}

      {/* Add Office Modal */}
      {showModal && (
        <div className="fixed inset-0 bg-slate-900/50 backdrop-blur-sm flex items-center justify-center p-4 z-50">
          <div className="bg-white rounded-2xl max-w-lg w-full p-6 shadow-xl space-y-4">
            <h3 className="text-lg font-bold text-slate-900">Add Government Office</h3>

            <form onSubmit={handleCreateOffice} className="space-y-3 text-xs">
              <div>
                <label className="block font-semibold mb-1">Office Name (English)</label>
                <input
                  type="text"
                  value={nameEn}
                  onChange={(e) => setNameEn(e.target.value)}
                  required
                  className="w-full p-2 border rounded-lg"
                />
              </div>

              <div>
                <label className="block font-semibold mb-1">Office Name (Bengali)</label>
                <input
                  type="text"
                  value={nameBn}
                  onChange={(e) => setNameBn(e.target.value)}
                  required
                  className="w-full p-2 border rounded-lg"
                />
              </div>

              <div className="grid grid-cols-2 gap-2">
                <div>
                  <label className="block font-semibold mb-1">Phone</label>
                  <input
                    type="text"
                    value={phone}
                    onChange={(e) => setPhone(e.target.value)}
                    className="w-full p-2 border rounded-lg"
                  />
                </div>
                <div>
                  <label className="block font-semibold mb-1">Email</label>
                  <input
                    type="email"
                    value={email}
                    onChange={(e) => setEmail(e.target.value)}
                    className="w-full p-2 border rounded-lg"
                  />
                </div>
              </div>

              <div>
                <label className="block font-semibold mb-1">Address (English)</label>
                <input
                  type="text"
                  value={addrEn}
                  onChange={(e) => setAddrEn(e.target.value)}
                  className="w-full p-2 border rounded-lg"
                />
              </div>

              <div>
                <label className="block font-semibold mb-1">Division</label>
                <select
                  value={divId}
                  onChange={(e) => setDivId(e.target.value)}
                  className="w-full p-2 border rounded-lg"
                >
                  <option value="">Select Division</option>
                  {divisions.map((d) => (
                    <option key={d.id} value={d.id}>
                      {d.name_en} ({d.name_bn})
                    </option>
                  ))}
                </select>
              </div>

              <div className="flex justify-end gap-2 pt-3 border-t">
                <button
                  type="button"
                  onClick={() => setShowModal(false)}
                  className="px-4 py-2 border rounded-lg text-slate-600"
                >
                  Cancel
                </button>
                <button
                  type="submit"
                  className="px-4 py-2 bg-[#087F70] text-white rounded-lg font-medium"
                >
                  Save Office
                </button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
};
