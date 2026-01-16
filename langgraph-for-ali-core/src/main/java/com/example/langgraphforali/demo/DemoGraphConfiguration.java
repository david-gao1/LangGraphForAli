package com.example.langgraphforali.demo;

import com.alibaba.cloud.ai.graph.KeyStrategy;
import com.alibaba.cloud.ai.graph.OverAllState;
import com.alibaba.cloud.ai.graph.OverAllStateFactory;
import com.alibaba.cloud.ai.graph.StateGraph;
import com.alibaba.cloud.ai.graph.action.NodeAction;
import com.alibaba.cloud.ai.graph.exception.GraphStateException;
import com.alibaba.cloud.ai.graph.state.strategy.ReplaceStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

import static com.alibaba.cloud.ai.graph.action.AsyncNodeAction.node_async;

/**
 * Minimal runnable Graph demo: START -> hello -> END
 *
 * This is intentionally LLM-free so it runs without any external API keys.
 */
@Configuration
public class DemoGraphConfiguration {

    private static final Logger log = LoggerFactory.getLogger(DemoGraphConfiguration.class);

    @Bean
    public StateGraph demoGraph() throws GraphStateException {
        OverAllStateFactory stateFactory = () -> {
            OverAllState state = new OverAllState();
            // Register key strategies: overwrite values when nodes write to the same key
            Map<String, KeyStrategy> strategies = new HashMap<>();
            strategies.put("message", new ReplaceStrategy());
            strategies.put("count", new ReplaceStrategy());
            state.registerKeyAndStrategy(strategies);
            return state;
        };

        NodeAction helloNode = new HelloNode();

        StateGraph graph = new StateGraph(stateFactory)
                .addNode("hello", node_async(helloNode))
                .addEdge(StateGraph.START, "hello")
                .addEdge("hello", StateGraph.END);

        try {
            var repr = graph.getGraph(com.alibaba.cloud.ai.graph.GraphRepresentation.Type.PLANTUML, "demo flow");
            log.info("\n=== demo graph (plantuml) ===\n{}\n============================", repr.content());
        } catch (Exception e) {
            // Representation is nice-to-have; don't fail demo startup if it changes
            log.debug("Failed to render graph representation", e);
        }

        return graph;
    }
}

