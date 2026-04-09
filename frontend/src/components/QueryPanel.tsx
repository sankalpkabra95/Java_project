import { useState } from 'react';
import axios from 'axios';

export default function QueryPanel({ setLogs }: any) {
  const [query, setQuery] = useState("");

  const runQuery = async () => {
    try {
      const res = await axios.post("http://localhost:8080/query", {
        query: query
      });

      setLogs(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  return (
    <div className="mt-6">
      <input
        value={query}
        onChange={(e) => setQuery(e.target.value)}
        placeholder="Search logs..."
        className="w-full p-3 bg-gray-800 rounded"
      />

      <button
        onClick={runQuery}
        className="mt-3 bg-blue-600 px-4 py-2 rounded"
      >
        Run Query
      </button>
    </div>
  );
}