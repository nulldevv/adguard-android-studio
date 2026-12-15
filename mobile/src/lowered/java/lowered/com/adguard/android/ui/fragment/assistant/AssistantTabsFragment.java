package lowered.com.adguard.android.ui.fragment.assistant;

/** AssistantTabsFragment.kt (com.adguard.android.ui.fragment.assistant.AssistantTabsFragment) */
public final class AssistantTabsFragment {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$init();
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment;Lcom/google/android/material/tabs/TabLayout$Tab;I)V */
    public static void C(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "tab";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment) arg1).D(arg3);
                    oA2 = api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$c.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) oA2)[iA0];
                    arg3 = 1;
                    if (iA0 == arg3) { block = 4; continue; }
                case 1:
                    arg3 = 2;
                    if (iA0 != arg3) { block = 3; continue; }
                case 2:
                    iA0 = api.e.l.g3;
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    iA0 = api.e.l.f3;
                case 5:
                    ((api.com.google.android.material.tabs.TabLayout$Tab) arg2).setText(iA0);
                    return;
            }
        }
    }

    /** x(Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment;Lcom/google/android/material/tabs/TabLayout$Tab;I)V */
    public static void x(Object arg1, Object arg2, int arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment.C(arg1, arg2, arg3);
        return;
    }

    /** y(Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment;Lcom/google/android/material/tabs/TabLayout;D)I */
    public static int y(Object arg1, Object arg2, double arg3) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg3);
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment) arg1).A(arg2, Double.longBitsToDouble(bits2));
        return iA0;
    }

    /** z(Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment;I)Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode; */
    public static Object z(Object arg1, int arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment) arg1).D(arg2);
        return arg1;
    }

    /** A(Lcom/google/android/material/tabs/TabLayout;D)I */
    public static int A(Object self, Object tabLayout, double screenPercentage) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(screenPercentage);
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.android.view.View) tabLayout).getLocalVisibleRect(o0);
        iA1 = ((api.android.graphics.Rect) o0).bottom;
        o0 = api.android.util.DisplayMetrics.$allocate();
        ((api.android.util.DisplayMetrics) o0).$init();
        o1 = ((api.androidx.fragment.app.Fragment) self).requireActivity();
        o1 = ((api.android.app.Activity) o1).getWindowManager();
        o1 = ((api.android.view.WindowManager) o1).getDefaultDisplay();
        ((api.android.view.Display) o1).getMetrics(o0);
        i0 = ((api.android.util.DisplayMetrics) o0).heightPixels;
        l0 = Double.doubleToRawLongBits((double) i0);
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(bits2));
        iA2 = (int) Double.longBitsToDouble(l0);
        iA2 = iA2 - iA1;
        return iA2;
    }

    /** B()Lcom/google/android/material/tabs/TabLayoutMediator$TabConfigurationStrategy; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.Q1.j.$allocate();
        ((api.Q1.j) o0).$init(self);
        return o0;
    }

    /** D(I)Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode; */
    public static Object D(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "The position ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o1 = " is unknown, let\'s use the default assistant mode tab";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode.Companion;
                    oA1 = ((api.x5.Countable$a) o1).ofOrNull(arg1, o0);
                    oA1 = bridge.Runtime.cast(oA1, api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode.class);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    oA1 = api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$a.a;
                    oA1 = ((api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$a) oA1).a();
                case 2:
                    return oA1;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.n0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.Z4.NavigationTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    iA2 = api.e.f.p9;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.google.android.material.tabs.TabLayout.class);
                    i0 = api.e.f.T9;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.viewpager2.widget.ViewPager2.class);
                    o1 = api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$d) o1).$init(self, savedInstanceState);
                    api.W4.ListenerExtensions.b(view, o1);
                    view = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (view == null) { block = 2; continue; }
                case 1:
                    o1 = "navigate strategy";
                    view = ((api.android.os.Bundle) view).getSerializable(o1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    view = null;
                case 3:
                    o1 = api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$b.$allocate();
                    o2 = api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$e) o2).$init(self);
                    ((api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$b) o1).$init(view, self, o2);
                    ((api.androidx.viewpager2.widget.ViewPager2) o0).setAdapter(o1);
                    view = api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode.App;
                    iA1 = ((api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode) view).getPosition();
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.viewpager2.widget.ViewPager2) o0).setCurrentItem(iA1, i1);
                    view = api.com.google.android.material.tabs.TabLayoutMediator.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.assistant.AssistantTabsFragment) self).B();
                    ((api.com.google.android.material.tabs.TabLayoutMediator) view).$init(savedInstanceState, o0, o1);
                    ((api.com.google.android.material.tabs.TabLayoutMediator) view).attach();
                    return;
            }
        }
    }
}
