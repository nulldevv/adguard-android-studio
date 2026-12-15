package lowered.T6;

/** EmptyDisposable.java (T6.b) */
public final class EmptyDisposable {
    /** [LT6/b; */
    public static Object[] $VALUES;
    /** LT6/b; */
    public static Object INSTANCE;
    /** LT6/b; */
    public static Object NEVER;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        o0 = api.T6.EmptyDisposable.$allocate();
        o1 = "INSTANCE";
        i2 = 0;
        o2 = null;
        ((api.T6.EmptyDisposable) o0).$init(o1, i2);
        api.T6.EmptyDisposable.INSTANCE = o0;
        o1 = api.T6.EmptyDisposable.$allocate();
        o2 = "NEVER";
        i3 = 1;
        ((api.T6.EmptyDisposable) o1).$init(o2, i3);
        api.T6.EmptyDisposable.NEVER = o1;
        o0 = new api.T6.EmptyDisposable[] {(api.T6.EmptyDisposable) o0, (api.T6.EmptyDisposable) o1};
        api.T6.EmptyDisposable.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** complete(LP6/a;)V */
    public static void complete(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.T6.EmptyDisposable.INSTANCE;
        ((api.P6.CompletableObserver) arg1).b(o0);
        ((api.P6.CompletableObserver) arg1).a();
        return;
    }

    /** complete(LP6/c;)V */
    public static void complete$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.T6.EmptyDisposable.INSTANCE;
        ((api.P6.MaybeObserver) arg1).b(o0);
        ((api.P6.MaybeObserver) arg1).a();
        return;
    }

    /** complete(LP6/f;)V */
    public static void complete$3(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.T6.EmptyDisposable.INSTANCE;
        ((api.P6.Observer) arg1).b(o0);
        ((api.P6.Observer) arg1).a();
        return;
    }

    /** error(Ljava/lang/Throwable;LP6/a;)V */
    public static void error(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.T6.EmptyDisposable.INSTANCE;
        ((api.P6.CompletableObserver) arg2).b(o0);
        ((api.P6.CompletableObserver) arg2).onError(arg1);
        return;
    }

    /** error(Ljava/lang/Throwable;LP6/c;)V */
    public static void error$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.T6.EmptyDisposable.INSTANCE;
        ((api.P6.MaybeObserver) arg2).b(o0);
        ((api.P6.MaybeObserver) arg2).onError(arg1);
        return;
    }

    /** error(Ljava/lang/Throwable;LP6/f;)V */
    public static void error$3(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.T6.EmptyDisposable.INSTANCE;
        ((api.P6.Observer) arg2).b(o0);
        ((api.P6.Observer) arg2).onError(arg1);
        return;
    }

    /** error(Ljava/lang/Throwable;LP6/h;)V */
    public static void error$4(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.T6.EmptyDisposable.INSTANCE;
        ((api.P6.SingleObserver) arg2).b(o0);
        ((api.P6.SingleObserver) arg2).onError(arg1);
        return;
    }

    /** valueOf(Ljava/lang/String;)LT6/b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.T6.EmptyDisposable.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.T6.EmptyDisposable.class);
        return arg1;
    }

    /** values()[LT6/b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.T6.EmptyDisposable.$VALUES;
        o0 = ((api.arrays.api_T6_b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.T6.EmptyDisposable[].class);
        return o0;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        return;
    }

    /** dispose()V */
    public static void dispose(Object self) throws Throwable {
        return;
    }

    /** isDisposed()Z */
    public static int isDisposed(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T6.EmptyDisposable.INSTANCE;
                    if (self != o0) { block = 2; continue; }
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

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** offer(Ljava/lang/Object;)Z */
    public static int offer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Should not be called!";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** offer(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int offer$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        arg2 = "Should not be called!";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
        throw (Throwable) arg1;
    }

    /** poll()Ljava/lang/Object; */
    public static Object poll(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** requestFusion(I)I */
    public static int requestFusion(Object self, int arg1) throws Throwable {
        arg1 = arg1 & 2;
        return arg1;
    }
}
