package lowered.b2;

/** TvDialogAddCustomServerViewModel.kt (b2.h$c) */
public final class TvDialogAddCustomServerViewModel$c {
    /** Ljava/util/List; */
    public Object e;
    public String i;
    /** LL2/c; */
    public Object j;
    /** Lb2/h; */
    public Object k;

    /** <init>(Ljava/util/List;Ljava/lang/String;LL2/c;Lb2/h;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.b2.TvDialogAddCustomServerViewModel$c) self).e = arg1;
        ((api.b2.TvDialogAddCustomServerViewModel$c) self).i = arg2;
        ((api.b2.TvDialogAddCustomServerViewModel$c) self).j = arg3;
        ((api.b2.TvDialogAddCustomServerViewModel$c) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.b2.TvDialogAddCustomServerViewModel$c) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.L2.DnsServer.$allocate();
                    o1 = ((api.b2.TvDialogAddCustomServerViewModel$c) self).e;
                    o2 = ((api.b2.TvDialogAddCustomServerViewModel$c) self).i;
                    i3 = 0;
                    o3 = null;
                    o4 = ((api.b2.TvDialogAddCustomServerViewModel$c) self).j;
                    ((api.L2.DnsServer) o0).$init(o1, o2, i3, o4);
                    o1 = ((api.b2.TvDialogAddCustomServerViewModel$c) self).k;
                    o1 = api.b2.TvDialogAddCustomServerViewModel.b(o1);
                    o2 = ((api.b2.TvDialogAddCustomServerViewModel$c) self).k;
                    o2 = api.b2.TvDialogAddCustomServerViewModel.c(o2);
                    o3 = ((api.L2.DnsServer) o0).getName();
                    o2 = ((api.w.DnsFilteringManager) o2).H0(o3);
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    o0 = api.b2.TvDialogAddCustomServerViewModel$a$a$a.a;
                    block = 5; continue;
                case 2:
                    o2 = ((api.b2.TvDialogAddCustomServerViewModel$c) self).k;
                    o2 = api.b2.TvDialogAddCustomServerViewModel.c(o2);
                    o0 = ((api.w.DnsFilteringManager) o2).k1(o0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.b2.TvDialogAddCustomServerViewModel$c) self).k;
                    o2 = api.b2.TvDialogAddCustomServerViewModel.a(o2);
                    o3 = api.b2.TvDialogAddCustomServerViewModel$b.$allocate();
                    ((api.b2.TvDialogAddCustomServerViewModel$b) o3).$init(o0);
                    o0 = api.b2.TvDialogAddCustomServerViewModel$b.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    ((api.p2.Bus) o2).b(o0, o3);
                    o0 = api.b2.TvDialogAddCustomServerViewModel$a$b.a;
                    block = 5; continue;
                case 4:
                    o0 = api.b2.TvDialogAddCustomServerViewModel$a$a$b.a;
                case 5:
                    ((api.y4.OptionalHolder) o1).d(o0);
                    o0 = ((api.b2.TvDialogAddCustomServerViewModel$c) self).k;
                    o0 = ((api.b2.TvDialogAddCustomServerViewModel) o0).f();
                    o1 = ((api.b2.TvDialogAddCustomServerViewModel$c) self).k;
                    o1 = api.b2.TvDialogAddCustomServerViewModel.b(o1);
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }
}
