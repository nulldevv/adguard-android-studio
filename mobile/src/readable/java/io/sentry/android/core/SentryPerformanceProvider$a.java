package io.sentry.android.core;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import io.sentry.A0;
import io.sentry.android.core.internal.util.k;
import io.sentry.android.core.performance.a;
import io.sentry.android.core.performance.b;
import io.sentry.android.core.performance.e;
import io.sentry.android.core.performance.f;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/** SentryPerformanceProvider.java */
public class SentryPerformanceProvider$a extends a {
    public final WeakHashMap e;
    public final e i;
    public final AtomicBoolean j;
    public final SentryPerformanceProvider k;

    public SentryPerformanceProvider$a(SentryPerformanceProvider sentryPerformanceProvider, e value, AtomicBoolean atomicBoolean) {
        this.k = sentryPerformanceProvider;
        this.i = value;
        this.j = atomicBoolean;
        this.e = new WeakHashMap();
    }

    public static void a(SentryPerformanceProvider$a value, AtomicBoolean atomicBoolean) {
        value.b(atomicBoolean);
    }

    public final void b(AtomicBoolean atomicBoolean) {
        if (atomicBoolean.compareAndSet(false, true)) {
            this.k.c();
        }
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (this.i.j() == io.sentry.android.core.performance.e$a.UNKNOWN) {
            e value = this.i;
            io.sentry.android.core.performance.e$a value2;
            if (bundle == null) {
                value2 = io.sentry.android.core.performance.e$a.COLD;
            } else {
                value2 = io.sentry.android.core.performance.e$a.WARM;
            }

            value.u(value2);
        }
    }

    public void onActivityDestroyed(Activity activity) {
        this.e.remove(activity);
    }

    public void onActivityPostCreated(Activity activity, Bundle bundle) {
        if (!this.i.h().r()) {
            b value = (b)this.e.get(activity);
            if (value != null) {
                value.d().w();
                f value2 = value.d();
                StringBuilder builder = new StringBuilder();
                builder.append(activity.getClass().getName());
                builder.append(".onCreate");
                value2.s(builder.toString());
            }
        }
    }

    public void onActivityPostStarted(Activity activity) {
        b value = (b)this.e.remove(activity);
        if (!this.i.h().r()) {
            if (value != null) {
                value.e().w();
                f value2 = value.e();
                StringBuilder builder = new StringBuilder();
                builder.append(activity.getClass().getName());
                builder.append(".onStart");
                value2.s(builder.toString());
                this.i.c(value);
            }
        }
    }

    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        long number = SystemClock.uptimeMillis();
        if (!this.i.h().r()) {
            b value = new b();
            value.d().u(number);
            this.e.put(activity, value);
        }
    }

    public void onActivityPreStarted(Activity activity) {
        long number = SystemClock.uptimeMillis();
        if (!this.i.h().r()) {
            b value = (b)this.e.get(activity);
            if (value != null) {
                value.e().u(number);
            }
        }
    }

    public void onActivityStarted(Activity activity) {
        if (!this.j.get()) {
            io.sentry.android.core.internal.util.k.f(activity, new x0(this, this.j), new T(A0.e()));
        }
    }
}
