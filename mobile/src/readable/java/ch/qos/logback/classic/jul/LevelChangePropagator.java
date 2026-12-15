package ch.qos.logback.classic.jul;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.spi.LoggerContextListener;
import ch.qos.logback.core.spi.ContextAwareBase;
import ch.qos.logback.core.spi.LifeCycle;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.LogManager;

@java.lang.Deprecated
public class LevelChangePropagator extends ContextAwareBase implements LoggerContextListener, LifeCycle {
    boolean isStarted;
    private Set julLoggerSet = new HashSet();
    boolean resetJUL;

    public LevelChangePropagator() {
        this.isStarted = false;
        this.resetJUL = false;
    }

    private void propagate(Logger logger, Level level) {
        StringBuilder builder = new StringBuilder();
        builder.append("Propagating ");
        builder.append(level);
        builder.append(" level on ");
        builder.append(logger);
        builder.append(" onto the JUL framework");
        this.addInfo(builder.toString());
        java.util.logging.Logger logger2 = JULHelper.asJULLogger(logger);
        this.julLoggerSet.add(logger2);
        logger2.setLevel(JULHelper.asJULLevel(level));
    }

    private void propagateExistingLoggerLevels() {
        for (Object elementOfvar1 : ((LoggerContext)super.context).getLoggerList()) {
            Logger logger = (Logger) elementOfvar1;
            if (logger.getLevel() != null) {
                this.propagate(logger, logger.getLevel());
            }
        }
    }

    public boolean isResetResistant() {
        return false;
    }

    public boolean isStarted() {
        return this.isStarted;
    }

    public void onLevelChange(Logger logger, Level level) {
        this.propagate(logger, level);
    }

    public void onReset(LoggerContext loggerContext) {
    }

    public void onStart(LoggerContext loggerContext) {
    }

    public void onStop(LoggerContext loggerContext) {
    }

    public void resetJULLevels() {
        LogManager logManager = LogManager.getLogManager();
        Enumeration loggerNames = logManager.getLoggerNames();

        while (loggerNames.hasMoreElements()) {
            String text = (String)loggerNames.nextElement();
            java.util.logging.Logger logger = logManager.getLogger(text);
            if (JULHelper.isRegularNonRootLogger(logger) && logger.getLevel() != null) {
                StringBuilder builder = new StringBuilder();
                builder.append("Setting level of jul logger [");
                builder.append(text);
                builder.append("] to null");
                this.addInfo(builder.toString());
                logger.setLevel(null);
            }
        }
    }

    public void setResetJUL(boolean resetJUL) {
        this.resetJUL = resetJUL;
    }

    public void start() {
        if (this.resetJUL) {
            this.resetJULLevels();
        }

        this.propagateExistingLoggerLevels();
        this.isStarted = true;
    }

    public void stop() {
        this.isStarted = false;
    }
}
