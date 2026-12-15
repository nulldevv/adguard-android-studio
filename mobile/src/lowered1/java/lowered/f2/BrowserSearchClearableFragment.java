package lowered.f2;

/** BrowserSearchClearableFragment.kt (f2.l) */
public abstract class BrowserSearchClearableFragment {
    /** Le7/g; */
    public Object k;
    /** Lcom/adguard/android/ui/view/ConstructIEII; */
    public Object search;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** Landroid/view/View; */
    public Object suggestionPermissionRequestView;

    /** J(Ljava/lang/String;)V */
    public abstract void J(String url);

    /** K()V */
    public abstract void K();

    /** O()V */
    public abstract void O();

    /** z(Lf2/l$a;)V */
    public abstract void z(Object strategy);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$init();
        o0 = api.f2.FragmentExtensions$k.$allocate();
        i1 = 0;
        o1 = null;
        ((api.f2.FragmentExtensions$k) o0).$init(o1);
        o2 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o3 = api.f2.FragmentViewModelLazy$l.$allocate();
        ((api.f2.FragmentViewModelLazy$l) o3).$init(self);
        o4 = api.f2.FragmentViewModelLazy$m.$allocate();
        ((api.f2.FragmentViewModelLazy$m) o4).$init(o1, self);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o2, o3, o4, o0);
        ((api.f2.BrowserSearchClearableFragment) self).k = o0;
        return;
    }

    /** R(Lf2/l;Landroid/view/View;Landroid/view/View;)V */
    public static void R(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
                    arg3 = ((api.f2.BrowserSearchClearableFragment) arg1).getVm();
                    o0 = api.z.EventName.BrowserDisableSuggestionsClick;
                    o1 = ((api.f2.BrowserSearchClearableFragment) arg1).D();
                    ((api.M5.TelemetryViewModel) arg3).a(o0, o1);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    iA2 = 1;
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    api.W4.VisibilityExtensions.b(arg2, i1, iA2, o0);
                case 2:
                    ((api.f2.BrowserSearchClearableFragment) arg1).K();
                    return;
            }
        }
    }

    /** S(Lf2/l;Landroid/view/View;Landroid/view/View;)V */
    public static void S(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
                    arg3 = ((api.f2.BrowserSearchClearableFragment) arg1).getVm();
                    o0 = api.z.EventName.BrowserEnableSuggestionsClick;
                    o1 = ((api.f2.BrowserSearchClearableFragment) arg1).D();
                    ((api.M5.TelemetryViewModel) arg3).a(o0, o1);
                    ((api.f2.BrowserSearchClearableFragment) arg1).O();
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    iA2 = 1;
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    api.W4.VisibilityExtensions.b(arg2, i1, iA2, o0);
                case 2:
                    ((api.f2.BrowserSearchClearableFragment) arg1).K();
                    return;
            }
        }
    }

    /** x(Lf2/l;Landroid/view/View;Landroid/view/View;)V */
    public static void x(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.f2.BrowserSearchClearableFragment.S(arg1, arg2, arg3);
        return;
    }

    /** y(Lf2/l;Landroid/view/View;Landroid/view/View;)V */
    public static void y(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.f2.BrowserSearchClearableFragment.R(arg1, arg2, arg3);
        return;
    }

    /** A(Lcom/adguard/android/ui/view/ConstructIEII;Landroid/text/TextWatcher;)V */
    public static void A(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "textChangeListener";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.com.adguard.android.ui.view.ConstructIEII) arg1).r(arg2);
        o0 = "";
        ((api.com.adguard.android.ui.view.ConstructIEII) arg1).setText(o0);
        ((api.com.adguard.android.ui.view.ConstructIEII) arg1).k(arg2);
        ((api.f2.BrowserSearchClearableFragment) self).L(arg1);
        return;
    }

    /** B(Lcom/adguard/android/ui/view/ConstructIEII;)V */
    public static void B(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = api.e.e.C2;
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    api.p5.StartImage$a.a(arg1, i0, i1, i2, o3);
                    o0 = api.f2.BrowserSearchClearableFragment$f.e;
                    ((api.com.adguard.android.ui.view.ConstructIEII) arg1).setStartIconClickListener(o0);
                    i0 = api.e.f.V8;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o0).setContentDescription(o3);
                    ((api.android.view.View) o0).setImportantForAccessibility(i2);
                case 2:
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) arg1).getEditTextView();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = ((api.android.view.View) arg1).getContext();
                    i2 = api.e.l.U;
                    o1 = ((api.android.content.Context) o1).getString(i2);
                    ((api.android.view.View) o0).setContentDescription(o1);
                case 5:
                    i0 = 8;
                    ((api.com.adguard.android.ui.view.ConstructIEII) arg1).setMiddleIconVisibility(i0);
                    o0 = api.f2.BrowserSearchClearableFragment$g.e;
                    ((api.com.adguard.android.ui.view.ConstructIEII) arg1).setMiddleIconClickListener(o0);
                    ((api.f2.BrowserSearchClearableFragment) self).L(arg1);
                    o0 = api.f2.BrowserSearchClearableFragment$h.$allocate();
                    ((api.f2.BrowserSearchClearableFragment$h) o0).$init(self);
                    ((api.com.adguard.android.ui.view.ConstructIEII) arg1).setEndIconClickListener(o0);
                    return;
            }
        }
    }

    /** C(Landroid/widget/TextView;)V */
    public static void C(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        ((api.android.view.View) arg1).setClickable(i0);
        ((api.android.view.View) arg1).setFocusable(i0);
        ((api.android.view.View) arg1).setImportantForAccessibility(i0);
        o0 = api.f2.BrowserSearchClearableFragment$i.$allocate();
        ((api.f2.BrowserSearchClearableFragment$i) o0).$init();
        ((api.android.view.View) arg1).setAccessibilityDelegate(o0);
        return;
    }

    /** D()Lz/e; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.PrivateBrowserScreen;
        return o0;
    }

    /** E()LN4/Q; */
    public static Object getRecyclerAssistant(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.BrowserSearchClearableFragment) self).recyclerAssistant;
        return o0;
    }

    /** F()Lcom/adguard/android/ui/view/ConstructIEII; */
    public static Object getSearch(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.BrowserSearchClearableFragment) self).search;
        return o0;
    }

    /** G()Landroid/view/View; */
    public static Object getSuggestionPermissionRequestView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.BrowserSearchClearableFragment) self).suggestionPermissionRequestView;
        return o0;
    }

    /** H(I)I */
    public static int H(Object self, int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 1: block = 10; continue;
                        case 2: block = 9; continue;
                        case 3: block = 8; continue;
                        case 4: block = 7; continue;
                        case 5: block = 6; continue;
                        case 6: block = 5; continue;
                        case 7: block = 4; continue;
                        case 8: block = 3; continue;
                        case 9: block = 2; continue;
                    }
                case 1:
                    arg1 = api.e.e.U2;
                    block = 11; continue;
                case 2:
                    arg1 = api.e.e.T2;
                    block = 11; continue;
                case 3:
                    arg1 = api.e.e.S2;
                    block = 11; continue;
                case 4:
                    arg1 = api.e.e.R2;
                    block = 11; continue;
                case 5:
                    arg1 = api.e.e.Q2;
                    block = 11; continue;
                case 6:
                    arg1 = api.e.e.P2;
                    block = 11; continue;
                case 7:
                    arg1 = api.e.e.O2;
                    block = 11; continue;
                case 8:
                    arg1 = api.e.e.N2;
                    block = 11; continue;
                case 9:
                    arg1 = api.e.e.M2;
                    block = 11; continue;
                case 10:
                    arg1 = api.e.e.L2;
                case 11:
                    return arg1;
            }
        }
    }

    /** I()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.BrowserSearchClearableFragment) self).k;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.class);
        return o0;
    }

    /** L(Lcom/adguard/android/ui/view/ConstructIEII;)V */
    public static void L(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.view.ConstructIEII) arg1).getEditTextView();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatEditText) o0).getText();
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = api.e.e.W0;
                    api.p5.EndImage$a.a(arg1, i0, i3, i2, o1);
                    i0 = api.e.l.O;
                    ((api.com.adguard.android.ui.view.ConstructIEII) arg1).setEndImageTalkback(i0);
                    block = 8; continue;
                case 7:
                    api.p5.EndImage$a.b(arg1, o1, i3, i2, o1);
                case 8:
                    return;
            }
        }
    }

    /** M(LN4/Q;)V */
    public static void setRecyclerAssistant(Object self, Object arg1) throws Throwable {
        ((api.f2.BrowserSearchClearableFragment) self).recyclerAssistant = arg1;
        return;
    }

    /** N(Lcom/adguard/android/ui/view/ConstructIEII;)V */
    public static void setSearch(Object self, Object arg1) throws Throwable {
        ((api.f2.BrowserSearchClearableFragment) self).search = arg1;
        return;
    }

    /** P(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object P(Object self, Object recyclerView, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = "recyclerView";
        api.kotlin.jvm.internal.Intrinsics.g(recyclerView, o0);
        o0 = "configurationHolder";
        api.kotlin.jvm.internal.Intrinsics.g(configurationHolder, o0);
        o0 = api.f2.BrowserSearchClearableFragment$j.$allocate();
        ((api.f2.BrowserSearchClearableFragment$j) o0).$init(configurationHolder, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** Q(Landroid/view/View;)V */
    public static void Q(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        i0 = api.e.f.l9;
        view = ((api.android.view.View) view).findViewById(i0);
        ((api.f2.BrowserSearchClearableFragment) self).suggestionPermissionRequestView = view;
        ((api.android.view.View) view).bringToFront();
        i0 = 2;
        ((api.android.view.View) view).setImportantForAccessibility(i0);
        i0 = 0;
        o0 = null;
        ((api.android.view.View) view).setClickable(i0);
        ((api.android.view.View) view).setFocusable(i0);
        i0 = api.e.f.D1;
        o0 = ((api.android.view.View) view).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
        api.kotlin.jvm.internal.Intrinsics.d(o0);
        ((api.f2.BrowserSearchClearableFragment) self).C(o0);
        o1 = api.f2.j.$allocate();
        ((api.f2.j) o1).$init(self, view);
        ((api.android.view.View) o0).setOnClickListener(o1);
        i0 = api.e.f.F1;
        o0 = ((api.android.view.View) view).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
        api.kotlin.jvm.internal.Intrinsics.d(o0);
        ((api.f2.BrowserSearchClearableFragment) self).C(o0);
        o1 = api.f2.k.$allocate();
        ((api.f2.k) o1).$init(self, view);
        ((api.android.view.View) o0).setOnClickListener(o1);
        return;
    }

    /** T()V */
    public static void T(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.BrowserSearchClearableFragment) self).getVm();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).m1();
        return;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.BrowserSearchClearableFragment) self).D();
        return o0;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        i0 = 0;
        o0 = null;
        ((api.f2.BrowserSearchClearableFragment) self).search = o0;
        ((api.f2.BrowserSearchClearableFragment) self).recyclerAssistant = o0;
        ((api.f2.BrowserSearchClearableFragment) self).suggestionPermissionRequestView = o0;
        return;
    }
}
