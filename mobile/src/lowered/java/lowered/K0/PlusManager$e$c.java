package lowered.K0;

/** PlusManager.kt (K0.a$e$c) */
public final class PlusManager$e$c {
    public int retryCount;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 1;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        ((api.K0.PlusManager$e$c) self).$init(i2, i0, o1);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int retryCount) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.K0.PlusManager$e) self).$init(o0);
        ((api.K0.PlusManager$e$c) self).retryCount = retryCount;
        return;
    }

    /** <init>(IILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = 1;
                    arg2 = arg2 & iA3;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = iA3;
                case 2:
                    ((api.K0.PlusManager$e$c) self).$init(arg1);
                    return;
            }
        }
    }

    /** a()I */
    public static int getRetryCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.K0.PlusManager$e$c) self).retryCount;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.K0.PlusManager$e$c ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.K0.PlusManager$e$c.class);
                    i1 = ((api.K0.PlusManager$e$c) self).retryCount;
                    iA1 = ((api.K0.PlusManager$e$c) other).retryCount;
                    if (i1 == iA1) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.K0.PlusManager$e$c) self).retryCount;
        i0 = api.java.lang.Integer.$hashCode(i0);
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        i0 = ((api.K0.PlusManager$e$c) self).retryCount;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Retry(retryCount=";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(i0);
        o0 = ")";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        return o0;
    }
}
