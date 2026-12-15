package lowered.d7;

/** ReplaySubject.java (d7.b) */
public final class ReplaySubject {
    /** [Ld7/b$c; */
    public static Object[] k;
    /** [Ld7/b$c; */
    public static Object[] l;
    /** [Ljava/lang/Object; */
    public static Object[] m;
    /** Ld7/b$b; */
    public Object e;
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public Object i;
    public boolean j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = new api.d7.ReplaySubject$c[i0];
        api.d7.ReplaySubject.k = o1;
        o1 = new api.d7.ReplaySubject$c[i0];
        api.d7.ReplaySubject.l = o1;
        o0 = new api.java.lang.Object[i0];
        api.d7.ReplaySubject.m = o0;
        return;
    }

    /** <init>(Ld7/b$b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.d7.Subject) self).$init();
        ((api.d7.ReplaySubject) self).e = arg1;
        arg1 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
        o0 = api.d7.ReplaySubject.k;
        ((api.java.util.concurrent.atomic.AtomicReference) arg1).$init(o0);
        ((api.d7.ReplaySubject) self).i = arg1;
        return;
    }

    /** l()Ld7/b; */
    public static Object l() throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = api.d7.ReplaySubject.$allocate();
        o1 = api.d7.ReplaySubject$e.$allocate();
        i2 = 16;
        ((api.d7.ReplaySubject$e) o1).$init(i2);
        ((api.d7.ReplaySubject) o0).$init(o1);
        return o0;
    }

    /** m(I)Ld7/b; */
    public static Object m(int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "maxSize";
        api.U6.ObjectHelper.a(arg1, o0);
        o0 = api.d7.ReplaySubject.$allocate();
        o1 = api.d7.ReplaySubject$d.$allocate();
        ((api.d7.ReplaySubject$d) o1).$init(arg1);
        ((api.d7.ReplaySubject) o0).$init(o1);
        return o0;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d7.ReplaySubject) self).j;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    ((api.d7.ReplaySubject) self).j = i0;
                    o0 = api.Z6.NotificationLite.complete();
                    o1 = ((api.d7.ReplaySubject) self).e;
                    ((api.d7.ReplaySubject$b) o1).a(o0);
                    o0 = ((api.d7.ReplaySubject) self).o(o0);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 3:
                    if (i3 >= i2) { block = 5; continue; }
                case 4:
                    o4 = ((Object[]) o0)[i3];
                    ((api.d7.ReplaySubject$b) o1).b(o4);
                    i3 = i3 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** b(LQ6/b;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.d7.ReplaySubject) self).j;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.Q6.Disposable) arg1).dispose();
                case 2:
                    return;
            }
        }
    }

    /** c(Ljava/lang/Object;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "onNext called with a null value.";
                    api.Z6.ExceptionHelper.b(arg1, o0);
                    i0 = ((api.d7.ReplaySubject) self).j;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.d7.ReplaySubject) self).e;
                    ((api.d7.ReplaySubject$b) o0).add(arg1);
                    arg1 = ((api.d7.ReplaySubject) self).i;
                    arg1 = ((api.java.util.concurrent.atomic.AtomicReference) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.d7.ReplaySubject$c[].class);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i1) { block = 5; continue; }
                case 4:
                    o3 = ((Object[]) arg1)[i2];
                    ((api.d7.ReplaySubject$b) o0).b(o3);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** j(LP6/f;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d7.ReplaySubject$c.$allocate();
                    ((api.d7.ReplaySubject$c) o0).$init(arg1, self);
                    ((api.P6.Observer) arg1).b(o0);
                    iA1 = ((api.d7.ReplaySubject) self).k(o0);
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.d7.ReplaySubject$c) o0).k;
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    ((api.d7.ReplaySubject) self).n(o0);
                    return;
                case 3:
                    arg1 = ((api.d7.ReplaySubject) self).e;
                    ((api.d7.ReplaySubject$b) arg1).b(o0);
                    return;
            }
        }
    }

    /** k(Ld7/b$c;)Z */
    public static int k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d7.ReplaySubject) self).i;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.d7.ReplaySubject$c[].class);
                    o1 = api.d7.ReplaySubject.l;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i3 = i1 + 1;
                    o3 = new api.d7.ReplaySubject$c[i3];
                    api.java.lang.System.arraycopy(o0, i2, o3, i2, i1);
                    ((Object[]) o3)[i1] = arg1;
                    o1 = ((api.d7.ReplaySubject) self).i;
                    i0 = api.androidx.lifecycle.e.a(o1, o0, o3);
                    if (i0 == 0) { block = 0; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** n(Ld7/b$c;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d7.ReplaySubject) self).i;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.d7.ReplaySubject$c[].class);
                    o1 = api.d7.ReplaySubject.l;
                    if (o0 == o1) { block = 15; continue; }
                case 1:
                    o1 = api.d7.ReplaySubject.k;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 15; continue;
                case 3:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 4:
                    if (i3 >= i1) { block = 8; continue; }
                case 5:
                    o4 = ((Object[]) o0)[i3];
                    if (o4 != arg1) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    i3 = i3 + 1;
                    block = 4; continue;
                case 8:
                    i3 = -1;
                case 9:
                    if (i3 >= 0) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    i4 = 1;
                    if (i1 != i4) { block = 13; continue; }
                case 12:
                    o1 = api.d7.ReplaySubject.k;
                    block = 14; continue;
                case 13:
                    i5 = i1 + -1;
                    o5 = new api.d7.ReplaySubject$c[i5];
                    api.java.lang.System.arraycopy(o0, i2, o5, i2, i3);
                    i2 = i3 + 1;
                    i1 = i1 - i3;
                    i1 = i1 - i4;
                    api.java.lang.System.arraycopy(o0, i2, o5, i3, i1);
                    o1 = o5;
                case 14:
                    o2 = ((api.d7.ReplaySubject) self).i;
                    i0 = api.androidx.lifecycle.e.a(o2, o0, o1);
                    if (i0 == 0) { block = 0; continue; }
                case 15:
                    return;
            }
        }
    }

    /** o(Ljava/lang/Object;)[Ld7/b$c; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.d7.ReplaySubject) self).e;
        i1 = 0;
        o1 = null;
        ((api.d7.ReplaySubject$b) o0).compareAndSet(o1, arg1);
        arg1 = ((api.d7.ReplaySubject) self).i;
        o0 = api.d7.ReplaySubject.l;
        arg1 = ((api.java.util.concurrent.atomic.AtomicReference) arg1).getAndSet(o0);
        arg1 = bridge.Runtime.cast(arg1, api.d7.ReplaySubject$c[].class);
        return arg1;
    }

    /** onError(Ljava/lang/Throwable;)V */
    public static void onError(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "onError called with a null Throwable.";
                    api.Z6.ExceptionHelper.b(arg1, o0);
                    i0 = ((api.d7.ReplaySubject) self).j;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    api.b7.RxJavaPlugins.k(arg1);
                    return;
                case 2:
                    i0 = 1;
                    ((api.d7.ReplaySubject) self).j = i0;
                    arg1 = api.Z6.NotificationLite.error(arg1);
                    o0 = ((api.d7.ReplaySubject) self).e;
                    ((api.d7.ReplaySubject$b) o0).a(arg1);
                    arg1 = ((api.d7.ReplaySubject) self).o(arg1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i1) { block = 5; continue; }
                case 4:
                    o3 = ((Object[]) arg1)[i2];
                    ((api.d7.ReplaySubject$b) o0).b(o3);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }
}
