package com.adguard.mobile.multikit.common.telemetry;

/** TelemetryTrackingAssistant.kt */
public final class TelemetryTrackingAssistant$DefaultImpls {
    private TelemetryTrackingAssistant$DefaultImpls() {}

    public static J3.k a(com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant telemetryTrackingAssistant) {
        com.adguard.mobile.multikit.common.telemetry.a$a item = com.adguard.mobile.multikit.common.telemetry.a$a.e;
        return item;
    }

    public static void b(com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant telemetryTrackingAssistant, M5.a item, J3.k item2) {
        kotlin.jvm.internal.p.g((Object) item, "$receiver");
        boolean flag = telemetryTrackingAssistant instanceof androidx.fragment.app.Fragment;
        if (!flag) {
            boolean flag2 = telemetryTrackingAssistant instanceof android.app.Activity;
            if (!flag2) {
                C3.n item3 = com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$a.a();
                item3.error("TelemetryTrackingAssistant should be implemented by Activity or Fragment");
                return;
            }
            android.app.Activity activity = (android.app.Activity) telemetryTrackingAssistant;
            android.content.Intent intent = activity.getIntent();
            if (intent == null) {
                if (item2 != null) {
                    item.b(item2, (J3.k) null);
                    return;
                }
                J3.k item4 = telemetryTrackingAssistant.c();
                item.b(item4, (J3.k) null);
                return;
            }
            android.os.Bundle bundle = intent.getExtras();
            if (bundle == null) {
                if (item2 != null) {
                    item.b(item2, (J3.k) null);
                    return;
                }
                J3.k item5 = telemetryTrackingAssistant.c();
                item.b(item5, (J3.k) null);
                return;
            }
            J3.k item6 = x3.c.f(bundle);
            if (item2 != null) {
                item.b(item2, item6);
                return;
            }
            J3.k item7 = telemetryTrackingAssistant.c();
            item.b(item7, item6);
            return;
        }
        androidx.fragment.app.Fragment fragment = (androidx.fragment.app.Fragment) telemetryTrackingAssistant;
        android.os.Bundle bundle2 = fragment.getArguments();
        if (bundle2 == null) {
            androidx.fragment.app.FragmentActivity fragmentActivity = fragment.getActivity();
            if (fragmentActivity == null) {
                if (item2 != null) {
                    item.b(item2, (J3.k) null);
                    return;
                }
                J3.k item8 = telemetryTrackingAssistant.c();
                item.b(item8, (J3.k) null);
                return;
            }
            android.content.Intent intent2 = ((android.app.Activity) fragmentActivity).getIntent();
            if (intent2 == null) {
                if (item2 != null) {
                    item.b(item2, (J3.k) null);
                    return;
                }
                J3.k item9 = telemetryTrackingAssistant.c();
                item.b(item9, (J3.k) null);
                return;
            }
            android.os.Bundle bundle3 = intent2.getExtras();
            if (bundle3 == null) {
                if (item2 != null) {
                    item.b(item2, (J3.k) null);
                    return;
                }
                J3.k item10 = telemetryTrackingAssistant.c();
                item.b(item10, (J3.k) null);
                return;
            }
            J3.k item11 = x3.c.f(bundle3);
            if (item2 != null) {
                item.b(item2, item11);
                return;
            }
            J3.k item12 = telemetryTrackingAssistant.c();
            item.b(item12, item11);
            return;
        }
        J3.k item13 = x3.c.f(bundle2);
        if (item13 != null) {
            if (item2 != null) {
                item.b(item2, item13);
                return;
            }
            J3.k item14 = telemetryTrackingAssistant.c();
            item.b(item14, item13);
            return;
        }
        androidx.fragment.app.FragmentActivity fragmentActivity2 = fragment.getActivity();
        if (fragmentActivity2 == null) {
            if (item2 != null) {
                item.b(item2, (J3.k) null);
                return;
            }
            J3.k item15 = telemetryTrackingAssistant.c();
            item.b(item15, (J3.k) null);
            return;
        }
        android.content.Intent intent3 = ((android.app.Activity) fragmentActivity2).getIntent();
        if (intent3 == null) {
            if (item2 != null) {
                item.b(item2, (J3.k) null);
                return;
            }
            J3.k item16 = telemetryTrackingAssistant.c();
            item.b(item16, (J3.k) null);
            return;
        }
        android.os.Bundle bundle4 = intent3.getExtras();
        if (bundle4 == null) {
            if (item2 != null) {
                item.b(item2, (J3.k) null);
                return;
            }
            J3.k item17 = telemetryTrackingAssistant.c();
            item.b(item17, (J3.k) null);
            return;
        }
        J3.k item18 = x3.c.f(bundle4);
        if (item2 != null) {
            item.b(item2, item18);
            return;
        }
        J3.k item19 = telemetryTrackingAssistant.c();
        item.b(item19, item18);
    }

    public static void c(com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant telemetryTrackingAssistant, M5.a item, J3.k item2, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendPageViewAsync");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            telemetryTrackingAssistant.i(item, item2);
            return;
        }
        telemetryTrackingAssistant.i(item, (J3.k) null);
    }

    public static void d(com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant telemetryTrackingAssistant, androidx.lifecycle.LifecycleOwner lifecycleOwner, m3.e bus, J3.k item) {
        kotlin.jvm.internal.p.g((Object) lifecycleOwner, "$receiver");
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        androidx.lifecycle.Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$setupTelemetryTracking$1 item2 = new com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$setupTelemetryTracking$1(bus, item, telemetryTrackingAssistant);
        lifecycle.addObserver((androidx.lifecycle.LifecycleObserver) item2);
    }

    public static void e(com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant telemetryTrackingAssistant, androidx.lifecycle.LifecycleOwner lifecycleOwner, m3.e item, J3.k item2, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupTelemetryTracking");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            telemetryTrackingAssistant.b(lifecycleOwner, item, item2);
            return;
        }
        telemetryTrackingAssistant.b(lifecycleOwner, item, (J3.k) null);
    }
}
