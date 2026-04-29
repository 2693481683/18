
package com.example.warehouse.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class CodeGenerator {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    public static String generateGoodsCode() {
        return "GD" + LocalDateTime.now().format(FORMATTER) + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
    }

    public static String generateWarehouseCode() {
        return "WH" + LocalDateTime.now().format(FORMATTER) + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
    }

    public static String generateDeviceCode() {
        return "DV" + LocalDateTime.now().format(FORMATTER) + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
    }

    public static String generateApprovalCode() {
        return "AP" + LocalDateTime.now().format(FORMATTER) + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
    }

    public static String generateOperationCode() {
        return "OP" + LocalDateTime.now().format(FORMATTER) + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
    }

    public static String generateCheckCode() {
        return "CK" + LocalDateTime.now().format(FORMATTER) + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
    }

    public static String generateMaintenanceCode() {
        return "MT" + LocalDateTime.now().format(FORMATTER) + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
    }

    public static String generateShelfCode() {
        return "SF" + LocalDateTime.now().format(FORMATTER) + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
    }
}
