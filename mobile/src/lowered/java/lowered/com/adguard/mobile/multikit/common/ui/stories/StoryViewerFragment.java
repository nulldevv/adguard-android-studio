package lowered.com.adguard.mobile.multikit.common.ui.stories;

/** StoryViewerFragment.kt (com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) */
public final class StoryViewerFragment {
    /** Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$a; */
    public static Object p;
    /** Le7/g; */
    public Object j;
    /** Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer; */
    public Object pagerContainer;
    /** Landroid/view/Window; */
    public Object hostWindow;
    /** Ljava/lang/Integer; */
    public Object hostLayoutFlags;
    /** Ljava/lang/Boolean; */
    public Object hostLightStatusBars;
    /** Ljava/lang/Boolean; */
    public Object hostLightNavigationBars;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$a) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.p = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.Z4.NavigationFragment) self).$init();
        o0 = api.v3.FragmentExtensions$r.$allocate();
        i1 = 0;
        o1 = null;
        ((api.v3.FragmentExtensions$r) o0).$init(o1);
        o2 = api.v3.FragmentViewModelLazy$n.$allocate();
        ((api.v3.FragmentViewModelLazy$n) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.v3.FragmentViewModelLazy$o.$allocate();
        ((api.v3.FragmentViewModelLazy$o) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.c5.StoryViewerViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.v3.FragmentViewModelLazy$p.$allocate();
        ((api.v3.FragmentViewModelLazy$p) o4).$init(o2);
        o5 = api.v3.FragmentViewModelLazy$q.$allocate();
        ((api.v3.FragmentViewModelLazy$q) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).j = o0;
        return;
    }

    /** A(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;ILandroid/widget/FrameLayout;)V */
    public static void A(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) arg1).I(arg2, arg3);
        return;
    }

    /** B(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Lc5/p;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) arg1).J(arg2);
        return;
    }

    /** F(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Lkotlin/jvm/internal/D;)V */
    public static void F(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) arg1).pagerContainer;
                    if (o0 != arg2) { block = 4; continue; }
                case 1:
                    iA1 = ((api.kotlin.jvm.internal.Ref$D) arg3).e;
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 1;
                    ((api.kotlin.jvm.internal.Ref$D) arg3).e = iA1;
                    iA1 = 0;
                    arg2 = null;
                    iA2 = 2;
                    i0 = 0;
                    o0 = null;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(arg1, iA1, o0, iA2, o0);
                case 4:
                    return;
            }
        }
    }

    /** w(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;)Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) arg1).pagerContainer;
        return arg1;
    }

    /** x(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Lkotlin/jvm/internal/D;)V */
    public static void x(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.F(arg1, arg2, arg3);
        return;
    }

    /** y(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;)V */
    public static void y(Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) arg1).G();
        return;
    }

    /** z(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;Landroid/widget/FrameLayout;)V */
    public static void z(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) arg1).H(arg2);
        return;
    }

    /** C(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b; */
    public static Object C(Object self, Object pager) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$b.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$b) o0).$init(self, pager);
        return o0;
    }

    /** D()Lc5/h; */
    public static Object getPlayer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).getVm();
        o0 = ((api.c5.StoryViewerViewModel) o0).b();
        return o0;
    }

    /** E()Lc5/s; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).j;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.c5.StoryViewerViewModel.class);
        return o0;
    }

    /** G()V */
    public static void G(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).pagerContainer;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) o0).getCurrentPageContainer();
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).H(o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).pagerContainer;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) o0).getAdjacentPageContainer();
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).H(o1);
                    return;
            }
        }
    }

    /** H(Landroid/widget/FrameLayout;)V */
    public static void H(Object self, Object container) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (container == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.android.view.View) container).getId();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    container = ((api.androidx.fragment.app.FragmentManager) o0).findFragmentById(iA1);
                    if (container == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).beginTransaction();
                    container = ((api.androidx.fragment.app.FragmentTransaction) o0).remove(container);
                    ((api.androidx.fragment.app.FragmentTransaction) container).commitNowAllowingStateLoss();
                case 3:
                    return;
            }
        }
    }

    /** I(ILandroid/widget/FrameLayout;)V */
    public static void I(Object self, int index, Object container) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).getPlayer();
                    o0 = ((api.c5.StoriesPlayer) o0).g();
                    o0 = ((api.androidx.lifecycle.LiveData) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.e5.StoryViewerContent.class);
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.e5.StoryViewerContent) o0).a();
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    i0 = ((api.java.util.List) o0).size();
                    if (index < 0) { block = 6; continue; }
                case 3:
                    if (index >= i0) { block = 6; continue; }
                case 4:
                    if (container == null) { block = 6; continue; }
                case 5:
                    iA2 = ((api.android.view.View) container).getId();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).beginTransaction();
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.StoryGroupFragment.p;
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryGroupFragment$a) o1).a(index);
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.StoryGroupFragment.class;
                    oA1 = ((api.androidx.fragment.app.FragmentTransaction) o0).replace$2(iA2, o1, oA1);
                    ((api.androidx.fragment.app.FragmentTransaction) oA1).commitNowAllowingStateLoss();
                case 6:
                    return;
            }
        }
    }

    /** J(Lc5/p;)V */
    public static void J(Object self, Object position) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).pagerContainer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.c5.StoryPosition) position).b();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) o0).setHasPrev(i1);
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).pagerContainer;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.c5.StoryPosition) position).a();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) o0).setHasNext(iA1);
                case 4:
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.i3.g.A;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).getPlayer();
                    o1 = api.c5.StoryPauseReason.Lifecycle;
                    ((api.c5.StoriesPlayer) o0).l(o1);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).pagerContainer;
                    i1 = 0;
                    o1 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).pagerContainer = o1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) o0).y();
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).getPlayer();
                    ((api.c5.StoriesPlayer) o0).e();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).getPlayer();
                    o2 = api.c5.StoryPauseReason.PagerDrag;
                    ((api.c5.StoriesPlayer) o0).j(o2);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).getPlayer();
                    o2 = api.c5.StoryPauseReason.UserLongPress;
                    ((api.c5.StoriesPlayer) o0).j(o2);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).hostWindow;
                    if (o0 == null) { block = 11; continue; }
                case 3:
                    i2 = api.android.os.Build$VERSION.SDK_INT;
                    i3 = 30;
                    if (i2 < i3) { block = 5; continue; }
                case 4:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).getVm();
                    o2 = ((api.c5.StoryViewerViewModel) o2).a();
                    i2 = ((api.e5.StoryViewerConfig) o2).getHostDecorFitsSystemWindows();
                    api.androidx.core.view.WindowCompat.setDecorFitsSystemWindows(o0, i2);
                case 5:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).hostLayoutFlags;
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o3 = ((api.android.view.Window) o0).getDecorView();
                    o4 = ((api.android.view.Window) o0).getDecorView();
                    i4 = ((api.android.view.View) o4).getSystemUiVisibility();
                    i4 = i4 & -1793;
                    i2 = i2 | i4;
                    ((api.android.view.View) o3).setSystemUiVisibility(i2);
                case 7:
                    o2 = api.androidx.core.view.WindowInsetsControllerCompat.$allocate();
                    o3 = ((api.android.view.Window) o0).getDecorView();
                    ((api.androidx.core.view.WindowInsetsControllerCompat) o2).$init(o0, o3);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).hostLightStatusBars;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.androidx.core.view.WindowInsetsControllerCompat) o2).setAppearanceLightStatusBars(i0);
                case 9:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).hostLightNavigationBars;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.androidx.core.view.WindowInsetsControllerCompat) o2).setAppearanceLightNavigationBars(i0);
                case 11:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).hostWindow = o1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).hostLayoutFlags = o1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).hostLightStatusBars = o1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).hostLightNavigationBars = o1;
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    return;
            }
        }
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).getPlayer();
        o1 = api.c5.StoryPauseReason.Lifecycle;
        ((api.c5.StoriesPlayer) o0).l(o1);
        ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).getPlayer();
        o1 = api.c5.StoryPauseReason.Lifecycle;
        ((api.c5.StoriesPlayer) o0).j(o1);
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).getPlayer();
                    o0 = api.c5.StoryPauseReason.Lifecycle;
                    ((api.c5.StoriesPlayer) savedInstanceState).l(o0);
                    savedInstanceState = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).getPlayer();
                    ((api.c5.StoriesPlayer) savedInstanceState).e();
                    savedInstanceState = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).getPlayer();
                    o0 = api.c5.StoryPauseReason.PagerDrag;
                    ((api.c5.StoriesPlayer) savedInstanceState).j(o0);
                    savedInstanceState = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).getPlayer();
                    o0 = api.c5.StoryPauseReason.UserLongPress;
                    ((api.c5.StoriesPlayer) savedInstanceState).j(o0);
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (savedInstanceState == null) { block = 5; continue; }
                case 1:
                    savedInstanceState = ((api.android.app.Activity) savedInstanceState).getWindow();
                    if (savedInstanceState == null) { block = 5; continue; }
                case 2:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).hostWindow = savedInstanceState;
                    o0 = api.androidx.core.view.WindowInsetsControllerCompat.$allocate();
                    o1 = ((api.android.view.Window) savedInstanceState).getDecorView();
                    ((api.androidx.core.view.WindowInsetsControllerCompat) o0).$init(savedInstanceState, o1);
                    i1 = ((api.androidx.core.view.WindowInsetsControllerCompat) o0).isAppearanceLightStatusBars();
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).hostLightStatusBars = o1;
                    i1 = ((api.androidx.core.view.WindowInsetsControllerCompat) o0).isAppearanceLightNavigationBars();
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).hostLightNavigationBars = o1;
                    i1 = api.android.os.Build$VERSION.SDK_INT;
                    i2 = 30;
                    if (i1 >= i2) { block = 4; continue; }
                case 3:
                    o1 = ((api.android.view.Window) savedInstanceState).getDecorView();
                    i1 = ((api.android.view.View) o1).getSystemUiVisibility();
                    i1 = i1 & 1792;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).hostLayoutFlags = o1;
                case 4:
                    i1 = 0;
                    o1 = null;
                    api.androidx.core.view.WindowCompat.setDecorFitsSystemWindows(savedInstanceState, i1);
                    ((api.androidx.core.view.WindowInsetsControllerCompat) o0).setAppearanceLightStatusBars(i1);
                    ((api.androidx.core.view.WindowInsetsControllerCompat) o0).setAppearanceLightNavigationBars(i1);
                case 5:
                    iA2 = api.i3.f.X;
                    view = ((api.android.view.View) view).findViewById(iA2);
                    view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer.class);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).pagerContainer = view;
                    api.kotlin.jvm.internal.Intrinsics.d(view);
                    savedInstanceState = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).C(view);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) view).setListener(savedInstanceState);
                    savedInstanceState = api.kotlin.jvm.internal.Ref$D.$allocate();
                    ((api.kotlin.jvm.internal.Ref$D) savedInstanceState).$init();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).getPlayer();
                    o0 = ((api.c5.StoriesPlayer) o0).d();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o2 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o3 = api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$c.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$c) o3).$init(self, view, savedInstanceState);
                    o4 = api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$g.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$g) o4).$init(o3);
                    ((api.g5.RealTimeLiveData) o0).observe(o1, o4);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).getPlayer();
                    o0 = ((api.c5.StoriesPlayer) o0).b();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$d.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$d) o2).$init(self, view);
                    o3 = api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$g.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$g) o3).$init(o2);
                    ((api.g5.RealTimeLiveData) o0).observe(o1, o3);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).getPlayer();
                    o0 = ((api.c5.StoriesPlayer) o0).g();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o2 = api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$e.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$e) o2).$init(self, view, savedInstanceState);
                    o3 = api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$g.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$g) o3).$init(o2);
                    ((api.androidx.lifecycle.LiveData) o0).observe(o1, o3);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).getPlayer();
                    o0 = ((api.c5.StoriesPlayer) o0).a();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o2 = api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$f.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$f) o2).$init(self, view, savedInstanceState);
                    view = api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$g.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$g) view).$init(o2);
                    ((api.androidx.lifecycle.LiveData) o0).observe(o1, view);
                    view = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).getPlayer();
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    ((api.c5.StoriesPlayer) view).h(savedInstanceState);
                    return;
            }
        }
    }
}
