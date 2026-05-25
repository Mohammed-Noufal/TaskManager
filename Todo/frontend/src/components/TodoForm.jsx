import { useState } from 'react';

export default function TodoForm({ onSubmit }) {
  const [title, setTitle] = useState('');
  const [description, setDescription] = useState('');
  const [error, setError] = useState('');
  const [submitting, setSubmitting] = useState(false);

  async function handleSubmit(event) {
    event.preventDefault();
    const trimmed = title.trim();
    if (!trimmed) {
      setError('Title is required');
      return;
    }

    setError('');
    setSubmitting(true);
    try {
      await onSubmit({ title: trimmed, description: description.trim() });
      setTitle('');
      setDescription('');
    } catch (err) {
      setError(err.message ?? 'Could not add todo');
    } finally {
      setSubmitting(false);
    }
  }

  return (
    <form className="todo-form card" onSubmit={handleSubmit}>
      <div className="todo-form-row">
        <input
          type="text"
          value={title}
          onChange={(e) => setTitle(e.target.value)}
          placeholder="What needs to be done?"
          aria-label="Todo title"
        />
        <button type="submit" className="btn btn-primary" disabled={submitting}>
          {submitting ? 'Adding…' : 'Add'}
        </button>
      </div>
      <input
        type="text"
        className="description-input"
        value={description}
        onChange={(e) => setDescription(e.target.value)}
        placeholder="Optional description"
        aria-label="Todo description"
      />
      {error && (
        <p className="form-message error" role="alert">
          {error}
        </p>
      )}
    </form>
  );
}
