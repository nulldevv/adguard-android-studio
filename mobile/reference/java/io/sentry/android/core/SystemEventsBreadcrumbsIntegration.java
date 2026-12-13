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

/* JADX INFO: loaded from: classes3.dex */
public final class SystemEventsBreadcrumbsIntegration implements Integration, Closeable {

    /* JADX INFO: renamed from: e */
    public final Context f34416e;

    /* JADX INFO: renamed from: i */
    public C8683a f34417i;

    /* JADX INFO: renamed from: j */
    public SentryAndroidOptions f34418j;

    /* JADX INFO: renamed from: k */
    public final List<String> f34419k;

    /* JADX INFO: renamed from: l */
    public boolean f34420l;

    /* JADX INFO: renamed from: m */
    public final Object f34421m;

    /* JADX INFO: renamed from: io.sentry.android.core.SystemEventsBreadcrumbsIntegration$a */
    public static final class C8683a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        public final IHub f34422a;

        /* JADX INFO: renamed from: b */
        public final SentryAndroidOptions f34423b;

        /* JADX INFO: renamed from: c */
        public final Debouncer f34424c = new Debouncer(AndroidCurrentDateProvider.m30990b(), 60000, 0);

        public C8683a(IHub iHub, SentryAndroidOptions sentryAndroidOptions) {
            this.f34422a = iHub;
            this.f34423b = sentryAndroidOptions;
        }

        /* JADX INFO: renamed from: b */
        public final Breadcrumb m30803b(long j10, Intent intent, String str, boolean z9) {
            Breadcrumb breadcrumb = new Breadcrumb(j10);
            breadcrumb.m31705q("system");
            breadcrumb.m31701m("device.event");
            String strM32780e = StringUtils.m32780e(str);
            if (strM32780e != null) {
                breadcrumb.m31702n("action", strM32780e);
            }
            if (z9) {
                Float fM30863c = DeviceInfoUtil.m30863c(intent, this.f34423b);
                if (fM30863c != null) {
                    breadcrumb.m31702n("level", fM30863c);
                }
                Boolean boolM30865r = DeviceInfoUtil.m30865r(intent, this.f34423b);
                if (boolM30865r != null) {
                    breadcrumb.m31702n("charging", boolM30865r);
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
                            this.f34423b.getLogger().mo30035a(SentryLevel.ERROR, th, "%s key of the %s action threw an error.", str2, str);
                        }
                    }
                    breadcrumb.m31702n("extras", map);
                }
            }
            breadcrumb.m31703o(SentryLevel.INFO);
            return breadcrumb;
        }

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ void m30804c(long j10, Intent intent, String str, boolean z9) {
            Breadcrumb breadcrumbM30803b = m30803b(j10, intent, str, z9);
            Hint hint = new Hint();
            hint.m30058k("android:intent", intent);
            this.f34422a.mo30204h(breadcrumbM30803b, hint);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            final String action = intent.getAction();
            final boolean zEquals = "android.intent.action.BATTERY_CHANGED".equals(action);
            if (zEquals && this.f34424c.m31001a()) {
                return;
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                this.f34423b.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.B0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f34296e.m30804c(jCurrentTimeMillis, intent, action, zEquals);
                    }
                });
            } catch (Throwable th) {
                this.f34423b.getLogger().mo30035a(SentryLevel.ERROR, th, "Failed to submit system event breadcrumb action.", new Object[0]);
            }
        }
    }

    public SystemEventsBreadcrumbsIntegration(Context context) {
        this(context, m30799i());
    }

    /* JADX INFO: renamed from: i */
    public static List<String> m30799i() {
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
    /* JADX INFO: renamed from: n */
    public /* synthetic */ void m30800n(IHub iHub, SentryOptions sentryOptions) {
        synchronized (this.f34421m) {
            try {
                if (!this.f34420l) {
                    m30801p(iHub, (SentryAndroidOptions) sentryOptions);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f34421m) {
            this.f34420l = true;
        }
        C8683a c8683a = this.f34417i;
        if (c8683a != null) {
            this.f34416e.unregisterReceiver(c8683a);
            this.f34417i = null;
            SentryAndroidOptions sentryAndroidOptions = this.f34418j;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().mo30037c(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration remove.", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m30801p(IHub iHub, SentryAndroidOptions sentryAndroidOptions) {
        this.f34417i = new C8683a(iHub, sentryAndroidOptions);
        IntentFilter intentFilter = new IntentFilter();
        Iterator<String> it = this.f34419k.iterator();
        while (it.hasNext()) {
            intentFilter.addAction(it.next());
        }
        try {
            ContextUtils2.m30838o(this.f34416e, sentryAndroidOptions, this.f34417i, intentFilter);
            sentryAndroidOptions.getLogger().mo30037c(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration installed.", new Object[0]);
            IntegrationUtils.m32738a("SystemEventsBreadcrumbs");
        } catch (Throwable th) {
            sentryAndroidOptions.setEnableSystemEventBreadcrumbs(false);
            sentryAndroidOptions.getLogger().mo30036b(SentryLevel.ERROR, "Failed to initialize SystemEventsBreadcrumbsIntegration.", th);
        }
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: v */
    public void mo30364v(final IHub iHub, final SentryOptions sentryOptions) {
        Objects.m32754c(iHub, "Hub is required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) Objects.m32754c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f34418j = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().mo30037c(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f34418j.isEnableSystemEventBreadcrumbs()));
        if (this.f34418j.isEnableSystemEventBreadcrumbs()) {
            try {
                sentryOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.A0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f34220e.m30800n(iHub, sentryOptions);
                    }
                });
            } catch (Throwable th) {
                sentryOptions.getLogger().mo30036b(SentryLevel.DEBUG, "Failed to start SystemEventsBreadcrumbsIntegration on executor thread.", th);
            }
        }
    }

    public SystemEventsBreadcrumbsIntegration(Context context, List<String> list) {
        this.f34420l = false;
        this.f34421m = new Object();
        this.f34416e = (Context) Objects.m32754c(ContextUtils2.m30824a(context), "Context is required");
        this.f34419k = (List) Objects.m32754c(list, "Actions list is required");
    }
}
