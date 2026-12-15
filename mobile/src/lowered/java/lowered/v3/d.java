package lowered.v3;

/** DI.kt (v3.d) */
public final class d {
    /** Lv3/d; */
    public static Object a;
    /** Lv3/i; */
    public static Object runtimeHolder;
    public static String rootScopeName;
    /** Ljava/util/HashMap; */
    public static Object scopes;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.v3.d.$allocate();
        ((api.v3.d) o0).$init();
        api.v3.d.a = o0;
        o0 = api.v3.DIRuntimeHolder.$allocate();
        ((api.v3.DIRuntimeHolder) o0).$init();
        api.v3.d.runtimeHolder = o0;
        o0 = "root";
        api.v3.d.rootScopeName = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        api.v3.d.scopes = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lv3/d;Ljava/lang/String;)Lv3/l; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.v3.d) arg1).e(arg2);
        return arg1;
    }

    /** h(Lv3/d;Lv3/g;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;ILjava/lang/Object;)V */
    public static void h(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object oA3 = null;
        int iA2 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 2;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    arg6 = arg6 & 4;
                    if (arg6 == 0) { block = 4; continue; }
                case 3:
                    arg4 = 0;
                    oA3 = null;
                case 4:
                    ((api.v3.d) arg1).g(arg2, arg3, arg4, arg5);
                    return;
            }
        }
    }

    /** b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object b(Object self, Object type, Object scopeName) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(type, o0);
        o0 = ((api.v3.d) self).getRuntime();
        o1 = api.v3.d$a.$allocate();
        ((api.v3.d$a) o1).$init(scopeName, type);
        type = api.v3.DIRuntime$j.a(o0, self, o1);
        return type;
    }

    /** c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object c(Object self, Object type, Object scopeName) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(type, o0);
        o0 = ((api.v3.d) self).getRuntime();
        o1 = api.v3.d$b.$allocate();
        ((api.v3.d$b) o1).$init(scopeName, type);
        type = api.v3.DIRuntime$j.a(o0, self, o1);
        return type;
    }

    /** d()Lv3/h; */
    public static Object getRuntime(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.v3.d.runtimeHolder;
        o0 = ((api.v3.DIRuntimeHolder) o0).a();
        return o0;
    }

    /** e(Ljava/lang/String;)Lv3/l; */
    public static Object e(Object self, Object scopeName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    scopeName = ((api.v3.d) self).j(scopeName);
                    o0 = api.v3.d.scopes;
                    o1 = ((api.java.util.Map) o0).get(scopeName);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.v3.DIScope$l.$allocate();
                    o2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o2).$init();
                    ((api.v3.DIScope$l) o1).$init(scopeName, o2);
                    ((api.java.util.Map) o0).put(scopeName, o1);
                case 2:
                    o1 = bridge.Runtime.cast(o1, api.v3.DIScope$l.class);
                    return o1;
            }
        }
    }

    /** f(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object f(Object self, Object type, Object scopeName) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(type, o0);
        o0 = ((api.v3.d) self).getRuntime();
        o1 = api.v3.d$c.$allocate();
        ((api.v3.d$c) o1).$init(scopeName, type);
        type = api.v3.DIRuntime$j.a(o0, self, o1);
        return type;
    }

    /** g(Lv3/g;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;)V */
    public static void g(Object self, Object requisite, Object scopeName, int overrideExistingDependencies, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "requisite";
        api.kotlin.jvm.internal.Intrinsics.g(requisite, o0);
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = api.v3.DIDependencyBundle.$allocate();
        ((api.v3.DIDependencyBundle) o0).$init();
        ((api.kotlin.jvm.functions.Function2) arg4).invoke(o0, requisite);
        requisite = ((api.v3.d) self).getRuntime();
        arg4 = api.v3.d$d.$allocate();
        ((api.v3.d$d) arg4).$init(scopeName, o0, overrideExistingDependencies);
        api.v3.DIRuntime$j.a(requisite, self, arg4);
        return;
    }

    /** i(Lv3/h;)V */
    public static void i(Object self, Object runtime) throws Throwable {
        Object o0 = null;
        o0 = "runtime";
        api.kotlin.jvm.internal.Intrinsics.g(runtime, o0);
        o0 = api.v3.d.runtimeHolder;
        ((api.v3.DIRuntimeHolder) o0).b(runtime);
        return;
    }

    /** j(Ljava/lang/String;)Ljava/lang/String; */
    public static Object j(Object self, Object scopeName) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (scopeName != null) { block = 2; continue; }
                case 1:
                    scopeName = api.v3.d.rootScopeName;
                case 2:
                    return scopeName;
            }
        }
    }
}
