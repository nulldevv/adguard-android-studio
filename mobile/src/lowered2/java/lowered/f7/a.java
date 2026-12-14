package lowered.f7;

/** f7.a */
public abstract class a {

    /** a()I */
    public abstract int a();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** addAll(Ljava/util/Collection;)Z */
    public static int addAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Collection) self).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    o0 = ((api.java.lang.Iterable) self).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    i2 = api.kotlin.jvm.internal.p.b(o2, arg1);
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    i1 = 1;
                case 6:
                    return i1;
            }
        }
    }

    /** containsAll(Ljava/util/Collection;)Z */
    public static int containsAll(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "elements";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    i0 = ((api.f7.a) self).contains(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    return i1;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.f7.a) self).size();
                    if (i0 != 0) { block = 2; continue; }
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

    /** remove(Ljava/lang/Object;)Z */
    public static int remove(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** removeAll(Ljava/util/Collection;)Z */
    public static int removeAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** retainAll(Ljava/util/Collection;)Z */
    public static int retainAll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.f7.a) self).a();
        return i0;
    }

    /** toArray()[Ljava/lang/Object; */
    public static Object toArray(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.g.a(self);
        return o0;
    }

    /** toArray([Ljava/lang/Object;)[Ljava/lang/Object; */
    public static Object toArray$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "array";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = api.kotlin.jvm.internal.g.b(self, arg1);
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        o6 = api.f7.a$a.$allocate();
        ((api.f7.a$a) o6).$init(self);
        i7 = 24;
        i8 = 0;
        o8 = null;
        o1 = ", ";
        o2 = "[";
        o3 = "]";
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o0 = self;
        o0 = api.f7.q.u0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
        return o0;
    }
}
