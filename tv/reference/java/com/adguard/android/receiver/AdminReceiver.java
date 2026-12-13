package com.adguard.android.receiver;

import android.app.admin.DeviceAdminReceiver;
import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import p289e.C5315j;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AdminReceiver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\n¨\u0006\u0010"}, m19802d2 = {"Lcom/adguard/android/receiver/AdminReceiver;", "Landroid/app/admin/DeviceAdminReceiver;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "Lm6/E;", "onEnabled", "(Landroid/content/Context;Landroid/content/Intent;)V", "", "onDisableRequested", "(Landroid/content/Context;Landroid/content/Intent;)Ljava/lang/CharSequence;", "onDisabled", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AdminReceiver extends DeviceAdminReceiver {

    /* JADX INFO: renamed from: b */
    public static final AsyncLoggerDecorator f9362b = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(AdminReceiver.class)));

    @Override // android.app.admin.DeviceAdminReceiver
    public CharSequence onDisableRequested(Context context, Intent intent) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(intent, "intent");
        f9362b.info("onDisableRequested: user wants to disable app as device admin.");
        return context.getString(C5315j.f12661a);
    }

    @Override // android.app.admin.DeviceAdminReceiver
    public void onDisabled(Context context, Intent intent) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(intent, "intent");
        f9362b.info("onDisabled: user disabled app as device admin.");
        super.onDisabled(context, intent);
    }

    @Override // android.app.admin.DeviceAdminReceiver
    public void onEnabled(Context context, Intent intent) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(intent, "intent");
        super.onEnabled(context, intent);
        f9362b.info("onEnabled: user enabled app as device admin.");
    }
}
