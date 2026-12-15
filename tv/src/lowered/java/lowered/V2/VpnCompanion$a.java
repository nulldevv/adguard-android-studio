package lowered.V2;

/** VpnCompanion.kt (V2.b$a) */
public final class VpnCompanion$a {

    /** a(LV2/b;Landroid/content/Context;)Z */
    public static int a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
                    iA0 = 0;
                    arg1 = null;
                case 1:
                    try {
                        arg2 = api.android.net.VpnService.prepare(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    if (arg2 != null) { block = 5; continue; }
                case 3:
                    iA0 = 1;
                    block = 5; continue;
                case 4:
                    arg2 = caughtError;
                    o0 = api.V2.VpnCompanion$c.a();
                    o1 = "Error while checking VPN service is prepared";
                    ((api.F2.Logger) o0).warn(o1, arg2);
                case 5:
                    return iA0;
            }
        }
    }
}
