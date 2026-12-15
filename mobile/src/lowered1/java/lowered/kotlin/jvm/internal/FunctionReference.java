package lowered.kotlin.jvm.internal;

/** FunctionReference.java (kotlin.jvm.internal.m) */
public final class FunctionReference {
    public int arity;
    public int flags;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o2 = api.kotlin.jvm.internal.CallableReference.NO_RECEIVER;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = self;
        i1 = arg1;
        ((api.kotlin.jvm.internal.FunctionReference) o0).$init(i1, o2, o3, o4, o5, i6);
        return;
    }

    /** <init>(ILjava/lang/Object;)V */
    public static void initialize$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = self;
        i1 = arg1;
        o2 = arg2;
        ((api.kotlin.jvm.internal.FunctionReference) o0).$init(i1, o2, o3, o4, o5, i6);
        return;
    }

    /** <init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V */
    public static void initialize$3(Object self, int arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg6 & 1;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i7 = i1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i7 = i0;
                case 3:
                    o2 = self;
                    o3 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    o6 = arg5;
                    ((api.kotlin.jvm.internal.CallableReference) o2).$init(o3, o4, o5, o6, i7);
                    ((api.kotlin.jvm.internal.FunctionReference) self).arity = arg1;
                    arg1 = arg6 >> 1;
                    ((api.kotlin.jvm.internal.FunctionReference) self).flags = arg1;
                    return;
            }
        }
    }

    /** computeReflected()LA7/c; */
    public static Object computeReflected(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.Reflection.a(self);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.kotlin.jvm.internal.FunctionReference ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 12; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.kotlin.jvm.internal.FunctionReference.class);
                    o1 = ((api.kotlin.jvm.internal.CallableReference) self).getName();
                    o3 = ((api.kotlin.jvm.internal.CallableReference) arg1).getName();
                    i1 = ((api.java.lang.String) o1).$equals(o3);
                    if (i1 == 0) { block = 10; continue; }
                case 4:
                    o1 = ((api.kotlin.jvm.internal.CallableReference) self).getSignature();
                    o3 = ((api.kotlin.jvm.internal.CallableReference) arg1).getSignature();
                    i1 = ((api.java.lang.String) o1).$equals(o3);
                    if (i1 == 0) { block = 10; continue; }
                case 5:
                    i1 = ((api.kotlin.jvm.internal.FunctionReference) self).flags;
                    i3 = ((api.kotlin.jvm.internal.FunctionReference) arg1).flags;
                    if (i1 != i3) { block = 10; continue; }
                case 6:
                    i1 = ((api.kotlin.jvm.internal.FunctionReference) self).arity;
                    i3 = ((api.kotlin.jvm.internal.FunctionReference) arg1).arity;
                    if (i1 != i3) { block = 10; continue; }
                case 7:
                    o1 = ((api.kotlin.jvm.internal.CallableReference) self).getBoundReceiver();
                    o3 = ((api.kotlin.jvm.internal.CallableReference) arg1).getBoundReceiver();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 == 0) { block = 10; continue; }
                case 8:
                    o1 = ((api.kotlin.jvm.internal.CallableReference) self).getOwner();
                    arg1 = ((api.kotlin.jvm.internal.CallableReference) arg1).getOwner();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, arg1);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i0 = i2;
                case 11:
                    return i0;
                case 12:
                    i0 = (arg1 instanceof api.A7.KFunction ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o0 = ((api.kotlin.jvm.internal.CallableReference) self).compute();
                    iA1 = ((api.java.lang.Object) arg1).$equals(o0);
                    return iA1;
                case 14:
                    return i2;
            }
        }
    }

    /** getArity()I */
    public static int getArity(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.kotlin.jvm.internal.FunctionReference) self).arity;
        return i0;
    }

    /** getReflected()LA7/c; */
    public static Object getReflected(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.FunctionReference) self).getReflected();
        return o0;
    }

    /** getReflected()LA7/f; */
    public static Object getReflected$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.CallableReference) self).$parent$getReflected();
        o0 = bridge.Runtime.cast(o0, api.A7.KFunction.class);
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlin.jvm.internal.CallableReference) self).getOwner();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.kotlin.jvm.internal.CallableReference) self).getOwner();
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                case 3:
                    o1 = ((api.kotlin.jvm.internal.CallableReference) self).getName();
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.kotlin.jvm.internal.CallableReference) self).getSignature();
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** isExternal()Z */
    public static int isExternal(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlin.jvm.internal.FunctionReference) self).getReflected();
        i0 = ((api.A7.KFunction) o0).isExternal();
        return i0;
    }

    /** isInfix()Z */
    public static int isInfix(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlin.jvm.internal.FunctionReference) self).getReflected();
        i0 = ((api.A7.KFunction) o0).isInfix();
        return i0;
    }

    /** isInline()Z */
    public static int isInline(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlin.jvm.internal.FunctionReference) self).getReflected();
        i0 = ((api.A7.KFunction) o0).isInline();
        return i0;
    }

    /** isOperator()Z */
    public static int isOperator(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlin.jvm.internal.FunctionReference) self).getReflected();
        i0 = ((api.A7.KFunction) o0).isOperator();
        return i0;
    }

    /** isSuspend()Z */
    public static int isSuspend(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlin.jvm.internal.FunctionReference) self).getReflected();
        i0 = ((api.A7.KFunction) o0).isSuspend();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlin.jvm.internal.CallableReference) self).compute();
                    if (o0 == self) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.Object) o0).$toString();
                    return o0;
                case 2:
                    o0 = "<init>";
                    o1 = ((api.kotlin.jvm.internal.CallableReference) self).getName();
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = "constructor (Kotlin reflection is not available)";
                    block = 5; continue;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "function ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.kotlin.jvm.internal.CallableReference) self).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " (Kotlin reflection is not available)";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                case 5:
                    return o0;
            }
        }
    }
}
