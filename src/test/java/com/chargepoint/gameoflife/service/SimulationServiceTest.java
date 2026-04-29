package com.chargepoint.gameoflife.service;

import com.chargepoint.gameoflife.config.GameProperties;
import com.chargepoint.gameoflife.engine.RuleEngine;
import com.chargepoint.gameoflife.model.CellState;
import com.chargepoint.gameoflife.model.Universe;
import com.chargepoint.gameoflife.pattern.GliderPattern;
import com.chargepoint.gameoflife.renderer.ConsoleRenderer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.lenient;

@ExtendWith(MockitoExtension.class)
class SimulationServiceTest {

    @Mock
    private RuleEngine ruleEngine;

    @Mock
    private ConsoleRenderer renderer;

    @Mock
    private GliderPattern gliderPattern;

    @Mock
    private GameProperties properties;

    @InjectMocks
    private SimulationService simulationService;

    @BeforeEach
    void setUp() {
        when(properties.getRows()).thenReturn(10);
        when(properties.getCols()).thenReturn(10);
        when(properties.getGenerations()).thenReturn(5);
        when(properties.getDelayMs()).thenReturn(0L);
        lenient().when(ruleEngine.nextGeneration(any(Universe.class)))
                .thenAnswer(inv -> inv.getArgument(0));
    }

    @Test
    void runAppliesGliderPatternExactlyOnce() throws InterruptedException {
        simulationService.run();

        verify(gliderPattern, times(1)).apply(any(Universe.class));
    }

    @Test
    void runRendersGenerationsPlusOne() throws InterruptedException {
        simulationService.run();

        // loop runs from 0 to generations inclusive → generations + 1 renders
        verify(renderer, times(6)).render(any(Universe.class), anyInt());
    }

    @Test
    void runAdvancesRuleEngineGenerationsPlusOneTimes() throws InterruptedException {
        simulationService.run();

        verify(ruleEngine, times(6)).nextGeneration(any(Universe.class));
    }

    @Test
    void runRendersGenerationsInAscendingOrder() throws InterruptedException {
        ArgumentCaptor<Integer> generationCaptor = ArgumentCaptor.forClass(Integer.class);

        simulationService.run();

        verify(renderer, times(6)).render(any(Universe.class), generationCaptor.capture());
        List<Integer> generations = generationCaptor.getAllValues();
        for (int i = 0; i <= 5; i++) {
            assertEquals(i, generations.get(i));
        }
    }

    @Test
    void runCreatesUniverseUsingRowsFromProperties() throws InterruptedException {
        ArgumentCaptor<Universe> universeCaptor = ArgumentCaptor.forClass(Universe.class);

        simulationService.run();

        verify(gliderPattern).apply(universeCaptor.capture());
        assertEquals(10, universeCaptor.getValue().getRows());
    }

    @Test
    void runCreatesUniverseUsingColsFromProperties() throws InterruptedException {
        ArgumentCaptor<Universe> universeCaptor = ArgumentCaptor.forClass(Universe.class);

        simulationService.run();

        verify(gliderPattern).apply(universeCaptor.capture());
        assertEquals(10, universeCaptor.getValue().getCols());
    }

    @Test
    void runPassesRuleEngineOutputToNextRender() throws InterruptedException {
        Universe generationOne = new Universe(10, 10);
        generationOne.set(0, 0, CellState.ALIVE);

        when(ruleEngine.nextGeneration(any(Universe.class)))
                .thenReturn(generationOne)
                .thenAnswer(inv -> inv.getArgument(0));

        ArgumentCaptor<Universe> renderCaptor = ArgumentCaptor.forClass(Universe.class);
        simulationService.run();

        verify(renderer, atLeastOnce()).render(renderCaptor.capture(), anyInt());
        // second render should receive what ruleEngine returned after first tick
        assertEquals(CellState.ALIVE, renderCaptor.getAllValues().get(1).get(0, 0));
    }

    @Test
    void runDoesNotThrowOnNormalExecution() {
        assertDoesNotThrow(() -> simulationService.run());
    }

    @Test
    void runReadsGenerationCountFromProperties() throws InterruptedException {
        when(properties.getGenerations()).thenReturn(2);

        simulationService.run();

        verify(renderer, times(3)).render(any(Universe.class), anyInt());
    }

    @Test
    void runReadsGridDimensionsFromProperties() throws InterruptedException {
        when(properties.getRows()).thenReturn(7);
        when(properties.getCols()).thenReturn(9);

        ArgumentCaptor<Universe> universeCaptor = ArgumentCaptor.forClass(Universe.class);
        simulationService.run();

        verify(gliderPattern).apply(universeCaptor.capture());
        assertEquals(7, universeCaptor.getValue().getRows());
        assertEquals(9, universeCaptor.getValue().getCols());
    }
}
