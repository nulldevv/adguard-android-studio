package lowered.com.adguard.android.ui.fragment.preferences;

/** UpdateChannelFragment.kt (com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) */
public final class UpdateChannelFragment {
    /** Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment$b; */
    public static Object p;
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object fsAdapter;
    /** LN4/Q; */
    public Object recyclerAssistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$b) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment.p = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$n.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$n) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$o) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$p) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.UpdateChannelViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$q.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$q) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$r) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) self).m = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$m) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) self).fsAdapter = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;)LN4/Q; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;)LI2/c0; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) arg1).getVm();
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;Lcom/adguard/android/storage/UpdateChannel;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) arg1).K(arg2);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;LN4/Q;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object F(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) arg1).L(arg2, arg3);
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;Ljava/lang/String;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) arg1).M(arg2);
        return;
    }

    /** H()Ll4/c; */
    public static Object getFsAdapter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) self).fsAdapter;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.l4.FileSystemAdapter.class);
        return o0;
    }

    /** J(Le7/g;)LN2/a; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.e7.Lazy$g) arg1).getValue();
        arg1 = bridge.Runtime.cast(arg1, api.N2.ExportViewModel.class);
        return arg1;
    }

    /** L(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object L(Object self, Object recyclerView, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$k) o0).$init(configurationHolder, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** I()LI2/c0; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.UpdateChannelViewModel.class);
        return o0;
    }

    /** K(Lcom/adguard/android/storage/UpdateChannel;)V */
    public static void K(Object self, Object channel) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) self).getVm();
        ((api.I2.UpdateChannelViewModel) o0).k(channel);
        return;
    }

    /** M(Ljava/lang/String;)V */
    public static void M(Object self, Object channelName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$l) o4).$init(channelName, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Back up settings";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** onActivityResult(IILandroid/content/Intent;)V */
    public static void onActivityResult(Object self, int requestCode, int resultCode, Object data) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onActivityResult(requestCode, resultCode, data);
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = -1;
                    if (resultCode == i0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    if (data == null) { block = 11; continue; }
                case 5:
                    o3 = ((api.android.content.Intent) data).getData();
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    oA2 = ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) self).getFsAdapter();
                    o5 = ((api.l4.FileSystemAdapter) oA2).e(o3);
                    if (o5 != null) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    resultCode = 1911;
                    if (requestCode != resultCode) { block = 11; continue; }
                case 10:
                    oA1 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$c.$allocate();
                    resultCode = 0;
                    oA2 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$c) oA1).$init(oA2);
                    data = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$d) data).$init(self);
                    o0 = api.e7.Lazy$k.NONE;
                    o2 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$e) o2).$init(data);
                    data = api.e7.h.a(o0, o2);
                    o0 = api.N2.ExportViewModel.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    o2 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$f) o2).$init(data);
                    o4 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$g) o4).$init(oA2, data);
                    oA1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o0, o2, o4, oA1);
                    o2 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment.J(oA1);
                    o4 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$h) o4).$init(self);
                    o0 = self;
                    api.b2.RelatedToImportExportSettingsExtensions$x.k(o0, o1, o2, o3, o4, o5);
                case 11:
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
        iA3 = api.e.g.o2;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.z9;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.TextView.class);
        i0 = api.e.l.U4;
        ((api.android.widget.TextView) savedInstanceState).setText(i0);
        iA2 = api.e.f.U7;
        view = ((api.android.view.View) view).findViewById(iA2);
        view = bridge.Runtime.cast(view, api.androidx.recyclerview.widget.RecyclerView.class);
        savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) self).getVm();
        savedInstanceState = ((api.I2.UpdateChannelViewModel) savedInstanceState).f();
        o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o1 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o1 = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$i) o1).$init(self, view);
        view = api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$j) view).$init(o1);
        ((api.g5.RealTimeLiveData) savedInstanceState).observe(o0, view);
        view = ((api.com.adguard.android.ui.fragment.preferences.UpdateChannelFragment) self).getVm();
        ((api.I2.UpdateChannelViewModel) view).i();
        return;
    }
}
