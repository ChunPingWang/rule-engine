package com.example.rule.domain.service.process;

import java.util.List;

import com.example.rule.domain.service.CriteriaCommand;
import com.example.rule.domain.service.ProcessingState;

public class CalculationState implements ProcessingState {

    private String stateName;

    private List<ProcessingState> nextStates;

    private List<CriteriaCommand> rules;

    public CalculationState(List<CriteriaCommand> rules, List<ProcessingState> nextStates) {
        this.stateName = "CalculationState";
    }

    @Override
    public String getStateName() {
        return stateName;
    }

    

    @Override
    public void nextState(ProcessingState state) {
        // Transition to the next state logic can be implemented here
        System.out.println("Transitioning from " + this.stateName + " to " + state.getStateName());
    }
    
}
