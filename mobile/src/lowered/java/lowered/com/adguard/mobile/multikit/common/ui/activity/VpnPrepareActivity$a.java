package lowered.com.adguard.mobile.multikit.common.ui.activity;

/** VpnPrepareActivity.kt (com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$a) */
public final class VpnPrepareActivity$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$a) self).$init();
        return;
    }

    /** a(Landroid/content/Context;Lm3/e;)V */
    public static void a(Object self, Object context, Object bus) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null;
        int i1 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0;
        long l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = context;
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o1 = "context";
                        api.kotlin.jvm.internal.Intrinsics.g(o0, o1);
                        o1 = "bus";
                        o2 = bus;
                        api.kotlin.jvm.internal.Intrinsics.g(o2, o1);
                        o1 = api.v3.d.a;
                        o3 = api.m3.Threading.class;
                        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                        i14 = 0;
                        o14 = null;
                        o1 = ((api.v3.d) o1).f(o3, o14);
                        o1 = bridge.Runtime.cast(o1, api.m3.Threading.class);
                        o3 = ((api.m3.Threading) o1).getMain();
                        i3 = ((api.m3.SerialWorkExecutor$L) o3).c();
                        if (i3 != 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o3 = ((api.m3.Threading) o1).getBackground();
                        o1 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c.class;
                        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                        i4 = 1;
                        o6 = new api.kotlin.reflect.KClass[i4];
                        i4 = 0;
                        o4 = null;
                        ((Object[]) o6)[i4] = o1;
                        o11 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$a$a.$allocate();
                        ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$a$a) o11).$init(o0);
                        i12 = 240;
                        i13 = 0;
                        o13 = null;
                        l4 = 30000L;
                        i7 = 0;
                        o7 = null;
                        i8 = 0;
                        o8 = null;
                        i9 = 0;
                        o9 = null;
                        i10 = 0;
                        o10 = null;
                        o2 = bus;
                        o0 = api.m3.ChannelExtensions.b(o2, o3, l4, o6, o7, i8, i9, o10, o11, i12, o13);
                        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c.class);
                        if (o0 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c) o0).a();
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = o14;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        i1 = (o0 instanceof api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a$b ? 1 : 0);
                        if (i1 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o0 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity.n();
                        o1 = "User has allowed the creation of a VPN connection.";
                        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(self);
                    return;
                case 9:
                    try {
                        i1 = (o0 instanceof api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a$c ? 1 : 0);
                        if (i1 != 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        i1 = (o0 instanceof api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a$a ? 1 : 0);
                        if (i1 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    try {
                        o1 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity.n();
                        o2 = "An error occurred while creating the dialog";
                        o3 = o0;
                        o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a$a.class);
                        o3 = ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a$a) o3).a();
                        ((api.C3.AsyncLoggerDecorator) o1).info(o2, o3);
                        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a$a.class);
                        o14 = ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a$a) o0).a();
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    try {
                        o0 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity.n();
                        o1 = "The dialog did not return any result";
                        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    try {
                        o0 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity.n();
                        o1 = "User didn\'t allow the creation of a VPN connection.";
                        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 14:
                    try {
                        o0 = api.V4.VpnNotPreparedException.$allocate();
                        ((api.V4.VpnNotPreparedException) o0).$init(o14);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 15:
                    try {
                        o0 = api.java.lang.IllegalStateException.$allocate();
                        o1 = "This method cannot be called from the UI thread";
                        ((api.java.lang.IllegalStateException) o0).$init(o1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 16:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }
}
