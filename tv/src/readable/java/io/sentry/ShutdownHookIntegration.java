package io.sentry;

import io.sentry.util.k;
import io.sentry.util.p;
import java.io.Closeable;

public final class ShutdownHookIntegration implements f0, Closeable {
    public final Runtime e;
    public Thread i;

    public ShutdownHookIntegration() {
        this(Runtime.getRuntime());
    }

    public ShutdownHookIntegration(Runtime runtime) {
        this.e = (Runtime)p.c(runtime, "Runtime is required");
    }

    public static void J(O value, q2 value2) {
        value.g(value2.getFlushTimeoutMillis());
    }

    public static void f(ShutdownHookIntegration shutdownHookIntegration, q2 value) {
        shutdownHookIntegration.N(value);
    }

    public static void i(ShutdownHookIntegration shutdownHookIntegration) {
        shutdownHookIntegration.B();
    }

    public static void m(O value, q2 value2) {
        J(value, value2);
    }

    public final void B() {
        this.e.removeShutdownHook(this.i);
    }

    public final void N(q2 value) {
        this.e.addShutdownHook(this.i);
        value.getLogger().c(h2.DEBUG, "ShutdownHookIntegration installed.", new Object[0]);
        k.a("ShutdownHook");
    }

    public void close() {
        if (this.i != null) {
            this.o(new G2(this));
        }
    }

    public final void o(Runnable runnable) {
        try {
            runnable.run();
        } catch (IllegalStateException illegalStateException) {
            String message = illegalStateException.getMessage();
            if (message == null || !message.equals("Shutdown in progress") && !message.equals("VM already shutting down")) {
                throw illegalStateException;
            }
        }
    }

    public void u(O value, q2 value2) {
        p.c(value, "Hub is required");
        p.c(value2, "SentryOptions is required");
        if (value2.isEnableShutdownHook()) {
            this.i = new Thread(new H2(value, value2));
            this.o(new I2(this, value2));
        } else {
            value2.getLogger().c(h2.INFO, "enableShutdownHook is disabled.", new Object[0]);
        }
    }
}
