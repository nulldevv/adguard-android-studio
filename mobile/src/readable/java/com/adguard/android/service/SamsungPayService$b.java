package com.adguard.android.service;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.content.ContextCompat;
import d4.a;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;
import x3.t;

/** SamsungPayService.kt */
@kotlin.Metadata(
    d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u0011*\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\t8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u00078\u0000X\u0081T\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u0018\u0010\u0004R\u0014\u0010\u0019\u001a\u00020\t8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u0019\u0010\u0015\u00a8\u0006\u001a"},
    d2 = {"Lcom/adguard/android/service/SamsungPayService$b;", "Ld4/a;", "Lcom/adguard/android/service/SamsungPayService;", "<init>", "()V", "Landroid/content/Context;", "context", "", "action", "", "interval", "", "r", "(Landroid/content/Context;Ljava/lang/String;J)Z", "Le7/E;", "p", "(Landroid/content/Context;)V", "Landroid/app/PendingIntent;", "q", "(Landroid/content/Context;Ljava/lang/String;)Landroid/app/PendingIntent;", "CHECK_SAMSUNG_PAY_DELAY", "J", "CHECK_SAMSUNG_PAY_FOREGROUND_STATE", "Ljava/lang/String;", "getCHECK_SAMSUNG_PAY_FOREGROUND_STATE$base_mobileRelease$annotations", "START_SERVICE_DELAY", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class SamsungPayService$b extends a {
    public SamsungPayService$b() {
        super(H.b(SamsungPayService.class));
    }

    public SamsungPayService$b(h value) {
        this();
    }

    public static final void l(SamsungPayService$b value, Context context) {
        value.p(context);
    }

    public static final String m(SamsungPayService$b value) {
        return value.a();
    }

    public static final C3.a n(SamsungPayService$b value) {
        return value.d();
    }

    public static final boolean o(SamsungPayService$b value, Context context, String text, long number) {
        return value.r(context, text, number);
    }

    public final void p(Context context) {
        AlarmManager alarmManager = (AlarmManager)ContextCompat.getSystemService(context, AlarmManager.class);
        if (alarmManager == null) {
            this.d().warn("Cannot get AlarmManager");
        } else {
            alarmManager.cancel(this.q(context, "Check Samsung Pay foreground state"));
            alarmManager.cancel(this.q(context, this.a()));
        }
    }

    public final PendingIntent q(Context context, String text) {
        PendingIntent service = PendingIntent.getService(context, 0, new Intent(context, SamsungPayService.class).setAction(text), t.a(0));
        p.f(service, "getService(...)");
        return service;
    }

    public final boolean r(Context context, String action, long interval) {
        C3.a value = this.d();
        StringBuilder builder = new StringBuilder();
        builder.append("Request 'set alarm about 'Samsung Pay is working' received, action=[");
        builder.append(action);
        builder.append("] interval=[");
        builder.append(interval);
        builder.append("]");
        value.debug(builder.toString());
        AlarmManager alarmManager = (AlarmManager)ContextCompat.getSystemService(context, AlarmManager.class);
        if (alarmManager == null) {
            SamsungPayService.m.d().warn("Cannot get AlarmManager");
            return false;
        } else {
            PendingIntent pendingIntent = this.q(context, action);
            alarmManager.setExactAndAllowWhileIdle(0, System.currentTimeMillis() + interval, pendingIntent);
            return true;
        }
    }
}
