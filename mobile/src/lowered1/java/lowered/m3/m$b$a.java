package lowered.m3;

/** m3.m$b$a */
public final class m$b$a {

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i5 = 0;
        o4 = "getValue()Ljava/lang/Object;";
        i5 = 0;
        o5 = null;
        o2 = api.e7.g.class;
        o3 = "value";
        o0 = self;
        o1 = arg1;
        ((api.kotlin.jvm.internal.z) o0).$init(o1, o2, o3, o4, i5);
        return;
    }

    /** get()Ljava/lang/Object; */
    public static Object get(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlin.jvm.internal.d) self).receiver;
        o0 = bridge.Runtime.cast(o0, api.e7.g.class);
        o0 = ((api.e7.g) o0).getValue();
        return o0;
    }
}
