package com.example.springmodels.controllers;

import com.example.springmodels.models.ModelUser;
import com.example.springmodels.models.RoleEnum;
import com.example.springmodels.repos.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/moderator")
@PreAuthorize("hasAnyAuthority('MODERATOR')")
public class ModeratorController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/dashboard")
    public String moderatorDashboard(Model model) {
        model.addAttribute("message", "Добро пожаловать в панель модератора!");
        model.addAttribute("features", new String[]{
            "Управление пользователями",
            "Модерация контента",
            "Просмотр статистики",
            "Управление уведомлениями"
        });
        return "moderator/dashboard";
    }

    @GetMapping("/users")
    public String manageUsers(Model model) {
        List<ModelUser> users = (List<ModelUser>) userRepository.findAll();
        model.addAttribute("users", users);
        model.addAttribute("message", "Управление пользователями");
        return "moderator/users";
    }

    @GetMapping("/content")
    public String moderateContent(Model model) {
        model.addAttribute("message", "Модерация контента");
        model.addAttribute("pendingContent", Arrays.asList(
            "Статья 1 - ожидает проверки",
            "Комментарий 2 - требует модерации",
            "Файл 3 - подозрительное содержимое"
        ));
        return "moderator/content";
    }

    @GetMapping("/statistics")
    public String viewStatistics(Model model) {
        model.addAttribute("message", "Статистика системы");
        List<ModelUser> allUsers = (List<ModelUser>) userRepository.findAll();
        long activeUsers = allUsers.stream().filter(ModelUser::isActive).count();
        long adminUsers = allUsers.stream().filter(u -> u.getRoles().contains(RoleEnum.ADMIN)).count();
        long moderatorUsers = allUsers.stream().filter(u -> u.getRoles().contains(RoleEnum.MODERATOR)).count();
        
        model.addAttribute("stats", new String[]{
            "Всего пользователей: " + allUsers.size(),
            "Активных пользователей: " + activeUsers,
            "Администраторов: " + adminUsers,
            "Модераторов: " + moderatorUsers
        });
        return "moderator/statistics";
    }

    @PostMapping("/users/{id}/toggle")
    public String toggleUserStatus(@PathVariable Long id) {
        ModelUser user = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid user ID: " + id));
        user.setActive(!user.isActive());
        userRepository.save(user);
        return "redirect:/moderator/users";
    }

    @GetMapping("/notifications")
    public String manageNotifications(Model model) {
        model.addAttribute("message", "Управление уведомлениями");
        model.addAttribute("notifications", Arrays.asList(
            "Уведомление 1 - требует обработки",
            "Уведомление 2 - отправлено пользователям",
            "Уведомление 3 - в очереди"
        ));
        return "moderator/notifications";
    }
}
