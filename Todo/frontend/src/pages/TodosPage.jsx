import { useCallback, useEffect, useState } from 'react';
import { useAuth } from '../context/AuthContext.jsx';
import { todoApi } from '../api/client.js';
import TodoForm from '../components/TodoForm.jsx';
import TodoList from '../components/TodoList.jsx';

export default function TodosPage() {
  const { logout } = useAuth();
  const [todos, setTodos] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [filter, setFilter] = useState('all');

  const loadTodos = useCallback(async () => {
    setError('');
    try {
      const data = await todoApi.list();
      setTodos(Array.isArray(data) ? data : []);
    } catch (err) {
      setError(err.message ?? 'Failed to load todos');
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    loadTodos();
  }, [loadTodos]);

  async function handleCreate({ title, description }) {
    const created = await todoApi.create({
      title,
      description: description || null,
      isCompleted: false,
    });
    setTodos((prev) => [...prev, created]);
  }

  async function handleToggle(todo) {
    const updated = await todoApi.update(todo.id, {
      title: todo.title,
      description: todo.description ?? todo.Description ?? null,
      isCompleted: !todo.isCompleted,
    });
    setTodos((prev) => prev.map((t) => (t.id === updated.id ? updated : t)));
  }

  async function handleUpdate(todo, changes) {
    const updated = await todoApi.update(todo.id, {
      title: changes.title,
      description: changes.description,
      isCompleted: todo.isCompleted,
    });
    setTodos((prev) => prev.map((t) => (t.id === updated.id ? updated : t)));
  }

  async function handleDelete(id) {
    await todoApi.remove(id);
    setTodos((prev) => prev.filter((t) => t.id !== id));
  }

  const filtered = todos.filter((todo) => {
    if (filter === 'active') return !todo.isCompleted;
    if (filter === 'done') return todo.isCompleted;
    return true;
  });

  const activeCount = todos.filter((t) => !t.isCompleted).length;

  return (
    <main className="todos-page">
      <header className="todos-header">
        <div>
          <h1>My Todos</h1>
          <p className="subtitle">
            {activeCount === 0 ? 'All caught up' : `${activeCount} task${activeCount === 1 ? '' : 's'} left`}
          </p>
        </div>
        <button type="button" className="btn btn-ghost" onClick={logout}>
          Sign out
        </button>
      </header>

      <TodoForm onSubmit={handleCreate} />

      <div className="filter-bar" role="tablist" aria-label="Filter todos">
        {['all', 'active', 'done'].map((key) => (
          <button
            key={key}
            type="button"
            role="tab"
            aria-selected={filter === key}
            className={`filter-btn ${filter === key ? 'active' : ''}`}
            onClick={() => setFilter(key)}
          >
            {key === 'all' ? 'All' : key === 'active' ? 'Active' : 'Completed'}
          </button>
        ))}
      </div>

      {error && (
        <p className="form-message error" role="alert">
          {error}
        </p>
      )}

      {loading ? (
        <p className="loading-state">Loading your todos…</p>
      ) : (
        <TodoList
          todos={filtered}
          onToggle={handleToggle}
          onUpdate={handleUpdate}
          onDelete={handleDelete}
        />
      )}
    </main>
  );
}
