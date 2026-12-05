package com.redzone.util;

import com.redzone.model.TinNhanHoTro;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class TinNhanStore {
    private static final List<TinNhanHoTro> MESSAGES = new CopyOnWriteArrayList<>();
    private static final AtomicInteger ID_GEN = new AtomicInteger(1);

    static {
        addMessage("Nguyễn Văn A", "VIP-01", "Dịch vụ / Vật dụng", "Cho mình xin thêm 1 hộp khăn giấy và ly trà đá nhé!");
        addMessage("Trần Minh B", "STD-02", "Kỹ thuật / Phần cứng", "Chuột máy này hơi kẹt nút cuộn, nhờ nhân viên kiểm tra giúp.");
    }

    public static void addMessage(String tenKhach, String tenMay, String loaiYeuCau, String noiDung) {
        String timeNow = new SimpleDateFormat("HH:mm - dd/MM/yyyy").format(new Date());
        TinNhanHoTro msg = new TinNhanHoTro(
                ID_GEN.getAndIncrement(),
                tenKhach != null ? tenKhach : "Khách hàng",
                tenMay != null ? tenMay : "Máy trạm",
                loaiYeuCau != null ? loaiYeuCau : "Hỗ trợ chung",
                noiDung,
                timeNow,
                "UNREAD"
        );
        MESSAGES.add(0, msg);
    }

    public static List<TinNhanHoTro> getAll() {
        return MESSAGES;
    }

    public static int countUnread() {
        int count = 0;
        for (TinNhanHoTro m : MESSAGES) {
            if ("UNREAD".equals(m.getTrangThai())) count++;
        }
        return count;
    }

    public static void resolveMessage(int id, String phanHoi) {
        for (TinNhanHoTro m : MESSAGES) {
            if (m.getId() == id) {
                m.setTrangThai("RESOLVED");
                m.setPhanHoi((phanHoi != null && !phanHoi.trim().isEmpty()) ? phanHoi.trim() : "Đã xử lý xong yêu cầu.");
                break;
            }
        }
    }

    public static void deleteMessage(int id) {
        MESSAGES.removeIf(m -> m.getId() == id);
    }
}