<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Hộp Thư Tin Nhắn Khách Hàng - RedZone Admin</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/font-override.css">
    <style>
        :root {
            --bg-main: #060b19;
            --bg-card: #0b1633;
            --cyan-primary: #00d2ff;
            --cyan-glow: rgba(0, 210, 255, 0.35);
            --border-color: rgba(0, 210, 255, 0.25);
            --text-main: #f1f5f9;
            --text-muted: #94a3b8;
        }
        * { box-sizing: border-box; }
        body { background-color: var(--bg-main); color: var(--text-main); margin: 0; }
        .wrapper { display: flex; min-height: 100vh; }
        .sidebar { width: 260px; background: linear-gradient(180deg, #091533 0%, #050b1c 100%); border-right: 1px solid var(--border-color); position: fixed; top: 0; bottom: 0; left: 0; z-index: 1000; }
        .sidebar-brand { padding: 1.4rem 1.5rem; border-bottom: 1px solid var(--border-color); font-weight: 800; font-size: 1.25rem; color: #fff; text-decoration: none; display: flex; align-items: center; gap: 10px; }
        .sidebar-brand i, .sidebar-brand span { color: var(--cyan-primary); }
        .sidebar-menu { list-style: none; padding: 1.2rem 0.9rem; margin: 0; }
        .sidebar-item { margin-bottom: 0.45rem; }
        .sidebar-link { display: flex; align-items: center; gap: 14px; padding: 0.85rem 1.1rem; color: var(--text-muted); text-decoration: none; font-weight: 700; font-size: 0.98rem; text-transform: uppercase; border-radius: 8px; transition: 0.25s; }
        .sidebar-link:hover { color: #fff; background: rgba(0, 210, 255, 0.1); }
        .sidebar-link.active { background: linear-gradient(90deg, rgba(0, 210, 255, 0.25), rgba(0, 119, 255, 0.12)); color: #fff; border-left: 4px solid var(--cyan-primary); }
        .sidebar-link.active i { color: var(--cyan-primary); }
        .main-panel { flex: 1; margin-left: 260px; }
        .topbar { height: 68px; background-color: rgba(7, 14, 33, 0.92); border-bottom: 1px solid var(--border-color); padding: 0 2rem; display: flex; align-items: center; justify-content: space-between; }
        .topbar-title { font-size: 1.2rem; font-weight: 800; margin: 0; }
        .content-wrapper { padding: 1.8rem 2rem; }
        .cyber-card { background-color: var(--bg-card); border: 1px solid var(--border-color); border-radius: 12px; padding: 1.5rem; box-shadow: 0 8px 25px rgba(0, 0, 0, 0.45); }
        .table-cyber { --bs-table-bg: transparent; --bs-table-color: #f1f5f9; vertical-align: middle; }
        .table-cyber thead th { background-color: rgba(0, 210, 255, 0.12); color: var(--cyan-primary); border-bottom: 2px solid var(--cyan-primary); font-size: 0.85rem; text-transform: uppercase; padding: 1rem; }
        .table-cyber tbody td { border-bottom: 1px solid rgba(255, 255, 255, 0.08); padding: 1rem; font-size: 0.98rem; }
        .row-unread { background-color: rgba(0, 210, 255, 0.08) !important; border-left: 4px solid var(--cyan-primary); }
        .modal-content { background-color: #0b1633; border: 1px solid var(--cyan-primary); color: #fff; }
        .form-control, .form-select { background-color: #060b19 !important; border: 1px solid var(--border-color) !important; color: #ffffff !important; font-weight: 600; }
        .form-control::placeholder { color: #7dd3fc !important; opacity: 0.9 !important; }
        .form-control:focus, .form-select:focus { border-color: var(--cyan-primary) !important; box-shadow: 0 0 10px var(--cyan-glow) !important; }
    </style>
</head>
<body>
<div class="wrapper">
    <aside class="sidebar">
        <a href="dashboard" class="sidebar-brand"><i class="fa-solid fa-terminal"></i><div>REDZONE <span>ADMIN</span></div></a>
        <ul class="sidebar-menu">
            <li class="sidebar-item"><a href="dashboard" class="sidebar-link"><i class="fa-solid fa-chart-pie"></i><span>Dashboard</span></a></li>
            <li class="sidebar-item"><a href="users" class="sidebar-link"><i class="fa-solid fa-users-gear"></i><span>Quản Lý Tài Khoản</span></a></li>
            <li class="sidebar-item"><a href="phong-may" class="sidebar-link"><i class="fa-solid fa-desktop"></i><span>Phòng &amp; Máy Trạm</span></a></li>
            <li class="sidebar-item"><a href="dich-vu" class="sidebar-link"><i class="fa-solid fa-utensils"></i><span>Menu F&amp;B &amp; Gear</span></a></li>
            <li class="sidebar-item">
                <a href="tin-nhan" class="sidebar-link active">
                    <i class="fa-solid fa-headset"></i><span>Tin Nhắn Khách</span>
                    <c:if test="${unreadCount > 0}"><span class="badge bg-danger ms-auto">${unreadCount}</span></c:if>
                </a>
            </li>
            <li class="sidebar-item"><a href="bao-cao" class="sidebar-link"><i class="fa-solid fa-file-invoice-dollar"></i><span>Doanh Thu &amp; Báo Cáo</span></a></li>
        </ul>
    </aside>

    <div class="main-panel">
        <header class="topbar">
            <h1 class="topbar-title">Hộp Thư Tiếp Nhận Yêu Cầu Khách Hàng</h1>
            <div class="d-flex gap-2">
                <button class="btn btn-info fw-bold btn-sm px-3" data-bs-toggle="modal" data-bs-target="#demoMsgModal">
                    <i class="fa-solid fa-paper-plane me-1"></i> Giả lập khách nhắn
                </button>
                <a href="tin-nhan" class="btn btn-outline-info btn-sm px-3"><i class="fa-solid fa-rotate"></i> Làm mới</a>
            </div>
        </header>

        <div class="content-wrapper">
            <div class="cyber-card">
                <div class="d-flex justify-content-between align-items-center mb-3">
                    <h5 class="m-0 fw-bold text-info"><i class="fa-solid fa-inbox me-2"></i>Danh Sách Tin Nhắn &amp; Góp Ý</h5>
                    <span class="badge bg-danger fs-6">Chưa xử lý: ${unreadCount}</span>
                </div>
                <div class="table-responsive">
                    <table class="table table-cyber">
                        <thead>
                            <tr>
                                <th>Máy Trạm</th><th>Khách Hàng</th><th>Phân Loại</th><th>Nội Dung Tin Nhắn</th><th>Thời Gian</th><th>Trạng Thái</th><th class="text-end">Thao Tác</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="item" items="${listTinNhan}">
                                <tr class="${item.trangThai == 'UNREAD' ? 'row-unread' : ''}">
                                    <td><span class="badge bg-primary fs-6">${item.tenMay}</span></td>
                                    <td class="fw-bold text-white">${item.tenKhach}</td>
                                    <td><span class="text-info fw-semibold">${item.loaiYeuCau}</span></td>
                                    <td>
                                        <div class="text-white">${item.noiDung}</div>
                                        <c:if test="${not empty item.phanHoi}"><small class="text-success"><i class="fa-solid fa-reply me-1"></i>Admin: ${item.phanHoi}</small></c:if>
                                    </td>
                                    <td class="text-info">${item.thoiGian}</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${item.trangThai == 'UNREAD'}"><span class="badge bg-warning text-dark">Chờ hỗ trợ</span></c:when>
                                            <c:otherwise><span class="badge bg-success">Đã xử lý</span></c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td class="text-end text-nowrap">
                                        <c:if test="${item.trangThai == 'UNREAD'}">
                                            <a href="tin-nhan?action=resolve&id=${item.id}" class="btn btn-sm btn-info fw-bold"><i class="fa-solid fa-check"></i> Đã xong</a>
                                        </c:if>
                                        <a href="tin-nhan?action=delete&id=${item.id}" class="btn btn-sm btn-outline-danger ms-1" onclick="return confirm('Xóa tin nhắn này?')"><i class="fa-solid fa-trash"></i></a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</div>

<div class="modal fade" id="demoMsgModal" tabindex="-1">
    <div class="modal-dialog modal-dialog-centered">
        <form action="${pageContext.request.contextPath}/admin/tin-nhan" method="post" class="modal-content">
            <input type="hidden" name="action" value="demo">
            <div class="modal-header border-info">
                <h5 class="modal-title fw-bold text-info"><i class="fa-solid fa-headset me-2"></i>Gửi Tin Nhắn Hỗ Trợ (Demo)</h5>
                <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
            </div>
            <div class="modal-body">
                <div class="mb-3"><label class="form-label fw-bold">Tên khách hàng</label><input type="text" name="tenKhach" class="form-control" placeholder="Nhập tên khách..." required></div>
                <div class="mb-3">
                    <label class="form-label fw-bold">Vị trí máy</label>
                    <select name="tenMay" class="form-select"><option value="VIP-01">VIP-01</option><option value="STD-01">STD-01</option><option value="STD-02">STD-02</option><option value="PRO-01">PRO-01</option></select>
                </div>
                <div class="mb-3">
                    <label class="form-label fw-bold">Loại yêu cầu</label>
                    <select name="loaiYeuCau" class="form-select"><option value="Dịch vụ / Vật dụng">Xin khăn giấy / Đồ dùng tại máy</option><option value="Kỹ thuật / Phần cứng">Hỗ trợ kỹ thuật</option><option value="Góp ý chất lượng">Góp ý dịch vụ</option></select>
                </div>
                <div class="mb-3"><label class="form-label fw-bold">Nội dung tin nhắn</label><textarea name="noiDung" class="form-control" rows="3" placeholder="VD: Cho mình xin thêm hộp khăn giấy..." required></textarea></div>
            </div>
            <div class="modal-footer border-0">
                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Đóng</button>
                <button type="submit" class="btn btn-info fw-bold">Gửi ngay</button>
            </div>
        </form>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>