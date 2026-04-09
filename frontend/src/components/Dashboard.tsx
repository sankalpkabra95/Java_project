import { useState } from 'react';
import UploadZone from './UploadZone';
import QueryPanel from './QueryPanel';
import LogTable from './LogTable';

export default function Dashboard() {
  const [logs, setLogs] = useState([]);

  return (
    <div className='p-6 space-y-6'>
      <h1 className='text-2xl font-bold'>LogPulse Dashboard</h1>

      <UploadZone />

      <QueryPanel setResults={setLogs} />

      <LogTable logs={logs} />
    </div>
  );
}
