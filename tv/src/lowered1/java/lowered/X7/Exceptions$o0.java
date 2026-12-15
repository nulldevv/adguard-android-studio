package lowered.X7;

/** Exceptions.kt (X7.o0) */
public final class Exceptions$o0 {
    /** LX7/n0; */
    public transient Object e;

    /** <init>(Ljava/lang/String;Ljava/lang/Throwable;LX7/n0;)V */
    public static void initialize(Object self, Object message, Object cause, Object job) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.util.concurrent.CancellationException) self).$init(message);
                    ((api.X7.Exceptions$o0) self).job = job;
                    if (cause == null) { block = 2; continue; }
                case 1:
                    ((api.java.lang.Throwable) self).initCause(cause);
                case 2:
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (other == self) { block = 7; continue; }
                case 1:
                    i0 = (other instanceof api.X7.Exceptions$o0 ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    other = bridge.Runtime.cast(other, api.X7.Exceptions$o0.class);
                    o0 = ((api.java.lang.Throwable) other).getMessage();
                    o1 = ((api.java.lang.Throwable) self).getMessage();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.X7.Exceptions$o0) other).job;
                    o1 = ((api.X7.Exceptions$o0) self).job;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    other = ((api.java.lang.Throwable) other).getCause();
                    o0 = ((api.java.lang.Throwable) self).getCause();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(other, o0);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    other = null;
                    block = 8; continue;
                case 7:
                    iA1 = 1;
                case 8:
                    return iA1;
            }
        }
    }

    /** fillInStackTrace()Ljava/lang/Throwable; */
    public static Object fillInStackTrace(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.StackTraceElement[i0];
        ((api.java.lang.Throwable) self).setStackTrace(o0);
        return self;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Throwable) self).getMessage();
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.X7.Exceptions$o0) self).job;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.java.lang.Throwable) self).getCause();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.java.lang.Object) self).$parent$$toString();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "; job=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.X7.Exceptions$o0) self).job;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
