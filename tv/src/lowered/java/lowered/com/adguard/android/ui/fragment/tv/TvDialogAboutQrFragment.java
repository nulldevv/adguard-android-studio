package lowered.com.adguard.android.ui.fragment.tv;

/** com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment */
public final class TvDialogAboutQrFragment {
    /** Lcom/adguard/android/ui/fragment/tv/TvDialogAboutQrFragment$a; */
    public static Object l;
    /** Lm6/g; */
    public Object j;
    /** Lm6/g; */
    public Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment.l = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.G3.b) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$d) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment) self).j = o0;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$e) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment) self).k = o0;
        return;
    }

    /** r()Ls1/h; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.s1.h.class);
        return o0;
    }

    /** s()LU0/a; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment) self).k;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.U0.a.class);
        return o0;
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
        iA3 = api.e.f.h;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.e.F1;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
                    i0 = api.e.e.i1;
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o2 = "show_strategy";
                    arg1 = ((api.android.os.Bundle) arg1).getSerializable(o2);
                    block = 3; continue;
                case 2:
                    arg1 = o0;
                case 3:
                    i2 = (arg1 instanceof api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$b ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$b.class);
                case 5:
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    ((api.G3.b) self).dismiss();
                    return;
                case 7:
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment$c.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    iA1 = ((int[]) arg1)[i0];
                    i0 = 1;
                    if (iA1 == i0) { block = 13; continue; }
                case 8:
                    i0 = 2;
                    if (iA1 == i0) { block = 12; continue; }
                case 9:
                    i0 = 3;
                    if (iA1 == i0) { block = 11; continue; }
                case 10:
                    block = 14; continue;
                case 11:
                    iA1 = api.e.j.N2;
                    ((api.android.widget.TextView) arg2).setText(iA1);
                    o0 = api.c4.g.a;
                    api.kotlin.jvm.internal.p.c(o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment) self).r();
                    o2 = ((api.s1.h) arg1).F();
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    api.c4.g.d(o0, o1, o2, i3, i4, o5);
                    block = 14; continue;
                case 12:
                    iA1 = api.e.j.M2;
                    ((api.android.widget.TextView) arg2).setText(iA1);
                    o0 = api.c4.g.a;
                    api.kotlin.jvm.internal.p.c(o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment) self).r();
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment) self).s();
                    arg2 = ((api.U0.a) arg2).V();
                    arg2 = ((api.com.adguard.android.storage.UpdateChannel) arg2).getChannelName();
                    o2 = "tv_about";
                    o2 = ((api.s1.h) arg1).B(o2, arg2);
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    api.c4.g.d(o0, o1, o2, i3, i4, o5);
                    block = 14; continue;
                case 13:
                    iA1 = api.e.j.L2;
                    ((api.android.widget.TextView) arg2).setText(iA1);
                    o0 = api.c4.g.a;
                    api.kotlin.jvm.internal.p.c(o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogAboutQrFragment) self).r();
                    o2 = ((api.s1.h) arg1).h();
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    api.c4.g.d(o0, o1, o2, i3, i4, o5);
                case 14:
                    return;
            }
        }
    }
}
