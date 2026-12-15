package lowered.com.adguard.android.ui.fragment;

/** UpdatesFragment.kt (com.adguard.android.ui.fragment.UpdatesFragment$z$a) */
public final class UpdatesFragment$z$a {
    /** Ljava/util/List; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment; */
    public Object i;
    /** Ljava/util/List; */
    public Object j;

    /** <init>(Ljava/util/List;Lcom/adguard/android/ui/fragment/UpdatesFragment;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$z$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$z$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$z$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Z)Landroid/text/SpannableStringBuilder; */
    public static Object a(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o8 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) o0).$init();
                    o1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$z$a) self).e;
                    i1 = ((api.java.util.Collection) o1).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$z$a) self).i;
                    i3 = api.e.l.sE;
                    o4 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$z$a) self).e;
                    i7 = 8;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    i5 = arg1;
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment.l0(o2, i3, o4, i5, i6, i7, o8);
                    ((api.android.text.SpannableStringBuilder) o0).append(o1);
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$z$a) self).j;
                    i1 = ((api.java.util.Collection) o1).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = 10;
                    o1 = ((api.java.lang.Appendable) o0).append(i1);
                    o2 = "append(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$z$a) self).i;
                    i2 = api.e.l.tE;
                    o3 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$z$a) self).j;
                    i4 = api.e.l.IE;
                    oA1 = api.com.adguard.android.ui.fragment.UpdatesFragment.H(o1, i2, o3, arg1, i4);
                    o1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$z$a) self).i;
                    o1 = ((api.androidx.fragment.app.Fragment) o1).getActivity();
                    i2 = api.e.b.H;
                    oA1 = api.g.StringExtenstions.c(oA1, o1, i2);
                    ((api.android.text.SpannableStringBuilder) o0).append(oA1);
                case 4:
                    return o0;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$z$a) self).a(iA1);
        return arg1;
    }
}
