import { useState } from 'react';
import axios from 'axios';

export default function UploadZone() {
  const [progress, setProgress] = useState(0);
  const [status, setStatus] = useState("");

  const handleUpload = async (e: any) => {
    const file = e.target.files[0];
    if (!file) return;

    const formData = new FormData();
    formData.append("file", file);

    try {
      setStatus("Uploading...");

      await axios.post("http://localhost:8080/upload", formData, {
        headers: {
          "Content-Type": "multipart/form-data"
        },
        onUploadProgress: (event) => {
          const percent = Math.round((event.loaded * 100) / (event.total || 1));
          setProgress(percent);
        }
      });

      setStatus("✅ Upload Success");
    } catch (err) {
      console.error(err);
      setStatus("❌ Upload Failed");
    }
  };

  return (
    <div className="p-4 bg-gray-800 rounded">
      <input type="file" onChange={handleUpload} />

      <div className="w-full bg-gray-700 h-3 rounded mt-3">
        <div
          className="bg-blue-500 h-3 rounded"
          style={{ width: progress + "%" }}
        />
      </div>

      <p className="text-gray-400 mt-2">{status}</p>
    </div>
  );
}