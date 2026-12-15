package lowered.io.sentry;

/** CircularFifoQueue.java (io.sentry.f$a) */
public final class CircularFifoQueue$a {
    public int e;
    public int i;
    public boolean j;
    /** Lio/sentry/f; */
    public Object k;

    /** <init>(Lio/sentry/f;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.io.sentry.CircularFifoQueue$a) self).k = arg1;
        ((api.java.lang.Object) self).$init();
        i0 = api.io.sentry.CircularFifoQueue.a(arg1);
        ((api.io.sentry.CircularFifoQueue$a) self).e = i0;
        i0 = -1;
        ((api.io.sentry.CircularFifoQueue$a) self).i = i0;
        iA1 = api.io.sentry.CircularFifoQueue.b(arg1);
        ((api.io.sentry.CircularFifoQueue$a) self).j = iA1;
        return;
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.CircularFifoQueue$a) self).j;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.io.sentry.CircularFifoQueue$a) self).e;
                    o1 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    i1 = api.io.sentry.CircularFifoQueue.d(o1);
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** next()Ljava/lang/Object; */
    public static Object next(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.CircularFifoQueue$a) self).hasNext();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.io.sentry.CircularFifoQueue$a) self).j = i0;
                    i0 = ((api.io.sentry.CircularFifoQueue$a) self).e;
                    ((api.io.sentry.CircularFifoQueue$a) self).i = i0;
                    o1 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    i0 = api.io.sentry.CircularFifoQueue.g(o1, i0);
                    ((api.io.sentry.CircularFifoQueue$a) self).e = i0;
                    o0 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    o0 = api.io.sentry.CircularFifoQueue.h(o0);
                    i1 = ((api.io.sentry.CircularFifoQueue$a) self).i;
                    o0 = ((Object[]) o0)[i1];
                    return o0;
                case 2:
                    o0 = api.java.util.NoSuchElementException.$allocate();
                    ((api.java.util.NoSuchElementException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** remove()V */
    public static void remove(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.CircularFifoQueue$a) self).i;
                    i1 = -1;
                    if (i0 == i1) { block = 11; continue; }
                case 1:
                    o2 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    i2 = api.io.sentry.CircularFifoQueue.a(o2);
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    o0 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    ((api.io.sentry.CircularFifoQueue) o0).remove();
                    ((api.io.sentry.CircularFifoQueue$a) self).i = i1;
                    return;
                case 3:
                    i0 = ((api.io.sentry.CircularFifoQueue$a) self).i;
                    i0 = i0 + 1;
                    o2 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    i2 = api.io.sentry.CircularFifoQueue.a(o2);
                    i3 = ((api.io.sentry.CircularFifoQueue$a) self).i;
                    i4 = 0;
                    o4 = null;
                    if (i2 >= i3) { block = 6; continue; }
                case 4:
                    o2 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    i2 = api.io.sentry.CircularFifoQueue.d(o2);
                    if (i0 >= i2) { block = 6; continue; }
                case 5:
                    o2 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    o2 = api.io.sentry.CircularFifoQueue.h(o2);
                    o3 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    o3 = api.io.sentry.CircularFifoQueue.h(o3);
                    i5 = ((api.io.sentry.CircularFifoQueue$a) self).i;
                    o6 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    i6 = api.io.sentry.CircularFifoQueue.d(o6);
                    i6 = i6 - i0;
                    api.java.lang.System.arraycopy(o2, i0, o3, i5, i6);
                    block = 10; continue;
                case 6:
                    o2 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    i2 = api.io.sentry.CircularFifoQueue.d(o2);
                    if (i0 == i2) { block = 10; continue; }
                case 7:
                    o2 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    i2 = api.io.sentry.CircularFifoQueue.j(o2);
                    if (i0 < i2) { block = 9; continue; }
                case 8:
                    o2 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    o2 = api.io.sentry.CircularFifoQueue.h(o2);
                    i0 = i0 + -1;
                    o3 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    o3 = api.io.sentry.CircularFifoQueue.h(o3);
                    o3 = ((Object[]) o3)[i4];
                    ((Object[]) o2)[i0] = o3;
                    i0 = i4;
                    block = 6; continue;
                case 9:
                    o2 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    o2 = api.io.sentry.CircularFifoQueue.h(o2);
                    o3 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    i3 = api.io.sentry.CircularFifoQueue.k(o3, i0);
                    o5 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    o5 = api.io.sentry.CircularFifoQueue.h(o5);
                    o5 = ((Object[]) o5)[i0];
                    ((Object[]) o2)[i3] = o5;
                    o2 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    i0 = api.io.sentry.CircularFifoQueue.g(o2, i0);
                    block = 6; continue;
                case 10:
                    ((api.io.sentry.CircularFifoQueue$a) self).i = i1;
                    o0 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    i1 = api.io.sentry.CircularFifoQueue.d(o0);
                    i1 = api.io.sentry.CircularFifoQueue.k(o0, i1);
                    api.io.sentry.CircularFifoQueue.e(o0, i1);
                    o0 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    o0 = api.io.sentry.CircularFifoQueue.h(o0);
                    o1 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    i1 = api.io.sentry.CircularFifoQueue.d(o1);
                    i2 = 0;
                    o2 = null;
                    ((Object[]) o0)[i1] = o2;
                    o0 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    api.io.sentry.CircularFifoQueue.c(o0, i4);
                    o0 = ((api.io.sentry.CircularFifoQueue$a) self).k;
                    i1 = ((api.io.sentry.CircularFifoQueue$a) self).e;
                    i0 = api.io.sentry.CircularFifoQueue.k(o0, i1);
                    ((api.io.sentry.CircularFifoQueue$a) self).e = i0;
                    return;
                case 11:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }
}
