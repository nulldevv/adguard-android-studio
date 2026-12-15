package lowered.com.adguard.android.ui.fragment.assistant;

/** AssistantWebsiteActionsFragment.kt (com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment) */
public final class AssistantWebsiteActionsFragment {
    /** Le7/g; */
    public Object k;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        ((api.Q1.AssistantFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$h.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$h) o0).$init(o1);
        o2 = api.I2.AssistantViewModel.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o3 = api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$i) o3).$init(self);
        o4 = api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$j) o4).$init(o1, self);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o2, o3, o4, o0);
        ((api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment) self).k = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;Ljava/lang/String;Ljava/util/Map;Lcom/adguard/android/ui/activity/MainActivity$b;)V */
    public static void A(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment) arg1).C(arg2, arg3, arg4);
        return;
    }

    /** B()LI2/m; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment) self).k;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.AssistantViewModel.class);
        return o0;
    }

    /** y(Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;)LI2/m; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment) arg1).getVm();
        return arg1;
    }

    /** z(Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;ILandroid/os/Bundle;)V */
    public static void z(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** C(Ljava/lang/String;Ljava/util/Map;Lcom/adguard/android/ui/activity/MainActivity$b;)V */
    public static void C(Object self, Object action, Object stringExtras, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o9 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.g5.Navigation.a;
                    o3 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o3).$init();
                    i1 = 1;
                    ((api.android.os.BaseBundle) o3).putBoolean(action, i1);
                    action = ((api.java.util.Map) stringExtras).entrySet();
                    action = ((api.java.util.Set) action).iterator();
                case 3:
                    iA2 = ((api.java.util.Iterator) action).hasNext();
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    stringExtras = ((api.java.util.Iterator) action).next();
                    stringExtras = bridge.Runtime.cast(stringExtras, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) stringExtras).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    stringExtras = ((api.java.util.Map$Entry) stringExtras).getValue();
                    stringExtras = bridge.Runtime.cast(stringExtras, api.java.lang.String.class);
                    ((api.android.os.BaseBundle) o3).putString(o1, stringExtras);
                    block = 3; continue;
                case 5:
                    action = "navigate strategy";
                    ((api.android.os.Bundle) o3).putSerializable(action, arg3);
                    action = api.e7.Unit.a;
                    i7 = 56;
                    i8 = 0;
                    o8 = null;
                    o2 = api.com.adguard.android.ui.activity.MainActivity.class;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = o9;
                    api.g5.Navigation.x(o0, o1, o2, o3, o4, o5, i6, i7, o8);
                    ((api.android.app.Activity) o9).finish();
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
        iA3 = api.e.g.p0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.Z4.NavigationTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i0 = 0;
                    o0 = null;
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o1 = "navigate strategy";
                    savedInstanceState = ((api.android.os.Bundle) savedInstanceState).getSerializable(o1);
                    block = 3; continue;
                case 2:
                    savedInstanceState = o0;
                case 3:
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.android.ui.activity.MainActivity$b.class);
                    o1 = ((api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment) self).getVm();
                    o1 = ((api.I2.AssistantViewModel) o1).getSelectedWebsite();
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    view = null;
                    iA2 = 3;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, iA1, o0, iA2, o0);
                    return;
                case 5:
                    i2 = api.e.f.U7;
                    o2 = ((api.android.view.View) view).findViewById(i2);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    view = ((api.android.view.View) view).getContext();
                    o3 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o3);
                    i3 = api.e.b.c;
                    iA1 = Float.floatToRawIntBits(api.y3.DimensionExtensions.b(view, i3));
                    o3 = api.W4.MakeRoundedExtensions$l.All;
                    api.W4.MakeRoundedExtensions$g.b(o2, Float.intBitsToFloat(iA1), o3);
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    view = api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$g) view).$init(self, o1, savedInstanceState);
                    iA2 = 2;
                    api.N4.LinearRecyclerPackager$K.d(o2, o0, view, iA2, o0);
                    return;
            }
        }
    }
}
