package lowered.kotlin.jvm.internal;

/** CallableReference.java (kotlin.jvm.internal.d) */
public abstract class CallableReference {
    /** Ljava/lang/Object; */
    public static Object NO_RECEIVER;
    public boolean isTopLevel;
    public String name;
    /** Ljava/lang/Class; */
    public Object owner;
    /** Ljava/lang/Object; */
    public Object receiver;
    /** LA7/c; */
    public transient Object reflected;
    public String signature;

    /** computeReflected()LA7/c; */
    public abstract Object computeReflected();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.CallableReference$a.a();
        api.kotlin.jvm.internal.CallableReference.NO_RECEIVER = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.CallableReference.NO_RECEIVER;
        ((api.kotlin.jvm.internal.CallableReference) self).$init(o0);
        return;
    }

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        o1 = arg1;
        ((api.kotlin.jvm.internal.CallableReference) o0).$init(o1, o2, o3, o4, i5);
        return;
    }

    /** <init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;Z)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.kotlin.jvm.internal.CallableReference) self).receiver = arg1;
        ((api.kotlin.jvm.internal.CallableReference) self).owner = arg2;
        ((api.kotlin.jvm.internal.CallableReference) self).name = arg3;
        ((api.kotlin.jvm.internal.CallableReference) self).signature = arg4;
        ((api.kotlin.jvm.internal.CallableReference) self).isTopLevel = arg5;
        return;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.CallableReference) self).getReflected();
        arg1 = ((api.A7.KCallable) o0).call(arg1);
        return arg1;
    }

    /** callBy(Ljava/util/Map;)Ljava/lang/Object; */
    public static Object callBy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.CallableReference) self).getReflected();
        arg1 = ((api.A7.KCallable) o0).callBy(arg1);
        return arg1;
    }

    /** compute()LA7/c; */
    public static Object compute(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlin.jvm.internal.CallableReference) self).reflected;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.kotlin.jvm.internal.CallableReference) self).computeReflected();
                    ((api.kotlin.jvm.internal.CallableReference) self).reflected = o0;
                case 2:
                    return o0;
            }
        }
    }

    /** getAnnotations()Ljava/util/List; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.CallableReference) self).getReflected();
        o0 = ((api.A7.KAnnotatedElement) o0).getAnnotations();
        return o0;
    }

    /** getBoundReceiver()Ljava/lang/Object; */
    public static Object getBoundReceiver(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.CallableReference) self).receiver;
        return o0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.CallableReference) self).name;
        return o0;
    }

    /** getOwner()LA7/e; */
    public static Object getOwner(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlin.jvm.internal.CallableReference) self).owner;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 2:
                    i1 = ((api.kotlin.jvm.internal.CallableReference) self).isTopLevel;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.kotlin.jvm.internal.Reflection.c(o0);
                    block = 5; continue;
                case 4:
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                case 5:
                    return o0;
            }
        }
    }

    /** getParameters()Ljava/util/List; */
    public static Object getParameters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.CallableReference) self).getReflected();
        o0 = ((api.A7.KCallable) o0).getParameters();
        return o0;
    }

    /** getReflected()LA7/c; */
    public static Object getReflected(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlin.jvm.internal.CallableReference) self).compute();
                    if (o0 == self) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.s7.KotlinReflectionNotSupportedError.$allocate();
                    ((api.s7.KotlinReflectionNotSupportedError) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** getReturnType()LA7/n; */
    public static Object getReturnType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.CallableReference) self).getReflected();
        o0 = ((api.A7.KCallable) o0).getReturnType();
        return o0;
    }

    /** getSignature()Ljava/lang/String; */
    public static Object getSignature(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.CallableReference) self).signature;
        return o0;
    }

    /** getTypeParameters()Ljava/util/List; */
    public static Object getTypeParameters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.CallableReference) self).getReflected();
        o0 = ((api.A7.KCallable) o0).getTypeParameters();
        return o0;
    }

    /** getVisibility()LA7/r; */
    public static Object getVisibility(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.CallableReference) self).getReflected();
        o0 = ((api.A7.KCallable) o0).getVisibility();
        return o0;
    }

    /** isAbstract()Z */
    public static int isAbstract(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlin.jvm.internal.CallableReference) self).getReflected();
        i0 = ((api.A7.KCallable) o0).isAbstract();
        return i0;
    }

    /** isFinal()Z */
    public static int isFinal(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlin.jvm.internal.CallableReference) self).getReflected();
        i0 = ((api.A7.KCallable) o0).isFinal();
        return i0;
    }

    /** isOpen()Z */
    public static int isOpen(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlin.jvm.internal.CallableReference) self).getReflected();
        i0 = ((api.A7.KCallable) o0).isOpen();
        return i0;
    }

    /** isSuspend()Z */
    public static int isSuspend(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlin.jvm.internal.CallableReference) self).getReflected();
        i0 = ((api.A7.KCallable) o0).isSuspend();
        return i0;
    }
}
