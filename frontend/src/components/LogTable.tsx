export default function LogTable({ logs }: any) {
  return (
    <div className="mt-6">
      <h2 className="text-xl mb-2">Logs</h2>

      <table className="w-full text-left border border-gray-700">
        <thead>
          <tr>
            <th className="p-2">Time</th>
            <th className="p-2">Level</th>
            <th className="p-2">Message</th>
          </tr>
        </thead>

        <tbody>
          {logs.length > 0 ? (
            logs.map((log: any, i: number) => (
              <tr key={i}>
                <td className="p-2">{log.timestamp}</td>
                <td className="p-2">{log.level}</td>
                <td className="p-2">{log.message}</td>
              </tr>
            ))
          ) : (
            <tr>
              <td className="p-2" colSpan={3}>No logs yet</td>
            </tr>
          )}
        </tbody>
      </table>
    </div>
  );
}