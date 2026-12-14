package lowered.m2;

/** m2.a */
public final class a {

    /** a(Lcom/adguard/android/storage/DatePeriod;)I */
    public static int a(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.m2.a$a.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    i0 = 1;
                    if (iA0 == i0) { block = 8; continue; }
                case 1:
                    i0 = 2;
                    if (iA0 == i0) { block = 7; continue; }
                case 2:
                    i0 = 3;
                    if (iA0 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA0 != i0) { block = 5; continue; }
                case 4:
                    iA0 = api.e.e.z0;
                    block = 9; continue;
                case 5:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    iA0 = api.e.e.x0;
                    block = 9; continue;
                case 7:
                    iA0 = api.e.e.y0;
                    block = 9; continue;
                case 8:
                    iA0 = api.e.e.w0;
                case 9:
                    return iA0;
            }
        }
    }

    /** b(Lz7/k;Lcom/adguard/android/storage/DatePeriod;LF5/f;)Le7/n; */
    public static Object b(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "datePeriod";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "localization";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = api.m2.a$a.a;
                    iA1 = ((api.java.lang.Enum) arg2).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 6; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    arg2 = "dd MMM \'\'yy";
                    block = 7; continue;
                case 5:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    arg2 = "dd MMM";
                case 7:
                    try {
                        o0 = api.java.text.SimpleDateFormat.$allocate();
                        arg3 = ((api.F5.f) arg3).a();
                        arg3 = ((api.F5.e) arg3).b();
                        arg3 = ((api.F5.c) arg3).a();
                        ((api.java.text.SimpleDateFormat) o0).$init(arg2, arg3);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    o0 = api.java.text.DateFormat.getInstance();
                case 10:
                    arg2 = api.java.util.Date.$allocate();
                    l1 = ((api.z7.i) arg1).b();
                    ((api.java.util.Date) arg2).$init(l1);
                    arg2 = ((api.java.text.DateFormat) o0).format(arg2);
                    arg3 = api.java.util.Date.$allocate();
                    arg1 = ((api.z7.k) arg1).j();
                    l1 = ((api.java.lang.Long) arg1).longValue();
                    ((api.java.util.Date) arg3).$init(l1);
                    arg1 = ((api.java.text.DateFormat) o0).format(arg3);
                    arg1 = api.e7.t.a(arg2, arg1);
                    return arg1;
            }
        }
    }
}
