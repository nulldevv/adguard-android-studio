package lowered.V1;

/** ContextExtensions.kt (V1.a) */
public final class ContextExtensions {

    /** a(Landroid/content/Context;)LZ2/e; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.android.content.Context) arg1).getApplicationContext();
                    i1 = (o0 instanceof api.com.adguard.android.AdguardApplication ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.AdguardApplication.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.m1.PlatformRespawnConfigurator.$allocate();
                    o4 = ((api.android.content.Context) arg1).getApplicationContext();
                    arg1 = "getApplicationContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, arg1);
                    arg1 = api.y2.d.a;
                    o1 = api.p2.Threading.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    arg1 = ((api.y2.d) arg1).f(o1, o2);
                    o5 = arg1;
                    o5 = bridge.Runtime.cast(o5, api.p2.Threading.class);
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = o0;
                    ((api.m1.PlatformRespawnConfigurator) o3).$init(o4, o5, o6, i7, o8);
                    return o0;
                case 5:
                    arg1 = ((api.com.adguard.android.AdguardApplication) o0).getRespawnConfigurator();
                    return arg1;
            }
        }
    }
}
