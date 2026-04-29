
package com.example.warehouse.config;

import com.example.warehouse.entity.*;
import com.example.warehouse.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Autowired
    private GoodsRepository goodsRepository;

    @Autowired
    private DeviceRepository deviceRepository;

    @Autowired
    private BudgetRepository budgetRepository;

    @Autowired
    private ShelfRepository shelfRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        initUsers();
        initWarehouses();
        initShelves();
        initGoods();
        initDevices();
        initBudgets();
    }

    private void initUsers() {
        if (userRepository.count() == 0) {
            List<User> users = Arrays.asList(
                    createUser("admin", "admin123", "管理员", "13800138000", "admin@example.com", "ADMIN"),
                    createUser("manager", "manager123", "仓库经理", "13800138001", "manager@example.com", "MANAGER"),
                    createUser("operator", "operator123", "操作员", "13800138002", "operator@example.com", "OPERATOR")
            );
            userRepository.saveAll(users);
        }
    }

    private User createUser(String username, String password, String name, String phone, String email, String role) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setName(name);
        user.setPhone(phone);
        user.setEmail(email);
        user.setRole(role);
        user.setEnabled(true);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        return user;
    }

    private void initWarehouses() {
        if (warehouseRepository.count() == 0) {
            List<Warehouse> warehouses = Arrays.asList(
                    createWarehouse("WH001", "主仓库", "北京市朝阳区科技园区A栋", "主要存储仓库", 10000, 0),
                    createWarehouse("WH002", "电子仓库", "北京市朝阳区科技园区B栋", "电子元件专用仓库", 5000, 0),
                    createWarehouse("WH003", "备件仓库", "北京市朝阳区科技园区C栋", "设备备件仓库", 3000, 0)
            );
            warehouseRepository.saveAll(warehouses);
        }
    }

    private Warehouse createWarehouse(String code, String name, String address, String description, int capacity, int usedCapacity) {
        Warehouse warehouse = new Warehouse();
        warehouse.setCode(code);
        warehouse.setName(name);
        warehouse.setAddress(address);
        warehouse.setDescription(description);
        warehouse.setCapacity(capacity);
        warehouse.setUsedCapacity(usedCapacity);
        warehouse.setStatus("NORMAL");
        warehouse.setCreatedAt(LocalDateTime.now());
        warehouse.setUpdatedAt(LocalDateTime.now());
        return warehouse;
    }

    private void initShelves() {
        if (shelfRepository.count() == 0) {
            Warehouse mainWarehouse = warehouseRepository.findByCode("WH001").orElse(null);
            if (mainWarehouse != null) {
                List<Shelf> shelves = Arrays.asList(
                        createShelf("SF001", mainWarehouse.getId(), 1, 1, 3, 100),
                        createShelf("SF002", mainWarehouse.getId(), 1, 2, 3, 100),
                        createShelf("SF003", mainWarehouse.getId(), 2, 1, 3, 100),
                        createShelf("SF004", mainWarehouse.getId(), 2, 2, 3, 100)
                );
                shelfRepository.saveAll(shelves);
            }
        }
    }

    private Shelf createShelf(String code, Long warehouseId, int row, int col, int level, int capacity) {
        Shelf shelf = new Shelf();
        shelf.setCode(code);
        shelf.setWarehouseId(warehouseId);
        shelf.setRowNumber(row);
        shelf.setColNumber(col);
        shelf.setLevelNumber(level);
        shelf.setCapacity(capacity);
        shelf.setUsedCapacity(0);
        shelf.setStatus("NORMAL");
        shelf.setCreatedAt(LocalDateTime.now());
        shelf.setUpdatedAt(LocalDateTime.now());
        return shelf;
    }

    private void initGoods() {
        if (goodsRepository.count() == 0) {
            Warehouse mainWarehouse = warehouseRepository.findByCode("WH001").orElse(null);
            Warehouse electronicsWarehouse = warehouseRepository.findByCode("WH002").orElse(null);
            Shelf shelf1 = shelfRepository.findByCode("SF001").orElse(null);

            List<Goods> goods = Arrays.asList(
                    createGoods("GD001", "电阻100Ω", "电子元件", "贴片电阻 100欧姆", BigDecimal.valueOf(0.1), 1000, 100, 2000, "个", shelf1 != null ? shelf1.getId() : null, mainWarehouse != null ? mainWarehouse.getId() : 1L),
                    createGoods("GD002", "电容10μF", "电子元件", "陶瓷电容 10微法", BigDecimal.valueOf(0.2), 500, 50, 1000, "个", shelf1 != null ? shelf1.getId() : null, electronicsWarehouse != null ? electronicsWarehouse.getId() : 2L),
                    createGoods("GD003", "螺丝刀套装", "日用百货", "多功能螺丝刀套装", BigDecimal.valueOf(50.0), 100, 10, 200, "套", null, mainWarehouse != null ? mainWarehouse.getId() : 1L),
                    createGoods("GD004", "AGV电池", "工业配件", "AGV搬运车专用电池", BigDecimal.valueOf(500.0), 50, 5, 100, "块", null, mainWarehouse != null ? mainWarehouse.getId() : 1L),
                    createGoods("GD005", "传感器模块", "电子元件", "温度传感器模块", BigDecimal.valueOf(30.0), 200, 20, 500, "个", shelf1 != null ? shelf1.getId() : null, electronicsWarehouse != null ? electronicsWarehouse.getId() : 2L)
            );
            goodsRepository.saveAll(goods);
            if (mainWarehouse != null) {
                mainWarehouse.setUsedCapacity(1000 + 100 + 50);
                warehouseRepository.save(mainWarehouse);
            }
            if (electronicsWarehouse != null) {
                electronicsWarehouse.setUsedCapacity(500 + 200);
                warehouseRepository.save(electronicsWarehouse);
            }
        }
    }

    private Goods createGoods(String code, String name, String category, String description,
                              BigDecimal price, int quantity, int minStock, int maxStock,
                              String unit, Long shelfId, Long warehouseId) {
        Goods goods = new Goods();
        goods.setCode(code);
        goods.setName(name);
        goods.setCategory(category);
        goods.setDescription(description);
        goods.setPrice(price);
        goods.setQuantity(quantity);
        goods.setMinStock(minStock);
        goods.setMaxStock(maxStock);
        goods.setUnit(unit);
        goods.setShelfId(shelfId);
        goods.setWarehouseId(warehouseId);
        goods.setStatus("IN_STOCK");
        goods.setCreatedAt(LocalDateTime.now());
        goods.setUpdatedAt(LocalDateTime.now());
        return goods;
    }

    private void initDevices() {
        if (deviceRepository.count() == 0) {
            Warehouse mainWarehouse = warehouseRepository.findByCode("WH001").orElse(null);
            if (mainWarehouse != null) {
                List<Device> devices = Arrays.asList(
                        createDevice("DV001", "AGV搬运车-01", "AGV搬运车", "自动导引车", mainWarehouse.getId(), "RUNNING"),
                        createDevice("DV002", "AGV搬运车-02", "AGV搬运车", "自动导引车", mainWarehouse.getId(), "RUNNING"),
                        createDevice("DV003", "智能货架-A1", "智能货架", "自动化存储货架", mainWarehouse.getId(), "RUNNING"),
                        createDevice("DV004", "智能货架-A2", "智能货架", "自动化存储货架", mainWarehouse.getId(), "RUNNING"),
                        createDevice("DV005", "分拣机-01", "无人分拣机", "自动分拣设备", mainWarehouse.getId(), "RUNNING"),
                        createDevice("DV006", "分拣机-02", "无人分拣机", "自动分拣设备", mainWarehouse.getId(), "FAULT")
                );
                deviceRepository.saveAll(devices);
            }
        }
    }

    private Device createDevice(String code, String name, String type, String description,
                                Long warehouseId, String status) {
        Device device = new Device();
        device.setCode(code);
        device.setName(name);
        device.setType(type);
        device.setDescription(description);
        device.setWarehouseId(warehouseId);
        device.setStatus(status);
        device.setPurchaseDate(LocalDateTime.now().minusMonths(6));
        device.setLastMaintenanceDate(LocalDateTime.now().minusMonths(1));
        device.setNextMaintenanceDate(LocalDateTime.now().plusMonths(2));
        device.setMaintenanceCount(2);
        device.setRunningHours(1200.0);
        device.setFaultCount("FAULT".equals(status) ? 1 : 0);
        device.setCreatedAt(LocalDateTime.now());
        device.setUpdatedAt(LocalDateTime.now());
        return device;
    }

    private void initBudgets() {
        if (budgetRepository.count() == 0) {
            Warehouse mainWarehouse = warehouseRepository.findByCode("WH001").orElse(null);
            if (mainWarehouse != null) {
                List<Budget> budgets = Arrays.asList(
                        createBudget(mainWarehouse.getId(), "电子元件", "电子元件年度采购预算", BigDecimal.valueOf(100000), "YEARLY", 2024, null),
                        createBudget(mainWarehouse.getId(), "日用百货", "日用百货年度采购预算", BigDecimal.valueOf(50000), "YEARLY", 2024, null),
                        createBudget(mainWarehouse.getId(), "工业配件", "工业配件年度采购预算", BigDecimal.valueOf(80000), "YEARLY", 2024, null),
                        createBudget(mainWarehouse.getId(), "运维", "年度运维预算", BigDecimal.valueOf(30000), "YEARLY", 2024, null),
                        createBudget(mainWarehouse.getId(), "电子元件", "电子元件月度采购预算", BigDecimal.valueOf(8000), "MONTHLY", 2024, 1),
                        createBudget(mainWarehouse.getId(), "电子元件", "电子元件月度采购预算", BigDecimal.valueOf(8000), "MONTHLY", 2024, 2)
                );
                budgetRepository.saveAll(budgets);
            }
        }
    }

    private Budget createBudget(Long warehouseId, String category, String description,
                                BigDecimal amount, String period, int year, Integer month) {
        Budget budget = new Budget();
        budget.setWarehouseId(warehouseId);
        budget.setCategory(category);
        budget.setDescription(description);
        budget.setAmount(amount);
        budget.setUsedAmount(BigDecimal.ZERO);
        budget.setPeriod(period);
        budget.setPeriodYear(year);
        budget.setPeriodMonth(month);
        budget.setThresholdPercent(BigDecimal.valueOf(80));
        budget.setStatus("ACTIVE");
        budget.setCreatedAt(LocalDateTime.now());
        budget.setUpdatedAt(LocalDateTime.now());
        return budget;
    }
}
