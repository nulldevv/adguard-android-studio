package lowered.B7;

/** KClasses.kt (B7.d) */
public final class KClasses {

    /** a(Lkotlin/reflect/KClass;)Lkotlin/reflect/KClass; */
    public static Object getCompanionObject(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.kotlin.reflect.KClass) arg1).getNestedClasses();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.kotlin.reflect.KClass.class);
                    o2 = "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.D7.KClassImpl.class);
                    o1 = ((api.D7.KClassImpl) o1).V();
                    i1 = ((api.J7.ClassDescriptor) o1).w();
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.kotlin.reflect.KClass.class);
                    return o0;
            }
        }
    }

    /** b(Lkotlin/reflect/KClass;)Ljava/util/Collection; */
    public static Object getDeclaredFunctions(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.D7.KClassImpl.class);
                    arg1 = ((api.D7.KClassImpl) arg1).getData();
                    arg1 = ((api.e7.Lazy$g) arg1).getValue();
                    arg1 = bridge.Runtime.cast(arg1, api.D7.KClassImpl$a.class);
                    arg1 = ((api.D7.KClassImpl$a) arg1).getDeclaredMembers();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    i2 = (o1 instanceof api.A7.KFunction ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** c(Lkotlin/reflect/KClass;)Ljava/util/Collection; */
    public static Object getDeclaredMemberProperties(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.D7.KClassImpl.class);
                    arg1 = ((api.D7.KClassImpl) arg1).getData();
                    arg1 = ((api.e7.Lazy$g) arg1).getValue();
                    arg1 = bridge.Runtime.cast(arg1, api.D7.KClassImpl$a.class);
                    arg1 = ((api.D7.KClassImpl$a) arg1).getDeclaredNonStaticMembers();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.D7.KCallableImpl.class);
                    i3 = api.B7.KClasses.isNotExtension(o2);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    i2 = (o2 instanceof api.A7.KProperty$m ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 4:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** d(Lkotlin/reflect/KClass;)Ljava/util/Collection; */
    public static Object getFunctions(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.kotlin.reflect.KClass) arg1).getMembers();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    i2 = (o1 instanceof api.A7.KFunction ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** e(Lkotlin/reflect/KClass;)Ljava/util/Collection; */
    public static Object getMemberProperties(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.D7.KClassImpl.class);
                    arg1 = ((api.D7.KClassImpl) arg1).getData();
                    arg1 = ((api.e7.Lazy$g) arg1).getValue();
                    arg1 = bridge.Runtime.cast(arg1, api.D7.KClassImpl$a.class);
                    arg1 = ((api.D7.KClassImpl$a) arg1).getAllNonStaticMembers();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.D7.KCallableImpl.class);
                    i3 = api.B7.KClasses.isNotExtension(o2);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    i2 = (o2 instanceof api.A7.KProperty$m ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 4:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** f(Lkotlin/reflect/KClass;)LA7/f; */
    public static Object getPrimaryConstructor(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.D7.KClassImpl.class);
                    arg1 = ((api.D7.KClassImpl) arg1).getConstructors();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.A7.KFunction.class);
                    o2 = "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KFunctionImpl";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.D7.KFunctionImpl.class);
                    o1 = ((api.D7.KFunctionImpl) o1).T();
                    o2 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ConstructorDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.J7.ConstructorDescriptor.class);
                    i1 = ((api.J7.ConstructorDescriptor) o1).y();
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.A7.KFunction.class);
                    return o0;
            }
        }
    }

    /** g(LD7/j;)Z */
    public static int isExtension(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.D7.KCallableImpl) arg1).F();
                    arg1 = ((api.J7.CallableDescriptor) arg1).e0();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** h(LD7/j;)Z */
    public static int isNotExtension(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.B7.KClasses.isExtension(arg1);
        iA0 = iA0 ^ 1;
        return iA0;
    }
}
