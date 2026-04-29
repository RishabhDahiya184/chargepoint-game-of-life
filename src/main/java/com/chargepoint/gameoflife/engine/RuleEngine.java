package com.chargepoint.gameoflife.engine;

import com.chargepoint.gameoflife.model.Universe;

public interface RuleEngine {
    Universe nextGeneration(Universe current);
}