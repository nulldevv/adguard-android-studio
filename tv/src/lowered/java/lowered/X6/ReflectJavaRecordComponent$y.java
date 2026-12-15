package lowered.X6;

/** ReflectJavaRecordComponent.kt (X6.y) */
public final class ReflectJavaRecordComponent$y {
    /** Ljava/lang/Object; */
    public Object a;

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "recordComponent";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.X6.ReflectJavaMember$t) self).$init();
        ((api.X6.ReflectJavaRecordComponent$y) self).a = arg1;
        return;
    }

    /** R()Ljava/lang/reflect/Member; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X6.a.a;
                    o1 = ((api.X6.ReflectJavaRecordComponent$y) self).a;
                    o0 = ((api.X6.a) o0).c(o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.NoSuchMethodError.$allocate();
                    o1 = "Can\'t find `getAccessor` method";
                    ((api.java.lang.NoSuchMethodError) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getType()Lh7/x; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X6.a.a;
                    o1 = ((api.X6.ReflectJavaRecordComponent$y) self).a;
                    o0 = ((api.X6.a) o0).d(o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.X6.ReflectJavaClassifierType.$allocate();
                    ((api.X6.ReflectJavaClassifierType) o1).$init(o0);
                    return o1;
                case 2:
                    o0 = api.java.lang.NoSuchMethodError.$allocate();
                    o1 = "Can\'t find `getType` method";
                    ((api.java.lang.NoSuchMethodError) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
