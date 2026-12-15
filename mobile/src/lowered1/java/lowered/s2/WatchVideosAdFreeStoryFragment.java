package lowered.s2;

/** WatchVideosAdFreeStoryFragment.kt (s2.y) */
public final class WatchVideosAdFreeStoryFragment {
    /** Lz/e; */
    public Object page;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.Z4.NavigationFragment) self).$init();
        o0 = api.z.EventRefererPage.WatchVideosAdFreeStory;
        ((api.s2.WatchVideosAdFreeStoryFragment) self).page = o0;
        return;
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
        o0 = ((api.s2.WatchVideosAdFreeStoryFragment) self).getPage();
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
        iA3 = api.e.g.s2;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        container = "inflate(...)";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, container);
        return inflater;
    }

    /** w()Lz/e; */
    public static Object getPage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.WatchVideosAdFreeStoryFragment) self).page;
        return o0;
    }
}
