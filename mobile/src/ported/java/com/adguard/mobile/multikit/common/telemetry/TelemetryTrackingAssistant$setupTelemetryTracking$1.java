package com.adguard.mobile.multikit.common.telemetry;

/** TelemetryTrackingAssistant.kt */
public final class TelemetryTrackingAssistant$setupTelemetryTracking$1 implements androidx.lifecycle.DefaultLifecycleObserver {
    public final m3.e e;
    public final J3.k i;
    public final com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant j;

    public TelemetryTrackingAssistant$setupTelemetryTracking$1(m3.e item, J3.k item2, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant telemetryTrackingAssistant) {
        this.e = item;
        this.i = item2;
        this.j = telemetryTrackingAssistant;
    }

    public void onDestroy(androidx.lifecycle.LifecycleOwner owner) {
        kotlin.jvm.internal.p.g((Object) owner, "owner");
        m3.e item = this.e;
        J3.k item2 = this.i;
        if (item2 != null) {
            com.adguard.mobile.multikit.common.telemetry.a$b item3 = new com.adguard.mobile.multikit.common.telemetry.a$b(item2);
            Class type = com.adguard.mobile.multikit.common.telemetry.a$b.class;
            kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
            item.a((Object) kClass, (Object) item3);
            return;
        }
        com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant telemetryTrackingAssistant = this.j;
        J3.k item4 = telemetryTrackingAssistant.c();
        com.adguard.mobile.multikit.common.telemetry.a$b item5 = new com.adguard.mobile.multikit.common.telemetry.a$b(item4);
        Class type2 = com.adguard.mobile.multikit.common.telemetry.a$b.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        item.a((Object) kClass2, (Object) item5);
    }

    public void onResume(androidx.lifecycle.LifecycleOwner owner) {
        kotlin.jvm.internal.p.g((Object) owner, "owner");
        m3.e item = this.e;
        J3.k item2 = this.i;
        if (item2 != null) {
            com.adguard.mobile.multikit.common.telemetry.a$b item3 = new com.adguard.mobile.multikit.common.telemetry.a$b(item2);
            Class type = com.adguard.mobile.multikit.common.telemetry.a$b.class;
            kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
            item.a((Object) kClass, (Object) item3);
            return;
        }
        com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant telemetryTrackingAssistant = this.j;
        J3.k item4 = telemetryTrackingAssistant.c();
        com.adguard.mobile.multikit.common.telemetry.a$b item5 = new com.adguard.mobile.multikit.common.telemetry.a$b(item4);
        Class type2 = com.adguard.mobile.multikit.common.telemetry.a$b.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        item.a((Object) kClass2, (Object) item5);
    }
}
