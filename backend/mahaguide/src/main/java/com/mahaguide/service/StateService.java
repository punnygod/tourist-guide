package com.mahaguide.service;

import com.mahaguide.model.State;
import com.mahaguide.repository.StateRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StateService {

    private final StateRepository stateRepo;

    public StateService(StateRepository stateRepo) {
        this.stateRepo = stateRepo;
    }

    // Existing method for active states
    public List<State> getAllActiveStates() {
        return stateRepo.findByIsActiveTrue();
    }

    // ✅ New method to get all states (active + inactive)
    public List<State> getAllStates(boolean includeInactive) {
        if (includeInactive) {
            return stateRepo.findAll(); // includes both active and inactive
        }
        return stateRepo.findByIsActiveTrue();
    }

    public State addState(State state) {
        return stateRepo.save(state);
    }
}
