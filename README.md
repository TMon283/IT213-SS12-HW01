# BÀI 1: PHÂN TÍCH & LỰA CHỌN PHƯƠNG THỨC TRUYỀN TẢI (TRANSPORT) CHO MCP SERVER

## 📌 1. Bảng So Sánh Kỹ Thuật: Stdio Transport vs SSE / HTTP Transport

| Tiêu chí | Stdio Transport (Standard Input/Output) | SSE (Server-Sent Events) / HTTP Transport |
| :--- | :--- | :--- |
| **Cơ chế hoạt động** | Truyền gói tin JSON-RPC qua đường ống IPC (Pipe) của hệ điều hành. | Truyền dữ liệu 2 chiều qua HTTP POST & SSE Event Stream. |
| **Độ trễ (Latency)** | Siêu thấp (< 1ms), không qua tầng mạng TCP/IP. | Thấp đến trung bình (phụ thuộc vào hạ tầng mạng & TLS handshake). |
| **Bảo mật (Security)** | Độc lập trong cùng host, không mở port mạng (Zero Network Surface). | Cần bảo vệ bằng HTTPS (TLS), OAuth2 Token & API Gateway. |
| **Mở rộng (Scalability)** | Giới hạn trong 1 Node/Process local. Không thể scale-out qua máy chủ khác. | Rất cao, dễ dàng scale-out trên Kubernetes Cluster & Load Balancer. |
| **Trường hợp sử dụng** | Tool nội bộ cho IDE (Cursor/Claude Desktop App). | Hệ thống Vi dịch vụ (Microservices) Core Banking của RikkeiPay. |

---

## 📌 2. Đề Xuất Kiến Trúc Cho RikkeiPay
- **Môi trường Dev & Desktop App**: Sử dụng **Stdio Transport** để tối đa tốc độ phản hồi và đơn giản hóa môi trường phát triển cục bộ.
- **Môi trường Production Banking**: Sử dụng **SSE / HTTP Transport** triển khai trên Kubernetes để cho phép AI Agent của RikkeiPay gọi các vi dịch vụ phân tán một cách an toàn và linh hoạt.
