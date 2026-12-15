package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$a) */
public final class SecurityCertificateFragment$d$a {
    public int e;
    /** [Le7/n; */
    public Object[] i;
    public int j;
    public int k;
    /** Lt7/a; */
    public Object l;

    /** <init>(I[Le7/n;IILt7/a;)V */
    public static void initialize(Object self, int arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$a) self).l = arg5;
        arg1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(Lt7/a;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$a.c(arg1, arg2);
        return;
    }

    /** c(Lt7/a;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        arg2 = "$onButtonClick";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.t7.Functions$a) arg1).invoke();
        return;
    }

    /** b(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    iA3 = api.e.f.z9;
                    arg3 = ((api.N4.UniversalViewHolder$a) arg1).b(iA3);
                    arg3 = bridge.Runtime.cast(arg3, api.android.widget.TextView.class);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = ((api.android.view.View) arg2).getContext();
                    i0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$a) self).e;
                    arg2 = ((api.android.content.Context) arg2).getString(i0);
                    ((api.android.widget.TextView) arg3).setText(arg2);
                case 3:
                    iA2 = api.e.f.m9;
                    arg2 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
                    if (arg2 == null) { block = 11; continue; }
                case 4:
                    arg3 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$a) self).i;
                    i0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$a) self).j;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = java.lang.reflect.Array.getLength(arg3);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    i2 = java.lang.reflect.Array.getLength(arg3);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 5:
                    if (i4 >= i2) { block = 7; continue; }
                case 6:
                    o5 = ((Object[]) arg3)[i4];
                    o5 = ((api.e7.Tuples$n) o5).c();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    ((api.java.util.Collection) o1).add(o5);
                    i4 = i4 + 1;
                    block = 5; continue;
                case 7:
                    o2 = new api.java.lang.String[i3];
                    o1 = ((api.java.util.Collection) o1).toArray(o2);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String[].class);
                    o2 = ((api.android.view.View) arg2).getContext();
                    o3 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    i3 = java.lang.reflect.Array.getLength(o1);
                    o1 = api.java.util.Arrays.copyOf(o1, i3);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    i0 = 0;
                    o0 = null;
                    block = 10; continue;
                case 9:
                    i3 = java.lang.reflect.Array.getLength(o1);
                    o1 = api.java.util.Arrays.copyOf(o1, i3);
                    o0 = ((api.android.content.Context) o2).getString(i0, o1);
                    i1 = 63;
                    o0 = api.androidx.core.text.HtmlCompat.fromHtml(o0, i1);
                case 10:
                    ((api.android.widget.TextView) arg2).setText(o0);
                    o0 = api.j5.CustomizableLinkMovementMethod.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg3);
                    arg3 = api.java.util.Arrays.copyOf(arg3, i1);
                    arg3 = bridge.Runtime.cast(arg3, api.e7.Tuples$n[].class);
                    ((api.j5.CustomizableLinkMovementMethod) o0).$init(arg2, arg3);
                    ((api.android.widget.TextView) arg2).setMovementMethod(o0);
                case 11:
                    iA2 = api.e.f.l7;
                    arg1 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
                    if (arg1 == null) { block = 13; continue; }
                case 12:
                    iA2 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$a) self).k;
                    arg3 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$a) self).l;
                    o0 = ((api.android.view.View) arg1).getContext();
                    arg2 = ((api.android.content.Context) o0).getString(iA2);
                    ((api.android.widget.TextView) arg1).setText(arg2);
                    arg2 = api.Z1.x.$allocate();
                    ((api.Z1.x) arg2).$init(arg3);
                    ((api.android.view.View) arg1).setOnClickListener(arg2);
                    api.W4.VisibilityExtensions.c(arg1);
                case 13:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$d$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
