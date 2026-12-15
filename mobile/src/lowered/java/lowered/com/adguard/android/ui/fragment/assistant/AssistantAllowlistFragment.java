package lowered.com.adguard.android.ui.fragment.assistant;

/** AssistantAllowlistFragment.kt (com.adguard.android.ui.fragment.assistant.AssistantAllowlistFragment) */
public final class AssistantAllowlistFragment {
    /** Lcom/adguard/android/ui/fragment/assistant/AssistantAllowlistFragment$a; */
    public static Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.assistant.AssistantAllowlistFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.assistant.AssistantAllowlistFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.assistant.AssistantAllowlistFragment.k = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$init();
        return;
    }

    /** x(Lcom/adguard/android/ui/fragment/assistant/AssistantAllowlistFragment;Landroid/view/View;)V */
    public static void x(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.assistant.AssistantAllowlistFragment.z(arg1, arg2);
        return;
    }

    /** z(Lcom/adguard/android/ui/fragment/assistant/AssistantAllowlistFragment;Landroid/view/View;)V */
    public static void z(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(arg1);
        return;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.l0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.Z4.NavigationTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o0 = "extra_added";
                    iA2 = ((api.android.os.BaseBundle) savedInstanceState).getBoolean(o0);
                    ((api.com.adguard.android.ui.fragment.assistant.AssistantAllowlistFragment) self).y(view, iA2);
                    savedInstanceState = ((api.android.view.View) view).getContext();
                    o0 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
                    i0 = api.e.b.c;
                    iA2 = Float.floatToRawIntBits(api.y3.DimensionExtensions.b(savedInstanceState, i0));
                    o0 = api.W4.MakeRoundedExtensions$l.All;
                    api.W4.MakeRoundedExtensions$g.b(view, Float.intBitsToFloat(iA2), o0);
                    return;
                case 2:
                    iA1 = 0;
                    view = null;
                    iA2 = 3;
                    i0 = 0;
                    o0 = null;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, iA1, o0, iA2, o0);
                    return;
            }
        }
    }

    /** y(Landroid/view/View;Z)V */
    public static void y(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.V5;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
                    i1 = api.e.f.z9;
                    o1 = ((api.android.view.View) arg1).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
                    i2 = api.e.f.m9;
                    o2 = ((api.android.view.View) arg1).findViewById(i2);
                    o2 = bridge.Runtime.cast(o2, api.android.widget.TextView.class);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.e.e.L0;
                    ((api.android.widget.ImageView) o0).setImageResource(arg2);
                    arg2 = api.e.l.S2;
                    ((api.android.widget.TextView) o1).setText(arg2);
                    arg2 = api.e.l.Q2;
                    ((api.android.widget.TextView) o2).setText(arg2);
                    block = 3; continue;
                case 2:
                    arg2 = api.e.e.V0;
                    ((api.android.widget.ImageView) o0).setImageResource(arg2);
                    arg2 = api.e.l.T2;
                    ((api.android.widget.TextView) o1).setText(arg2);
                    arg2 = api.e.l.R2;
                    ((api.android.widget.TextView) o2).setText(arg2);
                case 3:
                    arg2 = api.e.f.m1;
                    arg1 = ((api.android.view.View) arg1).findViewById(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    oA2 = api.Q1.a.$allocate();
                    ((api.Q1.a) oA2).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(oA2);
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    oA2 = ((api.android.view.View) arg1).getContext();
                    o0 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(oA2, o0);
                    i0 = api.e.b.c;
                    arg2 = Float.floatToRawIntBits(api.y3.DimensionExtensions.b(oA2, i0));
                    o0 = api.W4.MakeRoundedExtensions$l.Bottom;
                    api.W4.MakeRoundedExtensions$g.b(arg1, Float.intBitsToFloat(arg2), o0);
                    return;
            }
        }
    }
}
