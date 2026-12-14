package lowered.c8;

/** c8.q$b */
public final class q$b {

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i5 = 0;
        o4 = "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;";
        i5 = 1;
        o2 = api.X7.K.class;
        o3 = "classSimpleName";
        o0 = self;
        o1 = arg1;
        ((api.kotlin.jvm.internal.z) o0).$init(o1, o2, o3, o4, i5);
        return;
    }

    /** get()Ljava/lang/Object; */
    public static Object get(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.d) self).receiver;
        o0 = api.X7.K.a(o0);
        return o0;
    }
}
