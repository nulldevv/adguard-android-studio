package lowered.b2;

/** TvUserRulesViewModel.kt (b2.G$d) */
public final class TvUserRulesViewModel$d {
    /** Lc2/a; */
    public Object e;
    public boolean i;
    /** Lb2/G; */
    public Object j;
    public String k;

    /** <init>(Lc2/a;ZLb2/G;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.b2.TvUserRulesViewModel$d) self).e = arg1;
        ((api.b2.TvUserRulesViewModel$d) self).i = arg2;
        ((api.b2.TvUserRulesViewModel$d) self).j = arg3;
        ((api.b2.TvUserRulesViewModel$d) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.b2.TvUserRulesViewModel$d) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.TvUserRulesViewModel$d) self).e;
                    o1 = api.b2.TvUserRulesViewModel$d$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    i0 = ((api.b2.TvUserRulesViewModel$d) self).i;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.b2.TvUserRulesViewModel$d) self).j;
                    o0 = api.b2.TvUserRulesViewModel.a(o0);
                    o1 = ((api.b2.TvUserRulesViewModel$d) self).k;
                    ((api.w.DnsFilteringManager) o0).H(o1);
                    block = 9; continue;
                case 5:
                    o0 = ((api.b2.TvUserRulesViewModel$d) self).j;
                    o0 = api.b2.TvUserRulesViewModel.a(o0);
                    o1 = ((api.b2.TvUserRulesViewModel$d) self).k;
                    ((api.w.DnsFilteringManager) o0).D(o1);
                    block = 9; continue;
                case 6:
                    i0 = ((api.b2.TvUserRulesViewModel$d) self).i;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.b2.TvUserRulesViewModel$d) self).j;
                    o0 = api.b2.TvUserRulesViewModel.b(o0);
                    o1 = ((api.b2.TvUserRulesViewModel$d) self).k;
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).H(o1);
                    block = 9; continue;
                case 8:
                    o0 = ((api.b2.TvUserRulesViewModel$d) self).j;
                    o0 = api.b2.TvUserRulesViewModel.b(o0);
                    o1 = ((api.b2.TvUserRulesViewModel$d) self).k;
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).D(o1);
                case 9:
                    return;
            }
        }
    }
}
