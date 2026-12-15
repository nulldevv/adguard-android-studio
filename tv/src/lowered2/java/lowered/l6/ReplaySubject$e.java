package lowered.l6;

/** ReplaySubject.java (l6.b$e) */
public final class ReplaySubject$e {
    /** Ljava/util/List; */
    public Object e;
    public volatile boolean i;
    public volatile int j;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.java.util.concurrent.atomic.AtomicReference) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init(arg1);
        ((api.l6.ReplaySubject$e) self).e = o0;
        return;
    }

    /** a(Ljava/lang/Object;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = ((api.l6.ReplaySubject$e) self).e;
        ((api.java.util.List) o0).add(arg1);
        ((api.l6.ReplaySubject$e) self).c();
        iA1 = ((api.l6.ReplaySubject$e) self).j;
        i0 = 1;
        iA1 = iA1 + i0;
        ((api.l6.ReplaySubject$e) self).j = iA1;
        ((api.l6.ReplaySubject$e) self).i = i0;
        return;
    }

    /** add(Ljava/lang/Object;)V */
    public static void add(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.l6.ReplaySubject$e) self).e;
        ((api.java.util.List) o0).add(arg1);
        iA1 = ((api.l6.ReplaySubject$e) self).j;
        iA1 = iA1 + 1;
        ((api.l6.ReplaySubject$e) self).j = iA1;
        return;
    }

    /** b(Ll6/b$c;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.concurrent.atomic.AtomicInteger) arg1).getAndIncrement();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.l6.ReplaySubject$e) self).e;
                    o1 = ((api.l6.ReplaySubject$c) arg1).e;
                    o2 = ((api.l6.ReplaySubject$c) arg1).j;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i3 = 1;
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    i2 = ((api.java.lang.Integer) o2).intValue();
                case 4:
                    i4 = i3;
                    block = 6; continue;
                case 5:
                    i2 = 0;
                    o2 = null;
                    o4 = api.java.lang.Integer.valueOf(i2);
                    ((api.l6.ReplaySubject$c) arg1).j = o4;
                    block = 4; continue;
                case 6:
                    i5 = ((api.l6.ReplaySubject$c) arg1).k;
                    i6 = 0;
                    o6 = null;
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    ((api.l6.ReplaySubject$c) arg1).j = o6;
                    return;
                case 8:
                    i5 = ((api.l6.ReplaySubject$e) self).j;
                case 9:
                    if (i5 == i2) { block = 20; continue; }
                case 10:
                    i7 = ((api.l6.ReplaySubject$c) arg1).k;
                    if (i7 == 0) { block = 12; continue; }
                case 11:
                    ((api.l6.ReplaySubject$c) arg1).j = o6;
                    return;
                case 12:
                    o7 = ((api.java.util.List) o0).get(i2);
                    i8 = ((api.l6.ReplaySubject$e) self).i;
                    if (i8 == 0) { block = 19; continue; }
                case 13:
                    i8 = i2 + 1;
                    if (i8 != i5) { block = 19; continue; }
                case 14:
                    i5 = ((api.l6.ReplaySubject$e) self).j;
                    if (i8 != i5) { block = 19; continue; }
                case 15:
                    i0 = api.h6.NotificationLite.isComplete(o7);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    ((api.X5.Observer) o1).a();
                    block = 18; continue;
                case 17:
                    o0 = api.h6.NotificationLite.getError(o7);
                    ((api.X5.Observer) o1).onError(o0);
                case 18:
                    ((api.l6.ReplaySubject$c) arg1).j = o6;
                    ((api.l6.ReplaySubject$c) arg1).k = i3;
                    return;
                case 19:
                    ((api.X5.Observer) o1).c(o7);
                    i2 = i2 + 1;
                    block = 9; continue;
                case 20:
                    i5 = ((api.l6.ReplaySubject$e) self).j;
                    if (i2 == i5) { block = 22; continue; }
                case 21:
                    block = 6; continue;
                case 22:
                    o5 = api.java.lang.Integer.valueOf(i2);
                    ((api.l6.ReplaySubject$c) arg1).j = o5;
                    i4 = -i4;
                    i4 = ((api.java.util.concurrent.atomic.AtomicInteger) arg1).addAndGet(i4);
                    if (i4 != 0) { block = 6; continue; }
                case 23:
                    return;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        return;
    }
}
