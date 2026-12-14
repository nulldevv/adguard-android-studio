package lowered.c8;

/** c8.C */
public abstract class C {
    /** Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater; */
    public static Object k;
    public volatile int cleanedAndPointers;
    public long j;

    /** n()I */
    public abstract int n();

    /** o(ILjava/lang/Throwable;Lr6/g;)V */
    public abstract void o(int arg1, Object arg2, Object arg3);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.c8.C.class;
        o1 = "cleanedAndPointers";
        o0 = api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(o0, o1);
        api.c8.C.k = o0;
        return;
    }

    /** <init>(JLc8/C;I)V */
    public static void initialize(Object self, long arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.c8.e) self).$init(arg2);
        ((api.c8.C) self).j = arg1;
        iA1 = arg3 << 16;
        ((api.c8.C) self).cleanedAndPointers = iA1;
        return;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c8.C.k;
                    i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).get(self);
                    i1 = ((api.c8.C) self).n();
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    i0 = ((api.c8.e) self).i();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c8.C.k;
                    i1 = -65536;
                    i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).addAndGet(self, i1);
                    i1 = ((api.c8.C) self).n();
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    i0 = ((api.c8.e) self).i();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c8.C.k;
                    i0 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).incrementAndGet(self);
                    i1 = ((api.c8.C) self).n();
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    ((api.c8.e) self).k();
                case 2:
                    return;
            }
        }
    }

    /** q()Z */
    public static int q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c8.C.k;
                case 1:
                    i1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).get(self);
                    i2 = ((api.c8.C) self).n();
                    if (i1 != i2) { block = 5; continue; }
                case 2:
                    i2 = ((api.c8.e) self).i();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 7; continue;
                case 5:
                    i2 = 0x10000;
                    i2 = i2 + i1;
                    i1 = ((api.java.util.concurrent.atomic.AtomicIntegerFieldUpdater) o0).compareAndSet(self, i1, i2);
                    if (i1 == 0) { block = 1; continue; }
                case 6:
                    i0 = 1;
                case 7:
                    return i0;
            }
        }
    }
}
