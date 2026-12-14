package lowered.com.adguard.mobile.multikit.common.ui.stories;

/** com.adguard.mobile.multikit.common.ui.stories.b */
public final class b {
    /** Lcom/adguard/mobile/multikit/common/ui/stories/b$a; */
    public static Object p;
    /** Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView; */
    public Object j;
    /** Landroid/view/ViewGroup; */
    public Object k;
    /** Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay; */
    public Object l;
    /** Lc5/p; */
    public Object m;
    /** Ljava/lang/Integer; */
    public Object n;
    public int o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.mobile.multikit.common.ui.stories.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.stories.b$a) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.stories.b.p = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.Z4.k) self).$init();
        return;
    }

    /** A(Lcom/adguard/mobile/multikit/common/ui/stories/b;)Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) arg1).l;
        return arg1;
    }

    /** B(Lcom/adguard/mobile/multikit/common/ui/stories/b;)Lc5/h; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) arg1).F();
        return arg1;
    }

    /** C(Lcom/adguard/mobile/multikit/common/ui/stories/b;)Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) arg1).j;
        return arg1;
    }

    /** D(Lcom/adguard/mobile/multikit/common/ui/stories/b;Le5/c;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.b) arg1).K(arg2);
        return;
    }

    /** H(Lcom/adguard/mobile/multikit/common/ui/stories/b;Landroid/view/View;)V */
    public static void H(Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, arg2);
                    iA1 = ((api.androidx.fragment.app.Fragment) arg1).isAdded();
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) arg1).F();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg2 = api.d5.b.CloseButton;
                    ((api.c5.h) arg1).i(arg2);
                case 3:
                    return;
            }
        }
    }

    /** I(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object I(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = "topBar";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "insets";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        i0 = api.androidx.core.view.WindowInsetsCompat$Type.statusBars();
        o0 = ((api.androidx.core.view.WindowInsetsCompat) arg2).getInsets(i0);
        o1 = "getInsets(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        i0 = ((api.androidx.core.graphics.Insets) o0).top;
        i1 = ((api.android.view.View) arg1).getPaddingLeft();
        i2 = ((api.android.view.View) arg1).getPaddingRight();
        i3 = ((api.android.view.View) arg1).getPaddingBottom();
        ((api.android.view.View) arg1).setPadding(i1, i0, i2, i3);
        return arg2;
    }

    /** J(Lcom/adguard/mobile/multikit/common/ui/stories/b;Landroid/view/ViewGroup;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object J(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "$container";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    arg3 = "insets";
                    api.kotlin.jvm.internal.p.g(arg4, arg3);
                    iA2 = api.androidx.core.view.WindowInsetsCompat$Type.navigationBars();
                    arg3 = ((api.androidx.core.view.WindowInsetsCompat) arg4).getInsets(iA2);
                    o0 = "getInsets(...)";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    iA2 = ((api.androidx.core.graphics.Insets) arg3).bottom;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.b) arg1).o = iA2;
                    iA2 = 0;
                    arg3 = null;
                    arg2 = ((api.android.view.ViewGroup) arg2).getChildAt(iA2);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    iA0 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) arg1).o;
                    iA2 = ((api.android.view.View) arg2).getPaddingLeft();
                    i0 = ((api.android.view.View) arg2).getPaddingTop();
                    i1 = ((api.android.view.View) arg2).getPaddingRight();
                    ((api.android.view.View) arg2).setPadding(iA2, i0, i1, iA0);
                case 2:
                    return arg4;
            }
        }
    }

    /** w(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object w(Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.adguard.mobile.multikit.common.ui.stories.b.I(arg1, arg2);
        return arg1;
    }

    /** x(Lcom/adguard/mobile/multikit/common/ui/stories/b;Landroid/view/ViewGroup;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object x(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = api.com.adguard.mobile.multikit.common.ui.stories.b.J(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** y(Lcom/adguard/mobile/multikit/common/ui/stories/b;Landroid/view/View;)V */
    public static void y(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.stories.b.H(arg1, arg2);
        return;
    }

    /** z(Lcom/adguard/mobile/multikit/common/ui/stories/b;)I */
    public static int z(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) arg1).E();
        return iA0;
    }

    /** E()I */
    public static int E(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "kit_story_group_index";
                    i0 = ((api.android.os.BaseBundle) o0).getInt(o1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** F()Lc5/h; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getParentFragment();
                    i1 = (o0 instanceof api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment) o0).D();
                case 5:
                    return o2;
            }
        }
    }

    /** G(Ljava/lang/String;)Landroidx/fragment/app/Fragment; */
    public static Object G(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.mobile.multikit.common.ui.stories.b.class;
                    o0 = ((api.java.lang.Class) o0).getClassLoader();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    try {
                        o2 = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                        o2 = ((api.androidx.fragment.app.FragmentManager) o2).getFragmentFactory();
                        o1 = ((api.androidx.fragment.app.FragmentFactory) o2).instantiate(o0, arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    return o1;
            }
        }
    }

    /** K(Le5/c;)V */
    public static void K(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0, i4 = 0, iA1 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.e5.c) arg1).b();
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.c$b.a;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).j;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) arg1).c();
                case 5:
                    return;
                case 6:
                    o0 = ((api.e5.c) arg1).a();
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).j;
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).F();
                    if (o2 != null) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    i3 = ((api.c5.p) o0).c();
                    i4 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).E();
                    if (i3 == i4) { block = 16; continue; }
                case 13:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).n;
                    if (arg1 != null) { block = 15; continue; }
                case 14:
                    iA1 = 0;
                    arg1 = null;
                    o0 = api.java.lang.Integer.valueOf(iA1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).n = o0;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).L(iA1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) o1).setCurrent(iA1);
                case 15:
                    return;
                case 16:
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).m;
                    i3 = api.kotlin.jvm.internal.p.b(o0, o3);
                    if (i3 != 0) { block = 22; continue; }
                case 17:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).m = o0;
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).n;
                    i4 = ((api.c5.p) o0).d();
                    if (o3 != null) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    if (i3 == i4) { block = 21; continue; }
                case 20:
                    i3 = ((api.c5.p) o0).d();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).n = o3;
                    i3 = ((api.c5.p) o0).d();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).L(i3);
                case 21:
                    i0 = ((api.c5.p) o0).d();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) o1).setCurrent(i0);
                case 22:
                    o0 = ((api.c5.h) o2).a();
                    o0 = ((api.androidx.lifecycle.LiveData) o0).getValue();
                    if (o0 == arg1) { block = 24; continue; }
                case 23:
                    return;
                case 24:
                    arg1 = ((api.e5.c) arg1).b();
                    o0 = api.com.adguard.mobile.multikit.common.ui.stories.c$a.a;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 26; continue; }
                case 25:
                    l3 = ((api.c5.h) o2).c();
                    iA1 = Float.floatToRawIntBits(((api.c5.h) o2).f());
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) o1).d(l3, Float.intBitsToFloat(iA1));
                    block = 27; continue;
                case 26:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) o1).c();
                    iA1 = Float.floatToRawIntBits(((api.c5.h) o2).f());
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) o1).setProgress(Float.intBitsToFloat(iA1));
                case 27:
                    return;
            }
        }
    }

    /** L(I)V */
    public static void L(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.Fragment) self).isAdded();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).k;
                    if (o0 == null) { block = 17; continue; }
                case 3:
                    i0 = ((api.android.view.View) o0).getId();
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).F();
                    if (o1 == null) { block = 17; continue; }
                case 4:
                    o1 = ((api.c5.h) o1).g();
                    if (o1 == null) { block = 17; continue; }
                case 5:
                    o1 = ((api.androidx.lifecycle.LiveData) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.e5.e.class);
                    if (o1 == null) { block = 17; continue; }
                case 6:
                    o1 = ((api.e5.e) o1).a();
                    if (o1 == null) { block = 17; continue; }
                case 7:
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).E();
                    o1 = api.f7.q.o0(o1, i2);
                    o1 = bridge.Runtime.cast(o1, api.e5.a.class);
                    if (o1 == null) { block = 17; continue; }
                case 8:
                    o1 = ((api.e5.a) o1).a();
                    if (o1 == null) { block = 17; continue; }
                case 9:
                    oA1 = api.f7.q.o0(o1, arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.e5.b.class);
                    if (oA1 == null) { block = 17; continue; }
                case 10:
                    o1 = ((api.e5.b) oA1).b();
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).G(o1);
                    if (o1 != null) { block = 14; continue; }
                case 11:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).F();
                    if (oA1 == null) { block = 13; continue; }
                case 12:
                    o0 = api.d5.b.EmptyContent;
                    ((api.c5.h) oA1).i(o0);
                case 13:
                    return;
                case 14:
                    oA1 = ((api.e5.b) oA1).a();
                    ((api.androidx.fragment.app.Fragment) o1).setArguments(oA1);
                    oA1 = ((api.androidx.fragment.app.Fragment) self).getChildFragmentManager();
                    oA1 = ((api.androidx.fragment.app.FragmentManager) oA1).beginTransaction();
                    oA1 = ((api.androidx.fragment.app.FragmentTransaction) oA1).replace(i0, o1);
                    ((api.androidx.fragment.app.FragmentTransaction) oA1).commitNowAllowingStateLoss();
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).k;
                    if (oA1 == null) { block = 17; continue; }
                case 15:
                    i0 = 0;
                    o0 = null;
                    oA1 = ((api.android.view.ViewGroup) oA1).getChildAt(i0);
                    if (oA1 == null) { block = 17; continue; }
                case 16:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).o;
                    i1 = ((api.android.view.View) oA1).getPaddingLeft();
                    i2 = ((api.android.view.View) oA1).getPaddingTop();
                    i3 = ((api.android.view.View) oA1).getPaddingRight();
                    ((api.android.view.View) oA1).setPadding(i1, i2, i3, i0);
                case 17:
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
        iA3 = api.i3.g.z;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).j;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) o0).c();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).j = o0;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).k = o0;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).l = o0;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).m = o0;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).n = o0;
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, arg2);
                    iA2 = api.i3.f.Y;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView.class);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).j = arg2;
                    iA2 = api.i3.f.V;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.view.ViewGroup.class);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).k = arg2;
                    iA2 = api.i3.f.W;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay.class);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).l = arg2;
                    iA2 = api.i3.f.U;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.ImageView.class);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).j;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) o0).getCloseIconTint$common_release();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.android.widget.ImageView) arg2).setImageTintList(o0);
                    o0 = api.c5.i.$allocate();
                    ((api.c5.i) o0).$init(self);
                    ((api.android.view.View) arg2).setOnClickListener(o0);
                    arg2 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).k;
                    if (arg2 != null) { block = 7; continue; }
                case 4:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).F();
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    arg2 = api.d5.b.EmptyContent;
                    ((api.c5.h) arg1).i(arg2);
                case 6:
                    return;
                case 7:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).l;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) o0).setContentContainer(arg2);
                case 9:
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.b$b.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.b$b) o1).$init(self, o0);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) o0).setTapListener(o1);
                case 11:
                    i0 = api.i3.f.Z;
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = api.c5.j.$allocate();
                    ((api.c5.j) o0).$init();
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(arg1, o0);
                    arg1 = api.c5.k.$allocate();
                    ((api.c5.k) arg1).$init(self, arg2);
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(arg2, arg1);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.b) self).F();
                    if (arg1 != null) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    arg2 = ((api.c5.h) arg1).g();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.b$c.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.b$c) o1).$init(self, arg1);
                    o2 = api.com.adguard.mobile.multikit.common.ui.stories.b$e.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.b$e) o2).$init(o1);
                    ((api.androidx.lifecycle.LiveData) arg2).observe(o0, o2);
                    arg1 = ((api.c5.h) arg1).a();
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = api.com.adguard.mobile.multikit.common.ui.stories.b$d.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.b$d) o0).$init(self);
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.b$e.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.b$e) o1).$init(o0);
                    ((api.androidx.lifecycle.LiveData) arg1).observe(arg2, o1);
                    return;
            }
        }
    }
}
