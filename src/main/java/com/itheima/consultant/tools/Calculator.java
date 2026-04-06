package com.itheima.consultant.tools;

/**
 * 文件名：Calculator
 * 作者：24141
 * 创建日期：2026/3/30
 * 描述：
 */
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Component;


public class Calculator {

    @Tool
    long add(@P("a") long a, @P("b") long b) {
        return a + b;
    }
}