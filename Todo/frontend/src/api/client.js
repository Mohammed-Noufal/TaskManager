const API_BASE = import.meta.env.VITE_API_BASE_URL ?? '';

function getToken() {
  return localStorage.getItem('token');
}

export function setToken(token) {
  if (token) {
    localStorage.setItem('token', token);
  } else {
    localStorage.removeItem('token');
  }
}

async function request(path, options = {}) {
  const headers = {
    'Content-Type': 'application/json',
    ...options.headers,
  };

  const token = getToken();
  if (token) {
    headers.Authorization = `Bearer ${token}`;
  }

  const response = await fetch(`${API_BASE}${path}`, {
    ...options,
    headers,
  });

  if (response.status === 401) {
    setToken(null);
    throw new Error('Session expired. Please sign in again.');
  }

  const contentType = response.headers.get('content-type');
  const isJson = contentType?.includes('application/json');
  const body = isJson ? await response.json().catch(() => null) : await response.text();

  if (!response.ok) {
    const message =
      typeof body === 'string'
        ? body
        : body?.message ?? `Request failed (${response.status})`;
    throw new Error(message);
  }

  return body;
}

export const authApi = {
  register: (email, password) =>
    request('/auth/register', {
      method: 'POST',
      body: JSON.stringify({ email, password }),
    }),

  login: (email, password) =>
    request('/auth/login', {
      method: 'POST',
      body: JSON.stringify({ email, password }),
    }),
};

export const todoApi = {
  list: () => request('/api/v1/todo'),

  create: (todo) =>
    request('/api/v1/todo/create', {
      method: 'POST',
      body: JSON.stringify(todo),
    }),

  update: (id, todo) =>
    request(`/api/v1/todo/update/${id}`, {
      method: 'PUT',
      body: JSON.stringify({ ...todo, id }),
    }),

  remove: (id) =>
    request(`/api/v1/todo/${id}`, {
      method: 'DELETE',
    }),
};
