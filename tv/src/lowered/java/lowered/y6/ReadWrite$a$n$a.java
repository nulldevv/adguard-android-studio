package lowered.y6;

/** ReadWrite.kt (y6.n$a) */
public final class ReadWrite$a$n$a {
    public String nextValue;
    public boolean done;
    /** Ly6/n; */
    public Object j;

    /** <init>(Ly6/n;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.y6.ReadWrite$a$n$a) self).j = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.y6.ReadWrite$a$n$a) self).hasNext();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.y6.ReadWrite$a$n$a) self).nextValue;
                    i1 = 0;
                    o1 = null;
                    ((api.y6.ReadWrite$a$n$a) self).nextValue = o1;
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    return o0;
                case 2:
                    o0 = api.java.util.NoSuchElementException.$allocate();
                    ((api.java.util.NoSuchElementException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y6.ReadWrite$a$n$a) self).nextValue;
                    i1 = 1;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    i0 = ((api.y6.ReadWrite$a$n$a) self).done;
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.y6.ReadWrite$a$n$a) self).j;
                    o0 = api.y6.ReadWrite$n.b(o0);
                    o0 = ((api.java.io.BufferedReader) o0).readLine();
                    ((api.y6.ReadWrite$a$n$a) self).nextValue = o0;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    ((api.y6.ReadWrite$a$n$a) self).done = i1;
                case 4:
                    o0 = ((api.y6.ReadWrite$a$n$a) self).nextValue;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    return i1;
            }
        }
    }

    /** next()Ljava/lang/Object; */
    public static Object next(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y6.ReadWrite$a$n$a) self).a();
        return o0;
    }

    /** remove()V */
    public static void remove(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }
}
