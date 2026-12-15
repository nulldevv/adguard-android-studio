package lowered.com.adguard.android.ui.fragment.https_ca_installation;

/** HttpsInstallCAFragment.kt (com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a$a) */
public final class HttpsInstallCAFragment$a$a$a {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** Landroid/widget/TextView; */
    public Object i;
    /** LI2/I$a; */
    public Object j;
    /** Lkotlin/jvm/internal/G; */
    public Object k;

    /** <init>(Lkotlin/jvm/internal/G;Landroid/widget/TextView;LI2/I$a;Lkotlin/jvm/internal/G;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a$a) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a$a) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a$a) self).i;
                    o1 = ((api.android.view.View) o1).getContext();
                    o2 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o3 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a$a) self).j;
                    i3 = ((api.I2.HttpsInstallCaViewModel$a) o3).getFallbackTextResId();
                    i4 = 0;
                    o4 = null;
                    o5 = new api.java.lang.Object[i4];
                    i6 = 63;
                    i7 = 0;
                    o7 = null;
                    if (i3 != 0) { block = 2; continue; }
                case 1:
                    o1 = o7;
                    block = 3; continue;
                case 2:
                    o4 = api.java.util.Arrays.copyOf(o5, i4);
                    o1 = ((api.android.content.Context) o1).getString(i3, o4);
                    o1 = api.androidx.core.text.HtmlCompat.fromHtml(o1, i6);
                case 3:
                    ((api.kotlin.jvm.internal.Ref$G) o0).e = o1;
                    o0 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a$a) self).k;
                    o1 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a$a) self).i;
                    o1 = ((api.android.view.View) o1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i2 = api.e.l.ed;
                    o3 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a$a) self).e;
                    o3 = ((api.kotlin.jvm.internal.Ref$G) o3).e;
                    o4 = ((api.com.adguard.android.ui.fragment.https_ca_installation.HttpsInstallCAFragment$a$a$a) self).j;
                    i4 = ((api.I2.HttpsInstallCaViewModel$a) o4).getManEntryToReturnTo();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3, (api.java.lang.Object) o4};
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i4 = 2;
                    o3 = api.java.util.Arrays.copyOf(o3, i4);
                    o1 = ((api.android.content.Context) o1).getString(i2, o3);
                    o7 = api.androidx.core.text.HtmlCompat.fromHtml(o1, i6);
                case 6:
                    ((api.kotlin.jvm.internal.Ref$G) o0).e = o7;
                    return;
            }
        }
    }
}
