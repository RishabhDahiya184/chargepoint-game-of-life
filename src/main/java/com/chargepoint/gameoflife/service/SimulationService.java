package com.chargepoint.gameoflife.service;

import com.chargepoint.gameoflife.config.GameProperties;
import com.chargepoint.gameoflife.engine.RuleEngine;
import com.chargepoint.gameoflife.model.Universe;
import com.chargepoint.gameoflife.pattern.GliderPattern;
import com.chargepoint.gameoflife.renderer.ConsoleRenderer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SimulationService {

    private final RuleEngine ruleEngine;
    private final ConsoleRenderer renderer;
    private final GliderPattern gliderPattern;
    private final GameProperties properties;

    public void run() throws InterruptedException {

        Universe universe =
                new Universe(
                        properties.getRows(),
                        properties.getCols()
                );

        gliderPattern.apply(universe);

        for (int generation = 0;
             generation <= properties.getGenerations();
             generation++) {

            renderer.render(universe, generation);

            Thread.sleep(properties.getDelayMs());

            universe = ruleEngine.nextGeneration(universe);
        }
    }
}