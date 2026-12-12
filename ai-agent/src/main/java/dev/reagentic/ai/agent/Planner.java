package dev.reagentic.ai.agent;

import java.util.List;

public interface Planner {
    
    Plan plan(String message, List<String> history);
}
