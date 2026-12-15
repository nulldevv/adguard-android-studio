package lowered.e6;

/** ObservableObserveOn.java (e6.b$a) */
public final class ObservableObserveOn$a {
    /** LX5/f; */
    public Object e;
    /** LX5/g$b; */
    public Object i;
    public boolean j;
    public int k;
    /** Li6/c; */
    public Object l;
    /** LY5/b; */
    public Object m;
    /** Ljava/lang/Throwable; */
    public Object n;
    public volatile boolean o;
    public volatile boolean p;
    public int q;
    public boolean r;

    /** <init>(LX5/f;LX5/g$b;ZI)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        ((api.d6.BasicIntQueueDisposable) self).$init();
        ((api.e6.ObservableObserveOn$a) self).e = arg1;
        ((api.e6.ObservableObserveOn$a) self).i = arg2;
        ((api.e6.ObservableObserveOn$a) self).j = arg3;
        ((api.e6.ObservableObserveOn$a) self).k = arg4;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.e6.ObservableObserveOn$a) self).o;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    ((api.e6.ObservableObserveOn$a) self).o = i0;
                    ((api.e6.ObservableObserveOn$a) self).i();
                    return;
            }
        }
    }

    /** b(LY5/b;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e6.ObservableObserveOn$a) self).m;
                    i0 = api.b6.DisposableHelper.validate(o0, arg1);
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    ((api.e6.ObservableObserveOn$a) self).m = arg1;
                    i0 = (arg1 instanceof api.i6.QueueDisposable ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.i6.QueueDisposable.class);
                    i0 = 7;
                    i0 = ((api.i6.QueueFuseable) arg1).requestFusion(i0);
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    ((api.e6.ObservableObserveOn$a) self).q = i0;
                    ((api.e6.ObservableObserveOn$a) self).l = arg1;
                    ((api.e6.ObservableObserveOn$a) self).o = i1;
                    arg1 = ((api.e6.ObservableObserveOn$a) self).e;
                    ((api.X5.Observer) arg1).b(self);
                    ((api.e6.ObservableObserveOn$a) self).i();
                    return;
                case 4:
                    i1 = 2;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    ((api.e6.ObservableObserveOn$a) self).q = i0;
                    ((api.e6.ObservableObserveOn$a) self).l = arg1;
                    arg1 = ((api.e6.ObservableObserveOn$a) self).e;
                    ((api.X5.Observer) arg1).b(self);
                    return;
                case 6:
                    arg1 = api.i6.SpscLinkedArrayQueue.$allocate();
                    i0 = ((api.e6.ObservableObserveOn$a) self).k;
                    ((api.i6.SpscLinkedArrayQueue) arg1).$init(i0);
                    ((api.e6.ObservableObserveOn$a) self).l = arg1;
                    arg1 = ((api.e6.ObservableObserveOn$a) self).e;
                    ((api.X5.Observer) arg1).b(self);
                case 7:
                    return;
            }
        }
    }

    /** c(Ljava/lang/Object;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.e6.ObservableObserveOn$a) self).o;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.e6.ObservableObserveOn$a) self).q;
                    i1 = 2;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.e6.ObservableObserveOn$a) self).l;
                    ((api.i6.SimpleQueue) o0).offer(arg1);
                case 4:
                    ((api.e6.ObservableObserveOn$a) self).i();
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e6.ObservableObserveOn$a) self).l;
        ((api.i6.SimpleQueue) o0).clear();
        return;
    }

    /** dispose()V */
    public static void dispose(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.e6.ObservableObserveOn$a) self).p;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = 1;
                    ((api.e6.ObservableObserveOn$a) self).p = i0;
                    o0 = ((api.e6.ObservableObserveOn$a) self).m;
                    ((api.Y5.Disposable) o0).dispose();
                    o0 = ((api.e6.ObservableObserveOn$a) self).i;
                    ((api.Y5.Disposable) o0).dispose();
                    i0 = ((api.e6.ObservableObserveOn$a) self).r;
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.java.util.concurrent.atomic.AtomicInteger) self).getAndIncrement();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.e6.ObservableObserveOn$a) self).l;
                    ((api.i6.SimpleQueue) o0).clear();
                case 4:
                    return;
            }
        }
    }

    /** f(ZZLX5/f;)Z */
    public static int f(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.e6.ObservableObserveOn$a) self).p;
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.e6.ObservableObserveOn$a) self).l;
                    ((api.i6.SimpleQueue) oA1).clear();
                    return i1;
                case 2:
                    if (arg1 == 0) { block = 13; continue; }
                case 3:
                    oA1 = ((api.e6.ObservableObserveOn$a) self).n;
                    i0 = ((api.e6.ObservableObserveOn$a) self).j;
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    if (arg2 == 0) { block = 13; continue; }
                case 5:
                    ((api.e6.ObservableObserveOn$a) self).p = i1;
                    if (oA1 == null) { block = 7; continue; }
                case 6:
                    ((api.X5.Observer) arg3).onError(oA1);
                    block = 8; continue;
                case 7:
                    ((api.X5.Observer) arg3).a();
                case 8:
                    oA1 = ((api.e6.ObservableObserveOn$a) self).i;
                    ((api.Y5.Disposable) oA1).dispose();
                    return i1;
                case 9:
                    if (oA1 == null) { block = 11; continue; }
                case 10:
                    ((api.e6.ObservableObserveOn$a) self).p = i1;
                    oA2 = ((api.e6.ObservableObserveOn$a) self).l;
                    ((api.i6.SimpleQueue) oA2).clear();
                    ((api.X5.Observer) arg3).onError(oA1);
                    oA1 = ((api.e6.ObservableObserveOn$a) self).i;
                    ((api.Y5.Disposable) oA1).dispose();
                    return i1;
                case 11:
                    if (arg2 == 0) { block = 13; continue; }
                case 12:
                    ((api.e6.ObservableObserveOn$a) self).p = i1;
                    ((api.X5.Observer) arg3).a();
                    oA1 = ((api.e6.ObservableObserveOn$a) self).i;
                    ((api.Y5.Disposable) oA1).dispose();
                    return i1;
                case 13:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = i0;
                case 1:
                    i2 = ((api.e6.ObservableObserveOn$a) self).p;
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    i2 = ((api.e6.ObservableObserveOn$a) self).o;
                    o3 = ((api.e6.ObservableObserveOn$a) self).n;
                    i4 = ((api.e6.ObservableObserveOn$a) self).j;
                    if (i4 != 0) { block = 7; continue; }
                case 4:
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    ((api.e6.ObservableObserveOn$a) self).p = i0;
                    o0 = ((api.e6.ObservableObserveOn$a) self).e;
                    o1 = ((api.e6.ObservableObserveOn$a) self).n;
                    ((api.X5.Observer) o0).onError(o1);
                    o0 = ((api.e6.ObservableObserveOn$a) self).i;
                    ((api.Y5.Disposable) o0).dispose();
                    return;
                case 7:
                    o3 = ((api.e6.ObservableObserveOn$a) self).e;
                    i4 = 0;
                    o4 = null;
                    ((api.X5.Observer) o3).c(o4);
                    if (i2 == 0) { block = 12; continue; }
                case 8:
                    ((api.e6.ObservableObserveOn$a) self).p = i0;
                    o0 = ((api.e6.ObservableObserveOn$a) self).n;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o1 = ((api.e6.ObservableObserveOn$a) self).e;
                    ((api.X5.Observer) o1).onError(o0);
                    block = 11; continue;
                case 10:
                    o0 = ((api.e6.ObservableObserveOn$a) self).e;
                    ((api.X5.Observer) o0).a();
                case 11:
                    o0 = ((api.e6.ObservableObserveOn$a) self).i;
                    ((api.Y5.Disposable) o0).dispose();
                    return;
                case 12:
                    i1 = -i1;
                    i1 = ((api.java.util.concurrent.atomic.AtomicInteger) self).addAndGet(i1);
                    if (i1 != 0) { block = 1; continue; }
                case 13:
                    return;
            }
        }
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e6.ObservableObserveOn$a) self).l;
                    o1 = ((api.e6.ObservableObserveOn$a) self).e;
                    i2 = 1;
                    i3 = i2;
                case 1:
                    i4 = ((api.e6.ObservableObserveOn$a) self).o;
                    i5 = ((api.i6.SimpleQueue) o0).isEmpty();
                    i4 = ((api.e6.ObservableObserveOn$a) self).f(i4, i5, o1);
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    i4 = ((api.e6.ObservableObserveOn$a) self).o;
                case 4:
                    try {
                        o5 = ((api.i6.SimpleQueue) o0).poll();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 5:
                    if (o5 != null) { block = 7; continue; }
                case 6:
                    i6 = i2;
                    block = 8; continue;
                case 7:
                    i6 = 0;
                    o6 = null;
                case 8:
                    i4 = ((api.e6.ObservableObserveOn$a) self).f(i4, i6, o1);
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    if (i6 == 0) { block = 13; continue; }
                case 11:
                    i3 = -i3;
                    i3 = ((api.java.util.concurrent.atomic.AtomicInteger) self).addAndGet(i3);
                    if (i3 != 0) { block = 1; continue; }
                case 12:
                    return;
                case 13:
                    ((api.X5.Observer) o1).c(o5);
                    block = 3; continue;
                case 14:
                    o3 = caughtError;
                    api.Z5.Exceptions.b(o3);
                    ((api.e6.ObservableObserveOn$a) self).p = i2;
                    o2 = ((api.e6.ObservableObserveOn$a) self).m;
                    ((api.Y5.Disposable) o2).dispose();
                    ((api.i6.SimpleQueue) o0).clear();
                    ((api.X5.Observer) o1).onError(o3);
                    o0 = ((api.e6.ObservableObserveOn$a) self).i;
                    ((api.Y5.Disposable) o0).dispose();
                    return;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.concurrent.atomic.AtomicInteger) self).getAndIncrement();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.e6.ObservableObserveOn$a) self).i;
                    ((api.X5.Scheduler$b) o0).b(self);
                case 2:
                    return;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.e6.ObservableObserveOn$a) self).l;
        i0 = ((api.i6.SimpleQueue) o0).isEmpty();
        return i0;
    }

    /** onError(Ljava/lang/Throwable;)V */
    public static void onError(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.e6.ObservableObserveOn$a) self).o;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    api.j6.RxJavaPlugins.k(arg1);
                    return;
                case 2:
                    ((api.e6.ObservableObserveOn$a) self).n = arg1;
                    iA1 = 1;
                    ((api.e6.ObservableObserveOn$a) self).o = iA1;
                    ((api.e6.ObservableObserveOn$a) self).i();
                    return;
            }
        }
    }

    /** poll()Ljava/lang/Object; */
    public static Object poll(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e6.ObservableObserveOn$a) self).l;
        o0 = ((api.i6.SimpleQueue) o0).poll();
        return o0;
    }

    /** requestFusion(I)I */
    public static int requestFusion(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    arg1 = arg1 & i0;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    ((api.e6.ObservableObserveOn$a) self).r = arg1;
                    return i0;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.e6.ObservableObserveOn$a) self).r;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.e6.ObservableObserveOn$a) self).g();
                    block = 3; continue;
                case 2:
                    ((api.e6.ObservableObserveOn$a) self).h();
                case 3:
                    return;
            }
        }
    }
}
