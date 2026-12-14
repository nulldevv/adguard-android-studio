package lowered.J6;

/** J6.d */
public final class d {

    /** a(Lkotlin/reflect/KClass;)Lkotlin/reflect/KClass; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = ((api.kotlin.reflect.KClass) arg1).d();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.kotlin.reflect.KClass.class);
                    o2 = "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>";
                    api.kotlin.jvm.internal.p.d(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.L6.k.class);
                    o1 = ((api.L6.k) o1).V();
                    i1 = ((api.R6.e) o1).v();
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
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.L6.k.class);
                    arg1 = ((api.L6.k) arg1).U();
                    arg1 = ((api.m6.g) arg1).getValue();
                    arg1 = bridge.Runtime.cast(arg1, api.L6.k$a.class);
                    arg1 = ((api.L6.k$a) arg1).k();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    i2 = (o1 instanceof api.I6.f ? 1 : 0);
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
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.L6.k.class);
                    arg1 = ((api.L6.k) arg1).U();
                    arg1 = ((api.m6.g) arg1).getValue();
                    arg1 = bridge.Runtime.cast(arg1, api.L6.k$a.class);
                    arg1 = ((api.L6.k$a) arg1).l();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.L6.j.class);
                    i3 = api.J6.d.h(o2);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    i2 = (o2 instanceof api.I6.m ? 1 : 0);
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
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = ((api.kotlin.reflect.KClass) arg1).a();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    i2 = (o1 instanceof api.I6.f ? 1 : 0);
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
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.L6.k.class);
                    arg1 = ((api.L6.k) arg1).U();
                    arg1 = ((api.m6.g) arg1).getValue();
                    arg1 = bridge.Runtime.cast(arg1, api.L6.k$a.class);
                    arg1 = ((api.L6.k$a) arg1).h();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.L6.j.class);
                    i3 = api.J6.d.h(o2);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    i2 = (o2 instanceof api.I6.m ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 4:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** f(Lkotlin/reflect/KClass;)LI6/f; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.L6.k.class);
                    arg1 = ((api.L6.k) arg1).g();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.I6.f.class);
                    o2 = "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KFunctionImpl";
                    api.kotlin.jvm.internal.p.d(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.L6.o.class);
                    o1 = ((api.L6.o) o1).T();
                    o2 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ConstructorDescriptor";
                    api.kotlin.jvm.internal.p.d(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.R6.l.class);
                    i1 = ((api.R6.l) o1).x();
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.I6.f.class);
                    return o0;
            }
        }
    }

    /** g(LL6/j;)Z */
    public static int g(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.L6.j) arg1).F();
                    arg1 = ((api.R6.a) arg1).h0();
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

    /** h(LL6/j;)Z */
    public static int h(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.J6.d.g(arg1);
        iA0 = iA0 ^ 1;
        return iA0;
    }
}
