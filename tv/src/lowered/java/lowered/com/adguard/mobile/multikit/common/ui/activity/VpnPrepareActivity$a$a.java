package lowered.com.adguard.mobile.multikit.common.ui.activity;

/** VpnPrepareActivity.kt (com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$a$a) */
public final class VpnPrepareActivity$a$a {
    /** Landroid/content/Context; */
    public Object e;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$a$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$a$a) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.c4.Navigation.a;
                        o1 = ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$a$a) self).e;
                        o2 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity.class;
                        i7 = 28;
                        i8 = 0;
                        o8 = null;
                        i3 = 0;
                        o3 = null;
                        i4 = 0;
                        o4 = null;
                        i5 = 0;
                        o5 = null;
                        i6 = 0x50000000;
                        api.c4.Navigation.i(o0, o1, o2, o3, o4, o5, i6, i7, o8);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity.g();
                    o2 = "Failed to execute the \'redirectToActivity\' method";
                    ((api.F2.AsyncLoggerDecorator) o1).error(o2, o0);
                case 3:
                    return;
            }
        }
    }
}
