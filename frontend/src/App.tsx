import { useState } from 'react';
import UploadZone from './components/UploadZone';
import QueryPanel from './components\QueryPanel';
import LogTable from './components/LogTable';

function App() {
  const [logs, setLogs] = useState([]);

  return (
    <div className="bg-slate-900 min-h-screen text-white p-6">
      <h1 className="text-3xl font-bold mb-6">LogPulse Dashboard</h1>

      <UploadZone />

      <QueryPanel setLogs={setLogs} />

      <LogTable logs={logs} />
    </div>
  );
}

export default App;