import { useState } from 'react';
import UploadZone from '../components/UploadZone';
import QueryPanel from '../components/QueryPanel';
import LogTable from '../components/LogTable';
import axios from 'axios';

export default function Dashboard() {
  const [query, setQuery] = useState('');
  const [logs, setLogs] = useState([]);

  const runQuery = async () => {
    try {
      const res = await axios.post(
        'http://localhost:8080/query',
        { query }
      );

      setLogs(res.data);
    } catch (e) {
      console.error(e);
    }
  };

  return (
    <div className="bg-gray-950 min-h-screen text-white p-6">
      <h1 className="text-3xl font-bold mb-6">
        LogPulse Dashboard
      </h1>

      <UploadZone />

      <QueryPanel
        query={query}
        setQuery={setQuery}
        runQuery={runQuery}
      />

      <LogTable logs={logs} />
    </div>
  );
}
