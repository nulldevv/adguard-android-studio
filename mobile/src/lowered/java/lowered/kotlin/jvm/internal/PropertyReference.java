package lowered.kotlin.jvm.internal;

/** PropertyReference.java (kotlin.jvm.internal.C) */
public final class PropertyReference {
    public boolean syntheticJavaProperty;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.kotlin.jvm.internal.CallableReference) self).$init();
        i0 = 0;
        o0 = null;
        ((api.kotlin.jvm.internal.PropertyReference) self).syntheticJavaProperty = i0;
        return;
    }

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.kotlin.jvm.internal.CallableReference) self).$init(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.PropertyReference) self).syntheticJavaProperty = iA1;
        return;
    }

    /** <init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i8 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg5 & 1;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != i2) { block = 2; continue; }
                case 1:
                    i8 = i2;
                    block = 3; continue;
                case 2:
                    i8 = i1;
                case 3:
                    o3 = self;
                    o4 = arg1;
                    o5 = arg2;
                    o6 = arg3;
                    o7 = arg4;
                    ((api.kotlin.jvm.internal.CallableReference) o3).$init(o4, o5, o6, o7, i8);
                    iA1 = 2;
                    iA2 = arg5 & 2;
                    if (iA2 != iA1) { block = 5; continue; }
                case 4:
                    i1 = i2;
                case 5:
                    ((api.kotlin.jvm.internal.PropertyReference) self).syntheticJavaProperty = i1;
                    return;
            }
        }
    }

    /** compute()LA7/c; */
    public static Object compute(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.kotlin.jvm.internal.PropertyReference) self).syntheticJavaProperty;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = ((api.kotlin.jvm.internal.CallableReference) self).$parent$compute();
                case 3:
                    return o0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.kotlin.jvm.internal.PropertyReference ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 10; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.kotlin.jvm.internal.PropertyReference.class);
                    o1 = ((api.kotlin.jvm.internal.CallableReference) self).getOwner();
                    o3 = ((api.kotlin.jvm.internal.CallableReference) arg1).getOwner();
                    i1 = ((api.java.lang.Object) o1).$equals(o3);
                    if (i1 == 0) { block = 8; continue; }
                case 4:
                    o1 = ((api.kotlin.jvm.internal.CallableReference) self).getName();
                    o3 = ((api.kotlin.jvm.internal.CallableReference) arg1).getName();
                    i1 = ((api.java.lang.String) o1).$equals(o3);
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    o1 = ((api.kotlin.jvm.internal.CallableReference) self).getSignature();
                    o3 = ((api.kotlin.jvm.internal.CallableReference) arg1).getSignature();
                    i1 = ((api.java.lang.String) o1).$equals(o3);
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = ((api.kotlin.jvm.internal.CallableReference) self).getBoundReceiver();
                    arg1 = ((api.kotlin.jvm.internal.CallableReference) arg1).getBoundReceiver();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, arg1);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = i2;
                case 9:
                    return i0;
                case 10:
                    i0 = (arg1 instanceof api.A7.KProperty$k ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.kotlin.jvm.internal.PropertyReference) self).compute();
                    iA1 = ((api.java.lang.Object) arg1).$equals(o0);
                    return iA1;
                case 12:
                    return i2;
            }
        }
    }

    /** getReflected()LA7/c; */
    public static Object getReflected(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.PropertyReference) self).getReflected();
        return o0;
    }

    /** getReflected()LA7/k; */
    public static Object getReflected$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.kotlin.jvm.internal.PropertyReference) self).syntheticJavaProperty;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.kotlin.jvm.internal.CallableReference) self).$parent$getReflected();
                    o0 = bridge.Runtime.cast(o0, api.A7.KProperty$k.class);
                    return o0;
                case 2:
                    o0 = api.java.lang.UnsupportedOperationException.$allocate();
                    o1 = "Kotlin reflection is not yet supported for synthetic Java properties";
                    ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.kotlin.jvm.internal.CallableReference) self).getOwner();
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.kotlin.jvm.internal.CallableReference) self).getName();
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.kotlin.jvm.internal.CallableReference) self).getSignature();
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** isConst()Z */
    public static int isConst(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlin.jvm.internal.PropertyReference) self).getReflected();
        i0 = ((api.A7.KProperty$k) o0).isConst();
        return i0;
    }

    /** isLateinit()Z */
    public static int isLateinit(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlin.jvm.internal.PropertyReference) self).getReflected();
        i0 = ((api.A7.KProperty$k) o0).isLateinit();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlin.jvm.internal.PropertyReference) self).compute();
                    if (o0 == self) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.Object) o0).$toString();
                    return o0;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "property ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.kotlin.jvm.internal.CallableReference) self).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " (Kotlin reflection is not available)";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
