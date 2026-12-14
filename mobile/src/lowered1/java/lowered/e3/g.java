package lowered.e3;

/** e3.g */
public final class g {
    /** Le3/g$a; */
    public static Object b;
    /** LC3/n; */
    public static Object c;
    /** Lcom/adguard/kit/integration/Megazord; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.e3.g$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.e3.g$a) o0).$init(o1);
        api.e3.g.b = o0;
        o0 = api.C3.q.a;
        o1 = api.e3.g.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.e3.g.c = o0;
        return;
    }

    /** <init>(Lcom/adguard/kit/integration/Megazord;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "megazord";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.e3.g) self).a = arg1;
        return;
    }

    /** a(B)Landroid/os/Bundle; */
    public static Object a(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = api.e3.g.c;
                case 1:
                    try {
                        o2 = ((api.e3.g) self).a;
                        o2 = ((api.com.adguard.kit.integration.Megazord) o2).L(arg1);
                        o3 = "provideSynchronizedBundlesCrosswise(...)";
                        api.kotlin.jvm.internal.p.f(o2, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = o2;
                    block = 4; continue;
                case 3:
                    o2 = caughtError;
                    o3 = api.java.lang.Byte.valueOf(arg1);
                    o3 = api.e3.i.a(o3);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "The error occurred while providing the synchronized bundle synchronously, query: ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(arg1);
                    oA1 = " (";
                    ((api.java.lang.StringBuilder) o4).append(oA1);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    oA1 = ")";
                    ((api.java.lang.StringBuilder) o4).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.n) o1).error(oA1, o2);
                case 4:
                    return o0;
            }
        }
    }
}
