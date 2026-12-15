package ch.qos.logback.core.sift;

import ch.qos.logback.core.Appender;
import ch.qos.logback.core.AppenderBase;
import ch.qos.logback.core.util.Duration;
import java.util.Iterator;

public abstract class SiftingAppenderBase extends AppenderBase {
    AppenderFactory appenderFactory;
    protected AppenderTracker appenderTracker;
    Discriminator discriminator;
    int maxAppenderCount;
    Duration timeout = new Duration(1800000L);

    public SiftingAppenderBase() {
        this.maxAppenderCount = Integer.MAX_VALUE;
    }

    public void append(Object value) {
        if (this.isStarted()) {
            String discriminatingValue = this.discriminator.getDiscriminatingValue(value);
            long timestamp = this.getTimestamp(value);
            Appender appender = (Appender)this.appenderTracker.getOrCreate(discriminatingValue, timestamp);
            if (this.eventMarksEndOfLife(value)) {
                this.appenderTracker.endOfLife(discriminatingValue);
            }

            this.appenderTracker.removeStaleComponents(timestamp);
            appender.doAppend(value);
        }
    }

    public abstract boolean eventMarksEndOfLife(Object value);

    public AppenderTracker getAppenderTracker() {
        return this.appenderTracker;
    }

    public Discriminator getDiscriminator() {
        return this.discriminator;
    }

    public String getDiscriminatorKey() {
        Discriminator discriminator = this.discriminator;
        return discriminator != null ? discriminator.getKey() : null;
    }

    public int getMaxAppenderCount() {
        return this.maxAppenderCount;
    }

    public Duration getTimeout() {
        return this.timeout;
    }

    public abstract long getTimestamp(Object value);

    public void setAppenderFactory(AppenderFactory appenderFactory) {
        this.appenderFactory = appenderFactory;
    }

    public void setDiscriminator(Discriminator discriminator) {
        this.discriminator = discriminator;
    }

    public void setMaxAppenderCount(int maxAppenderCount) {
        this.maxAppenderCount = maxAppenderCount;
    }

    public void setTimeout(Duration timeout) {
        this.timeout = timeout;
    }

    public void start() {
        byte octet;
        if (this.discriminator == null) {
            this.addError("Missing discriminator. Aborting");
            octet = 1;
        } else {
            octet = 0;
        }

        int number = octet;
        if (!this.discriminator.isStarted()) {
            this.addError("Discriminator has not started successfully. Aborting");
            number = octet + 1;
        }

        AppenderFactory appenderFactory = this.appenderFactory;
        if (appenderFactory == null) {
            this.addError("AppenderFactory has not been set. Aborting");
            number++;
        } else {
            AppenderTracker appenderTracker = new AppenderTracker(super.context, appenderFactory);
            this.appenderTracker = appenderTracker;
            appenderTracker.setMaxComponents(this.maxAppenderCount);
            this.appenderTracker.setTimeout(this.timeout.getMilliseconds());
        }

        if (number == 0) {
            super.start();
        }
    }

    public void stop() {
        Iterator iterator = this.appenderTracker.allComponents().iterator();

        while (iterator.hasNext()) {
            ((Appender)iterator.next()).stop();
        }
    }
}
