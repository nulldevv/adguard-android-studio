package lowered.b2;

/** TvDialogRemoveCustomServersViewModel.kt (b2.r$b) */
public final class TvDialogRemoveCustomServersViewModel$b {
    /** Lb2/r; */
    public Object e;

    /** <init>(Lb2/r;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.b2.TvDialogRemoveCustomServersViewModel$b) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.b2.TvDialogRemoveCustomServersViewModel$b) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.b2.TvDialogRemoveCustomServersViewModel$b) self).e;
        o0 = api.b2.TvDialogRemoveCustomServersViewModel.a(o0);
        o1 = api.b2.TvDialogRemoveCustomServersViewModel$a.$allocate();
        o2 = ((api.b2.TvDialogRemoveCustomServersViewModel$b) self).e;
        o2 = api.b2.TvDialogRemoveCustomServersViewModel.b(o2);
        o2 = ((api.w.DnsFilteringManager) o2).L();
        ((api.b2.TvDialogRemoveCustomServersViewModel$a) o1).$init(o2);
        ((api.y4.OptionalHolder) o0).d(o1);
        o0 = ((api.b2.TvDialogRemoveCustomServersViewModel$b) self).e;
        o0 = ((api.b2.TvDialogRemoveCustomServersViewModel) o0).c();
        o1 = ((api.b2.TvDialogRemoveCustomServersViewModel$b) self).e;
        o1 = api.b2.TvDialogRemoveCustomServersViewModel.a(o1);
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }
}
