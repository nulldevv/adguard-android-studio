package lowered.b2;

/** TvAdBlockingViewModel.kt (b2.b$e) */
public final class TvAdBlockingViewModel$e {
    /** Lb2/b; */
    public Object e;
    public boolean i;

    /** <init>(Lb2/b;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.b2.TvAdBlockingViewModel$e) self).e = arg1;
        ((api.b2.TvAdBlockingViewModel$e) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.b2.TvAdBlockingViewModel$e) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.management.filtering.FilteringManager.b;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager$b) o0).b();
                    o1 = ((api.b2.TvAdBlockingViewModel$e) self).e;
                    i2 = ((api.b2.TvAdBlockingViewModel$e) self).i;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    o4 = api.b2.TvAdBlockingViewModel.a(o1);
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManager) o4).u0(i3);
                    if (o3 == null) { block = 1; continue; }
                case 3:
                    o4 = api.b2.TvAdBlockingViewModel.a(o1);
                    ((api.com.adguard.android.management.filtering.FilteringManager) o4).j1(o3, i2);
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }
}
