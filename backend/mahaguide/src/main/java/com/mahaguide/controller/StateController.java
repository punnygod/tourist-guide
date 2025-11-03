package com.mahaguide.controller;

import com.mahaguide.model.State;
import com.mahaguide.service.StateService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/states")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class StateController {

    private final StateService stateService;

    public StateController(StateService stateService) {
        this.stateService = stateService;
    }

    // ✅ Updated method
    @GetMapping
    public List<State> getAllStates(
            @RequestParam(value = "includeInactive", required = false, defaultValue = "false") boolean includeInactive
    ) {
        return stateService.getAllStates(includeInactive);
    }

    @PostMapping
    public State addState(@RequestBody State state) {
        return stateService.addState(state);
    }
}
