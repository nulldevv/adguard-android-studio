package lowered.k5;

/** k5.A$a */
public final class A$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(I)Lcom/google/crypto/tink/shaded/protobuf/A$c; */
    public static Object a(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.k5.A$a) self).b(arg1);
        return oA1;
    }

    /** b(I)Lk5/A; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.k5.A.forNumber(arg1);
        return oA1;
    }
}
