package lowered.com.adguard.android.ui.fragment.assistant;

/** com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment */
public final class AssistantAppActionsFragment {
    /** Le7/g; */
    public Object k;
    /** Le7/g; */
    public Object l;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        ((api.Q1.i) self).$init();
        o0 = api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$h.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$h) o0).$init(o1);
        o2 = api.I2.m.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o3 = api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$i) o3).$init(self);
        o4 = api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$j) o4).$init(o1, self);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o2, o3, o4, o0);
        ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment) self).k = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$k) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment) self).l = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/activity/MainActivity$b;)V */
    public static void A(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment) arg1).E(arg2, arg3, arg4, arg5);
        return;
    }

    /** B()Lx5/n; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment) self).l;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.n.class);
        return o0;
    }

    /** y(Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;)Lx5/n; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment) arg1).B();
        return arg1;
    }

    /** z(Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;ILjava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/activity/MainActivity$b;)V */
    public static void z(Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment) arg1).D(arg2, arg3, arg4, arg5);
        return;
    }

    /** C()LI2/m; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment) self).k;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.m.class);
        return o0;
    }

    /** D(ILjava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/activity/MainActivity$b;)V */
    public static void D(Object self, int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, oA1 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o9 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.g5.k.a;
                    o3 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o3).$init();
                    i1 = 1;
                    ((api.android.os.BaseBundle) o3).putBoolean(arg3, i1);
                    ((api.android.os.BaseBundle) o3).putInt(arg2, arg1);
                    oA1 = "navigate strategy";
                    ((api.android.os.Bundle) o3).putSerializable(oA1, arg4);
                    oA1 = api.e7.E.a;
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
                    api.g5.k.x(o0, o1, o2, o3, o4, o5, i6, i7, o8);
                    ((api.android.app.Activity) o9).finish();
                    return;
            }
        }
    }

    /** E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/activity/MainActivity$b;)V */
    public static void E(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o9 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.g5.k.a;
                    o3 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o3).$init();
                    i1 = 1;
                    ((api.android.os.BaseBundle) o3).putBoolean(arg3, i1);
                    ((api.android.os.BaseBundle) o3).putString(arg2, arg1);
                    arg1 = "navigate strategy";
                    ((api.android.os.Bundle) o3).putSerializable(arg1, arg4);
                    arg1 = api.e7.E.a;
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
                    api.g5.k.x(o0, o1, o2, o3, o4, o5, i6, i7, o8);
                    ((api.android.app.Activity) o9).finish();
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
        iA3 = api.e.g.m0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.Z4.m) self).$parent$onViewCreated(arg1, arg2);
                    arg2 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o1 = "navigate strategy";
                    arg2 = ((api.android.os.Bundle) arg2).getSerializable(o1);
                    block = 3; continue;
                case 2:
                    arg2 = o0;
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.android.ui.activity.MainActivity$b.class);
                    o1 = ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment) self).C();
                    o1 = ((api.I2.m) o1).u();
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    i2 = api.e.f.U7;
                    o2 = ((api.android.view.View) arg1).findViewById(i2);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView.class);
                    api.kotlin.jvm.internal.p.d(o2);
                    arg1 = ((api.android.view.View) arg1).getContext();
                    o3 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o3);
                    i3 = api.e.b.c;
                    iA1 = Float.floatToRawIntBits(api.y3.f.b(arg1, i3));
                    o3 = api.W4.l.All;
                    api.W4.g.b(o2, Float.intBitsToFloat(iA1), o3);
                    api.kotlin.jvm.internal.p.d(o2);
                    arg1 = api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$g) arg1).$init(self, o1, arg2);
                    iA2 = 2;
                    api.N4.K.d(o2, o0, arg1, iA2, o0);
                    return;
            }
        }
    }
}
