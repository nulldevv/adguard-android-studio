package lowered.e7;

/** LazyJVM.kt (e7.r) */
public final class LazyJVM$r {
    /** Lt7/a; */
    public Object initializer;
    /** Ljava/lang/Object; */
    public volatile Object i;
    /** Ljava/lang/Object; */
    public Object lock;

    /** <init>(Lt7/a;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object initializer, Object lock) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "initializer";
                    api.kotlin.jvm.internal.Intrinsics.g(initializer, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.e7.LazyJVM$r) self).initializer = initializer;
                    initializer = api.e7.Lazy$A.a;
                    ((api.e7.LazyJVM$r) self)._value = initializer;
                    if (lock != null) { block = 2; continue; }
                case 1:
                    lock = self;
                case 2:
                    ((api.e7.LazyJVM$r) self).lock = lock;
                    return;
            }
        }
    }

    /** <init>(Lt7/a;Ljava/lang/Object;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    ((api.e7.LazyJVM$r) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** getValue()Ljava/lang/Object; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.LazyJVM$r) self)._value;
                    o1 = api.e7.Lazy$A.a;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.e7.LazyJVM$r) self).lock;
                    bridge.Runtime.lock(o0);
                case 3:
                    try {
                        o2 = ((api.e7.LazyJVM$r) self)._value;
                        if (o2 == o1) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.e7.LazyJVM$r) self).initializer;
                        api.kotlin.jvm.internal.Intrinsics.d(o1);
                        o2 = ((api.t7.Functions$a) o1).invoke();
                        ((api.e7.LazyJVM$r) self)._value = o2;
                        i1 = 0;
                        o1 = null;
                        ((api.e7.LazyJVM$r) self).initializer = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    return o2;
                case 7:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** isInitialized()Z */
    public static int isInitialized(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.LazyJVM$r) self)._value;
                    o1 = api.e7.Lazy$A.a;
                    if (o0 == o1) { block = 2; continue; }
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

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.e7.LazyJVM$r) self).isInitialized();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.e7.LazyJVM$r) self).getValue();
                    o0 = api.java.lang.String.valueOf(o0);
                    block = 3; continue;
                case 2:
                    o0 = "Lazy value not initialized yet.";
                case 3:
                    return o0;
            }
        }
    }
}
