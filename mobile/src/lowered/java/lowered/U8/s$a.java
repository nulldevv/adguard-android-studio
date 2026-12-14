package lowered.U8;

/** U8.s$a */
public final class s$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.U8.s$a) self).$init();
        return;
    }

    /** a(J)I */
    public static int a(Object self, long arg1) throws Throwable {
        int iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 2305843009213693952L;
                    arg1 = arg1 & l0;
                    l0 = 0L;
                    iA1 = Long.compare(arg1, l0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 2;
                    block = 3; continue;
                case 2:
                    iA1 = 1;
                case 3:
                    return iA1;
            }
        }
    }

    /** b(JI)J */
    public static long b(Object self, long arg1, int arg2) throws Throwable {
        long l0 = 0L;
        l0 = 1073741823L;
        arg1 = ((api.U8.s$a) self).d(arg1, l0);
        l0 = (long) arg2;
        arg1 = arg1 | l0;
        return arg1;
    }

    /** c(JI)J */
    public static long c(Object self, long arg1, int arg2) throws Throwable {
        long l0 = 0L;
        l0 = 1152921503533105152L;
        arg1 = ((api.U8.s$a) self).d(arg1, l0);
        l0 = (long) arg2;
        arg2 = 30;
        l0 = l0 << arg2;
        arg1 = arg1 | l0;
        return arg1;
    }

    /** d(JJ)J */
    public static long d(Object self, long arg1, long arg2) throws Throwable {
        arg2 = ~arg2;
        arg1 = arg1 & arg2;
        return arg1;
    }
}
