package lowered.r0;

/** Adaptation_N88.kt (r0.a$e) */
public final class Adaptation_N88$e {
    /** Lk3/a; */
    public Object e;

    /** <init>(Lk3/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.r0.Adaptation_N88$e) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/String;)Ljava/lang/Boolean; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "SELECT name FROM sqlite_master WHERE type=\'table\' AND name=\'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "\'";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = ((api.r0.Adaptation_N88$e) self).e;
                    o1 = api.r1.StatisticsTableInfo.c;
                    arg1 = ((api.k3.DatabaseAdapter) o0).R(o1, arg1);
                    arg1 = ((api.h3.StorageValue) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.k3.RowIterator.class);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    try {
                        o1 = ((api.k3.RowIterator) arg1).X();
                        if (o1 == null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i0 = 1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    i1 = 0;
                    o1 = null;
                    api.z6.AutoCloseableJVM.a(arg1, o1);
                    block = 8; continue;
                case 5:
                    o0 = caughtError;
                case 6:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    o1 = caughtError;
                    api.z6.AutoCloseableJVM.a(arg1, o0);
                    throw (Throwable) o1;
                case 8:
                    arg1 = api.java.lang.Boolean.valueOf(i0);
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        arg1 = ((api.r0.Adaptation_N88$e) self).invoke(arg1);
        return arg1;
    }
}
