package vn.sof309.demau2.service;

import vn.sof309.demau2.model.Xe;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public class XeService {
    private final Map<String, Xe> danhSachXe = new LinkedHashMap<>();

    public void themXe(Xe xe) {
        if (xe == null || xe.getMaXe() == null || xe.getMaXe().isBlank()) {
            throw new IllegalArgumentException("Xe và mã xe không được để trống.");
        }
        if (danhSachXe.containsKey(xe.getMaXe())) {
            throw new IllegalArgumentException("Mã xe đã tồn tại.");
        }
        danhSachXe.put(xe.getMaXe(), xe);
    }

    /** Updates the existing record identified by maXe; price is measured in millions. */
    public void suaXe(Xe xeCapNhat) {
        if (xeCapNhat == null || xeCapNhat.getMaXe() == null || xeCapNhat.getMaXe().isBlank()) {
            throw new IllegalArgumentException("Xe và mã xe không được để trống.");
        }
        if (!danhSachXe.containsKey(xeCapNhat.getMaXe())) {
            throw new IllegalArgumentException("Mã xe không tồn tại.");
        }
        float giaBan = xeCapNhat.getGiaBan();
        if (!Float.isFinite(giaBan) || giaBan < 100 || giaBan > 5_000) {
            throw new IllegalArgumentException("Giá bán phải nằm trong khoảng từ 100 đến 5000 triệu.");
        }
        danhSachXe.put(xeCapNhat.getMaXe(), xeCapNhat);
    }

    public Optional<Xe> timXe(String maXe) {
        return Optional.ofNullable(danhSachXe.get(maXe));
    }
}
