package lowered.com.adguard.android.ui.fragment.https_ca_installation;

/** HttpsInstallCAFragment.kt (com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a) */
public final class HttpsInstallCAFragment$a$a {
    public String e;
    public boolean i;
    /** Lt7/a; */
    public Object j;
    /** LI2/I$a; */
    public Object k;

    /** <init>(Ljava/lang/String;ZLt7/a;LI2/I$a;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a) self).k = arg4;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lt7/a;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a.c(arg1, arg2);
        return;
    }

    /** c(Lt7/a;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        arg2 = "$onHeaderClick";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.t7.Functions$a) arg1).invoke();
        return;
    }

    /** b(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0, iA3 = 0;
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
                    iA1 = api.e.f.K5;
                    arg1 = ((api.android.view.View) arg2).findViewById(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    iA3 = api.e.f.u1;
                    arg3 = ((api.android.view.View) arg2).findViewById(iA3);
                    arg3 = bridge.Runtime.cast(arg3, api.android.widget.TextView.class);
                    o0 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a$b.e;
                    arg2 = ((api.android.view.View) arg2).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o1);
                    o2 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a) self).e;
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o2);
                    o0 = bridge.Runtime.cast(o0, api.kotlin.jvm.functions.Function1.class);
                    arg2 = api.G2.ContextExtensions.b(arg2, o2, o0);
                    i0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a) self).i;
                    o2 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a) self).j;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    i5 = 63;
                    i6 = 0;
                    o6 = null;
                    if (arg2 == null) { block = 5; continue; }
                case 1:
                    o7 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o1);
                    i8 = api.e.l.gd;
                    o9 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    if (i8 != 0) { block = 3; continue; }
                case 2:
                    o7 = o6;
                    block = 4; continue;
                case 3:
                    o9 = api.java.util.Arrays.copyOf(o9, i4);
                    o7 = ((api.android.content.Context) o7).getString(i8, o9);
                    o7 = api.androidx.core.text.HtmlCompat.fromHtml(o7, i5);
                case 4:
                    if (o7 != null) { block = 8; continue; }
                case 5:
                    o7 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o1);
                    i8 = api.e.l.fd;
                    o9 = new api.java.lang.Object[i3];
                    if (i8 != 0) { block = 7; continue; }
                case 6:
                    o7 = o6;
                    block = 8; continue;
                case 7:
                    o9 = api.java.util.Arrays.copyOf(o9, i3);
                    o7 = ((api.android.content.Context) o7).getString(i8, o9);
                    o7 = api.androidx.core.text.HtmlCompat.fromHtml(o7, i5);
                case 8:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleTitle2(o7);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    i7 = api.e.e.k0;
                    block = 11; continue;
                case 10:
                    i7 = api.e.e.h0;
                case 11:
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    i8 = 2;
                    api.p5.EndImage$a.a(arg1, i7, i3, i8, o6);
                    api.kotlin.jvm.internal.Intrinsics.d(arg3);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    api.W4.VisibilityExtensions.c(arg3);
                    block = 14; continue;
                case 13:
                    api.W4.VisibilityExtensions.b(arg3, i3, i4, o6);
                case 14:
                    o0 = api.R1.b.$allocate();
                    ((api.R1.b) o0).$init(o2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a) self).k;
                    o0 = api.kotlin.jvm.internal.Ref$G.$allocate();
                    ((api.kotlin.jvm.internal.Ref$G) o0).$init();
                    o2 = api.kotlin.jvm.internal.Ref$G.$allocate();
                    ((api.kotlin.jvm.internal.Ref$G) o2).$init();
                    if (arg2 == null) { block = 22; continue; }
                case 15:
                    o3 = ((api.android.view.View) arg3).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o1);
                    i7 = ((api.I2.HttpsInstallCaViewModel$a) arg1).getFillableTextResId();
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    if (i7 != 0) { block = 17; continue; }
                case 16:
                    arg2 = o6;
                    block = 18; continue;
                case 17:
                    arg2 = api.java.util.Arrays.copyOf(arg2, i4);
                    arg2 = ((api.android.content.Context) o3).getString(i7, arg2);
                    arg2 = api.androidx.core.text.HtmlCompat.fromHtml(arg2, i5);
                case 18:
                    ((api.kotlin.jvm.internal.Ref$G) o0).e = arg2;
                    arg2 = ((api.android.view.View) arg3).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o1);
                    i1 = api.e.l.ed;
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o0).e;
                    iA1 = ((api.I2.HttpsInstallCaViewModel$a) arg1).getManEntryToReturnTo();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) arg1};
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    arg1 = api.java.util.Arrays.copyOf(arg1, i8);
                    arg1 = ((api.android.content.Context) arg2).getString(i1, arg1);
                    o6 = api.androidx.core.text.HtmlCompat.fromHtml(arg1, i5);
                case 21:
                    ((api.kotlin.jvm.internal.Ref$G) o2).e = o6;
                    arg1 = api.e7.Unit.a;
                    block = 23; continue;
                case 22:
                    arg2 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a$a) arg2).$init(o0, arg3, arg1, o2);
                case 23:
                    arg1 = ((api.kotlin.jvm.internal.Ref$G) o2).e;
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.CharSequence.class);
                    ((api.android.widget.TextView) arg3).setText(arg1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
