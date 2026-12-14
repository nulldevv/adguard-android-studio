package lowered.o2;

/** o2.e$a */
public final class e$a {
    /** Lo2/e$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.o2.e$a.$allocate();
        ((api.o2.e$a) o0).$init();
        api.o2.e$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.kotlin.jvm.internal.r) self).$init(i0);
        return;
    }

    /** a()LI6/f; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.y2.d.a;
                        o2 = api.p2.M.class;
                        o2 = api.kotlin.jvm.internal.G.b(o2);
                        o1 = ((api.y2.d) o1).f(o2, o0);
                        o1 = bridge.Runtime.cast(o1, api.p2.M.class);
                    } catch (caught.api.y2.f error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.y2.k error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = api.o2.e$a$a.$allocate();
                    o2 = "async-logger";
                    o1 = ((api.p2.M) o1).b(o2);
                    ((api.o2.e$a$a) o0).$init(o1);
                case 3:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.e$a) self).a();
        return o0;
    }
}
