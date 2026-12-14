package lowered.com.adguard.mobile.multikit.common.ui.stories;

/** com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment */
public final class StoryViewerFragment {
    /** Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$a; */
    public static Object p;
    /** Le7/g; */
    public Object j;
    /** Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer; */
    public Object k;
    /** Landroid/view/Window; */
    public Object l;
    /** Ljava/lang/Integer; */
    public Object m;
    /** Ljava/lang/Boolean; */
    public Object n;
    /** Ljava/lang/Boolean; */
    public Object o;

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
        ((api.Z4.k) self).$init();
        o0 = api.v3.r.$allocate();
        i1 = 0;
        o1 = null;
        ((api.v3.r) o0).$init(o1);
        o2 = api.v3.n.$allocate();
        ((api.v3.n) o2).$init(self);
        o3 = api.e7.k.NONE;
        o4 = api.v3.o.$allocate();
        ((api.v3.o) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.c5.s.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        o4 = api.v3.p.$allocate();
        ((api.v3.p) o4).$init(o2);
        o5 = api.v3.q.$allocate();
        ((api.v3.q) o5).$init(o1, o2);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) arg1).k;
                    if (o0 != arg2) { block = 4; continue; }
                case 1:
                    iA1 = ((api.kotlin.jvm.internal.D) arg3).e;
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 1;
                    ((api.kotlin.jvm.internal.D) arg3).e = iA1;
                    iA1 = 0;
                    arg2 = null;
                    iA2 = 2;
                    i0 = 0;
                    o0 = null;
                    api.com.adguard.mobile.multikit.common.ui.extension.i.b(arg1, iA1, o0, iA2, o0);
                case 4:
                    return;
            }
        }
    }

    /** w(Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;)Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) arg1).k;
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
    public static Object C(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$b.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$b) o0).$init(self, arg1);
        return o0;
    }

    /** D()Lc5/h; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).E();
        o0 = ((api.c5.s) o0).b();
        return o0;
    }

    /** E()Lc5/s; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).j;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.c5.s.class);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).k;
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).k;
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
    public static void H(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.android.view.View) arg1).getId();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    arg1 = ((api.androidx.fragment.app.FragmentManager) o0).findFragmentById(iA1);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).beginTransaction();
                    arg1 = ((api.androidx.fragment.app.FragmentTransaction) o0).remove(arg1);
                    ((api.androidx.fragment.app.FragmentTransaction) arg1).commitNowAllowingStateLoss();
                case 3:
                    return;
            }
        }
    }

    /** I(ILandroid/widget/FrameLayout;)V */
    public static void I(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).D();
                    o0 = ((api.c5.h) o0).g();
                    o0 = ((api.androidx.lifecycle.LiveData) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.e5.e.class);
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.e5.e) o0).a();
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    i0 = ((api.java.util.List) o0).size();
                    if (arg1 < 0) { block = 6; continue; }
                case 3:
                    if (arg1 >= i0) { block = 6; continue; }
                case 4:
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    iA2 = ((api.android.view.View) arg2).getId();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    o0 = ((api.androidx.fragment.app.FragmentManager) o0).beginTransaction();
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.b.p;
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.stories.b$a) o1).a(arg1);
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.b.class;
                    oA1 = ((api.androidx.fragment.app.FragmentTransaction) o0).replace$2(iA2, o1, oA1);
                    ((api.androidx.fragment.app.FragmentTransaction) oA1).commitNowAllowingStateLoss();
                case 6:
                    return;
            }
        }
    }

    /** J(Lc5/p;)V */
    public static void J(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.c5.p) arg1).b();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) o0).setHasPrev(i1);
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).k;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.c5.p) arg1).a();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) o0).setHasNext(iA1);
                case 4:
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.i3.g.A;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).D();
                    o1 = api.c5.l.Lifecycle;
                    ((api.c5.h) o0).l(o1);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).k;
                    i1 = 0;
                    o1 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).k = o1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) o0).y();
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).D();
                    ((api.c5.h) o0).e();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).D();
                    o2 = api.c5.l.PagerDrag;
                    ((api.c5.h) o0).j(o2);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).D();
                    o2 = api.c5.l.UserLongPress;
                    ((api.c5.h) o0).j(o2);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).l;
                    if (o0 == null) { block = 11; continue; }
                case 3:
                    i2 = api.android.os.Build$VERSION.SDK_INT;
                    i3 = 30;
                    if (i2 < i3) { block = 5; continue; }
                case 4:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).E();
                    o2 = ((api.c5.s) o2).a();
                    i2 = ((api.e5.d) o2).a();
                    api.androidx.core.view.WindowCompat.setDecorFitsSystemWindows(o0, i2);
                case 5:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).m;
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).n;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.androidx.core.view.WindowInsetsControllerCompat) o2).setAppearanceLightStatusBars(i0);
                case 9:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).o;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    ((api.androidx.core.view.WindowInsetsControllerCompat) o2).setAppearanceLightNavigationBars(i0);
                case 11:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).l = o1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).m = o1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).n = o1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).o = o1;
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    return;
            }
        }
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).D();
        o1 = api.c5.l.Lifecycle;
        ((api.c5.h) o0).l(o1);
        ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).D();
        o1 = api.c5.l.Lifecycle;
        ((api.c5.h) o0).j(o1);
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    arg2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).D();
                    o0 = api.c5.l.Lifecycle;
                    ((api.c5.h) arg2).l(o0);
                    arg2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).D();
                    ((api.c5.h) arg2).e();
                    arg2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).D();
                    o0 = api.c5.l.PagerDrag;
                    ((api.c5.h) arg2).j(o0);
                    arg2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).D();
                    o0 = api.c5.l.UserLongPress;
                    ((api.c5.h) arg2).j(o0);
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (arg2 == null) { block = 5; continue; }
                case 1:
                    arg2 = ((api.android.app.Activity) arg2).getWindow();
                    if (arg2 == null) { block = 5; continue; }
                case 2:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).l = arg2;
                    o0 = api.androidx.core.view.WindowInsetsControllerCompat.$allocate();
                    o1 = ((api.android.view.Window) arg2).getDecorView();
                    ((api.androidx.core.view.WindowInsetsControllerCompat) o0).$init(arg2, o1);
                    i1 = ((api.androidx.core.view.WindowInsetsControllerCompat) o0).isAppearanceLightStatusBars();
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).n = o1;
                    i1 = ((api.androidx.core.view.WindowInsetsControllerCompat) o0).isAppearanceLightNavigationBars();
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).o = o1;
                    i1 = api.android.os.Build$VERSION.SDK_INT;
                    i2 = 30;
                    if (i1 >= i2) { block = 4; continue; }
                case 3:
                    o1 = ((api.android.view.Window) arg2).getDecorView();
                    i1 = ((api.android.view.View) o1).getSystemUiVisibility();
                    i1 = i1 & 1792;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).m = o1;
                case 4:
                    i1 = 0;
                    o1 = null;
                    api.androidx.core.view.WindowCompat.setDecorFitsSystemWindows(arg2, i1);
                    ((api.androidx.core.view.WindowInsetsControllerCompat) o0).setAppearanceLightStatusBars(i1);
                    ((api.androidx.core.view.WindowInsetsControllerCompat) o0).setAppearanceLightNavigationBars(i1);
                case 5:
                    iA2 = api.i3.f.X;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer.class);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).k = arg1;
                    api.kotlin.jvm.internal.p.d(arg1);
                    arg2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).C(arg1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg1).setListener(arg2);
                    arg2 = api.kotlin.jvm.internal.D.$allocate();
                    ((api.kotlin.jvm.internal.D) arg2).$init();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).D();
                    o0 = ((api.c5.h) o0).d();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o2 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    o3 = api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$c.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$c) o3).$init(self, arg1, arg2);
                    o4 = api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$g.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$g) o4).$init(o3);
                    ((api.g5.l) o0).observe(o1, o4);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).D();
                    o0 = ((api.c5.h) o0).b();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    o2 = api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$d.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$d) o2).$init(self, arg1);
                    o3 = api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$g.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$g) o3).$init(o2);
                    ((api.g5.l) o0).observe(o1, o3);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).D();
                    o0 = ((api.c5.h) o0).g();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o2 = api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$e.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$e) o2).$init(self, arg1, arg2);
                    o3 = api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$g.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$g) o3).$init(o2);
                    ((api.androidx.lifecycle.LiveData) o0).observe(o1, o3);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).D();
                    o0 = ((api.c5.h) o0).a();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o2 = api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$f.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$f) o2).$init(self, arg1, arg2);
                    arg1 = api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$g.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$g) arg1).$init(o2);
                    ((api.androidx.lifecycle.LiveData) o0).observe(o1, arg1);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) self).D();
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    ((api.c5.h) arg1).h(arg2);
                    return;
            }
        }
    }
}
