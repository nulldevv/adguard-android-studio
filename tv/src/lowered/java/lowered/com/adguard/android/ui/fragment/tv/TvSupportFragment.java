package lowered.com.adguard.android.ui.fragment.tv;

/** com.adguard.android.ui.fragment.tv.TvSupportFragment */
public final class TvSupportFragment {
    /** Lm6/g; */
    public Object j;
    /** Landroid/widget/Button; */
    public Object k;
    /** Landroid/widget/ImageView; */
    public Object l;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.G1.J) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.TvSupportFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvSupportFragment$a) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvSupportFragment) self).j = o0;
        return;
    }

    /** n(Landroid/content/Context;Landroid/view/View;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvSupportFragment.q(arg1, arg2);
        return;
    }

    /** p()Ls1/h; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvSupportFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.s1.h.class);
        return o0;
    }

    /** q(Landroid/content/Context;Landroid/view/View;)V */
    public static void q(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = api.c4.f.a;
        i7 = 60;
        i8 = 0;
        o8 = null;
        o2 = api.com.adguard.android.ui.activity.tv.TvShareLogsActivity.class;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o1 = arg1;
        api.c4.f.i(o0, o1, o2, o3, o4, o5, i6, i7, o8);
        return;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvSupportFragment) self).o();
        return o0;
    }

    /** o()Landroid/widget/Button; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvSupportFragment) self).k;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.i0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    arg2 = ((api.android.view.View) arg1).getContext();
                    i0 = api.e.e.j1;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.android.widget.ImageView.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvSupportFragment) self).l = o2;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    o1 = api.c4.g.a;
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvSupportFragment) self).p();
                    o3 = ((api.s1.h) o0).n();
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    api.c4.g.d(o1, o2, o3, i4, i5, o6);
                case 2:
                    i0 = api.e.e.s1;
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
                    ((api.com.adguard.android.ui.fragment.tv.TvSupportFragment) self).k = arg1;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o0 = api.G1.Q.$allocate();
                    ((api.G1.Q) o0).$init(arg2);
                    ((api.android.view.View) arg1).setOnClickListener(o0);
                case 4:
                    return;
            }
        }
    }
}
