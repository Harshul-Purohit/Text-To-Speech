// Centralized API configuration for the React frontend.
// Reads VITE_API_BASE_URL from frontend/.env with a safe local development fallback.
export const API_BASE_URL = (
  import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080'
).replace(/\/+$/, '');

export function buildApiUrl(path) {
  const normalizedPath = path.startsWith('/') ? path : `/${path}`;
  return `${API_BASE_URL}${normalizedPath}`;
}

export async function checkBackendHealth() {
  const response = await fetch(buildApiUrl('/api/health'));
  if (!response.ok) {
    throw new Error(`Health check failed with status ${response.status}`);
  }
  return response.json();
}
