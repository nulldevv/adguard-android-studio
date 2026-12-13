package io.sentry.android.core;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.IHub;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public final class TempSensorBreadcrumbsIntegration implements Integration, Closeable, SensorEventListener {

    /* JADX INFO: renamed from: e */
    public final Context f34426e;

    /* JADX INFO: renamed from: i */
    public IHub f34427i;

    /* JADX INFO: renamed from: j */
    public SentryAndroidOptions f34428j;

    /* JADX INFO: renamed from: k */
    public SensorManager f34429k;

    /* JADX INFO: renamed from: l */
    public boolean f34430l = false;

    /* JADX INFO: renamed from: m */
    public final Object f34431m = new Object();

    public TempSensorBreadcrumbsIntegration(Context context) {
        this.f34426e = (Context) Objects.m32754c(ContextUtils2.m30824a(context), "Context is required");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f34431m) {
            this.f34430l = true;
        }
        SensorManager sensorManager = this.f34429k;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
            this.f34429k = null;
            SentryAndroidOptions sentryAndroidOptions = this.f34428j;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().mo30037c(SentryLevel.DEBUG, "TempSensorBreadcrumbsIntegration removed.", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ void m30812i(SentryOptions sentryOptions) {
        synchronized (this.f34431m) {
            try {
                if (!this.f34430l) {
                    m30813n(sentryOptions);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m30813n(SentryOptions sentryOptions) {
        try {
            SensorManager sensorManager = (SensorManager) this.f34426e.getSystemService("sensor");
            this.f34429k = sensorManager;
            if (sensorManager != null) {
                Sensor defaultSensor = sensorManager.getDefaultSensor(13);
                if (defaultSensor != null) {
                    this.f34429k.registerListener(this, defaultSensor, 3);
                    sentryOptions.getLogger().mo30037c(SentryLevel.DEBUG, "TempSensorBreadcrumbsIntegration installed.", new Object[0]);
                    IntegrationUtils.m32738a("TempSensorBreadcrumbs");
                } else {
                    sentryOptions.getLogger().mo30037c(SentryLevel.INFO, "TYPE_AMBIENT_TEMPERATURE is not available.", new Object[0]);
                }
            } else {
                sentryOptions.getLogger().mo30037c(SentryLevel.INFO, "SENSOR_SERVICE is not available.", new Object[0]);
            }
        } catch (Throwable th) {
            sentryOptions.getLogger().mo30035a(SentryLevel.ERROR, th, "Failed to init. the SENSOR_SERVICE.", new Object[0]);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        if (fArr == null || fArr.length == 0 || fArr[0] == 0.0f || this.f34427i == null) {
            return;
        }
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.m31705q("system");
        breadcrumb.m31701m("device.event");
        breadcrumb.m31702n("action", "TYPE_AMBIENT_TEMPERATURE");
        breadcrumb.m31702n("accuracy", Integer.valueOf(sensorEvent.accuracy));
        breadcrumb.m31702n("timestamp", Long.valueOf(sensorEvent.timestamp));
        breadcrumb.m31703o(SentryLevel.INFO);
        breadcrumb.m31702n("degree", Float.valueOf(sensorEvent.values[0]));
        Hint hint = new Hint();
        hint.m30058k("android:sensorEvent", sensorEvent);
        this.f34427i.mo30204h(breadcrumb, hint);
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: v */
    public void mo30364v(IHub iHub, final SentryOptions sentryOptions) {
        this.f34427i = (IHub) Objects.m32754c(iHub, "Hub is required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) Objects.m32754c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f34428j = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().mo30037c(SentryLevel.DEBUG, "enableSystemEventsBreadcrumbs enabled: %s", Boolean.valueOf(this.f34428j.isEnableSystemEventBreadcrumbs()));
        if (this.f34428j.isEnableSystemEventBreadcrumbs()) {
            try {
                sentryOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.C0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f34301e.m30812i(sentryOptions);
                    }
                });
            } catch (Throwable th) {
                sentryOptions.getLogger().mo30036b(SentryLevel.DEBUG, "Failed to start TempSensorBreadcrumbsIntegration on executor thread.", th);
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }
}
