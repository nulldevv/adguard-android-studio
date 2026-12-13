package io.sentry.android.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.IHub;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.internal.util.AndroidCurrentDateProvider;
import io.sentry.android.core.internal.util.Debouncer;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import io.sentry.util.StringUtils;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class SystemEventsBreadcrumbsIntegration implements Integration, Closeable {

    /* JADX INFO: renamed from: e */
    public final Context f14564e;

    /* JADX INFO: renamed from: i */
    public C5768a f14565i;

    /* JADX INFO: renamed from: j */
    public SentryAndroidOptions f14566j;

    /* JADX INFO: renamed from: k */
    public final List<String> f14567k;

    /* JADX INFO: renamed from: l */
    public boolean f14568l;

    /* JADX INFO: renamed from: m */
    public final Object f14569m;

    /* JADX INFO: renamed from: io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a */
    public static final class C5768a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        public final IHub f14570a;

        /* JADX INFO: renamed from: b */
        public final SentryAndroidOptions f14571b;

        /* JADX INFO: renamed from: c */
        public final Debouncer f14572c = new Debouncer(AndroidCurrentDateProvider.m16810b(), 60000, 0);

        public C5768a(IHub iHub, SentryAndroidOptions sentryAndroidOptions) {
            this.f14570a = iHub;
            this.f14571b = sentryAndroidOptions;
        }

        /* JADX INFO: renamed from: b */
        public final Breadcrumb m16623b(long j9, Intent intent, String str, boolean z9) {
            Breadcrumb breadcrumb = new Breadcrumb(j9);
            breadcrumb.m17525q("system");
            breadcrumb.m17521m("device.event");
            String strM18600e = StringUtils.m18600e(str);
            if (strM18600e != null) {
                breadcrumb.m17522n("action", strM18600e);
            }
            if (z9) {
                Float fM16683c = DeviceInfoUtil.m16683c(intent, this.f14571b);
                if (fM16683c != null) {
                    breadcrumb.m17522n("level", fM16683c);
                }
                Boolean boolM16685r = DeviceInfoUtil.m16685r(intent, this.f14571b);
                if (boolM16685r != null) {
                    breadcrumb.m17522n("charging", boolM16685r);
                }
            } else {
                Bundle extras = intent.getExtras();
                HashMap map = new HashMap();
                if (extras != null && !extras.isEmpty()) {
                    for (String str2 : extras.keySet()) {
                        try {
                            Object obj = extras.get(str2);
                            if (obj != null) {
                                map.put(str2, obj.toString());
                            }
                        } catch (Throwable th) {
                            this.f14571b.getLogger().mo15855a(SentryLevel.ERROR, th, "%s key of the %s action threw an error.", str2, str);
                        }
                    }
                    breadcrumb.m17522n("extras", map);
                }
            }
            breadcrumb.m17523o(SentryLevel.INFO);
            return breadcrumb;
        }

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ void m16624c(long j9, Intent intent, String str, boolean z9) {
            Breadcrumb breadcrumbM16623b = m16623b(j9, intent, str, z9);
            Hint hint = new Hint();
            hint.m15878k("android:intent", intent);
            this.f14570a.mo16024h(breadcrumbM16623b, hint);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            final String action = intent.getAction();
            final boolean zEquals = "android.intent.action.BATTERY_CHANGED".equals(action);
            if (zEquals && this.f14572c.m16821a()) {
                return;
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                this.f14571b.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.B0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14444e.m16624c(jCurrentTimeMillis, intent, action, zEquals);
                    }
                });
            } catch (Throwable th) {
                this.f14571b.getLogger().mo15855a(SentryLevel.ERROR, th, "Failed to submit system event breadcrumb action.", new Object[0]);
            }
        }
    }

    public SystemEventsBreadcrumbsIntegration(Context context) {
        this(context, m16619i());
    }

    /* JADX INFO: renamed from: i */
    public static List<String> m16619i() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.appwidget.action.APPWIDGET_DELETED");
        arrayList.add("android.appwidget.action.APPWIDGET_DISABLED");
        arrayList.add("android.appwidget.action.APPWIDGET_ENABLED");
        arrayList.add("android.appwidget.action.APPWIDGET_HOST_RESTORED");
        arrayList.add("android.appwidget.action.APPWIDGET_RESTORED");
        arrayList.add("android.appwidget.action.APPWIDGET_UPDATE");
        arrayList.add("android.appwidget.action.APPWIDGET_UPDATE_OPTIONS");
        arrayList.add("android.intent.action.ACTION_POWER_CONNECTED");
        arrayList.add("android.intent.action.ACTION_POWER_DISCONNECTED");
        arrayList.add("android.intent.action.ACTION_SHUTDOWN");
        arrayList.add("android.intent.action.AIRPLANE_MODE");
        arrayList.add("android.intent.action.BATTERY_LOW");
        arrayList.add("android.intent.action.BATTERY_OKAY");
        arrayList.add("android.intent.action.BATTERY_CHANGED");
        arrayList.add("android.intent.action.BOOT_COMPLETED");
        arrayList.add("android.intent.action.CAMERA_BUTTON");
        arrayList.add("android.intent.action.CONFIGURATION_CHANGED");
        arrayList.add("android.intent.action.CONTENT_CHANGED");
        arrayList.add("android.intent.action.DATE_CHANGED");
        arrayList.add("android.intent.action.DEVICE_STORAGE_LOW");
        arrayList.add("android.intent.action.DEVICE_STORAGE_OK");
        arrayList.add("android.intent.action.DOCK_EVENT");
        arrayList.add("android.intent.action.DREAMING_STARTED");
        arrayList.add("android.intent.action.DREAMING_STOPPED");
        arrayList.add("android.intent.action.INPUT_METHOD_CHANGED");
        arrayList.add("android.intent.action.LOCALE_CHANGED");
        arrayList.add("android.intent.action.REBOOT");
        arrayList.add("android.intent.action.SCREEN_OFF");
        arrayList.add("android.intent.action.SCREEN_ON");
        arrayList.add("android.intent.action.TIMEZONE_CHANGED");
        arrayList.add("android.intent.action.TIME_SET");
        arrayList.add("android.os.action.DEVICE_IDLE_MODE_CHANGED");
        arrayList.add("android.os.action.POWER_SAVE_MODE_CHANGED");
        arrayList.add("android.intent.action.APP_ERROR");
        arrayList.add("android.intent.action.BUG_REPORT");
        arrayList.add("android.intent.action.MEDIA_BAD_REMOVAL");
        arrayList.add("android.intent.action.MEDIA_MOUNTED");
        arrayList.add("android.intent.action.MEDIA_UNMOUNTABLE");
        arrayList.add("android.intent.action.MEDIA_UNMOUNTED");
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public /* synthetic */ void m16620m(IHub iHub, SentryOptions sentryOptions) {
        synchronized (this.f14569m) {
            try {
                if (!this.f14568l) {
                    m16621o(iHub, (SentryAndroidOptions) sentryOptions);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f14569m) {
            this.f14568l = true;
        }
        C5768a c5768a = this.f14565i;
        if (c5768a != null) {
            this.f14564e.unregisterReceiver(c5768a);
            this.f14565i = null;
            SentryAndroidOptions sentryAndroidOptions = this.f14566j;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().mo15857c(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration remove.", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m16621o(IHub iHub, SentryAndroidOptions sentryAndroidOptions) {
        this.f14565i = new C5768a(iHub, sentryAndroidOptions);
        IntentFilter intentFilter = new IntentFilter();
        Iterator<String> it = this.f14567k.iterator();
        while (it.hasNext()) {
            intentFilter.addAction(it.next());
        }
        try {
            ContextUtils2.m16658o(this.f14564e, sentryAndroidOptions, this.f14565i, intentFilter);
            sentryAndroidOptions.getLogger().mo15857c(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration installed.", new Object[0]);
            IntegrationUtils.m18558a("SystemEventsBreadcrumbs");
        } catch (Throwable th) {
            sentryAndroidOptions.setEnableSystemEventBreadcrumbs(false);
            sentryAndroidOptions.getLogger().mo15856b(SentryLevel.ERROR, "Failed to initialize SystemEventsBreadcrumbsIntegration.", th);
        }
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: u */
    public void mo16184u(final IHub iHub, final SentryOptions sentryOptions) {
        Objects.m18574c(iHub, "Hub is required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) Objects.m18574c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f14566j = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().mo15857c(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f14566j.isEnableSystemEventBreadcrumbs()));
        if (this.f14566j.isEnableSystemEventBreadcrumbs()) {
            try {
                sentryOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.A0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14368e.m16620m(iHub, sentryOptions);
                    }
                });
            } catch (Throwable th) {
                sentryOptions.getLogger().mo15856b(SentryLevel.DEBUG, "Failed to start SystemEventsBreadcrumbsIntegration on executor thread.", th);
            }
        }
    }

    public SystemEventsBreadcrumbsIntegration(Context context, List<String> list) {
        this.f14568l = false;
        this.f14569m = new Object();
        this.f14564e = (Context) Objects.m18574c(ContextUtils2.m16644a(context), "Context is required");
        this.f14567k = (List) Objects.m18574c(list, "Actions list is required");
    }
}
