package lowered.N0;

/** PlusManagerBackendSupporterImpl.kt (N0.h$d) */
public final class PlusManagerBackendSupporterImpl$d {
    /** LN0/h; */
    public Object e;
    public int i;
    public String j;
    /** Ljava/lang/Void; */
    public Object k;
    /** Ljava/lang/Void; */
    public Object l;

    /** <init>(LN0/h;ILjava/lang/String;Ljava/lang/Void;Ljava/lang/Void;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.N0.PlusManagerBackendSupporterImpl$d) self).e = arg1;
        ((api.N0.PlusManagerBackendSupporterImpl$d) self).i = arg2;
        ((api.N0.PlusManagerBackendSupporterImpl$d) self).j = arg3;
        ((api.N0.PlusManagerBackendSupporterImpl$d) self).k = arg4;
        ((api.N0.PlusManagerBackendSupporterImpl$d) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LQ3/h;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$post";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.N0.PlusManagerBackendSupporterImpl$d) self).e;
                    o0 = api.N0.PlusManagerBackendSupporterImpl.e(o0);
                    o0 = ((api.D1.Links) o0).Y();
                    ((api.Q3.HttpRequestBuilder) arg1).e(o0);
                    i0 = ((api.N0.PlusManagerBackendSupporterImpl$d) self).i;
                    ((api.Q3.HttpRequestBuilder) arg1).i(i0);
                    i0 = ((api.N0.PlusManagerBackendSupporterImpl$d) self).i;
                    ((api.Q3.HttpRequestBuilder) arg1).c(i0);
                    o0 = ((api.N0.PlusManagerBackendSupporterImpl$d) self).e;
                    o0 = api.N0.PlusManagerBackendSupporterImpl.g(o0);
                    o0 = ((api.a1.SettingsManager) o0).getApplicationId();
                    o1 = "app_id";
                    ((api.Q3.HttpRequestBuilder) arg1).g(o1, o0);
                    o0 = api.T3.PackageManagerWrapper.a;
                    o1 = ((api.N0.PlusManagerBackendSupporterImpl$d) self).e;
                    o1 = api.N0.PlusManagerBackendSupporterImpl.d(o1);
                    o0 = ((api.T3.PackageManagerWrapper) o0).e(o1);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.content.pm.PackageInfo) o0).versionName;
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = "app_version";
                    ((api.Q3.HttpRequestBuilder) arg1).g(o2, o0);
                    o0 = "license_key";
                    o2 = ((api.N0.PlusManagerBackendSupporterImpl$d) self).j;
                    ((api.Q3.HttpRequestBuilder) arg1).g(o0, o2);
                    o0 = ((api.N0.PlusManagerBackendSupporterImpl$d) self).e;
                    o0 = api.N0.PlusManagerBackendSupporterImpl.f(o0);
                    o0 = ((api.F5.Localization) o0).a();
                    o0 = ((api.F5.LocaleInfo) o0).c();
                    o2 = "locale";
                    ((api.Q3.HttpRequestBuilder) arg1).g(o2, o0);
                    o0 = ((api.N0.PlusManagerBackendSupporterImpl$d) self).k;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o2 = "purchase_token";
                    ((api.Q3.HttpRequestBuilder) arg1).g(o2, o0);
                    o0 = ((api.N0.PlusManagerBackendSupporterImpl$d) self).l;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o2 = "store_name";
                    ((api.Q3.HttpRequestBuilder) arg1).g(o2, o0);
                    o0 = ((api.N0.PlusManagerBackendSupporterImpl$d) self).e;
                    o0 = api.N0.PlusManagerBackendSupporterImpl.g(o0);
                    o0 = ((api.a1.SettingsManager) o0).jb();
                    o2 = "webmaster_id";
                    ((api.Q3.HttpRequestBuilder) arg1).g(o2, o0);
                    o0 = ((api.N0.PlusManagerBackendSupporterImpl$d) self).e;
                    o0 = api.N0.PlusManagerBackendSupporterImpl.g(o0);
                    o0 = ((api.a1.SettingsManager) o0).getCouponId();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.lang.Integer) o0).$toString();
                case 5:
                    o0 = "coupon_id";
                    ((api.Q3.HttpRequestBuilder) arg1).g(o0, o1);
                    o0 = api.Y2.AndroidUtils.a;
                    o0 = ((api.Y2.AndroidUtils) o0).a();
                    o1 = "device_name";
                    ((api.Q3.HttpRequestBuilder) arg1).g(o1, o0);
                    o0 = ((api.N0.PlusManagerBackendSupporterImpl$d) self).e;
                    o0 = api.N0.PlusManagerBackendSupporterImpl.g(o0);
                    i0 = ((api.a1.SettingsManager) o0).getTechnicalAndInteractionData();
                    o0 = api.java.lang.String.valueOf$3(i0);
                    o1 = "send_tech_interaction_data";
                    ((api.Q3.HttpRequestBuilder) arg1).g(o1, o0);
                    o0 = ((api.N0.PlusManagerBackendSupporterImpl$d) self).e;
                    o0 = api.N0.PlusManagerBackendSupporterImpl.g(o0);
                    i0 = ((api.a1.SettingsManager) o0).getAutomaticCrashReporting();
                    o0 = api.java.lang.String.valueOf$3(i0);
                    o1 = "send_crash_reports";
                    ((api.Q3.HttpRequestBuilder) arg1).g(o1, o0);
                    o0 = ((api.N0.PlusManagerBackendSupporterImpl$d) self).e;
                    o0 = api.N0.PlusManagerBackendSupporterImpl.c(o0);
                    o0 = ((api.N0.ActiveProtectionState) o0).isEnabled();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o1 = "active_protection_enabled";
                    o0 = api.java.lang.String.valueOf$3(i0);
                    ((api.Q3.HttpRequestBuilder) arg1).g(o1, o0);
                case 7:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.Q3.HttpRequestBuilder.class);
        ((api.N0.PlusManagerBackendSupporterImpl$d) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
