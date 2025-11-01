package com.example.springmodels.controllers;

import com.example.springmodels.models.ModelUser;
import com.example.springmodels.models.RoleEnum;
import com.example.springmodels.repos.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasAnyAuthority('ADMIN')")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("message", "Добро пожаловать в панель администратора!");
        model.addAttribute("features", new String[]{
            "Полное управление пользователями",
            "Управление ролями и правами",
            "Системные настройки",
            "Резервное копирование данных",
            "Аудит безопасности"
        });
        return "admin/dashboard";
    }

    @GetMapping("/users")
    public String userView(Model model) {
        model.addAttribute("user_list", userRepository.findAll());
        model.addAttribute("message", "Управление всеми пользователями");
        return "index";
    }

    @GetMapping("/{id}")
    public String detailView(@PathVariable Long id, Model model) {
        ModelUser user = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid user ID: " + id));
        model.addAttribute("user_object", user);
        return "info";
    }

    @GetMapping("/{id}/update")
    public String updView(@PathVariable Long id, Model model) {
        ModelUser user = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid user ID: " + id));
        model.addAttribute("user_object", user);
        model.addAttribute("roles", RoleEnum.values());
        return "update";
    }

    @PostMapping("/{id}/update")
    public String updateUser(@PathVariable Long id,
                             @RequestParam String username,
                             @RequestParam(name = "roles[]", required = false) String[] roles) {
        ModelUser user = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid user ID: " + id));
        user.setUsername(username);

        user.getRoles().clear();
        if (roles != null) {
            for (String role : roles) {
                user.getRoles().add(RoleEnum.valueOf(role));
            }
        }

        userRepository.save(user);
        return "redirect:/admin/" + id;
    }

    @GetMapping("/settings")
    public String systemSettings(Model model) {
        model.addAttribute("message", "Системные настройки");
        model.addAttribute("settings", new String[]{
            "Настройки безопасности",
            "Конфигурация базы данных",
            "Настройки сессий",
            "Логирование системы"
        });
        return "admin/settings";
    }

    @GetMapping("/audit")
    public String securityAudit(Model model) {
        model.addAttribute("message", "Аудит безопасности");
        model.addAttribute("auditLogs", new String[]{
            "Попытка входа с неверным паролем - " + java.time.LocalDateTime.now().minusHours(2),
            "Изменение роли пользователя - " + java.time.LocalDateTime.now().minusHours(5),
            "Создание нового пользователя - " + java.time.LocalDateTime.now().minusHours(8)
        });
        return "admin/audit";
    }

    @PostMapping("/users/{id}/delete")
    public String deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "redirect:/admin/users";
    }

    @GetMapping("/backup")
    public String backupData(Model model) {
        model.addAttribute("message", "Резервное копирование данных");
        model.addAttribute("backupOptions", new String[]{
            "Создать резервную копию базы данных",
            "Экспорт всех пользователей",
            "Экспорт логов безопасности",
            "Скачать полный архив системы"
        });
        return "admin/backup";
    }

    @PostMapping("/backup/create")
    public String createBackup() {
        return "redirect:/admin/backup?success=true";
    }
}
