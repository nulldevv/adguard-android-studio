package lowered.f6;

/** MpscLinkedQueue.java (f6.a) */
public final class MpscLinkedQueue {
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public Object e;
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public Object i;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
        ((api.java.util.concurrent.atomic.AtomicReference) o0).$init();
        ((api.f6.MpscLinkedQueue) self).e = o0;
        o0 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
        ((api.java.util.concurrent.atomic.AtomicReference) o0).$init();
        ((api.f6.MpscLinkedQueue) self).i = o0;
        o0 = api.f6.MpscLinkedQueue$a.$allocate();
        ((api.f6.MpscLinkedQueue$a) o0).$init();
        ((api.f6.MpscLinkedQueue) self).d(o0);
        ((api.f6.MpscLinkedQueue) self).e(o0);
        return;
    }

    /** a()Lf6/a$a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f6.MpscLinkedQueue) self).i;
        o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
        o0 = bridge.Runtime.cast(o0, api.f6.MpscLinkedQueue$a.class);
        return o0;
    }

    /** b()Lf6/a$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f6.MpscLinkedQueue) self).i;
        o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
        o0 = bridge.Runtime.cast(o0, api.f6.MpscLinkedQueue$a.class);
        return o0;
    }

    /** c()Lf6/a$a; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f6.MpscLinkedQueue) self).e;
        o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
        o0 = bridge.Runtime.cast(o0, api.f6.MpscLinkedQueue$a.class);
        return o0;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f6.MpscLinkedQueue) self).poll();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.f6.MpscLinkedQueue) self).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 0; continue;
                case 3:
                    return;
            }
        }
    }

    /** d(Lf6/a$a;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.f6.MpscLinkedQueue) self).i;
        ((api.java.util.concurrent.atomic.AtomicReference) o0).lazySet(arg1);
        return;
    }

    /** e(Lf6/a$a;)Lf6/a$a; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.f6.MpscLinkedQueue) self).e;
        arg1 = ((api.java.util.concurrent.atomic.AtomicReference) o0).getAndSet(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.f6.MpscLinkedQueue$a.class);
        return arg1;
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f6.MpscLinkedQueue) self).b();
                    o1 = ((api.f6.MpscLinkedQueue) self).c();
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** offer(Ljava/lang/Object;)Z */
    public static int offer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.f6.MpscLinkedQueue$a.$allocate();
                    ((api.f6.MpscLinkedQueue$a) o0).$init(arg1);
                    arg1 = ((api.f6.MpscLinkedQueue) self).e(o0);
                    ((api.f6.MpscLinkedQueue$a) arg1).d(o0);
                    iA1 = 1;
                    return iA1;
                case 2:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "Null is not a valid element";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** poll()Ljava/lang/Object; */
    public static Object poll(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f6.MpscLinkedQueue) self).a();
                    o1 = ((api.f6.MpscLinkedQueue$a) o0).c();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.f6.MpscLinkedQueue$a) o1).a();
                    ((api.f6.MpscLinkedQueue) self).d(o1);
                    return o0;
                case 2:
                    o1 = ((api.f6.MpscLinkedQueue) self).c();
                    if (o0 == o1) { block = 6; continue; }
                case 3:
                    o1 = ((api.f6.MpscLinkedQueue$a) o0).c();
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    block = 3; continue;
                case 5:
                    o0 = ((api.f6.MpscLinkedQueue$a) o1).a();
                    ((api.f6.MpscLinkedQueue) self).d(o1);
                    return o0;
                case 6:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }
}
