import React from 'react';

interface StatCardProps {
  title: string;
  value: number | string;
  icon?: React.ReactNode;
  description?: string;
  accentColor?: string;
}

export const StatCard: React.FC<StatCardProps> = ({
  title,
  value,
  icon,
  description,
  accentColor = 'border-teal-500',
}) => {
  return (
    <div className={`bg-white rounded-xl shadow-sm p-5 border-l-4 ${accentColor} border-y border-r border-slate-200`}>
      <div className="flex items-center justify-between">
        <div>
          <p className="text-sm font-medium text-slate-500">{title}</p>
          <h3 className="text-2xl font-bold text-slate-900 mt-1">{value}</h3>
          {description && <p className="text-xs text-slate-400 mt-1">{description}</p>}
        </div>
        {icon && <div className="p-3 bg-teal-50 text-teal-700 rounded-lg">{icon}</div>}
      </div>
    </div>
  );
};
