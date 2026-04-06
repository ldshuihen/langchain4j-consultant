package com.itheima.consultant.skills;

import dev.langchain4j.skills.FileSystemSkill;
import dev.langchain4j.skills.FileSystemSkillLoader;
import dev.langchain4j.skills.Skills;

import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class DefaultSkills {

    public static void main(String[] args) throws Exception {

        URL resource = DefaultSkills.class
                .getClassLoader()
                .getResource("skills");

        if (resource == null) {
            System.out.println("skills 目录不存在");
            return;
        }

        Path skillsPath = Path.of(resource.toURI());

        System.out.println("skills目录: " + skillsPath);

        List<FileSystemSkill> skillList = new ArrayList<>();

        // 判断目录是否为空
        if (Files.list(skillsPath).findAny().isEmpty()) {
            System.out.println("skills目录为空，没有skill文件");
            return;
        }

        try {
            skillList = FileSystemSkillLoader.loadSkills(skillsPath);
        } catch (Exception e) {
            System.out.println("加载Skill失败: " + e.getMessage());
        }

        if (skillList.isEmpty()) {
            System.out.println("没有成功加载任何Skill");
            return;
        }

        System.out.println("成功加载 skills 数量: " + skillList.size());
        skillList.forEach(skill -> System.out.println("Skill: " + skill.name()));

        // 构建 Skills 对象
        Skills skills = Skills.from(skillList);

        System.out.println("Skills对象创建成功");

        // 打印所有可用技能
        System.out.println(skills.formatAvailableSkills());

    }
}