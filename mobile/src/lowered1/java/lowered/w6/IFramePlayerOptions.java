package lowered.w6;

/** IFramePlayerOptions.kt (w6.a) */
public final class IFramePlayerOptions {
    /** Lw6/a$b; */
    public static Object b;
    /** Lw6/a; */
    public static Object c;
    /** Lorg/json/JSONObject; */
    public Object playerOptions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.w6.IFramePlayerOptions$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.w6.IFramePlayerOptions$b) o0).$init(o1);
        api.w6.IFramePlayerOptions.b = o0;
        o0 = api.w6.IFramePlayerOptions$a.$allocate();
        ((api.w6.IFramePlayerOptions$a) o0).$init();
        i1 = 1;
        o0 = ((api.w6.IFramePlayerOptions$a) o0).d(i1);
        o0 = ((api.w6.IFramePlayerOptions$a) o0).c();
        api.w6.IFramePlayerOptions.c = o0;
        return;
    }

    /** <init>(Lorg/json/JSONObject;)V */
    public static void initialize(Object self, Object playerOptions) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.w6.IFramePlayerOptions) self).playerOptions = playerOptions;
        return;
    }

    /** <init>(Lorg/json/JSONObject;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.w6.IFramePlayerOptions) self).$init(arg1);
        return;
    }

    /** a()Lw6/a; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.w6.IFramePlayerOptions.c;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.w6.IFramePlayerOptions) self).playerOptions;
        o1 = "origin";
        o0 = ((api.org.json.JSONObject) o0).getString(o1);
        o1 = "getString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.w6.IFramePlayerOptions) self).playerOptions;
        o0 = ((api.org.json.JSONObject) o0).$toString();
        o1 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        return o0;
    }
}
