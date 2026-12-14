package lowered.com.adguard.android.ui.fragment.tv;

/** com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment */
public final class TvDialogLogLevelFragment {
    /** Lm6/g; */
    public Object j;
    /** Lm6/g; */
    public Object k;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR; */
    public Object l;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.G3.b) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment$a) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment) self).j = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment$b.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment$b) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment) self).k = o0;
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/TvDialogLogLevelFragment;Lcom/adguard/android/storage/LogLevel;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment.v(arg1, arg2, arg3);
        return;
    }

    /** t()LU0/a; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment) self).k;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.U0.a.class);
        return o0;
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/TvDialogLogLevelFragment;Lcom/adguard/android/storage/LogLevel;Landroid/view/View;)V */
    public static void v(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        arg3 = "$associatedLogLevel";
        api.kotlin.jvm.internal.p.f(arg2, arg3);
        arg3 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment) arg1).s();
        ((api.h.g) arg3).a(arg2);
        ((api.G3.b) arg1).dismiss();
        return;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment) self).l;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.z;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
        iA2 = api.e.e.j0;
        arg2 = ((api.android.view.View) arg1).findViewById(iA2);
        o0 = arg2;
        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITR.class);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment) self).l = o0;
        o1 = "also(...)";
        api.kotlin.jvm.internal.p.e(arg2, o1);
        iA2 = api.e.e.i0;
        arg1 = ((api.android.view.View) arg1).findViewById(iA2);
        arg2 = "findViewById(...)";
        api.kotlin.jvm.internal.p.e(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITR.class);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment) self).w(o0, arg1);
        return;
    }

    /** s()Lh/g; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.h.g.class);
        return o0;
    }

    /** u(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;Lcom/adguard/android/storage/LogLevel;Lcom/adguard/android/storage/LogLevel;)V */
    public static void u(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != arg3) { block = 2; continue; }
                case 1:
                    iA3 = 1;
                    block = 3; continue;
                case 2:
                    iA3 = 0;
                    arg3 = null;
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITR) arg1).setCheckedQuietly(iA3);
                    arg3 = api.G1.y.$allocate();
                    ((api.G1.y) arg3).$init(self, arg2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(arg3);
                    return;
            }
        }
    }

    /** w(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;)V */
    public static void w(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment) self).t();
        o0 = ((api.U0.a) o0).F();
        o1 = api.com.adguard.android.storage.LogLevel.Default;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment) self).u(arg1, o1, o0);
        arg1 = api.com.adguard.android.storage.LogLevel.Debug;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment) self).u(arg2, arg1, o0);
        return;
    }
}
