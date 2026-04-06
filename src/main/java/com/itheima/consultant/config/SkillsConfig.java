package com.itheima.consultant.config;


import dev.langchain4j.skills.FileSystemSkill;
import dev.langchain4j.skills.FileSystemSkillLoader;
import dev.langchain4j.skills.Skills;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.net.URL;
import java.nio.file.Path;
import java.util.List;

@Configuration
public class SkillsConfig {

    @Bean
    public Skills skillProvider() throws Exception {
        URL resource = getClass().getClassLoader().getResource("skills");
        if (resource == null) throw new RuntimeException("skills 目录不存在");

        Path skillsPath = Path.of(resource.toURI());
        List<FileSystemSkill> skillList = FileSystemSkillLoader.loadSkills(skillsPath);

        return Skills.from(skillList);
    }


}