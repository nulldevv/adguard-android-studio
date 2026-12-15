package com.adguard.android.service;

import android.content.Context;
import com.adguard.android.service.WatchdogService$c;
import d4.a;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** WatchdogService.kt */
@kotlin.Metadata(
    d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\b\b\u0010\tJ/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0001\u00a2\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128\u0000X\u0081T\u00a2\u0006\f\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0015\u0010\u0004\u00a8\u0006\u0016"},
    d2 = {"Lcom/adguard/android/service/WatchdogService$b;", "Ld4/a;", "Lcom/adguard/android/service/WatchdogService;", "<init>", "()V", "Landroid/content/Context;", "context", "Le7/E;", "k", "(Landroid/content/Context;)V", "", "isProcessRestarted", "watchdogEnabled", "isProtectionStoppedOrPaused", "wasProtectionEnabled", "Lcom/adguard/android/service/WatchdogService$c;", "o", "(ZZZZ)Lcom/adguard/android/service/WatchdogService$c;", "", "ACTION_CHECK_ALIVE", "Ljava/lang/String;", "getACTION_CHECK_ALIVE$base_mobileRelease$annotations", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class WatchdogService$b extends a {
    public WatchdogService$b() {
        super(H.b(WatchdogService.class));
    }

    public WatchdogService$b(h value) {
        this();
    }

    public static final String l(WatchdogService$b value) {
        return value.a();
    }

    public static final String m(WatchdogService$b value) {
        return value.b();
    }

    public static final C3.a n(WatchdogService$b value) {
        return value.d();
    }

    public void k(Context context) {
        p.g(context, "context");
        this.g(context, this.b());
    }

    public final WatchdogService$c o(boolean isProcessRestarted, boolean watchdogEnabled, boolean isProtectionStoppedOrPaused, boolean wasProtectionEnabled) {
        WatchdogService$c value;
        if (!isProcessRestarted && watchdogEnabled && !isProtectionStoppedOrPaused) {
            value = WatchdogService$c.ResetAlarm;
        } else if (!isProcessRestarted) {
            value = WatchdogService$c.StopWatch;
        } else if (watchdogEnabled && wasProtectionEnabled) {
            value = WatchdogService$c.RestoreProtection;
        } else {
            value = WatchdogService$c.DoNotRestore;
        }

        return value;
    }
}
