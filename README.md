# LogPulse — High-Performance Log Analyzer

LogPulse is a production-grade log analysis system built for high-throughput log ingestion, real-time visualization, and efficient querying.

## 🚀 Key Features
- **Asynchronous Ingestion**: Non-blocking log uploads using Spring Boot `@Async`.
- **Advanced Indexing**: O(1) level-based lookups and efficient keyword filtering.
- **Real-Time Feed**: Server-Sent Events (SSE) for live processing status and progress updates.
- **Modern Analytics**: Recharts-powered dashboard with log distribution metrics.
- **Premium UX**: Dark-themed dashboard with skeletons, toasts (Sonner), and paginated tables.

## 🛠 Tech Stack
- **Backend**: Java 17, Spring Boot, Lombok.
- **Frontend**: React (Next.js), Tailwind CSS, Lucide Icons, Recharts, Axios.
- **Real-time**: SSE (Server-Sent Events).

## 📂 Project Structure
```text
backend/
  ├── controller/       # REST Endpoints (/upload, /query, /stats)
  ├── engine/           # Log Parsing & Indexing Logic
  ├── service/          # Async Processing & SSE Broadcast
  ├── model/            # LogEntry & LogLevel POJOs
  └── Application.java  # Spring Boot Entry point
frontend/
  ├── components/       # Dashboard, Table, Analytics, UploadZone
  ├── services/         # Axios API client
  └── pages/            # Next.js pages
```

## 🏁 Run Instructions

### 1. Backend (Java/Spring Boot)
- **Requirements**: JDK 17+, Maven/Gradle.
- **Setup**:
  - Add `spring-boot-starter-web`, `lombok`, and `spring-boot-starter-test`.
  - Enable `@EnableAsync` (already in `Application.java`).
- **Run**:
  ```bash
  mvn spring-boot:run
  ```
- **Port**: `8080`

### 2. Frontend (Next.js)
- **Requirements**: Node.js 18+.
- **Setup**:
  ```bash
  cd frontend
  npm install axios lucide-react recharts sonner clsx tailwind-merge
  ```
- **Run**:
  ```bash
  npm run dev
  ```
- **Port**: `3000`

## 🧪 Testing with `sample.log`
1. Open `http://localhost:3000`.
2. Drag and drop the provided `sample.log` into the ingest zone.
3. Watch the real-time progress bar.
4. Run queries like "error", "timeout", or "null pointer".
5. Observe the analytics chart updates and execution times.

## 📈 Scaling for Production

### Real-World Architecture
To scale LogPulse to TBs of logs:
1. **Log Streaming**: Replace direct HTTP upload with **Apache Kafka**. Logs are pushed to Kafka topics.
2. **Distributed Indexing**: Swap the in-memory `IndexingEngine` with **Elasticsearch**. Use the ELK stack (Logstash/Filebeat) for ingestion.
3. **Storage**: Store raw logs in **Amazon S3** or HDFS for long-term archival.
4. **Deployment**:
   - **Backend**: Containerize with Docker and orchestrate with Kubernetes (K8s) for auto-scaling.
   - **Frontend**: Deploy to Vercel or Netlify for global edge distribution.

---
*Built by LogPulse Engineering Team.*
