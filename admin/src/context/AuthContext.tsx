import React, { createContext, useContext, useState, useEffect } from 'react';
import { ApiClient } from '../api/client';

export interface UserProfile {
  id: number;
  phone: string;
  fullName: string;
  email?: string;
  isVerified: boolean;
  roles: string[];
}

interface AuthContextType {
  user: UserProfile | null;
  token: string | null;
  login: (phone: string, pass: string) => Promise<void>;
  logout: () => void;
  isAuthenticated: boolean;
  hasRole: (role: string) => boolean;
}

const AuthContext = createContext<AuthContextType | undefined>(undefined);

export const AuthProvider: React.FC<{ children: React.ReactNode }> = ({ children }) => {
  const [user, setUser] = useState<UserProfile | null>(() => {
    const saved = localStorage.getItem('admin_user');
    return saved ? JSON.parse(saved) : null;
  });
  const [token, setToken] = useState<string | null>(() => localStorage.getItem('admin_token'));

  useEffect(() => {
    if (token) {
      ApiClient.setToken(token);
    }
  }, [token]);

  const login = async (phone: string, pass: string) => {
    const response = await ApiClient.post('/auth/login', { phone, password: pass });
    const { accessToken, user: userProfile } = response.data;

    setToken(accessToken);
    setUser(userProfile);
    ApiClient.setToken(accessToken);
    localStorage.setItem('admin_user', JSON.stringify(userProfile));
  };

  const logout = () => {
    if (token) {
      ApiClient.post('/auth/logout', {}).catch(() => {});
    }
    setToken(null);
    setUser(null);
    ApiClient.setToken(null);
    localStorage.removeItem('admin_user');
  };

  const hasRole = (role: string): boolean => {
    if (!user || !user.roles) return false;
    return user.roles.includes('ROLE_ADMIN') || user.roles.includes(role);
  };

  return (
    <AuthContext.Provider
      value={{
        user,
        token,
        login,
        logout,
        isAuthenticated: !!token && !!user,
        hasRole,
      }}
    >
      {children}
    </AuthContext.Provider>
  );
};

export const useAuth = () => {
  const context = useContext(AuthContext);
  if (!context) {
    throw new Error('useAuth must be used within AuthProvider');
  }
  return context;
};
