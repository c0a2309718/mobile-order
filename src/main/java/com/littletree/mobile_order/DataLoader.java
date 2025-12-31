package com.littletree.mobile_order;

import com.littletree.mobile_order.entity.MenuItem;
import com.littletree.mobile_order.repository.MenuItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final MenuItemRepository menuRepo;

    public DataLoader(MenuItemRepository menuRepo) {
        this.menuRepo = menuRepo;
    }

    @Override
    public void run(String... args) {
        if (menuRepo.count() == 0) {
            menuRepo.save(new MenuItem("マルゲリータ", 1200, "ピザ"));
            menuRepo.save(new MenuItem("カルボナーラ", 1300, "パスタ"));
            menuRepo.save(new MenuItem("ティラミス", 700, "デザート"));
        }
    }
}
