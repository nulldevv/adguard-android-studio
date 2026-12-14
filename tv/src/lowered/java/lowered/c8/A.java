package lowered.c8;

/** c8.A */
public final class A {
    /** Ljava/util/concurrent/atomic/AtomicReferenceArray; */
    public volatile Object array;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.atomic.AtomicReferenceArray.$allocate();
        ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).$init(arg1);
        ((api.c8.A) self).array = o0;
        return;
    }

    /** a()I */
    public static int a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.c8.A) self).array;
        i0 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).length();
        return i0;
    }

    /** b(I)Ljava/lang/Object; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c8.A) self).array;
                    i1 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).length();
                    if (arg1 >= i1) { block = 2; continue; }
                case 1:
                    oA1 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).get(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return oA1;
            }
        }
    }

    /** c(ILjava/lang/Object;)V */
    public static void c(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c8.A) self).array;
                    i1 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).length();
                    if (arg1 >= i1) { block = 2; continue; }
                case 1:
                    ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).set(arg1, arg2);
                    return;
                case 2:
                    o2 = api.java.util.concurrent.atomic.AtomicReferenceArray.$allocate();
                    i3 = arg1 + 1;
                    i4 = i1 * 2;
                    i3 = api.H6.l.c(i3, i4);
                    ((api.java.util.concurrent.atomic.AtomicReferenceArray) o2).$init(i3);
                    i3 = 0;
                    o3 = null;
                case 3:
                    if (i3 >= i1) { block = 5; continue; }
                case 4:
                    o4 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) o0).get(i3);
                    ((api.java.util.concurrent.atomic.AtomicReferenceArray) o2).set(i3, o4);
                    i3 = i3 + 1;
                    block = 3; continue;
                case 5:
                    ((api.java.util.concurrent.atomic.AtomicReferenceArray) o2).set(arg1, arg2);
                    ((api.c8.A) self).array = o2;
                    return;
            }
        }
    }
}
