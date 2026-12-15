package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f$a) */
public final class SecurityCertificateFragment$f$a {
    public String e;
    /** [Le7/n; */
    public Object[] i;
    public int j;

    /** <init>(Ljava/lang/String;[Le7/n;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f$a) self).j = arg3;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg2);
                    iA2 = api.e.f.z9;
                    arg2 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg3 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f$a) self).e;
                    ((api.android.widget.TextView) arg2).setText(arg3);
                case 3:
                    iA2 = api.e.f.m9;
                    arg1 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    if (arg1 == null) { block = 11; continue; }
                case 4:
                    arg2 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f$a) self).i;
                    iA3 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f$a) self).j;
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 5:
                    if (i3 >= i1) { block = 7; continue; }
                case 6:
                    o4 = ((Object[]) arg2)[i3];
                    o4 = ((api.e7.Tuples$n) o4).c();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    ((api.java.util.Collection) o0).add(o4);
                    i3 = i3 + 1;
                    block = 5; continue;
                case 7:
                    o1 = new api.java.lang.String[i2];
                    o0 = ((api.java.util.Collection) o0).toArray(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String[].class);
                    o1 = ((api.android.view.View) arg1).getContext();
                    o2 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.java.util.Arrays.copyOf(o0, i2);
                    if (iA3 != 0) { block = 9; continue; }
                case 8:
                    iA3 = 0;
                    arg3 = null;
                    block = 10; continue;
                case 9:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.java.util.Arrays.copyOf(o0, i2);
                    arg3 = ((api.android.content.Context) o1).getString(iA3, o0);
                    i0 = 63;
                    arg3 = api.androidx.core.text.HtmlCompat.fromHtml(arg3, i0);
                case 10:
                    ((api.android.widget.TextView) arg1).setText(arg3);
                    arg3 = api.j5.CustomizableLinkMovementMethod.$allocate();
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    arg2 = api.java.util.Arrays.copyOf(arg2, i0);
                    arg2 = bridge.Runtime.cast(arg2, api.e7.Tuples$n[].class);
                    ((api.j5.CustomizableLinkMovementMethod) arg3).$init(arg1, arg2);
                    ((api.android.widget.TextView) arg1).setMovementMethod(arg3);
                case 11:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$f$a) self).a(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
