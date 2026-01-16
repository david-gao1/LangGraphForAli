package com.example.langgraphforali.demo;

import com.alibaba.cloud.ai.graph.OverAllState;
import com.alibaba.cloud.ai.graph.StateGraph;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * Runs the demo graph once at startup.
 */
@Component
public class DemoGraphRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DemoGraphRunner.class);

    private final StateGraph demoGraph;

    public DemoGraphRunner(StateGraph demoGraph) {
        this.demoGraph = demoGraph;
    }

    @Override
    public void run(String... args) throws Exception {
        // Initialize state with something visible
        Map<String, Object> input = Map.of(
                "message", "boot",
                "count", 0
        );

        // Compile + invoke (API name may vary by version; if it does, we'll adjust after mvn compile)
        var resultOpt = demoGraph.compile().invoke(input);
        if (resultOpt.isPresent()) {
            OverAllState finalState = resultOpt.get();
            log.info("Demo graph result: {}", finalState.data());
        } else {
            log.warn("Demo graph returned empty result");
        }
    }
}

