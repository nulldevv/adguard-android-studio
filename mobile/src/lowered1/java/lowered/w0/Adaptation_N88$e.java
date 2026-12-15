package lowered.w0;

/** Adaptation_N88.kt (w0.a$e) */
public final class Adaptation_N88$e {
    /** Lh4/a; */
    public Object e;

    /** <init>(Lh4/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.w0.Adaptation_N88$e) self).e = arg1;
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
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "SELECT name FROM sqlite_master WHERE type=\'table\' AND name=\'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "\'";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = ((api.w0.Adaptation_N88$e) self).e;
                    o1 = api.C1.StatisticsTableInfo.c;
                    arg1 = ((api.h4.DatabaseAdapter) o0).A(o1, arg1);
                    arg1 = ((api.e4.StorageValue) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.h4.RowIterator.class);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    try {
                        o1 = ((api.h4.RowIterator) arg1).V();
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
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    i1 = 0;
                    o1 = null;
                    api.r7.AutoCloseableJVM.a(arg1, o1);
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
                    api.r7.AutoCloseableJVM.a(arg1, o0);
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
        arg1 = ((api.w0.Adaptation_N88$e) self).invoke(arg1);
        return arg1;
    }
}
