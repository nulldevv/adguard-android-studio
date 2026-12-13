package com.adguard.android;

import F2.q;
import M2.s;
import O2.d;
import Z2.f;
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
import java.util.List;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;
import m6.E;
import p2.K;
import p2.M;
import p2.l;

public class AdguardApplication extends Application implements LifecycleEventObserver, d {
    public static final a Companion = new a(null);
    private static final F2.a LOG = new F2.a(q.a.b(G.b(AdguardApplication.class)));

    @Keep
    private static Context context;
    private final Z2.e respawnConfigurator;
    private final K singleThread;
    private final com.adguard.mobile.multikit.common.telemetry.a telemetryAssistant;
    private final M threading;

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
    public final class b extends r implements B6.a {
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
                s events = (s) y2.d.a.f(G.b(s.class), null);
                String page = x.d.SentToBackground.getTitle();
                events.b(new M2.b(page, telemetryAssistant.c()));
            } catch (Throwable th) {
                AdguardApplication.LOG.error("Failed to process page view event for background state", th);
            }
        }
    }

    public AdguardApplication() {
        l executor = e.a.b();
        this.threading = executor;
        this.respawnConfigurator = new m1.d(this, executor, null, 4, null);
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

    public Z2.e getRespawnConfigurator() {
        return this.respawnConfigurator;
    }

    public final M getThreading() {
        return this.threading;
    }

    @Override
    public Configuration getWorkManagerConfiguration() {
        return O2.d$b.e(this);
    }

    @Override
    public void onCreate() {
        context = this;
        super.onCreate();
        f.a.g(getRespawnConfigurator());
        this.telemetryAssistant.d();
        setTheme(R.style.AppTheme_Light);
        if (n2.a.a.g()) {
            logLastExitReason();
        }
        ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(this);
        LOG.info("AdGuard application created.");
    }

    @Override
    public void onStateChanged(LifecycleOwner source, Lifecycle$Event event) {
        p.f(source, "source");
        p.f(event, "event");
        if (event != Lifecycle$Event.ON_STOP) {
            return;
        }
        this.singleThread.a(new b());
    }
}
