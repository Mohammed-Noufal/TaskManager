import { useState } from 'react';

function getDescription(todo) {
  return todo.description ?? todo.Description ?? '';
}

export default function TodoItem({ todo, onToggle, onUpdate, onDelete }) {
  const [editing, setEditing] = useState(false);
  const [title, setTitle] = useState(todo.title);
  const [description, setDescription] = useState(getDescription(todo));
  const [busy, setBusy] = useState(false);
  const [error, setError] = useState('');

  async function saveEdit() {
    const trimmed = title.trim();
    if (!trimmed) {
      setError('Title cannot be empty');
      return;
    }
    setBusy(true);
    setError('');
    try {
      await onUpdate(todo, { title: trimmed, description: description.trim() });
      setEditing(false);
    } catch (err) {
      setError(err.message ?? 'Update failed');
    } finally {
      setBusy(false);
    }
  }

  async function handleDelete() {
    setBusy(true);
    try {
      await onDelete(todo.id);
    } catch (err) {
      setError(err.message ?? 'Delete failed');
      setBusy(false);
    }
  }

  if (editing) {
    return (
      <li className="todo-item card editing">
        <input
          type="text"
          value={title}
          onChange={(e) => setTitle(e.target.value)}
          aria-label="Edit title"
        />
        <input
          type="text"
          className="description-input"
          value={description}
          onChange={(e) => setDescription(e.target.value)}
          aria-label="Edit description"
        />
        {error && <p className="form-message error">{error}</p>}
        <div className="item-actions">
          <button type="button" className="btn btn-primary btn-sm" onClick={saveEdit} disabled={busy}>
            Save
          </button>
          <button
            type="button"
            className="btn btn-ghost btn-sm"
            onClick={() => {
              setTitle(todo.title);
              setDescription(getDescription(todo));
              setEditing(false);
              setError('');
            }}
            disabled={busy}
          >
            Cancel
          </button>
        </div>
      </li>
    );
  }

  const desc = getDescription(todo);

  return (
    <li className={`todo-item card ${todo.isCompleted ? 'completed' : ''}`}>
      <label className="todo-check">
        <input
          type="checkbox"
          checked={Boolean(todo.isCompleted)}
          onChange={() => onToggle(todo)}
          disabled={busy}
          aria-label={`Mark "${todo.title}" as ${todo.isCompleted ? 'incomplete' : 'complete'}`}
        />
        <span className="checkmark" aria-hidden="true" />
      </label>

      <div className="todo-body">
        <span className="todo-title">{todo.title}</span>
        {desc ? <span className="todo-desc">{desc}</span> : null}
      </div>

      <div className="item-actions">
        <button type="button" className="btn btn-ghost btn-sm" onClick={() => setEditing(true)} disabled={busy}>
          Edit
        </button>
        <button type="button" className="btn btn-danger btn-sm" onClick={handleDelete} disabled={busy}>
          Delete
        </button>
      </div>
      {error && <p className="form-message error">{error}</p>}
    </li>
  );
}
