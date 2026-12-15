package lowered.com.adguard.android.ui.fragment.https_ca_installation;

/** HttpsInstallCAFragment.kt (com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a) */
public final class HttpsInstallCAFragment$k$a {
    /** Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment; */
    public Object e;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object i;
    /** LI2/I$c; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsInstallCAFragment;Landroidx/recyclerview/widget/RecyclerView;LI2/I$c;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i4 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o2);
                    o2 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a) o0).e;
                    o2 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment.D(o2);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a) o0).i;
                    o3 = ((api.android.view.View) o3).getContext();
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o4 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a$e.e;
                    o5 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a) o0).j;
                    o5 = ((api.I2.HttpsInstallCaViewModel$c) o5).getInstallationSteps();
                    o6 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a) o0).e;
                    o7 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a) o0).i;
                    o8 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a) o0).j;
                    o9 = api.java.util.ArrayList.$allocate();
                    i10 = 10;
                    i10 = api.f7.q.x(o5, i10);
                    ((api.java.util.ArrayList) o9).$init(i10);
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                    i10 = 0;
                    o10 = null;
                case 5:
                    i11 = ((api.java.util.Iterator) o5).hasNext();
                    if (i11 == 0) { block = 47; continue; }
                case 6:
                    o11 = ((api.java.util.Iterator) o5).next();
                    i12 = i10 + 1;
                    if (i10 >= 0) { block = 8; continue; }
                case 7:
                    api.f7.q.w();
                case 8:
                    o11 = bridge.Runtime.cast(o11, api.I2.HttpsInstallCaViewModel$d.class);
                    i10 = (o11 instanceof api.I2.HttpsInstallCaViewModel$d$c ? 1 : 0);
                    o13 = "getString(...)";
                    if (i10 == 0) { block = 13; continue; }
                case 9:
                    o11 = bridge.Runtime.cast(o11, api.I2.HttpsInstallCaViewModel$d$c.class);
                    o10 = ((api.I2.HttpsInstallCaViewModel$d$c) o11).a();
                    o11 = ((api.I2.HttpsInstallCaViewModel$d$c) o11).a();
                    o11 = ((api.kotlin.jvm.functions.Function1) o4).invoke(o11);
                    o11 = bridge.Runtime.cast(o11, api.kotlin.jvm.functions.Function1.class);
                    o10 = api.G2.ContextExtensions.b(o3, o10, o11);
                    if (o10 != null) { block = 12; continue; }
                case 10:
                    o10 = "ca_certificate";
                    o11 = ((api.kotlin.jvm.functions.Function1) o4).invoke(o10);
                    o11 = bridge.Runtime.cast(o11, api.kotlin.jvm.functions.Function1.class);
                    o10 = api.G2.ContextExtensions.b(o3, o10, o11);
                    if (o10 != null) { block = 12; continue; }
                case 11:
                    i10 = api.e.l.Wc;
                    o10 = ((api.androidx.fragment.app.Fragment) o6).getString(i10);
                    api.kotlin.jvm.internal.Intrinsics.f(o10, o13);
                case 12:
                    o11 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$c) o11).$init(o10, o2, i12);
                    block = 45; continue;
                case 13:
                    o10 = api.I2.HttpsInstallCaViewModel$d$d.a;
                    i10 = api.kotlin.jvm.internal.Intrinsics.b(o11, o10);
                    if (i10 == 0) { block = 15; continue; }
                case 14:
                    o11 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e.$allocate();
                    i10 = api.e.l.Yc;
                    o13 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a$a) o13).$init(o6, o8);
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e) o11).$init(i10, i12, o13);
                    block = 45; continue;
                case 15:
                    o10 = api.I2.HttpsInstallCaViewModel$d$e.a;
                    i10 = api.kotlin.jvm.internal.Intrinsics.b(o11, o10);
                    if (i10 == 0) { block = 17; continue; }
                case 16:
                    o11 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e.$allocate();
                    i10 = api.e.l.Zc;
                    o13 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a$b) o13).$init(o6, o8);
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e) o11).$init(i10, i12, o13);
                    block = 45; continue;
                case 17:
                    i10 = (o11 instanceof api.I2.HttpsInstallCaViewModel$d$f ? 1 : 0);
                    i14 = 2;
                    i15 = 63;
                    i16 = 0;
                    o16 = null;
                    if (i10 == 0) { block = 28; continue; }
                case 18:
                    o11 = bridge.Runtime.cast(o11, api.I2.HttpsInstallCaViewModel$d$f.class);
                    o10 = ((api.I2.HttpsInstallCaViewModel$d$f) o11).a();
                    o11 = ((api.I2.HttpsInstallCaViewModel$d$f) o11).a();
                    o11 = ((api.kotlin.jvm.functions.Function1) o4).invoke(o11);
                    o11 = bridge.Runtime.cast(o11, api.kotlin.jvm.functions.Function1.class);
                    o10 = api.G2.ContextExtensions.b(o3, o10, o11);
                    if (o10 == null) { block = 23; continue; }
                case 19:
                    i11 = api.e.l.bd;
                    o13 = api.java.lang.Integer.valueOf(i12);
                    o10 = new api.java.lang.Object[] {(api.java.lang.Object) o13, (api.java.lang.Object) o10};
                    if (i11 != 0) { block = 21; continue; }
                case 20:
                    o10 = o16;
                    block = 22; continue;
                case 21:
                    o10 = api.java.util.Arrays.copyOf(o10, i14);
                    o10 = ((api.android.content.Context) o3).getString(i11, o10);
                    o10 = api.androidx.core.text.HtmlCompat.fromHtml(o10, i15);
                case 22:
                    if (o10 != null) { block = 27; continue; }
                case 23:
                    i10 = api.e.l.ad;
                    o11 = api.java.lang.Integer.valueOf(i12);
                    o11 = new api.java.lang.Object[] {(api.java.lang.Object) o11};
                    if (i10 != 0) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    i13 = 1;
                    o11 = api.java.util.Arrays.copyOf(o11, i13);
                    o10 = ((api.android.content.Context) o3).getString(i10, o11);
                    o16 = api.androidx.core.text.HtmlCompat.fromHtml(o10, i15);
                case 26:
                    o10 = o16;
                case 27:
                    o11 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$d) o11).$init(o10, i12);
                    block = 45; continue;
                case 28:
                    i10 = (o11 instanceof api.I2.HttpsInstallCaViewModel$d$g ? 1 : 0);
                    if (i10 == 0) { block = 36; continue; }
                case 29:
                    o11 = bridge.Runtime.cast(o11, api.I2.HttpsInstallCaViewModel$d$g.class);
                    o10 = ((api.I2.HttpsInstallCaViewModel$d$g) o11).a();
                    o13 = ((api.I2.HttpsInstallCaViewModel$d$g) o11).a();
                    o13 = ((api.kotlin.jvm.functions.Function1) o4).invoke(o13);
                    o13 = bridge.Runtime.cast(o13, api.kotlin.jvm.functions.Function1.class);
                    o10 = api.G2.ContextExtensions.b(o3, o10, o13);
                    o13 = ((api.I2.HttpsInstallCaViewModel$d$g) o11).b();
                    o11 = ((api.I2.HttpsInstallCaViewModel$d$g) o11).b();
                    o11 = ((api.kotlin.jvm.functions.Function1) o4).invoke(o11);
                    o11 = bridge.Runtime.cast(o11, api.kotlin.jvm.functions.Function1.class);
                    o11 = api.G2.ContextExtensions.b(o3, o13, o11);
                    if (o10 != null) { block = 32; continue; }
                case 30:
                    if (o11 != null) { block = 32; continue; }
                case 31:
                    return;
                case 32:
                    i13 = api.e.l.cd;
                    o14 = api.java.lang.Integer.valueOf(i12);
                    o10 = new api.java.lang.Object[] {(api.java.lang.Object) o14, (api.java.lang.Object) o10, (api.java.lang.Object) o11};
                    if (i13 != 0) { block = 34; continue; }
                case 33:
                    o10 = o16;
                    block = 35; continue;
                case 34:
                    i11 = 3;
                    o10 = api.java.util.Arrays.copyOf(o10, i11);
                    o10 = ((api.android.content.Context) o3).getString(i13, o10);
                    o16 = api.androidx.core.text.HtmlCompat.fromHtml(o10, i15);
                    block = 33; continue;
                case 35:
                    o11 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$d) o11).$init(o10, i12);
                    block = 45; continue;
                case 36:
                    o10 = api.I2.HttpsInstallCaViewModel$d$a.a;
                    i10 = api.kotlin.jvm.internal.Intrinsics.b(o11, o10);
                    if (i10 == 0) { block = 38; continue; }
                case 37:
                    o11 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e.$allocate();
                    i10 = api.e.l.Uc;
                    o13 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a$c) o13).$init(o6);
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$e) o11).$init(i10, i12, o13);
                    block = 45; continue;
                case 38:
                    o10 = api.I2.HttpsInstallCaViewModel$d$b.a;
                    i10 = api.kotlin.jvm.internal.Intrinsics.b(o11, o10);
                    if (i10 == 0) { block = 46; continue; }
                case 39:
                    o10 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment.B(o6);
                    if (o10 != null) { block = 41; continue; }
                case 40:
                    i10 = api.e.l.Vc;
                    o10 = ((api.androidx.fragment.app.Fragment) o6).getString(i10);
                    api.kotlin.jvm.internal.Intrinsics.f(o10, o13);
                case 41:
                    o11 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$d.$allocate();
                    o13 = ((api.android.view.View) o7).getContext();
                    o15 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o13, o15);
                    i15 = api.e.l.dd;
                    o14 = api.java.lang.Integer.valueOf(i12);
                    o10 = new api.java.lang.Object[] {(api.java.lang.Object) o14, (api.java.lang.Object) o10};
                    if (i15 != 0) { block = 43; continue; }
                case 42:
                    o10 = o16;
                    block = 44; continue;
                case 43:
                    i14 = 2;
                    o10 = api.java.util.Arrays.copyOf(o10, i14);
                    o10 = ((api.android.content.Context) o13).getString(i15, o10);
                    i13 = 63;
                    o16 = api.androidx.core.text.HtmlCompat.fromHtml(o10, i13);
                    block = 42; continue;
                case 44:
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$d) o11).$init(o10, i12);
                case 45:
                    ((api.java.util.Collection) o9).add(o11);
                    i10 = i12;
                    block = 5; continue;
                case 46:
                    o1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o1).$init();
                    throw (Throwable) o1;
                case 47:
                    ((api.java.util.List) o1).addAll(o9);
                    o2 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a) o0).j;
                    o2 = ((api.I2.HttpsInstallCaViewModel$c) o2).getAdditionalTooltipType();
                    if (o2 != null) { block = 49; continue; }
                case 48:
                    return;
                case 49:
                    o3 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a) o0).j;
                    i4 = ((api.I2.HttpsInstallCaViewModel$c) o4).getTooltipExpanded();
                    o5 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a$d.$allocate();
                    o6 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a) o0).e;
                    o6 = api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment.E(o6);
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a$d) o5).$init(o6);
                    o6 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$k$a) o0).j;
                    o6 = ((api.I2.HttpsInstallCaViewModel$c) o6).getCertificateLabelId();
                    ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a) o3).$init(o2, i4, o5, o6);
                    ((api.java.util.List) o1).add(o3);
                    return;
            }
        }
    }
}
