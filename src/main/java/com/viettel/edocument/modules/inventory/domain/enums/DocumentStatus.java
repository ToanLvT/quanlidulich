package com.viettel.edocument.modules.inventory.domain.enums;

import lombok.Getter;

/**
 * Trạng thái của chứng từ kho
 */
@Getter
public enum DocumentStatus {

    MOI_TAO(0),
    CHUA_CHOT_SO(1),
    HOAN_THANH(2),
    NHAP_XUAT_LUON(5),
    DANG_DI_DUONG(13);

    private final int value;

    DocumentStatus(int value) {
        this.value = value;
    }

    /**
     * Tìm enum theo giá trị số
     */
    public static DocumentStatus fromValue(int value) {
        for (DocumentStatus status : values()) {
            if (status.value == value) {
                return status;
            }
        }
        throw new IllegalArgumentException("Không tìm thấy DocumentStatus với giá trị: " + value);
    }

    /**
     * Tìm enum theo tên (không phân biệt hoa thường)
     */
    public static DocumentStatus fromName(String name) {
        if (name == null) return null;
        for (DocumentStatus status : values()) {
            if (status.name().equalsIgnoreCase(name.trim())) {
                return status;
            }
        }
        throw new IllegalArgumentException("Không tìm thấy DocumentStatus với tên: " + name);
    }

    /**
     * Lấy giá trị int của enum - Dùng khi cần truyền vào query hoặc repository
     * Ví dụ: DocumentStatus.CHUA_CHOT_SO.getValue()
     */
    public int getValue() {
        return value;
    }

    /**
     * Phương thức tiện ích mới: Lấy giá trị int trực tiếp từ tên enum
     * Ví dụ: DocumentStatus.valueOfName("CHUA_CHOT_SO")
     */
    public static int valueOfName(String name) {
        DocumentStatus status = fromName(name);
        return status != null ? status.getValue() : -1;   // hoặc throw exception tùy bạn
    }
}