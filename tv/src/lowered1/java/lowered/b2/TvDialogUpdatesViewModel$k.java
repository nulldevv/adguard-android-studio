package lowered.b2;

/** TvDialogUpdatesViewModel.kt (b2.t$k) */
public final class TvDialogUpdatesViewModel$k {
    /** Lb2/t; */
    public Object e;
    public String i;
    public String j;

    /** <init>(Lb2/t;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.b2.TvDialogUpdatesViewModel$k) self).e = arg1;
        ((api.b2.TvDialogUpdatesViewModel$k) self).i = arg2;
        ((api.b2.TvDialogUpdatesViewModel$k) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.b2.TvDialogUpdatesViewModel$k) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i4 = 0;
        o0 = ((api.b2.TvDialogUpdatesViewModel$k) self).e;
        o0 = api.b2.TvDialogUpdatesViewModel.a(o0);
        o1 = ((api.b2.TvDialogUpdatesViewModel$k) self).i;
        o2 = ((api.b2.TvDialogUpdatesViewModel$k) self).j;
        o3 = api.b2.TvDialogUpdatesViewModel$k$a.$allocate();
        o4 = ((api.b2.TvDialogUpdatesViewModel$k) self).e;
        ((api.b2.TvDialogUpdatesViewModel$k$a) o3).$init(o4);
        i4 = 1;
        ((api.i.ApplicationUpdateManager) o0).j2(o1, o2, i4, o3);
        return;
    }
}
