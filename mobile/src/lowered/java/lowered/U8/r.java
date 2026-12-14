package lowered.U8;

/** U8.r */
public final class r {
    /** Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater; */
    public static Object a;
    /** Ljava/lang/Object; */
    public volatile Object _cur;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.Object.class;
        o1 = "_cur";
        o2 = api.U8.r.class;
        o0 = api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(o2, o0, o1);
        api.U8.r.a = o0;
        return;
    }

    /** <init>(Z)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.U8.s.$allocate();
        i1 = 8;
        ((api.U8.s) o0).$init(i1, arg1);
        ((api.U8.r) self)._cur = o0;
        return;
    }

    /** a(Ljava/lang/Object;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U8.r.a;
                case 1:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o1 = bridge.Runtime.cast(o1, api.U8.s.class);
                    i2 = ((api.U8.s) o1).a(arg1);
                    i3 = 1;
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    if (i2 == i3) { block = 6; continue; }
                case 3:
                    i1 = 2;
                    if (i2 == i1) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 6:
                    o2 = api.U8.r.a;
                    o3 = ((api.U8.s) o1).i();
                    api.androidx.concurrent.futures.a.a(o2, self, o1, o3);
                    block = 1; continue;
                case 7:
                    return i3;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U8.r.a;
                case 1:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o1 = bridge.Runtime.cast(o1, api.U8.s.class);
                    i2 = ((api.U8.s) o1).d();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o2 = api.U8.r.a;
                    o3 = ((api.U8.s) o1).i();
                    api.androidx.concurrent.futures.a.a(o2, self, o1, o3);
                    block = 1; continue;
            }
        }
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.U8.r.a;
        o0 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
        o0 = bridge.Runtime.cast(o0, api.U8.s.class);
        i0 = ((api.U8.s) o0).f();
        return i0;
    }

    /** d()Ljava/lang/Object; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U8.r.a;
                case 1:
                    o1 = ((api.java.util.concurrent.atomic.AtomicReferenceFieldUpdater) o0).get(self);
                    o1 = bridge.Runtime.cast(o1, api.U8.s.class);
                    o2 = ((api.U8.s) o1).j();
                    o3 = api.U8.s.h;
                    if (o2 == o3) { block = 3; continue; }
                case 2:
                    return o2;
                case 3:
                    o2 = api.U8.r.a;
                    o3 = ((api.U8.s) o1).i();
                    api.androidx.concurrent.futures.a.a(o2, self, o1, o3);
                    block = 1; continue;
            }
        }
    }
}
