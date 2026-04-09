export default function UploadProgress({ progress }: any) {
  return (
    <div className="w-full mt-4">
      <div className="w-full bg-gray-800 rounded-full h-4">
        <div
          className="bg-blue-500 h-4 rounded-full transition-all duration-300"
          style={{ width: progress + '%' }}
        />
      </div>

      <p className="text-sm text-gray-400 mt-2">
        Upload Progress: {progress}%
      </p>
    </div>
  );
}
