package lowered.Z8;

/** ByteString.kt (Z8.e$a) */
public final class ByteString$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.Z8.ByteString$a) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)LZ8/e; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.Z8.ByteString.$allocate();
        o1 = api.Z8.v.a(arg1);
        ((api.Z8.ByteString) o0).$init(o1);
        ((api.Z8.ByteString) o0).setUtf8(arg1);
        return o0;
    }
}
