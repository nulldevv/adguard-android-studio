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

/* JADX INFO: loaded from: classes2.dex */
public final class TempSensorBreadcrumbsIntegration implements Integration, Closeable, SensorEventListener {

    /* JADX INFO: renamed from: e */
    public final Context f14574e;

    /* JADX INFO: renamed from: i */
    public IHub f14575i;

    /* JADX INFO: renamed from: j */
    public SentryAndroidOptions f14576j;

    /* JADX INFO: renamed from: k */
    public SensorManager f14577k;

    /* JADX INFO: renamed from: l */
    public boolean f14578l = false;

    /* JADX INFO: renamed from: m */
    public final Object f14579m = new Object();

    public TempSensorBreadcrumbsIntegration(Context context) {
        this.f14574e = (Context) Objects.m18574c(ContextUtils2.m16644a(context), "Context is required");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f14579m) {
            this.f14578l = true;
        }
        SensorManager sensorManager = this.f14577k;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
            this.f14577k = null;
            SentryAndroidOptions sentryAndroidOptions = this.f14576j;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().mo15857c(SentryLevel.DEBUG, "TempSensorBreadcrumbsIntegration removed.", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ void m16632i(SentryOptions sentryOptions) {
        synchronized (this.f14579m) {
            try {
                if (!this.f14578l) {
                    m16633m(sentryOptions);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m16633m(SentryOptions sentryOptions) {
        try {
            SensorManager sensorManager = (SensorManager) this.f14574e.getSystemService("sensor");
            this.f14577k = sensorManager;
            if (sensorManager != null) {
                Sensor defaultSensor = sensorManager.getDefaultSensor(13);
                if (defaultSensor != null) {
                    this.f14577k.registerListener(this, defaultSensor, 3);
                    sentryOptions.getLogger().mo15857c(SentryLevel.DEBUG, "TempSensorBreadcrumbsIntegration installed.", new Object[0]);
                    IntegrationUtils.m18558a("TempSensorBreadcrumbs");
                } else {
                    sentryOptions.getLogger().mo15857c(SentryLevel.INFO, "TYPE_AMBIENT_TEMPERATURE is not available.", new Object[0]);
                }
            } else {
                sentryOptions.getLogger().mo15857c(SentryLevel.INFO, "SENSOR_SERVICE is not available.", new Object[0]);
            }
        } catch (Throwable th) {
            sentryOptions.getLogger().mo15855a(SentryLevel.ERROR, th, "Failed to init. the SENSOR_SERVICE.", new Object[0]);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        if (fArr == null || fArr.length == 0 || fArr[0] == 0.0f || this.f14575i == null) {
            return;
        }
        Breadcrumb breadcrumb = new Breadcrumb();
        breadcrumb.m17525q("system");
        breadcrumb.m17521m("device.event");
        breadcrumb.m17522n("action", "TYPE_AMBIENT_TEMPERATURE");
        breadcrumb.m17522n("accuracy", Integer.valueOf(sensorEvent.accuracy));
        breadcrumb.m17522n("timestamp", Long.valueOf(sensorEvent.timestamp));
        breadcrumb.m17523o(SentryLevel.INFO);
        breadcrumb.m17522n("degree", Float.valueOf(sensorEvent.values[0]));
        Hint hint = new Hint();
        hint.m15878k("android:sensorEvent", sensorEvent);
        this.f14575i.mo16024h(breadcrumb, hint);
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: u */
    public void mo16184u(IHub iHub, final SentryOptions sentryOptions) {
        this.f14575i = (IHub) Objects.m18574c(iHub, "Hub is required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) Objects.m18574c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f14576j = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().mo15857c(SentryLevel.DEBUG, "enableSystemEventsBreadcrumbs enabled: %s", Boolean.valueOf(this.f14576j.isEnableSystemEventBreadcrumbs()));
        if (this.f14576j.isEnableSystemEventBreadcrumbs()) {
            try {
                sentryOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.C0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14449e.m16632i(sentryOptions);
                    }
                });
            } catch (Throwable th) {
                sentryOptions.getLogger().mo15856b(SentryLevel.DEBUG, "Failed to start TempSensorBreadcrumbsIntegration on executor thread.", th);
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i9) {
    }
}
