package com.skillswap.skillswap.service;

import com.skillswap.skillswap.entity.Skill;
import com.skillswap.skillswap.repository.SkillRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SkillService {

    private final SkillRepository skillRepository;

    public SkillService(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    public Skill addSkill(Skill skill) {
        return skillRepository.save(skill);
    }

    public List<Skill> getAllSkills() {
        return skillRepository.findAll();
    }

    public List<Skill> getSkillsByUser(Long userId) {
        return skillRepository.findByUserId(userId);
    }

    public Skill updateSkill(Long id, Skill updatedSkill) {
        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Skill not found"));

        skill.setSkillName(updatedSkill.getSkillName());
        skill.setDescription(updatedSkill.getDescription());
        skill.setSkillType(updatedSkill.getSkillType());

        return skillRepository.save(skill);
    }

    public void deleteSkill(Long id) {
        skillRepository.deleteById(id);
    }

    public List<Skill> findMatchingUsers(Long userId) {

    List<Skill> learningSkills =
            skillRepository.findByUserIdAndSkillType(userId, "LEARN");

    List<Skill> matches = new java.util.ArrayList<>();

    for (Skill skill : learningSkills) {

        List<Skill> teachers =
                skillRepository.findBySkillNameIgnoreCaseAndSkillType(
                        skill.getSkillName(), "TEACH");

        for (Skill teacher : teachers) {
            if (!teacher.getUser().getId().equals(userId)) {
                matches.add(teacher);
            }
        }
    }

    return matches;
}

}
