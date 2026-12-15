package lowered.s2;

/** BackgroundWorkStoryFragment.kt (s2.c) */
public final class BackgroundWorkStoryFragment {
    /** Le7/g; */
    public Object j;
    /** Landroidx/activity/result/ActivityResultLauncher; */
    public Object batterySettingsLauncher;
    /** Lz/e; */
    public Object page;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.Z4.NavigationFragment) self).$init();
        o0 = api.s2.FragmentExtensions$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.s2.FragmentExtensions$d) o0).$init(o1);
        o2 = api.s2.FragmentViewModelLazy$e.$allocate();
        ((api.s2.FragmentViewModelLazy$e) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.s2.FragmentViewModelLazy$f.$allocate();
        ((api.s2.FragmentViewModelLazy$f) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.BackgroundWorkStoryViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.s2.FragmentViewModelLazy$g.$allocate();
        ((api.s2.FragmentViewModelLazy$g) o4).$init(o2);
        o5 = api.s2.FragmentViewModelLazy$h.$allocate();
        ((api.s2.FragmentViewModelLazy$h) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.s2.BackgroundWorkStoryFragment) self).j = o0;
        o0 = api.androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult.$allocate();
        ((api.androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult) o0).$init();
        o1 = api.s2.a.$allocate();
        ((api.s2.a) o1).$init(self);
        o0 = ((api.androidx.fragment.app.Fragment) self).registerForActivityResult(o0, o1);
        o1 = "registerForActivityResult(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        ((api.s2.BackgroundWorkStoryFragment) self).batterySettingsLauncher = o0;
        o0 = api.z.EventRefererPage.StayAlwaysProtectedStory;
        ((api.s2.BackgroundWorkStoryFragment) self).page = o0;
        return;
    }

    /** B(Ls2/c;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
                    arg2 = api.k3.DeviceName.Companion;
                    iA1 = ((api.k3.DeviceName$a) arg2).c();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.f.B0;
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = ((api.s2.BackgroundWorkStoryFragment) arg1).c();
                    o0 = api.x3.BundleExtensions.i(o0, o1);
                    ((api.Z4.NavigationFragment) arg1).o(iA1, o0);
                    block = 4; continue;
                case 2:
                    arg2 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    o0 = api.g5.Navigation.a;
                    arg1 = ((api.s2.BackgroundWorkStoryFragment) arg1).batterySettingsLauncher;
                    o1 = api.s2.BackgroundWorkStoryFragment$b.e;
                    ((api.g5.Navigation) o0).k(arg2, arg1, o1);
                case 4:
                    return;
            }
        }
    }

    /** w(Ls2/c;Landroid/view/View;)V */
    public static void w(Object arg1, Object arg2) throws Throwable {
        api.s2.BackgroundWorkStoryFragment.B(arg1, arg2);
        return;
    }

    /** x(Ls2/c;Landroidx/activity/result/ActivityResult;)V */
    public static void x(Object arg1, Object arg2) throws Throwable {
        api.s2.BackgroundWorkStoryFragment.y(arg1, arg2);
        return;
    }

    /** y(Ls2/c;Landroidx/activity/result/ActivityResult;)V */
    public static void y(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg1 = ((api.s2.BackgroundWorkStoryFragment) arg1).getVm();
        ((api.I2.BackgroundWorkStoryViewModel) arg1).f();
        return;
    }

    /** A()LI2/n; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.BackgroundWorkStoryFragment) self).j;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.BackgroundWorkStoryViewModel.class);
        return o0;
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
        o0 = ((api.s2.BackgroundWorkStoryFragment) self).getPage();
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
        iA3 = api.e.g.q0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        container = "inflate(...)";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, container);
        return inflater;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.s2.BackgroundWorkStoryFragment) self).getVm();
        ((api.I2.BackgroundWorkStoryViewModel) o0).g();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
        savedInstanceState = ((api.s2.BackgroundWorkStoryFragment) self).getVm();
        savedInstanceState = ((api.I2.BackgroundWorkStoryViewModel) savedInstanceState).getCloseRequest();
        o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o1 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o1 = api.s2.BackgroundWorkStoryFragment$a.$allocate();
        ((api.s2.BackgroundWorkStoryFragment$a) o1).$init(self);
        o2 = api.s2.BackgroundWorkStoryFragment$c.$allocate();
        ((api.s2.BackgroundWorkStoryFragment$c) o2).$init(o1);
        ((api.g5.RealTimeLiveData) savedInstanceState).observe(o0, o2);
        iA2 = api.e.f.e9;
        view = ((api.android.view.View) view).findViewById(iA2);
        view = bridge.Runtime.cast(view, api.android.widget.Button.class);
        savedInstanceState = api.s2.b.$allocate();
        ((api.s2.b) savedInstanceState).$init(self);
        ((api.android.view.View) view).setOnClickListener(savedInstanceState);
        return;
    }

    /** z()Lz/e; */
    public static Object getPage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.BackgroundWorkStoryFragment) self).page;
        return o0;
    }
}
