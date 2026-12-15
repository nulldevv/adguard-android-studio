package lowered.s2;

/** UnlockAdvancedFeaturesStoryFragment.kt (s2.w) */
public final class UnlockAdvancedFeaturesStoryFragment {
    /** Ls2/w$a; */
    public static Object n;
    /** Le7/g; */
    public Object links;
    /** Le7/g; */
    public Object plusManager;
    /** Le7/g; */
    public Object settingsManager;
    /** Lz/e; */
    public Object page;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.s2.UnlockAdvancedFeaturesStoryFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.s2.UnlockAdvancedFeaturesStoryFragment$a) o0).$init(o1);
        api.s2.UnlockAdvancedFeaturesStoryFragment.n = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.Z4.NavigationFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.s2.w$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.s2.w$c) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.s2.UnlockAdvancedFeaturesStoryFragment) self).links = o0;
        o0 = api.s2.w$d.$allocate();
        ((api.s2.w$d) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.s2.UnlockAdvancedFeaturesStoryFragment) self).plusManager = o0;
        o0 = api.s2.w$e.$allocate();
        ((api.s2.w$e) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.s2.UnlockAdvancedFeaturesStoryFragment) self).settingsManager = o0;
        o0 = api.z.EventRefererPage.UnlockAdvancedFeaturesStory;
        ((api.s2.UnlockAdvancedFeaturesStoryFragment) self).page = o0;
        return;
    }

    /** A()LD1/h; */
    public static Object getLinks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.UnlockAdvancedFeaturesStoryFragment) self).links;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.Links.class);
        return o0;
    }

    /** D()La1/a; */
    public static Object getSettingsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.UnlockAdvancedFeaturesStoryFragment) self).settingsManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.a1.SettingsManager.class);
        return o0;
    }

    /** w(Ls2/w;Ls2/x;Landroid/view/View;)V */
    public static void w(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.s2.UnlockAdvancedFeaturesStoryFragment.y(arg1, arg2, arg3);
        return;
    }

    /** y(Ls2/w;Ls2/x;Landroid/view/View;)V */
    public static void y(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$variant";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o1 = api.g5.Navigation.a;
        o2 = ((api.android.view.View) arg3).getContext();
        arg3 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o2, arg3);
        o3 = ((api.s2.UnlockAdvancedFeaturesStoryFragment) arg1).E(arg2);
        i6 = 12;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        api.g5.Navigation.F(o1, o2, o3, o4, i5, i6, o7);
        return;
    }

    /** B()Lz/e; */
    public static Object getPage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.UnlockAdvancedFeaturesStoryFragment) self).page;
        return o0;
    }

    /** C()LK0/a; */
    public static Object getPlusManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.UnlockAdvancedFeaturesStoryFragment) self).plusManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.K0.PlusManager.class);
        return o0;
    }

    /** E(Ls2/x;)Ljava/lang/String; */
    public static Object E(Object self, Object variant) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s2.UnlockAdvancedFeaturesStoryFragment$b.a;
                    iA1 = ((api.java.lang.Enum) variant).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    variant = ((api.s2.UnlockAdvancedFeaturesStoryFragment) self).getLinks();
                    o0 = ((api.s2.UnlockAdvancedFeaturesStoryFragment) self).getPlusManager();
                    o0 = ((api.K0.PlusManager) o0).cb();
                    o0 = api.g.PlusStateExtensions.a(o0);
                    o1 = ((api.s2.UnlockAdvancedFeaturesStoryFragment) self).getSettingsManager();
                    o1 = ((api.a1.SettingsManager) o1).getApplicationId();
                    o2 = ((api.s2.UnlockAdvancedFeaturesStoryFragment) self).getSettingsManager();
                    i2 = ((api.a1.SettingsManager) o2).P3();
                    variant = ((api.D1.Links) variant).F(o0, o1, i2);
                    block = 5; continue;
                case 3:
                    variant = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) variant).$init();
                    throw (Throwable) variant;
                case 4:
                    variant = ((api.s2.UnlockAdvancedFeaturesStoryFragment) self).getLinks();
                    o0 = ((api.s2.UnlockAdvancedFeaturesStoryFragment) self).getSettingsManager();
                    o0 = ((api.a1.SettingsManager) o0).getApplicationId();
                    o1 = "promo";
                    variant = ((api.D1.Links) variant).r(o0, o1);
                case 5:
                    return variant;
            }
        }
    }

    /** b(Landroidx/lifecycle/LifecycleOwner;Lm3/e;LJ3/k;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        api.s2.StoryPage$a.c(self, arg1, arg2, arg3);
        return;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.s2.StoryPage$a.a(self);
        return o0;
    }

    /** d()LJ3/k; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.UnlockAdvancedFeaturesStoryFragment) self).getPage();
        return o0;
    }

    /** i(LM5/a;LJ3/k;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        api.s2.StoryPage$a.b(self, arg1, arg2);
        return;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.n2;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        container = "inflate(...)";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, container);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object page, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "page";
        api.kotlin.jvm.internal.Intrinsics.g(page, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(page, savedInstanceState);
        iA2 = api.e.f.e9;
        page = ((api.android.view.View) page).findViewById(iA2);
        savedInstanceState = "findViewById(...)";
        api.kotlin.jvm.internal.Intrinsics.f(page, savedInstanceState);
        page = bridge.Runtime.cast(page, api.android.widget.Button.class);
        savedInstanceState = ((api.s2.UnlockAdvancedFeaturesStoryFragment) self).z();
        ((api.s2.UnlockAdvancedFeaturesStoryFragment) self).x(page, savedInstanceState);
        return;
    }

    /** x(Landroid/widget/Button;Ls2/x;)V */
    public static void x(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.s2.UnlockButtonVariant) arg2).getTitleRes();
        ((api.android.widget.TextView) arg1).setText(i0);
        o0 = api.s2.v.$allocate();
        ((api.s2.v) o0).$init(self, arg2);
        ((api.android.view.View) arg1).setOnClickListener(o0);
        return;
    }

    /** z()Ls2/x; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = "arg_unlock_button_variant";
                    o0 = ((api.android.os.Bundle) o0).getSerializable(o2);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    i2 = (o0 instanceof api.s2.UnlockButtonVariant ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.s2.UnlockButtonVariant.class);
                case 5:
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = api.s2.UnlockButtonVariant.Buy;
                case 7:
                    return o1;
            }
        }
    }
}
