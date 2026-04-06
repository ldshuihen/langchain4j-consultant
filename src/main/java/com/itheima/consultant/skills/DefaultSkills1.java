package com.itheima.consultant.skills;

import dev.langchain4j.skills.FileSystemSkill;
import dev.langchain4j.skills.FileSystemSkillLoader;
import dev.langchain4j.skills.Skill;
import dev.langchain4j.skills.SkillResource;

import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class DefaultSkills1 {

    public static void main(String[] args) throws Exception {

        // 方法1：直接创建 Skill
        Skill skill = Skill.builder()
                            .name("incident-response")
                            .description("Step-by-step runbook for diagnosing and resolving production incidents")
                            .content("""
                                    When a production alert fires:
                                    1. Call `fetchRecentLogs(serviceName)` to retrieve the last 5 minutes of logs.
                                    2. Call `checkServiceHealth(serviceName)` to get current health metrics.
                                    3. Based on the findings, call `createIncidentTicket(summary, severity)`.
                                    4. If severity is CRITICAL, also call `pageOnCall(incidentId)`.
                                    """)
                            .build();
    }

    // 方法2：使用 SkillResource 引入外部文件
    SkillResource reference = SkillResource.builder()
                                           .relativePath("references/tone-guide.md")
                                           .content("Use warm, concise language. Avoid jargon.")
                                           .build();

    Skill skill = Skill.builder()
                       .name("customer-support")
                       .description("Handles customer support inquiries")
                       .content("Follow the tone guide in references/tone-guide.md ...")
                       .resources(List.of(reference))
                       .build();
}