package com.itheima.consultant.skills;

/**
 * 文件名：SkillExample
 * 作者：24141
 * 创建日期：2026/3/30
 * 描述：
 */
import dev.langchain4j.skills.FileSystemSkill;
import dev.langchain4j.skills.FileSystemSkillLoader;
import dev.langchain4j.skills.Skills;

import java.net.URL;
import java.nio.file.Path;
import java.util.List;

public class SkillLoaderExample {

    public static void main(String[] args) throws Exception {


        URL resource = SkillLoaderExample.class
                .getClassLoader()
                .getResource("skills");

        if (resource == null) {
            System.out.println("skills 目录不存在");
            return;
        }

        Path skillsPath = Path.of(resource.toURI());
        // 加载 resources/skills 目录
        List<FileSystemSkill> skills = FileSystemSkillLoader.loadSkills(skillsPath);

        Skills skillProvider = Skills.from(skills);

        // 打印所有可用技能
        System.out.println(skillProvider.formatAvailableSkills());
    }
}