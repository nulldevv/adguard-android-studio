package lowered.com.adguard.mobile.multikit.common.ui.activity;

/** VpnPrepareActivity.kt (com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity) */
public final class VpnPrepareActivity {
    /** Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$a; */
    public static Object k;
    /** LF2/a; */
    public static Object l;
    /** Lm6/g; */
    public Object e;
    /** Lm6/g; */
    public Object bus;
    /** Landroidx/activity/result/ActivityResultLauncher; */
    public Object activityLauncher;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$a) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity.k = o0;
        o0 = api.F2.AsyncLoggerDecorator.$allocate();
        o1 = api.F2.LoggerFactory.a;
        o2 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.F2.LoggerFactory) o1).b(o2);
        ((api.F2.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity.l = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.androidx.activity.ComponentActivity) self).$init();
        o0 = api.y2.ActivityExtensions.$allocate();
        i1 = 0;
        o1 = null;
        ((api.y2.ActivityExtensions) o0).$init(o1);
        o2 = api.androidx.lifecycle.ViewModelLazy.$allocate();
        o3 = api.v3.VpnPrepareViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.y2.ActivityViewModelLazy$a.$allocate();
        ((api.y2.ActivityViewModelLazy$a) o4).$init(self);
        o5 = api.y2.ActivityViewModelLazy$b.$allocate();
        ((api.y2.ActivityViewModelLazy$b) o5).$init(o1, self);
        ((api.androidx.lifecycle.ViewModelLazy) o2).$init(o3, o4, o0, o5);
        ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity) self).e = o2;
        o0 = api.y2.d.a;
        o0 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$d.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$d) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity) self).bus = o0;
        o0 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$b.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$b) o0).$init();
        o1 = api.v3.b.$allocate();
        ((api.v3.b) o1).$init(self);
        o0 = ((api.androidx.activity.ComponentActivity) self).registerForActivityResult(o0, o1);
        o1 = "registerForActivityResult(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity) self).activityLauncher = o0;
        return;
    }

    /** f(Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity.h(arg1, arg2);
        return;
    }

    /** g()LF2/a; */
    public static Object g() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity.l;
        return o0;
    }

    /** h(Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;)V */
    public static void h(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c.$allocate();
        api.kotlin.jvm.internal.Intrinsics.c(arg2);
        ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c) o0).$init(arg2);
        ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity) arg1).i(o0);
        return;
    }

    /** j()Lp2/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity) self).bus;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.Bus.class);
        return o0;
    }

    /** i(Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity) self).getBus();
                    o1 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    ((api.p2.Bus) o0).b(o1, arg1);
                    iA1 = ((api.android.app.Activity) self).isTaskRoot();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) self).finishAndRemoveTask();
                    block = 3; continue;
                case 2:
                    ((api.android.app.Activity) self).finish();
                case 3:
                    return;
            }
        }
    }

    /** k()Lv3/c; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity) self).e;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.v3.VpnPrepareViewModel.class);
        return o0;
    }

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.app.Activity) self).$parent$onStart();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity) self).getVm();
                    i0 = ((api.v3.VpnPrepareViewModel) o0).a();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        o0 = api.android.net.VpnService.prepare(self);
                        if (o0 != null) { block = 5; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o0 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c.$allocate();
                        o1 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a$b.a;
                        ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c) o0).$init(o1);
                        ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity) self).i(o0);
                        return;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity.l;
                        o2 = "Showing the VPN preparation dialog";
                        ((api.F2.AsyncLoggerDecorator) o1).info(o2);
                        o1 = ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity) self).activityLauncher;
                        ((api.androidx.activity.result.ActivityResultLauncher) o1).launch(o0);
                        o0 = ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity) self).getVm();
                        ((api.v3.VpnPrepareViewModel) o0).b();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    o1 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity.l;
                    o2 = "Error while preparing the VpnService";
                    ((api.F2.AsyncLoggerDecorator) o1).error(o2, o0);
                    o1 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c.$allocate();
                    o2 = api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a$a.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a$a) o2).$init(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c) o1).$init(o2);
                    ((api.com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity) self).i(o1);
                case 8:
                    return;
            }
        }
    }
}
