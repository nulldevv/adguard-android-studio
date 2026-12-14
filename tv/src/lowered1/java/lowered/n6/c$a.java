package lowered.n6;

/** n6.c$a */
public final class c$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.n6.c$a) self).$init();
        return;
    }

    /** a(III)V */
    public static void a(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "startIndex: ";
                    if (arg1 < 0) { block = 5; continue; }
                case 1:
                    if (arg2 > arg3) { block = 5; continue; }
                case 2:
                    if (arg1 > arg2) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    oA3 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = " > endIndex: ";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA3).$init(oA1);
                    throw (Throwable) oA3;
                case 5:
                    o1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    oA1 = ", endIndex: ";
                    ((api.java.lang.StringBuilder) o2).append(oA1);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    oA1 = ", size: ";
                    ((api.java.lang.StringBuilder) o2).append(oA1);
                    ((api.java.lang.StringBuilder) o2).append(arg3);
                    oA1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o1).$init(oA1);
                    throw (Throwable) o1;
            }
        }
    }

    /** b(II)V */
    public static void b(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    if (arg1 >= arg2) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "index: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ", size: ";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** c(II)V */
    public static void c(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    if (arg1 > arg2) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "index: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ", size: ";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** d(III)V */
    public static void d(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fromIndex: ";
                    if (arg1 < 0) { block = 5; continue; }
                case 1:
                    if (arg2 > arg3) { block = 5; continue; }
                case 2:
                    if (arg1 > arg2) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    oA3 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = " > toIndex: ";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) oA3).$init(oA1);
                    throw (Throwable) oA3;
                case 5:
                    o1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    oA1 = ", toIndex: ";
                    ((api.java.lang.StringBuilder) o2).append(oA1);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    oA1 = ", size: ";
                    ((api.java.lang.StringBuilder) o2).append(oA1);
                    ((api.java.lang.StringBuilder) o2).append(arg3);
                    oA1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o1).$init(oA1);
                    throw (Throwable) o1;
            }
        }
    }

    /** e(II)I */
    public static int e(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 >> 1;
                    arg1 = arg1 + i0;
                    i0 = arg1 - arg2;
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = arg2;
                case 2:
                    i0 = 0x7ffffff7;
                    i1 = arg1 - i0;
                    if (i1 <= 0) { block = 6; continue; }
                case 3:
                    if (arg2 <= i0) { block = 5; continue; }
                case 4:
                    arg1 = 0x7fffffff;
                    block = 6; continue;
                case 5:
                    arg1 = i0;
                case 6:
                    return arg1;
            }
        }
    }

    /** f(Ljava/util/Collection;Ljava/util/Collection;)Z */
    public static int f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "c";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "other";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = ((api.java.util.Collection) arg1).size();
                    i1 = ((api.java.util.Collection) arg2).size();
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    arg2 = ((api.java.util.Collection) arg2).iterator();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o1 = ((api.java.util.Iterator) arg2).next();
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 != 0) { block = 3; continue; }
                case 5:
                    return i2;
                case 6:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** g(Ljava/util/Collection;)I */
    public static int g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "c";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                    i0 = 1;
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    i0 = i0 * 31;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    i0 = i0 + i1;
                    block = 1; continue;
                case 6:
                    return i0;
            }
        }
    }
}
