package com.skillswap.skillswap.repository;

import com.skillswap.skillswap.entity.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SkillRepository extends JpaRepository<Skill, Long> {

    List<Skill> findByUserId(Long userId);


List<Skill> findByUserIdAndSkillType(Long userId, String skillType);

List<Skill> findBySkillNameIgnoreCaseAndSkillType(
        String skillName, String skillType);
        }