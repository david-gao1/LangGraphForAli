package com.example.langgraphforali.demo;

import com.alibaba.cloud.ai.graph.OverAllState;
import com.alibaba.cloud.ai.graph.action.NodeAction;

import java.util.Map;

/**
 * A tiny node that reads/writes shared state.
 */
public class HelloNode implements NodeAction {

    @Override
    public Map<String, Object> apply(OverAllState state) {
        Object old = state.value("message").orElse(null);
        Integer count = state.value("count", Integer.class).orElse(0);
        count = count + 1;

        String msg = "Hello from Spring AI Alibaba Graph. prev=" + old + ", count=" + count;
        return Map.of(
                "message", msg,
                "count", count
        );
    }
}

