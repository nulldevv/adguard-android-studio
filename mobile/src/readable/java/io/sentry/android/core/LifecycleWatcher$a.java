package io.sentry.android.core;

import java.util.TimerTask;

/** LifecycleWatcher.java */
public class LifecycleWatcher$a extends TimerTask {
    public final LifecycleWatcher e;

    public LifecycleWatcher$a(LifecycleWatcher lifecycleWatcher) {
        this.e = lifecycleWatcher;
    }

    public void run() {
        if (LifecycleWatcher.b(this.e)) {
            LifecycleWatcher.c(this.e).n();
        }

        LifecycleWatcher.c(this.e).v().getReplayController().stop();
    }
}
