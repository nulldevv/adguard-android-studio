package ch.qos.logback.core;

import ch.qos.logback.core.spi.LifeCycle;
import java.util.HashSet;
import java.util.Set;

public class LifeCycleManager {
    private final Set components = new HashSet();

    public void register(LifeCycle lifeCycle) {
        this.components.add(lifeCycle);
    }

    public void reset() {
        for (Object elementOfvar1 : this.components) {
            LifeCycle lifeCycle = (LifeCycle) elementOfvar1;
            if (lifeCycle.isStarted()) {
                lifeCycle.stop();
            }
        }

        this.components.clear();
    }
}
