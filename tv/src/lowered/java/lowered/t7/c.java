package lowered.t7;

/** DescriptorRenderer.kt (t7.c) */
public abstract class c {
    /** Lt7/c$k; */
    public static Object a;
    /** Lt7/c; */
    public static Object b;
    /** Lt7/c; */
    public static Object c;
    /** Lt7/c; */
    public static Object d;
    /** Lt7/c; */
    public static Object e;
    /** Lt7/c; */
    public static Object f;
    /** Lt7/c; */
    public static Object g;
    /** Lt7/c; */
    public static Object h;
    /** Lt7/c; */
    public static Object i;
    /** Lt7/c; */
    public static Object j;
    /** Lt7/c; */
    public static Object k;

    /** q(LR6/m;)Ljava/lang/String; */
    public abstract String q(Object arg1);

    /** r(LS6/c;LS6/e;)Ljava/lang/String; */
    public abstract String r(Object arg1, Object arg2);

    /** t(Ljava/lang/String;Ljava/lang/String;LO6/h;)Ljava/lang/String; */
    public abstract String t(String arg1, String arg2, Object arg3);

    /** u(Lq7/d;)Ljava/lang/String; */
    public abstract String u(Object arg1);

    /** v(Lq7/f;Z)Ljava/lang/String; */
    public abstract String v(Object arg1, boolean arg2);

    /** w(LI7/G;)Ljava/lang/String; */
    public abstract String w(Object arg1);

    /** x(LI7/l0;)Ljava/lang/String; */
    public abstract String x(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.t7.c$k.$allocate();
        i1 = 0;
        o1 = null;
        ((api.t7.c$k) o0).$init(o1);
        api.t7.c.a = o0;
        o1 = api.t7.DescriptorRenderer$c.e;
        o1 = ((api.t7.c$k) o0).b(o1);
        api.t7.c.b = o1;
        o1 = api.t7.DescriptorRenderer$a$c$a.e;
        o1 = ((api.t7.c$k) o0).b(o1);
        api.t7.c.c = o1;
        o1 = api.t7.DescriptorRenderer$b$c$b.e;
        o1 = ((api.t7.c$k) o0).b(o1);
        api.t7.c.d = o1;
        o1 = api.t7.DescriptorRenderer$d.e;
        o1 = ((api.t7.c$k) o0).b(o1);
        api.t7.c.e = o1;
        o1 = api.t7.DescriptorRenderer$i.e;
        o1 = ((api.t7.c$k) o0).b(o1);
        api.t7.c.f = o1;
        o1 = api.t7.c$f.e;
        o1 = ((api.t7.c$k) o0).b(o1);
        api.t7.c.g = o1;
        o1 = api.t7.DescriptorRenderer$g.e;
        o1 = ((api.t7.c$k) o0).b(o1);
        api.t7.c.h = o1;
        o1 = api.t7.c$j.e;
        o1 = ((api.t7.c$k) o0).b(o1);
        api.t7.c.i = o1;
        o1 = api.t7.c$e.e;
        o1 = ((api.t7.c$k) o0).b(o1);
        api.t7.c.j = o1;
        o1 = api.t7.c$h.e;
        o0 = ((api.t7.c$k) o0).b(o1);
        api.t7.c.k = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** s(Lt7/c;LS6/c;LS6/e;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object s(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 != null) { block = 4; continue; }
                case 1:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 3; continue; }
                case 2:
                    iA2 = 0;
                    arg3 = null;
                case 3:
                    arg1 = ((api.t7.c) arg1).r(arg2, arg3);
                    return arg1;
                case 4:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = "Super calls with default arguments not supported in this target, function: renderAnnotation";
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** y(Lkotlin/jvm/functions/Function1;)Lt7/c; */
    public static Object y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "changeOptions";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl";
        api.kotlin.jvm.internal.Intrinsics.d(self, o0);
        o0 = self;
        o0 = bridge.Runtime.cast(o0, api.t7.DescriptorRendererImpl.class);
        o0 = ((api.t7.DescriptorRendererImpl) o0).f0();
        o0 = ((api.t7.DescriptorRendererOptionsImpl) o0).q();
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        ((api.t7.DescriptorRendererOptionsImpl) o0).m0();
        arg1 = api.t7.DescriptorRendererImpl.$allocate();
        ((api.t7.DescriptorRendererImpl) arg1).$init(o0);
        return arg1;
    }
}
