package ch.qos.logback.classic.net;

import ch.qos.logback.core.spi.ContextAwareBase;
import ch.qos.logback.core.spi.LifeCycle;

public abstract class ReceiverBase extends ContextAwareBase implements LifeCycle {
    private boolean started;

    public abstract Runnable getRunnableTask();

    public final boolean isStarted() {
        return this.started;
    }

    public abstract void onStop();

    public abstract boolean shouldStart();

    public final void start() {
        if (!this.isStarted()) {
            if (this.getContext() != null) {
                if (this.shouldStart()) {
                    this.getContext().getScheduledExecutorService().execute(this.getRunnableTask());
                    this.started = true;
                }
            } else {
                throw new IllegalStateException("context not set");
            }
        }
    }

    public final void stop() {
        if (this.isStarted()) {
            try {
                this.onStop();
            } catch (RuntimeException runtimeException) {
                StringBuilder builder = new StringBuilder();
                builder.append("on stop: ");
                builder.append(runtimeException);
                this.addError(builder.toString(), runtimeException);
            }

            this.started = false;
        }
    }
}
