package lowered.com.adguard.android.ui.fragment.https_ca_installation;

/** HttpsInstallCAFragment.kt (com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$a) */
public final class HttpsInstallCAFragment$c$a {
    public int e;
    public String i;
    /** Landroid/view/View; */
    public Object j;

    /** <init>(ILjava/lang/String;Landroid/view/View;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$a) self).j = arg3;
        arg1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(Landroid/view/View;Landroid/view/View;Ljava/lang/String;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$a.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Landroid/view/View;Landroid/view/View;Ljava/lang/String;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg4 = "$view";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
        arg4 = "$anchorView";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg4);
        arg4 = "$copyableText";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
        arg4 = api.g5.Clipboard.a;
        arg1 = ((api.android.view.View) arg1).getContext();
        o0 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i0 = api.e.l.Rc;
        api.G2.ClipboardExtensions.a(arg4, arg1, arg2, arg3, i0);
        return;
    }

    /** b(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    arg1 = ((api.android.view.View) arg2).getContext();
                    arg3 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg3);
                    iA3 = api.e.l.Xc;
                    i0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$a) self).e;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    i1 = 0;
                    o1 = null;
                    if (iA3 != 0) { block = 2; continue; }
                case 1:
                    arg1 = o1;
                    block = 3; continue;
                case 2:
                    i2 = 1;
                    o0 = api.java.util.Arrays.copyOf(o0, i2);
                    arg1 = ((api.android.content.Context) arg1).getString(iA3, o0);
                    iA3 = 63;
                    arg1 = api.androidx.core.text.HtmlCompat.fromHtml(arg1, iA3);
                case 3:
                    iA3 = api.e.f.z9;
                    arg3 = ((api.android.view.View) arg2).findViewById(iA3);
                    arg3 = bridge.Runtime.cast(arg3, api.android.widget.TextView.class);
                    ((api.android.widget.TextView) arg3).setText(arg1);
                    iA1 = api.e.f.r2;
                    arg1 = ((api.android.view.View) arg2).findViewById(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    arg3 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$a) self).i;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleTitle(arg3);
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    iA3 = api.e.e.R0;
                    i0 = 0;
                    o0 = null;
                    i2 = 2;
                    api.p5.EndImage$a.a(arg1, iA3, i0, i2, o1);
                    arg3 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$a) self).j;
                    o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$a) self).i;
                    o1 = api.R1.c.$allocate();
                    ((api.R1.c) o1).$init(arg2, arg3, o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(o1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
