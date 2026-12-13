package com.adguard.mobile.multikit.common.telemetry;

import androidx.p516lifecycle.DefaultLifecycleObserver;
import androidx.p516lifecycle.LifecycleOwner;
import p111M2.EventRefPage;
import p402p2.Bus;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$setupTelemetryTracking$1, reason: use source file name */
/* JADX INFO: compiled from: TelemetryTrackingAssistant.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m19802d2 = {"com/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$setupTelemetryTracking$1", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Lm6/E;", "onResume", "(Landroidx/lifecycle/LifecycleOwner;)V", "onDestroy", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TelemetryTrackingAssistant implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Bus f10774e;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ EventRefPage f10775i;

    @Override // androidx.p516lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner owner) {
        Intrinsics.m19859f(owner, "owner");
        Bus bus = this.f10774e;
        EventRefPage eventRefPage = this.f10775i;
        eventRefPage.getClass();
        bus.mo23020b(Reflection.m19809b(TelemetryAssistant.TelemetryTrackingPage.class), new TelemetryAssistant.TelemetryTrackingPage(eventRefPage));
    }

    @Override // androidx.p516lifecycle.DefaultLifecycleObserver
    public void onResume(LifecycleOwner owner) {
        Intrinsics.m19859f(owner, "owner");
        Bus bus = this.f10774e;
        EventRefPage eventRefPage = this.f10775i;
        eventRefPage.getClass();
        bus.mo23020b(Reflection.m19809b(TelemetryAssistant.TelemetryTrackingPage.class), new TelemetryAssistant.TelemetryTrackingPage(eventRefPage));
    }
}
