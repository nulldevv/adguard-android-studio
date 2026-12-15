package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r) */
public final class HttpsExclusionsFragment$r {
    /** Lcom/adguard/android/management/https/HttpsFilteringMode; */
    public Object e;
    public String i;
    public boolean j;
    /** Lkotlin/jvm/functions/Function1; */
    public Object k;
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment; */
    public Object l;
    /** Lt7/o; */
    public Object m;
    /** Lkotlin/jvm/functions/Function1; */
    public Object n;

    /** <init>(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lt7/o;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r) self).n = arg7;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC4/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$defaultDialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.C4.AbstractDialogPackager) arg1).v();
                    i1 = api.e.l.Xd;
                    ((api.i5.TextLambdaHolder) o0).h(i1);
                    o0 = ((api.C4.AbstractDialogPackager) arg1).o();
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r) self).e;
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$c.a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                    i2 = 1;
                    if (i1 == i2) { block = 4; continue; }
                case 1:
                    i2 = 2;
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    i1 = api.e.l.ie;
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    i1 = api.e.l.he;
                case 5:
                    ((api.C4.MessageViewPackager$f) o0).g(i1);
                    o3 = api.kotlin.jvm.internal.Ref$G.$allocate();
                    ((api.kotlin.jvm.internal.Ref$G) o3).$init();
                    o8 = api.kotlin.jvm.internal.Ref$G.$allocate();
                    ((api.kotlin.jvm.internal.Ref$G) o8).$init();
                    i0 = api.e.g.T4;
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$a.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r) self).i;
                    i4 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r) self).j;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$a) o1).$init(o3, o8, o2, i4);
                    ((api.C4.DefaultDialogPackager$b) arg1).C(i0, o1);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r) self).i;
                    o5 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r) self).k;
                    o6 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r) self).l;
                    o7 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r) self).m;
                    o9 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r) self).n;
                    o2 = o0;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b) o2).$init(o3, o4, o5, o6, o7, o8, o9);
                    ((api.C4.DefaultDialogPackager$b) arg1).A(o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.DefaultDialogPackager$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
