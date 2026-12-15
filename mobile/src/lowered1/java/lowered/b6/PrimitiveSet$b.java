package lowered.b6;

/** PrimitiveSet.java (b6.v$b) */
public final class PrimitiveSet$b {
    /** Ljava/lang/Class; */
    public Object a;
    /** Ljava/util/concurrent/ConcurrentMap; */
    public Object b;
    /** Lb6/v$c; */
    public Object c;
    /** Lm6/a; */
    public Object d;

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
        ((api.b6.PrimitiveSet$b) self).b = o0;
        ((api.b6.PrimitiveSet$b) self).a = arg1;
        arg1 = api.m6.MonitoringAnnotations.b;
        ((api.b6.PrimitiveSet$b) self).d = arg1;
        return;
    }

    /** <init>(Ljava/lang/Class;Lb6/v$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.b6.PrimitiveSet$b) self).$init(arg1);
        return;
    }

    /** a(Ljava/lang/Object;Ljava/lang/Object;Lo6/I$c;)Lb6/v$b; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.b6.PrimitiveSet$b) self).c(arg1, arg2, arg3, i0);
        return arg1;
    }

    /** b(Ljava/lang/Object;Ljava/lang/Object;Lo6/I$c;)Lb6/v$b; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        i0 = 1;
        arg1 = ((api.b6.PrimitiveSet$b) self).c(arg1, arg2, arg3, i0);
        return arg1;
    }

    /** c(Ljava/lang/Object;Ljava/lang/Object;Lo6/I$c;Z)Lb6/v$b; */
    public static Object c(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b6.PrimitiveSet$b) self).b;
                    if (o0 == null) { block = 12; continue; }
                case 1:
                    if (arg1 != null) { block = 5; continue; }
                case 2:
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "at least one of the `fullPrimitive` or `primitive` must be set";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    o0 = ((api.o6.Keyset$c) arg3).d0();
                    o1 = api.o6.KeyStatusType.ENABLED;
                    if (o0 != o1) { block = 11; continue; }
                case 6:
                    o0 = ((api.b6.PrimitiveSet$b) self).b;
                    arg1 = api.b6.PrimitiveSet.a(arg1, arg2, arg3, o0);
                    if (arg4 == 0) { block = 10; continue; }
                case 7:
                    arg2 = ((api.b6.PrimitiveSet$b) self).c;
                    if (arg2 != null) { block = 9; continue; }
                case 8:
                    ((api.b6.PrimitiveSet$b) self).c = arg1;
                    block = 10; continue;
                case 9:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "you cannot set two primary primitives";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 10:
                    return self;
                case 11:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "only ENABLED key is allowed";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 12:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "addPrimitive cannot be called after build";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d()Lb6/v; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.b6.PrimitiveSet$b) self).b;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o6 = api.b6.PrimitiveSet.$allocate();
                    o2 = ((api.b6.PrimitiveSet$b) self).c;
                    o3 = ((api.b6.PrimitiveSet$b) self).d;
                    o4 = ((api.b6.PrimitiveSet$b) self).a;
                    i5 = 0;
                    o5 = null;
                    o0 = o6;
                    ((api.b6.PrimitiveSet) o0).$init(o1, o2, o3, o4, o5);
                    i0 = 0;
                    o0 = null;
                    ((api.b6.PrimitiveSet$b) self).b = o0;
                    return o6;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "build cannot be called twice";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** e(Lm6/a;)Lb6/v$b; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b6.PrimitiveSet$b) self).b;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.b6.PrimitiveSet$b) self).d = arg1;
                    return self;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "setAnnotations cannot be called after build";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
