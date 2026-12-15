package lowered.s2;

/** MorePrivacyToolsStoryFragment.kt (s2.f) */
public final class MorePrivacyToolsStoryFragment {
    /** Le7/g; */
    public Object links;
    /** Le7/g; */
    public Object eventsManager;
    /** Lz/e; */
    public Object page;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.Z4.NavigationFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.s2.f$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.s2.f$a) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.s2.MorePrivacyToolsStoryFragment) self).links = o0;
        o0 = api.s2.f$b.$allocate();
        ((api.s2.f$b) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.s2.MorePrivacyToolsStoryFragment) self).eventsManager = o0;
        o0 = api.z.EventRefererPage.CrossPromoStoryModal;
        ((api.s2.MorePrivacyToolsStoryFragment) self).page = o0;
        return;
    }

    /** A(Ls2/f;Landroid/view/View;)V */
    public static void A(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.s2.MorePrivacyToolsStoryFragment) arg1).getEventsManager();
        o1 = api.J3.EventEntity.$allocate();
        o2 = api.z.EventName.CrossPromoStoryViewAllClick;
        o2 = ((api.z.EventName) o2).getTitle();
        o3 = ((api.s2.MorePrivacyToolsStoryFragment) arg1).getPage();
        o3 = ((api.z.EventRefererPage) o3).getTitle();
        ((api.J3.EventEntity) o1).$init(o2, o3);
        ((api.J3.EventsManager) o0).c(o1);
        o4 = api.g5.Navigation.a;
        o5 = ((api.android.view.View) arg2).getContext();
        arg2 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o5, arg2);
        arg1 = ((api.s2.MorePrivacyToolsStoryFragment) arg1).getLinks();
        arg2 = api.z.EventRefererPage.MorePrivacyToolsStory;
        arg2 = ((api.z.EventRefererPage) arg2).getTitle();
        o6 = ((api.D1.Links) arg1).q(arg2);
        i9 = 12;
        i10 = 0;
        o10 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        api.g5.Navigation.F(o4, o5, o6, o7, i8, i9, o10);
        return;
    }

    /** w(Ls2/f;Landroid/view/View;)V */
    public static void w(Object arg1, Object arg2) throws Throwable {
        api.s2.MorePrivacyToolsStoryFragment.A(arg1, arg2);
        return;
    }

    /** x()LJ3/t; */
    public static Object getEventsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.MorePrivacyToolsStoryFragment) self).eventsManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.J3.EventsManager.class);
        return o0;
    }

    /** y()LD1/h; */
    public static Object getLinks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.MorePrivacyToolsStoryFragment) self).links;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.Links.class);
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
        o0 = ((api.s2.MorePrivacyToolsStoryFragment) self).getPage();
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
        iA3 = api.e.g.c1;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        container = "inflate(...)";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, container);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.e9;
        view = ((api.android.view.View) view).findViewById(iA2);
        view = bridge.Runtime.cast(view, api.android.widget.Button.class);
        savedInstanceState = api.s2.e.$allocate();
        ((api.s2.e) savedInstanceState).$init(self);
        ((api.android.view.View) view).setOnClickListener(savedInstanceState);
        return;
    }

    /** z()Lz/e; */
    public static Object getPage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s2.MorePrivacyToolsStoryFragment) self).page;
        return o0;
    }
}
