package lowered.d7;

/** PublishSubject.java (d7.a) */
public final class PublishSubject {
    /** [Ld7/a$a; */
    public static Object[] j;
    /** [Ld7/a$a; */
    public static Object[] k;
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public Object e;
    /** Ljava/lang/Throwable; */
    public Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = new api.d7.PublishSubject$a[i0];
        api.d7.PublishSubject.j = o1;
        o0 = new api.d7.PublishSubject$a[i0];
        api.d7.PublishSubject.k = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.d7.Subject) self).$init();
        o0 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
        o1 = api.d7.PublishSubject.k;
        ((api.java.util.concurrent.atomic.AtomicReference) o0).$init(o1);
        ((api.d7.PublishSubject) self).e = o0;
        return;
    }

    /** l()Ld7/a; */
    public static Object l() throws Throwable {
        Object o0 = null;
        o0 = api.d7.PublishSubject.$allocate();
        ((api.d7.PublishSubject) o0).$init();
        return o0;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d7.PublishSubject) self).e;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
                    o1 = api.d7.PublishSubject.j;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.d7.PublishSubject) self).e;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).getAndSet(o1);
                    o0 = bridge.Runtime.cast(o0, api.d7.PublishSubject$a[].class);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i1) { block = 5; continue; }
                case 4:
                    o3 = ((Object[]) o0)[i2];
                    ((api.d7.PublishSubject$a) o3).b();
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** b(LQ6/b;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d7.PublishSubject) self).e;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
                    o1 = api.d7.PublishSubject.j;
                    if (o0 != o1) { block = 2; continue; }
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
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "onNext called with a null value.";
                    api.Z6.ExceptionHelper.b(arg1, o0);
                    o0 = ((api.d7.PublishSubject) self).e;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.d7.PublishSubject$a[].class);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    ((api.d7.PublishSubject$a) o3).f(arg1);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** j(LP6/f;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d7.PublishSubject$a.$allocate();
                    ((api.d7.PublishSubject$a) o0).$init(arg1, self);
                    ((api.P6.Observer) arg1).b(o0);
                    i1 = ((api.d7.PublishSubject) self).k(o0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.d7.PublishSubject$a) o0).a();
                    if (iA1 == 0) { block = 6; continue; }
                case 2:
                    ((api.d7.PublishSubject) self).m(o0);
                    block = 6; continue;
                case 3:
                    o0 = ((api.d7.PublishSubject) self).i;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.P6.Observer) arg1).onError(o0);
                    block = 6; continue;
                case 5:
                    ((api.P6.Observer) arg1).a();
                case 6:
                    return;
            }
        }
    }

    /** k(Ld7/a$a;)Z */
    public static int k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d7.PublishSubject) self).e;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.d7.PublishSubject$a[].class);
                    o1 = api.d7.PublishSubject.j;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i3 = i1 + 1;
                    o3 = new api.d7.PublishSubject$a[i3];
                    api.java.lang.System.arraycopy(o0, i2, o3, i2, i1);
                    ((Object[]) o3)[i1] = arg1;
                    o1 = ((api.d7.PublishSubject) self).e;
                    i0 = api.androidx.lifecycle.e.a(o1, o0, o3);
                    if (i0 == 0) { block = 0; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** m(Ld7/a$a;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d7.PublishSubject) self).e;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.d7.PublishSubject$a[].class);
                    o1 = api.d7.PublishSubject.j;
                    if (o0 == o1) { block = 15; continue; }
                case 1:
                    o1 = api.d7.PublishSubject.k;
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
                    o1 = api.d7.PublishSubject.k;
                    block = 14; continue;
                case 13:
                    i5 = i1 + -1;
                    o5 = new api.d7.PublishSubject$a[i5];
                    api.java.lang.System.arraycopy(o0, i2, o5, i2, i3);
                    i2 = i3 + 1;
                    i1 = i1 - i3;
                    i1 = i1 - i4;
                    api.java.lang.System.arraycopy(o0, i2, o5, i3, i1);
                    o1 = o5;
                case 14:
                    o2 = ((api.d7.PublishSubject) self).e;
                    i0 = api.androidx.lifecycle.e.a(o2, o0, o1);
                    if (i0 == 0) { block = 0; continue; }
                case 15:
                    return;
            }
        }
    }

    /** onError(Ljava/lang/Throwable;)V */
    public static void onError(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "onError called with a null Throwable.";
                    api.Z6.ExceptionHelper.b(arg1, o0);
                    o0 = ((api.d7.PublishSubject) self).e;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).get();
                    o1 = api.d7.PublishSubject.j;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    api.b7.RxJavaPlugins.k(arg1);
                    return;
                case 2:
                    ((api.d7.PublishSubject) self).i = arg1;
                    o0 = ((api.d7.PublishSubject) self).e;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) o0).getAndSet(o1);
                    o0 = bridge.Runtime.cast(o0, api.d7.PublishSubject$a[].class);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i1) { block = 5; continue; }
                case 4:
                    o3 = ((Object[]) o0)[i2];
                    ((api.d7.PublishSubject$a) o3).c(arg1);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }
}
