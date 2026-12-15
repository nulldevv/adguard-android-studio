package lowered.l6;

/** ReplaySubject.java (l6.b$d) */
public final class ReplaySubject$d {
    public int e;
    public int i;
    /** Ll6/b$a; */
    public volatile Object j;
    /** Ll6/b$a; */
    public Object k;
    public volatile boolean l;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        ((api.java.util.concurrent.atomic.AtomicReference) self).$init();
        ((api.l6.ReplaySubject$d) self).e = arg1;
        oA1 = api.l6.ReplaySubject$a.$allocate();
        i0 = 0;
        o0 = null;
        ((api.l6.ReplaySubject$a) oA1).$init(o0);
        ((api.l6.ReplaySubject$d) self).k = oA1;
        ((api.l6.ReplaySubject$d) self).j = oA1;
        return;
    }

    /** a(Ljava/lang/Object;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = api.l6.ReplaySubject$a.$allocate();
        ((api.l6.ReplaySubject$a) o0).$init(arg1);
        arg1 = ((api.l6.ReplaySubject$d) self).k;
        ((api.l6.ReplaySubject$d) self).k = o0;
        i1 = ((api.l6.ReplaySubject$d) self).i;
        i2 = 1;
        i1 = i1 + i2;
        ((api.l6.ReplaySubject$d) self).i = i1;
        ((api.java.util.concurrent.atomic.AtomicReference) arg1).lazySet(o0);
        ((api.l6.ReplaySubject$d) self).d();
        ((api.l6.ReplaySubject$d) self).l = i2;
        return;
    }

    /** add(Ljava/lang/Object;)V */
    public static void add(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.l6.ReplaySubject$a.$allocate();
        ((api.l6.ReplaySubject$a) o0).$init(arg1);
        arg1 = ((api.l6.ReplaySubject$d) self).k;
        ((api.l6.ReplaySubject$d) self).k = o0;
        i1 = ((api.l6.ReplaySubject$d) self).i;
        i1 = i1 + 1;
        ((api.l6.ReplaySubject$d) self).i = i1;
        ((api.java.util.concurrent.atomic.AtomicReference) arg1).set(o0);
        ((api.l6.ReplaySubject$d) self).c();
        return;
    }

    /** b(Ll6/b$c;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.concurrent.atomic.AtomicInteger) arg1).getAndIncrement();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.l6.ReplaySubject$c) arg1).e;
                    o1 = ((api.l6.ReplaySubject$c) arg1).j;
                    o1 = bridge.Runtime.cast(o1, api.l6.ReplaySubject$a.class);
                    i2 = 1;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = ((api.l6.ReplaySubject$d) self).j;
                case 4:
                    i3 = i2;
                case 5:
                    i4 = ((api.l6.ReplaySubject$c) arg1).k;
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    ((api.l6.ReplaySubject$c) arg1).j = o5;
                    return;
                case 7:
                    o4 = ((api.java.util.concurrent.atomic.AtomicReference) o1).get();
                    o4 = bridge.Runtime.cast(o4, api.l6.ReplaySubject$a.class);
                    if (o4 != null) { block = 12; continue; }
                case 8:
                    o4 = ((api.java.util.concurrent.atomic.AtomicReference) o1).get();
                    if (o4 == null) { block = 10; continue; }
                case 9:
                    block = 5; continue;
                case 10:
                    ((api.l6.ReplaySubject$c) arg1).j = o1;
                    i3 = -i3;
                    i3 = ((api.java.util.concurrent.atomic.AtomicInteger) arg1).addAndGet(i3);
                    if (i3 != 0) { block = 5; continue; }
                case 11:
                    return;
                case 12:
                    o1 = ((api.l6.ReplaySubject$a) o4).e;
                    i6 = ((api.l6.ReplaySubject$d) self).l;
                    if (i6 == 0) { block = 18; continue; }
                case 13:
                    o6 = ((api.java.util.concurrent.atomic.AtomicReference) o4).get();
                    if (o6 != null) { block = 18; continue; }
                case 14:
                    i3 = api.h6.NotificationLite.isComplete(o1);
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    ((api.X5.Observer) o0).a();
                    block = 17; continue;
                case 16:
                    o1 = api.h6.NotificationLite.getError(o1);
                    ((api.X5.Observer) o0).onError(o1);
                case 17:
                    ((api.l6.ReplaySubject$c) arg1).j = o5;
                    ((api.l6.ReplaySubject$c) arg1).k = i2;
                    return;
                case 18:
                    ((api.X5.Observer) o0).c(o1);
                    o1 = o4;
                    block = 5; continue;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l6.ReplaySubject$d) self).i;
                    i1 = ((api.l6.ReplaySubject$d) self).e;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    i0 = i0 + -1;
                    ((api.l6.ReplaySubject$d) self).i = i0;
                    o0 = ((api.l6.ReplaySubject$d) self).j;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.l6.ReplaySubject$a.class);
                    ((api.l6.ReplaySubject$d) self).j = o0;
                case 2:
                    return;
            }
        }
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l6.ReplaySubject$d) self).j;
                    o1 = ((api.l6.ReplaySubject$a) o0).e;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = api.l6.ReplaySubject$a.$allocate();
                    i2 = 0;
                    o2 = null;
                    ((api.l6.ReplaySubject$a) o1).$init(o2);
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
                    ((api.java.util.concurrent.atomic.AtomicReference) o1).lazySet(o0);
                    ((api.l6.ReplaySubject$d) self).j = o1;
                case 2:
                    return;
            }
        }
    }
}
