package lowered.i7;

/** typeEnhancement.kt (i7.b) */
public final class b {
    /** Li7/b; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.i7.b.$allocate();
        ((api.i7.b) o0).$init();
        api.i7.b.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ljava/util/Map; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.i7.b) self).b();
        i0 = 0;
        o0 = null;
        throw (Throwable) o0;
    }

    /** b()Ljava/lang/Void; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.IllegalStateException.$allocate();
        o1 = "No methods should be called on this descriptor. Only its presence matters";
        o1 = ((api.java.lang.Object) o1).$toString();
        ((api.java.lang.IllegalStateException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** d()Lq7/c; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.S6.AnnotationDescriptor$a.a(self);
        return o0;
    }

    /** getSource()LR6/b0; */
    public static Object getSource(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.i7.b) self).b();
        i0 = 0;
        o0 = null;
        throw (Throwable) o0;
    }

    /** getType()LI7/G; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.i7.b) self).b();
        i0 = 0;
        o0 = null;
        throw (Throwable) o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "[EnhancedType]";
        return o0;
    }
}
