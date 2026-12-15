package lowered.com.adguard.android.ui.fragment.preferences;

/** PreferencesFragment.kt (com.adguard.android.ui.fragment.preferences.PreferencesFragment) */
public final class PreferencesFragment {
    /** Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$a; */
    public static Object z;
    /** Lo2/u; */
    public Object catalogHost;
    /** Le7/g; */
    public Object bus;
    /** Le7/g; */
    public Object settingsManager;
    /** Le7/g; */
    public Object fsAdapter;
    /** Le7/g; */
    public Object localeSwitchAssistant;
    /** Le7/g; */
    public Object p;
    /** Le7/g; */
    public Object searchVm;
    /** Le7/g; */
    public Object importViewModel;
    /** LO2/l; */
    public Object savedPendingImport;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object searchView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object collapsedSearchView;
    public String searchQuery;
    public int searchSelection;
    /** Lg5/q; */
    public Object softInputModeAssistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.PreferencesFragment.z = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0;
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$init();
        o0 = api.o2.FragmentSettingHost.$allocate();
        o1 = api.p2.SettingFlowsImpl.$allocate();
        ((api.p2.SettingFlowsImpl) o1).$init(self);
        o2 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).O();
        o3 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$e) o3).$init(self);
        ((api.o2.FragmentSettingHost) o0).$init(self, o1, o2, o3);
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).catalogHost = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$A.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$A) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).bus = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$B.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$B) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).settingsManager = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$C.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$C) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).fsAdapter = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$D.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$D) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).localeSwitchAssistant = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$K.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$K) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$L.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$L) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$M.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$M) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o4 = api.I2.PreferencesViewModel.class;
        o4 = api.kotlin.jvm.internal.Reflection.b(o4);
        o5 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$N.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$N) o5).$init(o2);
        o6 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$O.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$O) o6).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o4, o5, o6, o0);
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).p = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$P.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$P) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$Q.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$Q) o2).$init(self);
        o4 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$R.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$R) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o4 = api.R2.SettingsSearchViewModel.class;
        o4 = api.kotlin.jvm.internal.Reflection.b(o4);
        o5 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$S.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$S) o5).$init(o2);
        o6 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$E.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$E) o6).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o4, o5, o6, o0);
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).searchVm = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$F.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$F) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$G.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$G) o2).$init(self);
        o4 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$H.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$H) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.N2.b.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$I.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$I) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$J.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$J) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).importViewModel = o0;
        o0 = "";
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).searchQuery = o0;
        i0 = -1;
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).searchSelection = i0;
        o0 = api.g5.SoftInputModeAssistant.$allocate();
        ((api.g5.SoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).softInputModeAssistant = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)LN4/Q; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** B(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)Ljava/lang/String; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) arg1).searchQuery;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)LR2/c; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) arg1).getSearchVm();
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)La1/a; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) arg1).getSettingsManager();
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)LI2/P; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) arg1).getVm();
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;ILandroid/os/Bundle;)V */
    public static void F(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)V */
    public static void G(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) arg1).X();
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;LN4/Q;)V */
    public static void H(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;Ljava/lang/String;)V */
    public static void I(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) arg1).searchQuery = arg2;
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;Landroid/view/View;LI2/P$a;)V */
    public static void J(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) arg1).Y(arg2, arg3);
        return;
    }

    /** K(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object K(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) arg1).a0(arg2, arg3);
        return arg1;
    }

    /** L(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;LI2/P$a;Landroid/view/View;)V */
    public static void L(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) arg1).b0(arg2, arg3);
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;LR2/c$b;)Ljava/util/List; */
    public static Object M(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) arg1).d0(arg2);
        return arg1;
    }

    /** P()Ll4/c; */
    public static Object getFsAdapter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).fsAdapter;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.l4.FileSystemAdapter.class);
        return o0;
    }

    /** Q()LN2/b; */
    public static Object getImportViewModel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).importViewModel;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.N2.b.class);
        return o0;
    }

    /** R()LC2/c; */
    public static Object getLocaleSwitchAssistant(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).localeSwitchAssistant;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.C2.LocaleSwitchAssistant$c.class);
        return o0;
    }

    /** T()La1/a; */
    public static Object getSettingsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).settingsManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.a1.SettingsManager.class);
        return o0;
    }

    /** W(Le7/g;)LN2/a; */
    public static Object W(Object arg1) throws Throwable {
        arg1 = ((api.e7.Lazy$g) arg1).getValue();
        arg1 = bridge.Runtime.cast(arg1, api.N2.ExportViewModel.class);
        return arg1;
    }

    /** X()V */
    public static void X(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).getImportViewModel();
                    i0 = ((api.N2.b) o0).j0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).getImportViewModel();
                    o0 = ((api.N2.b) o0).getState();
                    i1 = ((api.O2.ImportUiState$j) o0).getNeedsDialogResume();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.O2.ImportUiState$j) o0).getDataForImport();
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).getImportViewModel();
                    o0 = ((api.O2.ImportUiState$j) o0).getDataForImport();
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o4 = ((api.O2.ImportUiState$c) o0).getUri();
                    o5 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$u.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$u) o5).$init(self);
                    i6 = 0;
                    o6 = null;
                    o1 = self;
                    api.b2.RelatedToImportExportSettingsExtensions$x.l(o1, o2, o3, o4, o5, o6);
                    return;
                case 7:
                    o6 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).savedPendingImport;
                    if (o6 != null) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    o1 = ((api.O2.ImportUiState$j) o0).getUi();
                    i1 = (o1 instanceof api.O2.ImportUiState$l$k$l ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 10:
                    o0 = ((api.O2.ImportUiState$j) o0).getDataForImport();
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).getImportViewModel();
                    o5 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$v.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$v) o5).$init(self);
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    api.b2.RelatedToImportExportSettingsExtensions$x.l(o1, o2, o3, o4, o5, o6);
                    block = 13; continue;
                case 12:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).savedPendingImport = o0;
                case 13:
                    return;
            }
        }
    }

    /** Z(LL4/b;Landroid/view/View;)V */
    public static void Z(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.L4.PopupInterface$b) arg1).show();
        return;
    }

    /** a0(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object a0(Object self, Object recyclerView, Object holder) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$y.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$y) o0).$init(holder, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** w()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** x(LL4/b;Landroid/view/View;)V */
    public static void x(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.PreferencesFragment.Z(arg1, arg2);
        return;
    }

    /** y(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)Lm3/e; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) arg1).getBus();
        return arg1;
    }

    /** z(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)LC2/c; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) arg1).getLocaleSwitchAssistant();
        return arg1;
    }

    /** N()I */
    public static int N(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).searchView;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getEditTextView();
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).collapsedSearchView;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o2).getEditTextView();
                    block = 6; continue;
                case 5:
                    o2 = o1;
                case 6:
                    o0 = new api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText[] {(api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) o0, (api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) o2};
                    o0 = api.f7.q.r(o0);
                    o2 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 10; continue; }
                case 8:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText.class);
                    i4 = ((api.android.view.View) o4).hasFocus();
                    if (i4 == 0) { block = 7; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o3 = o1;
                case 11:
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText.class);
                    if (o3 != null) { block = 13; continue; }
                case 12:
                    o0 = api.f7.q.n0(o0);
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText.class);
                case 13:
                    if (o3 == null) { block = 18; continue; }
                case 14:
                    i0 = ((api.android.widget.TextView) o3).getSelectionEnd();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i2 = ((api.java.lang.Number) o0).intValue();
                    if (i2 < 0) { block = 16; continue; }
                case 15:
                    o1 = o0;
                case 16:
                    if (o1 == null) { block = 18; continue; }
                case 17:
                    i0 = ((api.java.lang.Integer) o1).intValue();
                    block = 19; continue;
                case 18:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).searchQuery;
                    i0 = ((api.java.lang.String) o0).length();
                case 19:
                    return i0;
            }
        }
    }

    /** O()Lz/e; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.SettingsScreen;
        return o0;
    }

    /** S()LR2/c; */
    public static Object getSearchVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).searchVm;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.R2.SettingsSearchViewModel.class);
        return o0;
    }

    /** U()LI2/P; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).p;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.PreferencesViewModel.class);
        return o0;
    }

    /** V(Lq2/c;)Z */
    public static int V(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        arg1 = ((api.q2.SearchableSetting) arg1).getRow();
        arg1 = ((api.o2.CatalogRow) arg1).a();
        arg1 = ((api.o2.SettingDescriptor) arg1).getCategory();
        arg1 = ((api.o2.SettingCategory) arg1).getId();
        o0 = api.o2.SettingCategories.a;
        o0 = ((api.o2.SettingCategories) o0).getRoot();
        o0 = ((api.o2.SettingCategory) o0).getId();
        iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
        return iA1;
    }

    /** Y(Landroid/view/View;LI2/P$a;)V */
    public static void Y(Object self, Object option, Object configuration) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (option != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = api.e.h.o;
                    o1 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$x.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$x) o1).$init(self, option, configuration);
                    configuration = api.L4.PopupPackager$f.a(option, i0, o1);
                    o0 = api.W1.Q0.$allocate();
                    ((api.W1.Q0) o0).$init(configuration);
                    ((api.android.view.View) option).setOnClickListener(o0);
                    return;
            }
        }
    }

    /** b0(LI2/P$a;Landroid/view/View;)V */
    public static void b0(Object self, Object configuration, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$z.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$z) o4).$init(self, configuration, o0);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Reset to default dialog";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).O();
        return o0;
    }

    /** c0(Lq2/c;)LN4/S; */
    public static Object c0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.q2.SearchableSetting) arg1).getRow();
        o0 = ((api.o2.CatalogRow) o0).a();
        o1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).catalogHost;
        arg1 = ((api.q2.SearchableSetting) arg1).getRow();
        arg1 = ((api.o2.CatalogRow) arg1).b();
        arg1 = api.o2.EntityAdapter.a(o0, o1, arg1);
        return arg1;
    }

    /** d0(LR2/c$b;)Ljava/util/List; */
    public static Object d0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).searchQuery;
                    i0 = api.N8.o.y(o0);
                    i1 = 10;
                    if (i0 == 0) { block = 13; continue; }
                case 1:
                    arg1 = ((api.R2.SettingsSearchViewModel$b) arg1).a();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    i3 = (o2 instanceof api.R2.SettingsSearchViewModel$c$b ? 1 : 0);
                    if (i3 == 0) { block = 2; continue; }
                case 4:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 2; continue;
                case 5:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.R2.SettingsSearchViewModel$c$b.class);
                    o3 = ((api.R2.SettingsSearchViewModel$c$b) o3).a();
                    i3 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).V(o3);
                    if (i3 == 0) { block = 6; continue; }
                case 8:
                    ((api.java.util.Collection) arg1).add(o2);
                    block = 6; continue;
                case 9:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.R2.SettingsSearchViewModel$c$b.class);
                    o1 = ((api.R2.SettingsSearchViewModel$c$b) o1).a();
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).c0(o1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 10; continue;
                case 12:
                    return o0;
                case 13:
                    arg1 = ((api.R2.SettingsSearchViewModel$b) arg1).a();
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 14:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 21; continue; }
                case 15:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.R2.SettingsSearchViewModel$c.class);
                    i2 = (o1 instanceof api.R2.SettingsSearchViewModel$c$a ? 1 : 0);
                    if (i2 == 0) { block = 17; continue; }
                case 16:
                    o2 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.R2.SettingsSearchViewModel$c$a.class);
                    o3 = ((api.R2.SettingsSearchViewModel$c$a) o1).a();
                    o4 = ((api.R2.SettingsSearchViewModel$c$a) o1).c();
                    o1 = ((api.R2.SettingsSearchViewModel$c$a) o1).b();
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$d) o2).$init(o3, o4, o1);
                    block = 19; continue;
                case 17:
                    i2 = (o1 instanceof api.R2.SettingsSearchViewModel$c$b ? 1 : 0);
                    if (i2 == 0) { block = 20; continue; }
                case 18:
                    o1 = bridge.Runtime.cast(o1, api.R2.SettingsSearchViewModel$c$b.class);
                    o1 = ((api.R2.SettingsSearchViewModel$c$b) o1).a();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).c0(o1);
                case 19:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 14; continue;
                case 20:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 21:
                    return o0;
            }
        }
    }

    /** onActivityResult(IILandroid/content/Intent;)V */
    public static void onActivityResult(Object self, int requestCode, int resultCode, Object data) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null, oA2 = null;
        int i5 = 0;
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
                    resultCode = api.b2.RelatedToHttpsFilteringExtension.a(self, requestCode, resultCode);
                    if (resultCode == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    if (data == null) { block = 14; continue; }
                case 5:
                    o3 = ((api.android.content.Intent) data).getData();
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    block = 14; continue;
                case 7:
                    oA2 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).getFsAdapter();
                    o5 = ((api.l4.FileSystemAdapter) oA2).e(o3);
                    if (o5 != null) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    resultCode = 1910;
                    if (requestCode == resultCode) { block = 13; continue; }
                case 10:
                    resultCode = 2610;
                    if (requestCode == resultCode) { block = 12; continue; }
                case 11:
                    block = 14; continue;
                case 12:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).getImportViewModel();
                    o4 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$l) o4).$init(self);
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    api.b2.RelatedToImportExportSettingsExtensions$x.l(o0, o1, o2, o3, o4, o5);
                    block = 14; continue;
                case 13:
                    oA1 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$f.$allocate();
                    resultCode = 0;
                    oA2 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$f) oA1).$init(oA2);
                    data = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$g) data).$init(self);
                    o0 = api.e7.Lazy$k.NONE;
                    o2 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$h.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$h) o2).$init(data);
                    data = api.e7.h.a(o0, o2);
                    o0 = api.N2.ExportViewModel.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    o2 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$i.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$i) o2).$init(data);
                    o4 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$j) o4).$init(oA2, data);
                    oA1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o0, o2, o4, oA1);
                    o2 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment.W(oA1);
                    o4 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$k) o4).$init(self);
                    o0 = self;
                    api.b2.RelatedToImportExportSettingsExtensions$x.k(o0, o1, o2, o3, o4, o5);
                case 14:
                    return;
            }
        }
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onCreate(savedInstanceState);
                    i0 = 0;
                    o0 = null;
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o1 = api.O2.PendingImport.e;
                    o1 = ((api.O2.PendingImport$a) o1).a(savedInstanceState);
                    block = 3; continue;
                case 2:
                    o1 = o0;
                case 3:
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).savedPendingImport = o1;
                    if (savedInstanceState == null) { block = 5; continue; }
                case 4:
                    o0 = "search_query";
                    o0 = ((api.android.os.BaseBundle) savedInstanceState).getString(o0);
                case 5:
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = "";
                case 7:
                    i1 = api.N8.o.y(o0);
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).getSearchVm();
                    ((api.R2.SettingsSearchViewModel) o1).n(o0);
                case 9:
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).searchQuery = o0;
                    i0 = -1;
                    if (savedInstanceState == null) { block = 11; continue; }
                case 10:
                    o1 = "search_selection";
                    i0 = ((api.android.os.BaseBundle) savedInstanceState).getInt(o1, i0);
                case 11:
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).searchSelection = i0;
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
        iA3 = api.e.g.p1;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).recyclerAssistant = o0;
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).searchView = o0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        return;
    }

    /** onRequestPermissionsResult(I[Ljava/lang/String;[I)V */
    public static void onRequestPermissionsResult(Object self, int requestCode, Object permissions, Object grantResults) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null, o8 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "permissions";
                    api.kotlin.jvm.internal.Intrinsics.g(permissions, o0);
                    permissions = "grantResults";
                    api.kotlin.jvm.internal.Intrinsics.g(grantResults, permissions);
                    o1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o8 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$m.$allocate();
                    permissions = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).getVm();
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$m) o8).$init(permissions);
                    i4 = 2610;
                    i5 = 1910;
                    o0 = self;
                    o2 = self;
                    i6 = requestCode;
                    o7 = grantResults;
                    api.b2.RelatedToImportExportSettingsExtensions$x.h(o0, o1, o2, o3, i4, i5, i6, o7, o8);
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).X();
        o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).getSearchVm();
        ((api.I2.CatalogViewModel) o0).f();
        return;
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object outState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outState";
                    api.kotlin.jvm.internal.Intrinsics.g(outState, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onSaveInstanceState(outState);
                    o0 = "search_query";
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).searchQuery;
                    ((api.android.os.BaseBundle) outState).putString(o0, o1);
                    o0 = "search_selection";
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).N();
                    ((api.android.os.BaseBundle) outState).putInt(o0, i1);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).getImportViewModel();
                    o0 = ((api.N2.b) o0).getState();
                    o1 = ((api.O2.ImportUiState$j) o0).getPendingSettingsCheck();
                    o2 = ((api.O2.ImportUiState$j) o0).getDataForImport();
                    i3 = ((api.O2.ImportUiState$j) o0).getNeedsDialogResume();
                    if (i3 == 0) { block = 4; continue; }
                case 1:
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o3 = api.O2.PendingImport.$allocate();
                    o0 = ((api.O2.ImportUiState$j) o0).getSkippedSettings();
                    o4 = ((api.O2.ImportUiState$c) o2).getUri();
                    o2 = ((api.O2.ImportUiState$c) o2).getSelectedCategories();
                    ((api.O2.PendingImport) o3).$init(o0, o1, o4, o2);
                    block = 5; continue;
                case 4:
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).savedPendingImport;
                case 5:
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    ((api.O2.PendingImport) o3).e(outState);
                case 7:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null;
        int i0 = 0, i1 = 0, i3 = 0, i9 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    o4 = view;
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(o4, o0);
                    ((api.Z4.NavigationTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    i0 = api.e.f.m2;
                    o0 = ((api.android.view.View) o4).findViewById(i0);
                    o6 = o0;
                    o6 = bridge.Runtime.cast(o6, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    i14 = 1;
                    ((api.com.google.android.material.appbar.AppBarLayout) o6).setExpanded(i14);
                    i0 = api.e.f.U7;
                    o0 = ((api.android.view.View) o4).findViewById(i0);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView.class);
                    i0 = api.e.f.u7;
                    o0 = ((api.android.view.View) o4).findViewById(i0);
                    o5 = o0;
                    o5 = bridge.Runtime.cast(o5, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    i0 = api.e.f.z8;
                    o0 = ((api.android.view.View) o4).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    i15 = 0;
                    o15 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) o7).searchQuery;
                    i1 = api.N8.o.y(o1);
                    i1 = i1 ^ i14;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) o7).searchQuery;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setText(o1);
                    block = 4; continue;
                case 3:
                    o0 = o15;
                case 4:
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) o7).searchView = o0;
                    i0 = api.e.f.k2;
                    o0 = ((api.android.view.View) o4).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i1 = 0;
                    o1 = null;
                    api.W4.VisibilityExtensions.b(o0, i1, i14, o15);
                    o11 = o0;
                    block = 7; continue;
                case 6:
                    o11 = o15;
                case 7:
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) o7).collapsedSearchView = o11;
                    o8 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator.a;
                    o10 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) o7).searchView;
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i1 = api.e.f.z9;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i3 = api.e.f.V5;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    i9 = api.e.f.z8;
                    o9 = api.java.lang.Integer.valueOf(i9);
                    o1 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o3, (api.java.lang.Integer) o9};
                    o1 = api.f7.q.p(o1);
                    o1 = api.e7.Tuples$t.a(o0, o1);
                    o12 = api.f7.L.e(o1);
                    i1 = api.e.f.k2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i3 = api.e.f.l2;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o1 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o3};
                    o1 = api.f7.q.p(o1);
                    o0 = api.e7.Tuples$t.a(o0, o1);
                    o13 = api.f7.L.e(o0);
                    o9 = o6;
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator) o8).a(o9, o10, o11, o12, o13);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) o7).searchView;
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getEditTextView();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o1 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$n) o1).$init(o7);
                    ((api.android.widget.TextView) o0).addTextChangedListener(o1);
                case 10:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).getVm();
                    o0 = ((api.I2.PreferencesViewModel) o0).getConfigurationLiveData();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o8 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o8);
                    o3 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$o) o3).$init(o7, o4);
                    o9 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$w.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$w) o9).$init(o3);
                    ((api.g5.RealTimeLiveData) o0).observe(o1, o9);
                    o3 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$b.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    api.kotlin.jvm.internal.Intrinsics.d(o6);
                    o0 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$t.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$t) o0).$init(o7);
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$b) o3).$init(o2, o6, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) o7).softInputModeAssistant;
                    o1 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$p) o1).$init(o3);
                    ((api.g5.SoftInputModeAssistant) o0).y(o1);
                    o0 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$q) o0).$init(o3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o6).j(o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).getSearchVm();
                    o9 = ((api.R2.SettingsSearchViewModel) o0).getConfigurationLiveData();
                    o10 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.Intrinsics.f(o10, o8);
                    o11 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r.$allocate();
                    o0 = o11;
                    o1 = self;
                    o4 = view;
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$r) o0).$init(o1, o2, o3, o4, o5, o6);
                    o0 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$w.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$w) o0).$init(o11);
                    ((api.g5.RealTimeLiveData) o9).observe(o10, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).getImportViewModel();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o8);
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.LifecycleOwnerExtensions.a(o1);
                    o2 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$s) o2).$init(o7);
                    ((api.M5.UiStateViewModel) o0).i(o1, o2);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).getImportViewModel();
                    o0 = ((api.N2.b) o0).getState();
                    o0 = ((api.O2.ImportUiState$j) o0).getDataForImport();
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).getImportViewModel();
                    ((api.M5.UiStateViewModel) o0).j();
                case 12:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).getVm();
                    ((api.I2.PreferencesViewModel) o0).L();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).getVm();
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(o7, o0, o15, i14, o15);
                    return;
            }
        }
    }

    /** onViewStateRestored(Landroid/os/Bundle;)V */
    public static void onViewStateRestored(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewStateRestored(savedInstanceState);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).searchQuery;
                    iA1 = api.N8.o.y(savedInstanceState);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    iA1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).searchSelection;
                    savedInstanceState = api.java.lang.Integer.valueOf(iA1);
                    i0 = ((api.java.lang.Number) savedInstanceState).intValue();
                    if (i0 < 0) { block = 5; continue; }
                case 3:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).searchQuery;
                    i1 = ((api.java.lang.String) o1).length();
                    if (i0 > i1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    savedInstanceState = null;
                case 6:
                    if (savedInstanceState == null) { block = 8; continue; }
                case 7:
                    iA1 = ((api.java.lang.Integer) savedInstanceState).intValue();
                    block = 9; continue;
                case 8:
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).searchQuery;
                    iA1 = ((api.java.lang.String) savedInstanceState).length();
                case 9:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).searchView;
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getEditTextView();
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    ((api.android.widget.EditText) o0).setSelection(iA1);
                case 12:
                    return;
            }
        }
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).collapsedSearchView;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).t();
                    o2 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o2);
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment) self).searchView;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o2).t();
                    o2 = api.java.lang.Boolean.TRUE;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                case 5:
                    if (i0 != 0) { block = 9; continue; }
                case 6:
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = ((api.Z4.NavigationFragment) self).$parent$v();
                    block = 10; continue;
                case 9:
                    i0 = 1;
                case 10:
                    return i0;
            }
        }
    }
}
