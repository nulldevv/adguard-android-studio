package lowered.com.adguard.android.ui.fragment.tv.dev_only;

/** com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment */
public final class TvDialogCustomTelemetryUrlFragment {
    /** Lm6/g; */
    public Object j;
    /** Lf4/e; */
    public Object k;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT; */
    public Object l;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.G3.b) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment$b) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment) self).j = o0;
        o0 = api.f4.e.$allocate();
        ((api.f4.e) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment) self).k = o0;
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/dev_only/TvDialogCustomTelemetryUrlFragment;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment.t(arg1, arg2);
        return;
    }

    /** s()Lt/a; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment) self).j;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.t.a.class);
        return o0;
    }

    /** t(Lcom/adguard/android/ui/fragment/tv/dev_only/TvDialogCustomTelemetryUrlFragment;Landroid/view/View;)V */
    public static void t(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, arg2);
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment) arg1).s();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment) arg1).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getTrimmedText();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = "";
                case 3:
                    ((api.t.a) arg2).d(o0);
                    ((api.G3.b) arg1).n();
                    return;
            }
        }
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment) self).l;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.f(arg1, arg3);
        iA3 = api.e.f.O;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, iA2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment) self).k;
                    i0 = api.e.e.q1;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    ((api.f4.e) arg2).g(o0);
                    iA2 = api.e.e.F0;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment) self).l = arg2;
                    iA2 = api.e.e.N;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
                    arg2 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment) self).l;
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment) self).s();
                    o0 = ((api.t.a) o0).a();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg2).setText(o0);
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg2).getEditTextView();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    i5 = 3;
                    i6 = 0;
                    o6 = null;
                    l2 = 0L;
                    i4 = 0;
                    o4 = null;
                    api.T3.j.e(o1, l2, i4, i5, o6);
                case 3:
                    o0 = api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.dev_only.TvDialogCustomTelemetryUrlFragment$a) o0).$init(self, arg1);
                    api.T3.b.a(arg2, o0);
                case 4:
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    arg2 = api.I1.g.$allocate();
                    ((api.I1.g) arg2).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(arg2);
                case 6:
                    return;
            }
        }
    }
}
