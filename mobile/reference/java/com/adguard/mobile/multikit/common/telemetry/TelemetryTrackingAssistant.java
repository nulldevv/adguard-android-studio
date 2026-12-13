package com.adguard.mobile.multikit.common.telemetry;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.p562lifecycle.DefaultLifecycleObserver;
import androidx.p562lifecycle.LifecycleOwner;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p094J3.EventRefPage;
import p126M5.TelemetryViewModel;
import p407m3.Bus;
import p528x3.BundleExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TelemetryTrackingAssistant.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\u000fJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u0007*\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ'\u0010\r\u001a\u00020\u0007*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;", "", "LJ3/k;", "c", "()LJ3/k;", "LM5/a;", "customRefererPage", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "(LM5/a;LJ3/k;)V", "Landroidx/lifecycle/LifecycleOwner;", "Lm3/e;", "bus", "b", "(Landroidx/lifecycle/LifecycleOwner;Lm3/e;LJ3/k;)V", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface TelemetryTrackingAssistant {

    /* JADX INFO: compiled from: TelemetryTrackingAssistant.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static EventRefPage m23790a(TelemetryTrackingAssistant telemetryTrackingAssistant) {
            return TelemetryAssistant.a.f25099e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static void m23791b(TelemetryTrackingAssistant telemetryTrackingAssistant, TelemetryViewModel receiver, EventRefPage eventRefPage) {
            Bundle extras;
            Intent intent;
            Bundle extras2;
            EventRefPage eventRefPageM39800f;
            Intrinsics3.m34267g(receiver, "$receiver");
            EventRefPage eventRefPageM39800f2 = null;
            if (telemetryTrackingAssistant instanceof Fragment) {
                Fragment fragment = (Fragment) telemetryTrackingAssistant;
                Bundle arguments = fragment.getArguments();
                if (arguments == null || (eventRefPageM39800f = BundleExtensions.m39800f(arguments)) == null) {
                    FragmentActivity activity = fragment.getActivity();
                    if (activity != null && (intent = activity.getIntent()) != null && (extras2 = intent.getExtras()) != null) {
                        eventRefPageM39800f2 = BundleExtensions.m39800f(extras2);
                    }
                } else {
                    eventRefPageM39800f2 = eventRefPageM39800f;
                }
            } else {
                if (!(telemetryTrackingAssistant instanceof Activity)) {
                    C6802a.LOG.error("TelemetryTrackingAssistant should be implemented by Activity or Fragment");
                    return;
                }
                Intent intent2 = ((Activity) telemetryTrackingAssistant).getIntent();
                if (intent2 != null && (extras = intent2.getExtras()) != null) {
                    eventRefPageM39800f2 = BundleExtensions.m39800f(extras);
                }
            }
            if (eventRefPage == null) {
                eventRefPage = telemetryTrackingAssistant.mo9433c();
            }
            receiver.m7881b(eventRefPage, eventRefPageM39800f2);
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m23792c(TelemetryTrackingAssistant telemetryTrackingAssistant, TelemetryViewModel telemetryViewModel, EventRefPage eventRefPage, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendPageViewAsync");
            }
            if ((i10 & 1) != 0) {
                eventRefPage = null;
            }
            telemetryTrackingAssistant.mo9434i(telemetryViewModel, eventRefPage);
        }

        /* JADX INFO: renamed from: d */
        public static void m23793d(final TelemetryTrackingAssistant telemetryTrackingAssistant, LifecycleOwner receiver, final Bus bus, final EventRefPage eventRefPage) {
            Intrinsics3.m34267g(receiver, "$receiver");
            Intrinsics3.m34267g(bus, "bus");
            receiver.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$setupTelemetryTracking$1
                @Override // androidx.p562lifecycle.DefaultLifecycleObserver
                public void onDestroy(LifecycleOwner owner) {
                    Intrinsics3.m34267g(owner, "owner");
                    Bus bus2 = bus;
                    EventRefPage eventRefPageMo9433c = eventRefPage;
                    if (eventRefPageMo9433c == null) {
                        eventRefPageMo9433c = telemetryTrackingAssistant.mo9433c();
                    }
                    bus2.mo35001a(Reflection.m34216b(TelemetryAssistant.TelemetryTrackingPage.class), new TelemetryAssistant.TelemetryTrackingPage(eventRefPageMo9433c));
                }

                @Override // androidx.p562lifecycle.DefaultLifecycleObserver
                public void onResume(LifecycleOwner owner) {
                    Intrinsics3.m34267g(owner, "owner");
                    Bus bus2 = bus;
                    EventRefPage eventRefPageMo9433c = eventRefPage;
                    if (eventRefPageMo9433c == null) {
                        eventRefPageMo9433c = telemetryTrackingAssistant.mo9433c();
                    }
                    bus2.mo35001a(Reflection.m34216b(TelemetryAssistant.TelemetryTrackingPage.class), new TelemetryAssistant.TelemetryTrackingPage(eventRefPageMo9433c));
                }
            });
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ void m23794e(TelemetryTrackingAssistant telemetryTrackingAssistant, LifecycleOwner lifecycleOwner, Bus bus, EventRefPage eventRefPage, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupTelemetryTracking");
            }
            if ((i10 & 2) != 0) {
                eventRefPage = null;
            }
            telemetryTrackingAssistant.mo9432b(lifecycleOwner, bus, eventRefPage);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$a */
    /* JADX INFO: compiled from: TelemetryTrackingAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$a;", "", "<init>", "()V", "LC3/n;", "b", "LC3/n;", "LOG", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6802a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ C6802a f25090a = new C6802a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final Logger2 LOG = LoggerFactory.f756a.m1215b(Reflection.m34216b(TelemetryTrackingAssistant.class));
    }

    /* JADX INFO: renamed from: b */
    void mo9432b(LifecycleOwner lifecycleOwner, Bus bus, EventRefPage eventRefPage);

    /* JADX INFO: renamed from: c */
    EventRefPage mo9433c();

    /* JADX INFO: renamed from: i */
    void mo9434i(TelemetryViewModel telemetryViewModel, EventRefPage eventRefPage);
}
