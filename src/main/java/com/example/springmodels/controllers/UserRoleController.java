package com.example.springmodels.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user")
@PreAuthorize("hasAnyAuthority('USER', 'MODERATOR', 'ADMIN')")
public class UserRoleController {

    @GetMapping("/dashboard")
    public String userDashboard(Model model) {
        model.addAttribute("message", "Добро пожаловать в панель обычного пользователя!");
        model.addAttribute("features", new String[]{
            "Просмотр профиля",
            "Изменение личных данных",
            "Просмотр уведомлений",
            "Экспорт данных профиля"
        });
        return "user/dashboard";
    }

    @GetMapping("/profile")
    public String userProfile(Model model) {
        model.addAttribute("message", "Управление профилем пользователя");
        return "user/profile";
    }

    @GetMapping("/notifications")
    public String userNotifications(Model model) {
        model.addAttribute("message", "Ваши уведомления");
        model.addAttribute("notifications", new String[]{
            "Новое сообщение от администратора",
            "Обновление системы безопасности",
            "Напоминание о смене пароля"
        });
        return "user/notifications";
    }

    @GetMapping("/export")
    public String exportData(Model model) {
        model.addAttribute("message", "Экспорт данных профиля");
        model.addAttribute("exportOptions", new String[]{
            "Экспорт в CSV",
            "Экспорт в JSON",
            "Экспорт в XML",
            "Печать профиля"
        });
        return "user/export";
    }
}

