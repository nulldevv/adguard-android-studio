package lowered.f2;

/** f2.t */
public final class t {
    /** Le7/g; */
    public Object j;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        ((api.Z4.k) self).$init();
        o0 = api.f2.t$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.f2.t$c) o0).$init(o1);
        o2 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o3 = api.f2.t$d.$allocate();
        ((api.f2.t$d) o3).$init(self);
        o4 = api.f2.t$e.$allocate();
        ((api.f2.t$e) o4).$init(o1, self);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o2, o3, o4, o0);
        ((api.f2.t) self).j = o0;
        return;
    }

    /** A(Lf2/t;Landroid/view/View;)V */
    public static void A(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        arg1 = ((api.f2.t) arg1).z();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).M0();
        return;
    }

    /** B(Lf2/t;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        arg1 = ((api.f2.t) arg1).z();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).M0();
        return;
    }

    /** w(Lf2/t;Landroid/view/View;)V */
    public static void w(Object arg1, Object arg2) throws Throwable {
        api.f2.t.A(arg1, arg2);
        return;
    }

    /** x(Lf2/t;Landroid/view/View;)V */
    public static void x(Object arg1, Object arg2) throws Throwable {
        api.f2.t.B(arg1, arg2);
        return;
    }

    /** y(Lf2/t;)Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.f2.t) arg1).z();
        return arg1;
    }

    /** z()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.t) self).j;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.class);
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        arg3 = "inflater";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        iA3 = api.e.g.x0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(iA3, arg2, i0);
        return arg1;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.f.u2;
                    o2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg2 = "findViewById(...)";
                    api.kotlin.jvm.internal.p.f(o2, arg2);
                    i0 = api.e.f.x7;
                    o1 = ((api.android.view.View) arg1).findViewById(i0);
                    api.kotlin.jvm.internal.p.f(o1, arg2);
                    i0 = api.e.f.m9;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    api.kotlin.jvm.internal.p.f(o0, arg2);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    i3 = api.e.f.i2;
                    o3 = ((api.android.view.View) arg1).findViewById(i3);
                    api.kotlin.jvm.internal.p.f(o3, arg2);
                    o3 = bridge.Runtime.cast(o3, api.android.widget.ImageView.class);
                    iA2 = api.e.f.H5;
                    arg2 = ((api.android.view.View) arg1).findViewById(iA2);
                    arg1 = ((api.android.view.View) arg1).getContext();
                    o4 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o4);
                    i4 = api.e.l.f5;
                    i5 = 0;
                    o5 = null;
                    o6 = new api.java.lang.Object[i5];
                    if (i4 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o5 = api.java.util.Arrays.copyOf(o6, i5);
                    arg1 = ((api.android.content.Context) arg1).getString(i4, o5);
                    i4 = 63;
                    arg1 = api.androidx.core.text.HtmlCompat.fromHtml(arg1, i4);
                case 3:
                    ((api.android.widget.TextView) o0).setText(arg1);
                    arg1 = api.f2.q.$allocate();
                    ((api.f2.q) arg1).$init(self);
                    ((api.android.view.View) o3).setOnClickListener(arg1);
                    arg1 = api.k3.b.Companion;
                    iA1 = ((api.k3.b$a) arg1).c();
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    arg1 = api.f2.r.$allocate();
                    ((api.f2.r) arg1).$init(self);
                    ((api.android.view.View) arg2).setOnClickListener(arg1);
                    o0 = api.h5.a.a;
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    api.h5.a.p(o0, o1, o2, o3, i4, o5);
                    return;
                case 5:
                    arg1 = ((api.f2.t) self).z();
                    arg1 = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).j0();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o3 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.p.f(o0, o3);
                    o3 = api.f2.t$a.$allocate();
                    ((api.f2.t$a) o3).$init(arg2, o1, o2, self);
                    arg2 = api.f2.t$b.$allocate();
                    ((api.f2.t$b) arg2).$init(o3);
                    ((api.g5.l) arg1).observe(o0, arg2);
                    arg1 = ((api.f2.t) self).z();
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).T0();
                    return;
            }
        }
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.f2.t) self).z();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).M0();
        i0 = 1;
        return i0;
    }
}
