package lowered.F0;

/** MobileStatusResponse.kt (F0.f$a) */
public final class MobileStatusResponse$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.F0.MobileStatusResponse$a) self).$init();
        return;
    }

    /** a(Lf3/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.F0.MobileStatusResponse$a) self).b(arg1);
        return arg1;
    }

    /** b(Lf3/a;)LF0/f; */
    public static Object b(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i1 = 0, i2 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = view;
                    o1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.F0.MobileStatus.Companion;
                    o2 = "status";
                    o2 = ((api.f3.DeserializedJsonView) o0).o(o2);
                    o4 = ((api.F0.MobileStatus$a) o1).a(o2);
                    o1 = api.F0.LicenseKeyStatus.Companion;
                    o2 = "license_status";
                    o2 = ((api.f3.DeserializedJsonView) o0).o(o2);
                    o5 = ((api.F0.LicenseKeyStatus$a) o1).a(o2);
                    o1 = "license_key";
                    o6 = ((api.f3.DeserializedJsonView) o0).o(o1);
                    o1 = "license_key_owner";
                    o7 = ((api.f3.DeserializedJsonView) o0).o(o1);
                    o1 = api.F0.MobileLicenseType.Companion;
                    o2 = "license_type";
                    o2 = ((api.f3.DeserializedJsonView) o0).o(o2);
                    o8 = ((api.F0.MobileLicenseType$a) o1).a(o2);
                    o1 = "license_devices_count";
                    o1 = ((api.f3.DeserializedJsonView) o0).b(o1);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    i9 = i1;
                    block = 3; continue;
                case 2:
                    i9 = i2;
                case 3:
                    o1 = "license_max_devices_count";
                    o1 = ((api.f3.DeserializedJsonView) o0).b(o1);
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    i10 = i1;
                    block = 6; continue;
                case 5:
                    i10 = i2;
                case 6:
                    o1 = "lifetime";
                    o1 = ((api.f3.DeserializedJsonView) o0).g(o1);
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    i11 = i1;
                    block = 9; continue;
                case 8:
                    i11 = i2;
                case 9:
                    o1 = "license_trial";
                    o1 = ((api.f3.DeserializedJsonView) o0).g(o1);
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    i12 = i1;
                    block = 12; continue;
                case 11:
                    i12 = i2;
                case 12:
                    o1 = "country_code";
                    o13 = ((api.f3.DeserializedJsonView) o0).o(o1);
                    o1 = "expiration_time_millis";
                    o1 = ((api.f3.DeserializedJsonView) o0).a(o1);
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    l1 = ((api.java.lang.Number) o1).longValue();
                    o3 = api.java.util.Date.$allocate();
                    ((api.java.util.Date) o3).$init(l1);
                    o14 = o3;
                    block = 15; continue;
                case 14:
                    i1 = 0;
                    o1 = null;
                    o14 = o1;
                case 15:
                    o1 = "subscription";
                    o2 = api.F0.SubscriptionStatusResponse.k;
                    o1 = ((api.f3.DeserializedJsonView) o0).p(o1, o2);
                    o15 = o1;
                    o15 = bridge.Runtime.cast(o15, api.F0.SubscriptionStatusResponse.class);
                    o1 = "ext_trial_info";
                    o2 = api.F0.ExtTrialInfo.j;
                    o0 = ((api.f3.DeserializedJsonView) o0).p(o1, o2);
                    o16 = o0;
                    o16 = bridge.Runtime.cast(o16, api.F0.ExtTrialInfo.class);
                    o0 = api.F0.MobileStatusResponse.$allocate();
                    o3 = o0;
                    ((api.F0.MobileStatusResponse) o3).$init(o4, o5, o6, o7, o8, i9, i10, i11, i12, o13, o14, o15, o16);
                    return o0;
            }
        }
    }
}
