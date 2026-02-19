import React, { useState, useEffect, useCallback } from 'react';
import axios from 'axios';
import Login from './Login';

function App() {
  const [token, setToken] = useState(localStorage.getItem('token'));
  const [tasks, setTasks] = useState([]);
  const [title, setTitle] = useState('');
  const [description, setDescription] = useState('');
  const [deletedTasks, setDeletedTasks] = useState([]);
  const [searchTerm, setSearchTerm] = useState('');

  // Fetch tasks from the backend API.
  const fetchData = useCallback(async () => {
    if (!token) return;
    try {
      const config = { headers: { Authorization: `Bearer ${token}` } };
      
      // Fetch active and deleted tasks in parallel for better performance.
      const [activeRes, deletedRes] = await Promise.all([
        axios.get('http://localhost:8080/api/v1/tasks', config),
        axios.get('http://localhost:8080/api/v1/tasks/deleted', config)
      ]);

      setTasks(activeRes.data);
      setDeletedTasks(deletedRes.data);
    } catch (err) {
      console.error("Error fetching data:", err);
    }
  }, [token]);

  useEffect(() => {
    fetchData();
  }, [fetchData]);

  const addTask = async (e) => {
    e.preventDefault();
    try {
      await axios.post('http://localhost:8080/api/v1/tasks', 
        { title, description, status: 'IN_PROGRESS' },
        { headers: { Authorization: `Bearer ${token}` } }
      );
      setTitle(''); 
      setDescription('');
      fetchData();
    } catch (err) { 
      alert("Failed to add task. Please try again."); 
    }
  };

  const deleteTask = async (id) => {
    if (window.confirm("Are you sure you want to delete this task?")) {
      try {
        await axios.delete(`http://localhost:8080/api/v1/tasks/${id}`, {
          headers: { Authorization: `Bearer ${token}` }
        });
        fetchData();
      } catch (err) { 
        alert("Error deleting task."); 
      }
    }
  };

  const handleLogout = () => {
    localStorage.removeItem('token');
    setToken(null);
  };

  const toggleComplete = async (task) => {
    try {
      const newStatus = task.status === 'DONE' ? 'IN_PROGRESS' : 'DONE';
      await axios.put(`http://localhost:8080/api/v1/tasks/${task.id}`, 
        { ...task, status: newStatus },
        { headers: { Authorization: `Bearer ${token}` } }
      );
      fetchData();
    } catch (err) {
      console.error("Error updating status:", err);
    }
  };

  if (!token) return <Login setToken={setToken} />;

  return (
    <div className="min-h-screen bg-gray-100 p-8 font-sans">
      <div className="max-w-6xl mx-auto">
        
        {/* Header Section */}
        <div className="flex justify-between items-center mb-8 bg-white p-6 rounded-xl shadow-md border-l-4 border-blue-600">
          <h1 className="text-3xl font-bold text-gray-800">Task Manager </h1>
          <button onClick={handleLogout} 
                  className="bg-red-500 hover:bg-red-600 text-white px-6 py-2 rounded-lg transition font-semibold shadow-md">
            Sign Out
          </button>
        </div>

        {/* Add Task Form */}
        <div className="bg-white p-6 rounded-xl shadow-md mb-8">
          <h2 className="text-xl font-semibold mb-4 text-gray-700 border-b pb-2">Create New Task</h2>
          <form onSubmit={addTask} className="flex flex-col md:flex-row gap-4">
            <input type="text" placeholder="Task Title..." value={title} onChange={(e) => setTitle(e.target.value)} 
                   className="flex-1 p-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-400 outline-none transition" required />
            <input type="text" placeholder="Description (Optional)..." value={description} onChange={(e) => setDescription(e.target.value)} 
                   className="flex-1 p-3 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-400 outline-none transition" />
            <button type="submit" className="bg-blue-600 text-white px-8 py-3 rounded-lg hover:bg-blue-700 transition font-bold shadow-lg shadow-blue-200">
              Save Task
            </button>
          </form>
        </div>

        {/* Tasks Dashboard Table */}
        <div className="bg-white rounded-xl shadow-2xl overflow-hidden border border-gray-100">
          <div className="bg-gray-800 p-4 flex justify-between items-center text-white">
            <h2 className="text-xl font-bold">Smart To-Do List</h2>
            <span className="bg-blue-600 text-white px-4 py-1 rounded-full text-xs font-bold uppercase tracking-wider">
              {tasks.length} Active Tasks
            </span>
          </div>

          {/* Search Bar */}
          <div className="p-4 bg-gray-50 border-b">
            <div className="relative">
              <span className="absolute left-3 top-2.5 text-gray-400">🔎</span>
              <input 
                type="text" 
                placeholder="Search by task title..." 
                className="w-full pl-10 pr-4 py-2 border rounded-lg outline-none focus:ring-2 focus:ring-blue-400 transition"
                onChange={(e) => setSearchTerm(e.target.value)}
              />
            </div>
          </div>

          <div className="p-6 overflow-x-auto">
            <table className="w-full text-left border-collapse">
              <thead>
                <tr className="text-gray-500 uppercase text-xs font-bold border-b border-gray-200">
                  <th className="pb-4 px-2">Done</th>
                  <th className="pb-4">Task Details</th>
                  <th className="pb-4">Description</th>
                  <th className="pb-4 text-center">Actions</th>
                  <th className="pb-4 text-right">Created At</th>
                </tr>
              </thead>
              <tbody className="divide-y divide-gray-100">
                {tasks.concat(deletedTasks)
                .filter(t => t.title.toLowerCase().includes(searchTerm.toLowerCase()))
                .map((task) => (
                  <tr key={task.id} className={`hover:bg-gray-50 transition ${task.deleted ? 'bg-red-50/50' : ''}`}>
                    <td className="py-4 px-2">
                      <input 
                        type="checkbox" 
                        checked={task.status === 'DONE'} 
                        className="w-5 h-5 cursor-pointer accent-blue-600"
                        onChange={() => toggleComplete(task)}
                        disabled={task.deleted}
                      />
                    </td>
                    <td className="py-4">
                      <div className={`font-semibold ${task.deleted ? 'line-through text-gray-400' : 'text-gray-800'}`}>
                        {task.title}
                      </div>
                      {task.deleted && (
                        <span className="text-[10px] bg-red-100 text-red-600 px-2 py-0.5 rounded font-bold uppercase">Archived</span>
                      )}
                    </td>
                    <td className="py-4 text-gray-500 text-sm italic">
                      {task.description || "No description provided"}
                    </td>
                    <td className="py-4 text-center">
                      <button 
                        onClick={() => deleteTask(task.id)}
                        disabled={task.deleted}
                        className={`text-sm font-bold transition px-3 py-1 rounded border ${
                          task.deleted 
                          ? 'text-gray-300 border-gray-200 cursor-not-allowed' 
                          : 'text-red-500 border-red-500 hover:bg-red-500 hover:text-white'
                        }`}
                      >
                        Delete
                      </button>
                    </td>
                    <td className="py-4 text-right text-xs text-gray-400 font-mono">
                      {new Date(task.createdAt).toLocaleString([], { dateStyle: 'short', timeStyle: 'short' })}
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
            {tasks.length === 0 && deletedTasks.length === 0 && (
              <div className="text-center py-10 text-gray-400 italic">No tasks found. Start by adding one above!</div>
            )}
          </div>
        </div>
      </div>
    </div>
  );
}

export default App;