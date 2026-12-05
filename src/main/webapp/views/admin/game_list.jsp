<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Quản Lý Kho Game - RedZone Admin</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/font-override.css?v=2">
    <style>
        :root {
            --bg-abyss: #030a18;
            --card-bg: #07193d;
            --input-bg: #041028;
            --cyan: #00e5ff;
            --cyan-glow: rgba(0, 229, 255, 0.35);
            --border: rgba(0, 229, 255, 0.28);
        }
        body {
            min-height: 100vh;
            background: radial-gradient(circle at 20% 15%, #0e3888 0%, #061430 48%, #020814 100%);
            color: #f4f9ff;
        }
        .navbar-p3r {
            background: rgba(4, 14, 36, 0.95);
            border-bottom: 2px solid var(--cyan);
            padding: 0.8rem 2rem;
        }
        .brand-logo { font-weight: 900; font-style: italic; font-size: 1.4rem; color: #fff !important; text-decoration: none; }
        .brand-logo i, .brand-logo span { color: var(--cyan); }
        .page-title { font-weight: 900; font-style: italic; border-left: 4px solid var(--cyan); padding-left: 14px; text-transform: uppercase; }
        .btn-back { border: 1px solid var(--cyan); color: var(--cyan); font-weight: 700; }
        .btn-back:hover { background: var(--cyan); color: var(--bg-abyss); }
        .p3r-card { background: var(--card-bg); border: 1px solid var(--border); border-top: 3px solid var(--cyan); border-radius: 8px; box-shadow: 0 10px 30px rgba(0,0,0,0.55); }
        .form-p3r {
            background-color: var(--input-bg) !important;
            border: 1px solid var(--border) !important;
            color: #ffffff !important;
        }
        .form-p3r::placeholder {
            color: #8fb4df !important;
            opacity: 0.85 !important;
        }
        .form-p3r:focus { border-color: var(--cyan) !important; box-shadow: 0 0 10px var(--cyan-glow) !important; }
        .form-p3r option { background: #061430; color: #fff; }
        .btn-p3r { background: linear-gradient(90deg, #00c4ff, #1858ff); border: none; color: #020a18; font-weight: 900; font-style: italic; text-transform: uppercase; }
        .btn-p3r:hover { background: linear-gradient(90deg, #fff, #52f2ff); color: #020a18; box-shadow: 0 0 16px var(--cyan-glow); }
        .table-p3r {
            --bs-table-bg: #07193d;
            --bs-table-color: #f1f5f9;
            --bs-table-striped-color: #f1f5f9;
            --bs-table-hover-color: #ffffff;
            --bs-table-border-color: rgba(143,180,223,0.18);
            --bs-table-hover-bg: rgba(0, 229, 255, 0.1);
        }
        .table-p3r thead th {
            background-color: #0d327d !important;
            color: var(--cyan) !important;
            font-weight: 800;
            font-size: 0.82rem;
            text-transform: uppercase;
            border-bottom: 2px solid var(--cyan);
        }
        .table-p3r tbody td {
            color: #f1f5f9 !important;
            background-color: #07193d !important;
            vertical-align: middle;
        }
        .table-p3r tbody tr:hover td {
            background-color: #0b2354 !important;
            color: #ffffff !important;
        }
        .game-thumb { width: 84px; height: 50px; object-fit: cover; border-radius: 6px; border: 1px solid var(--cyan); }
        .preview-box { width: 100%; height: 140px; object-fit: cover; border-radius: 6px; border: 1px dashed var(--cyan); background: #041028; }
        .modal-p3r .modal-content { background: #061636; border: 1px solid var(--cyan); border-top: 4px solid var(--cyan); color: #fff; }
        .modal-p3r .modal-header { border-bottom: 1px solid var(--border); }
        .modal-p3r .modal-footer { border-top: 1px solid var(--border); }
    </style>
</head>
<body>
    <nav class="navbar navbar-dark navbar-p3r mb-4">
        <div class="container-fluid">
            <a class="navbar-brand brand-logo" href="dashboard"><i class="fa-solid fa-terminal me-2"></i>REDZONE <span>ADMIN</span></a>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-outline-danger btn-sm fw-bold">Đăng xuất</a>
        </div>
    </nav>

    <div class="container pb-5">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h3 class="page-title m-0">Quản Lý Kho Game PC (${gameList.size()} tựa game)</h3>
            <a href="dashboard" class="btn btn-back px-3"><i class="fa-solid fa-arrow-left me-1"></i> Quay lại Dashboard</a>
        </div>

        <!-- FORM THÊM GAME MỚI (CHỌN ẢNH TỪ MÁY HOẶC DÁN URL) -->
        <div class="p3r-card p-4 mb-4">
            <h5 class="text-white fw-bold mb-3"><i class="fa-solid fa-gamepad me-2" style="color: var(--cyan);"></i>Thêm Tựa Game PC Mới</h5>
            <form action="${pageContext.request.contextPath}/admin/games" method="post" class="row g-3 align-items-end">
                <input type="hidden" name="type" value="add">
                <div class="col-md-3">
                    <label class="form-label small text-info">Tên tựa game</label>
                    <input type="text" name="tenGame" class="form-control form-p3r" placeholder="VD: GTA V" required>
                </div>
                <div class="col-md-2">
                    <label class="form-label small text-info">Nhà phát hành</label>
                    <input type="text" name="nhaPhatHanh" class="form-control form-p3r" placeholder="Action • Rockstar" required>
                </div>
                <div class="col-md-2">
                    <label class="form-label small text-info">Thể loại</label>
                    <select name="theLoai" class="form-select form-p3r">
                        <option value="MOBA">MOBA</option>
                        <option value="FPS">FPS / Bắn Súng</option>
                        <option value="BATTLE ROYALE">Battle Royale</option>
                        <option value="SPORTS">Thể Thao</option>
                        <option value="RPG">Nhập Vai (RPG)</option>
                    </select>
                </div>
                <div class="col-md-1">
                    <label class="form-label small text-info">Nhãn</label>
                    <select name="tag" class="form-select form-p3r">
                        <option value="HOT">HOT</option>
                        <option value="NEW">NEW</option>
                        <option value="ESPORTS">ESPORTS</option>
                        <option value="POPULAR">POPULAR</option>
                    </select>
                </div>
                <div class="col-md-3">
                    <label class="form-label small text-info">Chọn ảnh từ máy hoặc dán URL</label>
                    <div class="input-group">
                        <input type="text" name="hinhAnh" id="addGameImgInput" class="form-control form-p3r" placeholder="Link ảnh hoặc bấm nút ảnh..." required>
                        <label class="btn btn-outline-info fw-bold" title="Chọn ảnh từ máy tính">
                            <i class="fa-solid fa-image"></i>
                            <input type="file" accept="image/*" hidden onchange="handleImageUpload(this, 'addGameImgInput', 'addGamePreview')">
                        </label>
                    </div>
                </div>
                <div class="col-md-1">
                    <button type="submit" class="btn btn-p3r w-100 py-2">Thêm</button>
                </div>
            </form>
        </div>

        <!-- DANH SÁCH GAME -->
        <div class="p3r-card overflow-hidden">
            <div class="table-responsive">
                <table class="table table-p3r table-hover mb-0">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Ảnh Bìa</th>
                            <th>Tên Game</th>
                            <th>Nhà Phát Hành / Mô Tả</th>
                            <th>Thể Loại</th>
                            <th>Nhãn</th>
                            <th class="text-end">Hành Động</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="g" items="${gameList}">
                            <tr>
                                <td class="fw-bold" style="color: var(--cyan) !important;">#${g.maGame}</td>
                                <td>
                                    <img src="${g.hinhAnh}" id="thumb-${g.maGame}" class="game-thumb" alt="${g.tenGame}"
                                         onerror="this.src='https://images.unsplash.com/photo-1542751371-adc38448a05e?w=400&q=80'">
                                </td>
                                <td class="fw-bold text-white">${g.tenGame}</td>
                                <td style="color: #f1f5f9 !important;">${g.nhaPhatHanh}</td>
                                <td><span class="badge bg-info text-dark">${g.theLoai}</span></td>
                                <td><span class="badge bg-danger">${g.tag}</span></td>
                                <td class="text-end text-nowrap">
                                    <button type="button" class="btn btn-outline-info btn-sm fw-bold"
                                            data-id="${g.maGame}"
                                            data-ten="${g.tenGame}"
                                            data-nph="${g.nhaPhatHanh}"
                                            data-loai="${g.theLoai}"
                                            data-tag="${g.tag}"
                                            onclick="openEditGameFromBtn(this)">
                                        <i class="fa-solid fa-pen-to-square"></i> Sửa
                                    </button>
                                    <a href="${pageContext.request.contextPath}/admin/games?action=delete&id=${g.maGame}"
                                       class="btn btn-outline-danger btn-sm fw-bold ms-1"
                                       onclick="return confirm('Xóa game này khỏi kho?')">
                                        <i class="fa-solid fa-trash"></i>
                                    </a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    <!-- MODAL SỬA GAME -->
    <div class="modal fade modal-p3r" id="editGameModal" tabindex="-1">
        <div class="modal-dialog modal-dialog-centered">
            <form action="${pageContext.request.contextPath}/admin/games" method="post" class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title fw-bold" style="color: var(--cyan);"><i class="fa-solid fa-pen-to-square me-2"></i>Cập Nhật Tựa Game</h5>
                    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <input type="hidden" name="type" value="update">
                    <input type="hidden" name="maGame" id="editMaGame">

                    <div class="mb-3 text-center">
                        <img id="editGamePreview" src="" alt="Preview" class="preview-box">
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Tên game</label>
                        <input type="text" name="tenGame" id="editTenGame" class="form-control form-p3r" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Nhà phát hành / Mô tả</label>
                        <input type="text" name="nhaPhatHanh" id="editNhaPhatHanh" class="form-control form-p3r" required>
                    </div>
                    <div class="row g-2 mb-3">
                        <div class="col-6">
                            <label class="form-label">Thể loại</label>
                            <select name="theLoai" id="editTheLoai" class="form-select form-p3r">
                                <option value="MOBA">MOBA</option>
                                <option value="FPS">FPS</option>
                                <option value="BATTLE ROYALE">BATTLE ROYALE</option>
                                <option value="SPORTS">SPORTS</option>
                                <option value="RPG">RPG</option>
                            </select>
                        </div>
                        <div class="col-6">
                            <label class="form-label">Tag</label>
                            <select name="tag" id="editTag" class="form-select form-p3r">
                                <option value="HOT">HOT</option>
                                <option value="NEW">NEW</option>
                                <option value="ESPORTS">ESPORTS</option>
                                <option value="POPULAR">POPULAR</option>
                            </select>
                        </div>
                    </div>
                    <div class="mb-2">
                        <label class="form-label">Ảnh bìa (Chọn ảnh từ máy hoặc dán URL mới)</label>
                        <div class="input-group">
                            <input type="text" name="hinhAnh" id="editHinhAnh" class="form-control form-p3r"
                                   oninput="document.getElementById('editGamePreview').src = this.value" required>
                            <label class="btn btn-info fw-bold">
                                <i class="fa-solid fa-folder-open me-1"></i> Chọn ảnh
                                <input type="file" accept="image/*" hidden onchange="handleImageUpload(this, 'editHinhAnh', 'editGamePreview')">
                            </label>
                        </div>
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Hủy</button>
                    <button type="submit" class="btn btn-p3r px-4">Lưu Thay Đổi</button>
                </div>
            </form>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        function handleImageUpload(fileInput, targetInputId, previewImgId) {
            const file = fileInput.files[0];
            if (!file) return;

            const reader = new FileReader();
            reader.onload = function(e) {
                const img = new Image();
                img.onload = function() {
                    const canvas = document.createElement('canvas');
                    const maxW = 480;
                    const scale = img.width > maxW ? (maxW / img.width) : 1;
                    canvas.width = img.width * scale;
                    canvas.height = img.height * scale;

                    const ctx = canvas.getContext('2d');
                    ctx.drawImage(img, 0, 0, canvas.width, canvas.height);

                    const base64Data = canvas.toDataURL('image/jpeg', 0.82);
                    document.getElementById(targetInputId).value = base64Data;
                    if (previewImgId && document.getElementById(previewImgId)) {
                        document.getElementById(previewImgId).src = base64Data;
                    }
                };
                img.src = e.target.result;
            };
            reader.readAsDataURL(file);
        }

        function openEditGameFromBtn(btn) {
            const id = btn.getAttribute('data-id');
            const ten = btn.getAttribute('data-ten');
            const nph = btn.getAttribute('data-nph');
            const loai = btn.getAttribute('data-loai');
            const tag = btn.getAttribute('data-tag');
            const imgSrc = document.getElementById('thumb-' + id).getAttribute('src');

            document.getElementById('editMaGame').value = id;
            document.getElementById('editTenGame').value = ten;
            document.getElementById('editNhaPhatHanh').value = nph;
            document.getElementById('editTheLoai').value = loai;
            document.getElementById('editTag').value = tag;
            document.getElementById('editHinhAnh').value = imgSrc;
            document.getElementById('editGamePreview').src = imgSrc;

            new bootstrap.Modal(document.getElementById('editGameModal')).show();
        }
    </script>
</body>
</html>