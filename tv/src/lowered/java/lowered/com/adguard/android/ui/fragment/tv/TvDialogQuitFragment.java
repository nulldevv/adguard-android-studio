package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogQuitFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogQuitFragment) */
public final class TvDialogQuitFragment {
    /** Lm6/g; */
    public Object exitManager;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object quit;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.G3.TvDialogFragment) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.fragment.tv.TvDialogQuitFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogQuitFragment$b) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogQuitFragment) self).exitManager = o0;
        return;
    }

    /** r(Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogQuitFragment.v(arg1, arg2, arg3, arg4);
        return;
    }

    /** s(Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;Landroid/view/View;)V */
    public static void s(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogQuitFragment.u(arg1, arg2);
        return;
    }

    /** u(Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;Landroid/view/View;)V */
    public static void u(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        ((api.G3.TvDialogFragment) arg1).dismiss();
        return;
    }

    /** v(Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/view/View;)V */
    public static void v(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i7 = 0, i9 = 0, i10 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    o2 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    o2 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = api.d4.Animation.a;
                    i4 = 2;
                    o4 = new api.android.view.View[i4];
                    ((Object[]) o4)[i1] = arg4;
                    ((Object[]) o4)[i0] = arg2;
                    o6 = new api.android.view.View[i0];
                    ((Object[]) o6)[i1] = arg3;
                    o8 = api.com.adguard.android.ui.fragment.tv.TvDialogQuitFragment$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogQuitFragment$a) o8).$init(arg3);
                    i9 = 10;
                    i10 = 0;
                    o10 = null;
                    i5 = 0;
                    o5 = null;
                    i7 = 0;
                    o7 = null;
                    api.d4.Animation.p(o3, o4, i5, o6, i7, o8, i9, o10);
                    arg2 = "activity";
                    arg2 = ((api.android.content.Context) o2).getSystemService(arg2);
                    iA2 = (arg2 instanceof api.android.app.ActivityManager ? 1 : 0);
                    iA3 = 0;
                    arg4 = null;
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.android.app.ActivityManager.class);
                    block = 5; continue;
                case 4:
                    arg2 = arg4;
                case 5:
                    if (arg2 == null) { block = 11; continue; }
                case 6:
                    arg2 = ((api.android.app.ActivityManager) arg2).getAppTasks();
                    if (arg2 == null) { block = 11; continue; }
                case 7:
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 8:
                    iA2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg3 = ((api.java.util.Iterator) arg2).next();
                    arg3 = bridge.Runtime.cast(arg3, api.android.app.ActivityManager$AppTask.class);
                    ((api.android.app.ActivityManager$AppTask) arg3).finishAndRemoveTask();
                    block = 8; continue;
                case 10:
                    arg4 = api.m6.Unit.a;
                case 11:
                    if (arg4 != null) { block = 13; continue; }
                case 12:
                    ((api.android.app.Activity) o2).finishAndRemoveTask();
                case 13:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogQuitFragment) arg1).getExitManager();
                    arg2 = ((api.android.content.Context) o2).getApplicationContext();
                    arg3 = "getApplicationContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, arg3);
                    ((api.h.ApplicationExitManager) arg1).a(arg2);
                    return;
            }
        }
    }

    /** m()Landroid/view/View; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogQuitFragment) self).quit;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.f(inflater, savedInstanceState);
        iA3 = api.e.f.t;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.f(view, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.e.e1;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        i0 = api.e.e.R;
        o0 = ((api.android.view.View) view).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        o1 = api.G1.A.$allocate();
        ((api.G1.A) o1).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) o0).setOnClickListener(o1);
        i1 = api.e.e.l1;
        view = ((api.android.view.View) view).findViewById(i1);
        view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        o1 = api.G1.B.$allocate();
        ((api.G1.B) o1).$init(self, o0, savedInstanceState);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) view).setOnClickListener(o1);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogQuitFragment) self).quit = view;
        return;
    }

    /** t()Lh/a; */
    public static Object getExitManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogQuitFragment) self).exitManager;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.h.ApplicationExitManager.class);
        return o0;
    }
}
