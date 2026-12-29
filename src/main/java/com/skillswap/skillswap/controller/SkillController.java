package com.skillswap.skillswap.controller;

import com.skillswap.skillswap.entity.Skill;
import com.skillswap.skillswap.service.SkillService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills")

public class SkillController {

    private final SkillService skillService;

    public SkillController(SkillService skillService) {
        this.skillService = skillService;
    }

    @PostMapping("/add")
    public Skill addSkill(@RequestBody Skill skill) {
        return skillService.addSkill(skill);
    }

    @GetMapping
    public List<Skill> getAllSkills() {
        return skillService.getAllSkills();
    }
    @GetMapping("/matches/{userId}")
public List<Skill> findMatchingUsers(@PathVariable Long userId) {
    return skillService.findMatchingUsers(userId);
}
}