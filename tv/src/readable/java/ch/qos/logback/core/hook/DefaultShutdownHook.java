package ch.qos.logback.core.hook;

import ch.qos.logback.core.util.Duration;

public class DefaultShutdownHook extends ShutdownHookBase {
    public static final Duration DEFAULT_DELAY = Duration.buildByMilliseconds(0.0);
    private Duration delay = DEFAULT_DELAY;

    public Duration getDelay() {
        return this.delay;
    }

    public void run() {
        if (this.delay.getMilliseconds() > 0L) {
            StringBuilder builder = new StringBuilder();
            builder.append("Sleeping for ");
            builder.append(this.delay);
            this.addInfo(builder.toString());

            try {
                Thread.sleep(this.delay.getMilliseconds());
            } catch (InterruptedException interruptedException) {
            }
        }

        super.stop();
    }

    public void setDelay(Duration delay) {
        this.delay = delay;
    }
}
