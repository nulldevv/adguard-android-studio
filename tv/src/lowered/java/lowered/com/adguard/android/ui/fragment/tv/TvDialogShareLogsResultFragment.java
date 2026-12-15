package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogShareLogsResultFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) */
public final class TvDialogShareLogsResultFragment {
    /** Landroid/widget/TextView; */
    public Object title;
    /** Landroid/widget/TextView; */
    public Object summary;
    /** Landroid/widget/ImageView; */
    public Object agnar;
    /** Landroid/widget/ImageView; */
    public Object preloader;
    /** Lm6/g; */
    public Object bus;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment$b) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).bus = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).subscriptions = o0;
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/TvDialogShareLogsResultFragment;Lcom/adguard/android/management/SupportManager$b;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) arg1).u(arg2);
        return;
    }

    /** s()Lp2/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).bus;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.Bus.class);
        return o0;
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).t();
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.u;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).getBus();
        o1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.p2.Bus$a.b(o0, o1, i4, i2, o3);
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.f(view, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.e.F1;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).title = savedInstanceState;
        iA2 = api.e.e.z1;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).summary = savedInstanceState;
        iA2 = api.e.e.B;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.ImageView.class);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).agnar = savedInstanceState;
        iA2 = api.e.e.e1;
        view = ((api.android.view.View) view).findViewById(iA2);
        view = bridge.Runtime.cast(view, api.android.widget.ImageView.class);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).preloader = view;
        view = ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).subscriptions;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).getBus();
        o5 = api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment$a) o5).$init(self);
        savedInstanceState = api.com.adguard.android.management.SupportManager$b.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(savedInstanceState);
        i2 = 1;
        i3 = 0;
        o3 = null;
        i4 = 1;
        savedInstanceState = ((api.p2.Bus) o0).c(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) view).add(savedInstanceState);
        return;
    }

    /** t()Landroid/widget/TextView; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).title;
        return o0;
    }

    /** u(Lcom/adguard/android/management/SupportManager$b;)V */
    public static void u(Object self, Object event) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    o2 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = api.com.adguard.android.management.SupportManager$b$c.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(event, o3);
                    if (iA1 == 0) { block = 9; continue; }
                case 3:
                    event = ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).title;
                    if (event == null) { block = 5; continue; }
                case 4:
                    i2 = api.e.j.h2;
                    ((api.android.widget.TextView) event).setText(i2);
                case 5:
                    event = ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).summary;
                    if (event == null) { block = 7; continue; }
                case 6:
                    i2 = api.e.j.g2;
                    ((api.android.widget.TextView) event).setText(i2);
                case 7:
                    event = ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).agnar;
                    if (event == null) { block = 19; continue; }
                case 8:
                    i2 = api.e.d.i;
                    ((api.android.widget.ImageView) event).setImageResource(i2);
                    block = 19; continue;
                case 9:
                    event = ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).title;
                    if (event == null) { block = 11; continue; }
                case 10:
                    i3 = api.e.j.f2;
                    ((api.android.widget.TextView) event).setText(i3);
                case 11:
                    event = ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).summary;
                    if (event != null) { block = 13; continue; }
                case 12:
                    block = 17; continue;
                case 13:
                    i3 = api.e.j.e2;
                    o4 = new api.java.lang.Object[i1];
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    i2 = 0;
                    o2 = null;
                    block = 16; continue;
                case 15:
                    o4 = api.java.util.Arrays.copyOf$2(o4, i1);
                    o2 = ((api.android.content.Context) o2).getString(i3, o4);
                    i3 = 63;
                    o2 = api.androidx.core.text.HtmlCompat.fromHtml(o2, i3);
                case 16:
                    ((api.android.widget.TextView) event).setText(o2);
                case 17:
                    event = ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).agnar;
                    if (event == null) { block = 19; continue; }
                case 18:
                    i2 = api.e.d.h;
                    ((api.android.widget.ImageView) event).setImageResource(i2);
                case 19:
                    o3 = api.d4.Animation.a;
                    event = ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).preloader;
                    o4 = new api.android.view.View[i0];
                    ((Object[]) o4)[i1] = event;
                    event = ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).title;
                    o2 = ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).summary;
                    o5 = ((api.com.adguard.android.ui.fragment.tv.TvDialogShareLogsResultFragment) self).agnar;
                    i6 = 3;
                    o6 = new api.android.view.View[i6];
                    ((Object[]) o6)[i1] = event;
                    ((Object[]) o6)[i0] = o2;
                    iA1 = 2;
                    ((Object[]) o6)[iA1] = o5;
                    i9 = 26;
                    i10 = 0;
                    o10 = null;
                    i5 = 0;
                    o5 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    api.d4.Animation.p(o3, o4, i5, o6, i7, o8, i9, o10);
                    return;
            }
        }
    }
}
