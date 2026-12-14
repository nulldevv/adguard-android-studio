package lowered.com.adguard.android.ui.fragment.tv;

/** com.adguard.android.ui.fragment.tv.TvDialogAboutFragment */
public final class TvDialogAboutFragment {
    /** Lcom/adguard/android/ui/fragment/tv/TvDialogAboutFragment$a; */
    public static Object k;
    /** Lm6/g; */
    public Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment.k = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.G3.b) self).$init();
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$e) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$f.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$f) o2).$init(self);
        o3 = api.m6.k.NONE;
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$g) o4).$init(o2);
        o2 = api.m6.h.b(o3, o4);
        o3 = api.b2.f.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
        o4 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$h) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$i) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment) self).j = o0;
        return;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.g;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o1 = "show_strategy";
                    arg2 = ((api.android.os.Bundle) arg2).getSerializable(o1);
                    block = 3; continue;
                case 2:
                    arg2 = o0;
                case 3:
                    i1 = (arg2 instanceof api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b.class);
                case 5:
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    ((api.G3.b) self).dismiss();
                    return;
                case 7:
                    iA2 = api.e.e.F1;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
                    i1 = api.e.e.z1;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
                    i2 = api.e.e.e1;
                    arg1 = ((api.android.view.View) arg1).findViewById(i2);
                    o2 = "findViewById(...)";
                    api.kotlin.jvm.internal.p.e(arg1, o2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    o2 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment) self).r();
                    i3 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b) o0).getResId();
                    ((api.b2.f) o2).d(i3);
                    i0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$b) o0).getTitleId();
                    ((api.android.widget.TextView) arg2).setText(i0);
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment) self).r();
                    arg2 = ((api.b2.f) arg2).c();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o2 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.e(o0, o2);
                    o2 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$c) o2).$init(self, arg1, o1);
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment$d) arg1).$init(o2);
                    ((api.c4.h) arg2).observe(o0, arg1);
                    return;
            }
        }
    }

    /** r()Lb2/f; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.b2.f.class);
        return o0;
    }
}
