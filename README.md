# BÀI 3: ĐỌC HIỂU & DÒ LỖI — CHỐNG RÒ RỈ THÔNG TIN CÁ NHÂN (PII) TRONG MCP TOOL

## 📌 1. Phân Tích Rủi Ro Rò Rỉ PII Qua MCP Tool

Khi một AI Agent gọi MCP Tool để truy vấn cơ sở dữ liệu khách hàng (Customer DB), nếu MCP Tool trả về dữ liệu thô (Raw Unmasked PII):
- **Trực tiếp gửi PII cho LLM Provider**: Toàn bộ số tài khoản ngân hàng đầy đủ, số CMND/CCCD, mã PIN sẽ bị lưu vết trong Prompt Context của Third-Party LLM (như OpenAI/Claude/Gemini).
- **Vi phạm tiêu chuẩn tuân thủ PCI-DSS & GDPR**: Nguy cơ rò rỉ dữ liệu cá nhân nếu tài khoản LLM bị lộ hoặc log prompt bị khai thác.

---

## 📌 2. Giải Pháp Bảo Vệ
1. **Lớp Che Giấu Dữ Liệu `McpPiiMasker`**: Tự động mã hóa phần lớn các ký tự nhạy cảm trước khi đóng gói JSON Response trả về cho MCP Client.
   - Tài khoản: `1903****5678`
   - CCCD: `036*******89`
   - PIN: `******`
2. **Nguyên tắc "Least Privilege Prompt Context"**: LLM chỉ nhận đủ ngữ cảnh để giải đáp thắc mắc người dùng mà không có khả năng truy cập các thông tin bí mật.
