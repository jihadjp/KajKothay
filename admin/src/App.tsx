import React, { useState } from 'react';
import { AuthProvider, useAuth } from './context/AuthContext';
import { Layout } from './components/Layout';
import { LoginPage } from './pages/LoginPage';
import { DashboardPage } from './pages/DashboardPage';
import { ServiceListPage } from './pages/ServiceListPage';
import { ServiceFormPage } from './pages/ServiceFormPage';
import { VerificationQueuePage } from './pages/VerificationQueuePage';
import { OfficeManagementPage } from './pages/OfficeManagementPage';
import { ContentQualityPage } from './pages/ContentQualityPage';

const MainContent: React.FC = () => {
  const { isAuthenticated } = useAuth();
  const [activeTab, setActiveTab] = useState('dashboard');
  const [selectedServiceId, setSelectedServiceId] = useState<number | null>(null);

  if (!isAuthenticated) {
    return <LoginPage />;
  }

  const handleSelectService = (id: number) => {
    setSelectedServiceId(id);
    setActiveTab('service_form');
  };

  const handleCreateService = () => {
    setSelectedServiceId(null);
    setActiveTab('service_form');
  };

  const renderContent = () => {
    switch (activeTab) {
      case 'dashboard':
        return <DashboardPage />;
      case 'services':
        return (
          <ServiceListPage
            onSelectService={handleSelectService}
            onCreateService={handleCreateService}
          />
        );
      case 'service_form':
        return (
          <ServiceFormPage
            serviceId={selectedServiceId}
            onBack={() => setActiveTab('services')}
          />
        );
      case 'verification':
        return <VerificationQueuePage />;
      case 'offices':
        return <OfficeManagementPage />;
      case 'quality':
        return <ContentQualityPage />;
      default:
        return <DashboardPage />;
    }
  };

  return (
    <Layout activeTab={activeTab} setActiveTab={setActiveTab}>
      {renderContent()}
    </Layout>
  );
};

export default function App() {
  return (
    <AuthProvider>
      <MainContent />
    </AuthProvider>
  );
}
