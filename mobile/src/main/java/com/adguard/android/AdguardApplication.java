package com.adguard.android;

import C3.q;
import J3.t;
import L3.d;
import W3.f;
import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationExitInfo;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.work.Configuration;
import e7.E;
import java.util.List;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;
import m3.L;
import m3.N;
import m3.m;

public class AdguardApplication extends Application implements LifecycleEventObserver, d {
    public static final a Companion = new a(null);
    private static final C3.a LOG = new C3.a(q.a.b(H.b(AdguardApplication.class)));

    @Keep
    private static Context context;
    private final W3.e respawnConfigurator;
    private final L singleThread;
    private final com.adguard.mobile.multikit.common.telemetry.a telemetryAssistant;
    private final N threading;

    public static final class a {
        public a() {
        }

        public final Context a() {
            return AdguardApplication.context;
        }

        public a(h marker) {
            this();
        }
    }

    // Called on the application worker when the process moves to the background.
    public final class b extends r implements t7.a {
        public b() {
            super(0);
        }

        @Override
        public Object invoke() {
            reportBackgroundEvent();
            return E.a;
        }

        private void reportBackgroundEvent() {
            try {
                t events = (t) v3.d.a.f(H.b(t.class), null);
                String page = z.d.SentToBackground.getTitle();
                events.c(new J3.b(page, telemetryAssistant.c()));
            } catch (Throwable th) {
                AdguardApplication.LOG.error("Failed to process page view event for background state", th);
            }
        }
    }

    public AdguardApplication() {
        m executor = e.a.b();
        this.threading = executor;
        this.respawnConfigurator = new v1.d(this, executor, null, 4, null);
        this.telemetryAssistant = new com.adguard.mobile.multikit.common.telemetry.a();
        this.singleThread = executor.b("adguard-application");
    }

    public static final Context getContext() {
        return Companion.a();
    }

    @TargetApi(30)
    private final void logLastExitReason() {
        ActivityManager manager = (ActivityManager) ContextCompat.getSystemService(this, ActivityManager.class);
        List<ApplicationExitInfo> exits = manager == null ? null
                : manager.getHistoricalProcessExitReasons(getPackageName(), 0, 1);
        ApplicationExitInfo lastExit = exits == null || exits.isEmpty() ? null : exits.get(0);
        if (lastExit == null) {
            LOG.info("Failed to get information about an application process's last death");
            return;
        }
        LOG.info("Information about an application process's last death: " + lastExit);
    }

    public W3.e getRespawnConfigurator() {
        return this.respawnConfigurator;
    }

    public final N getThreading() {
        return this.threading;
    }

    @Override
    public Configuration getWorkManagerConfiguration() {
        return L3.d$b.e(this);
    }

    @Override
    public void onCreate() {
        context = this;
        super.onCreate();
        f.a.g(getRespawnConfigurator());
        this.telemetryAssistant.d();
        setTheme(R.style.AppTheme_Light);
        if (k3.a.a.g()) {
            logLastExitReason();
        }
        ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(this);
        LOG.info("AdGuard application created.");
    }

    @Override
    public void onStateChanged(LifecycleOwner source, Lifecycle$Event event) {
        p.g(source, "source");
        p.g(event, "event");
        if (event != Lifecycle$Event.ON_STOP) {
            return;
        }
        this.singleThread.d(new b());
    }
}
