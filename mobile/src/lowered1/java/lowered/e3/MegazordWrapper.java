package lowered.e3;

/** MegazordWrapper.kt (e3.g) */
public final class MegazordWrapper {
    /** Le3/g$a; */
    public static Object b;
    /** LC3/n; */
    public static Object c;
    /** Lcom/adguard/kit/integration/Megazord; */
    public Object megazord;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.e3.MegazordWrapper$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.e3.MegazordWrapper$a) o0).$init(o1);
        api.e3.MegazordWrapper.b = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.e3.MegazordWrapper.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.e3.MegazordWrapper.c = o0;
        return;
    }

    /** <init>(Lcom/adguard/kit/integration/Megazord;)V */
    public static void initialize(Object self, Object megazord) throws Throwable {
        Object o0 = null;
        o0 = "megazord";
        api.kotlin.jvm.internal.Intrinsics.g(megazord, o0);
        ((api.java.lang.Object) self).$init();
        ((api.e3.MegazordWrapper) self).megazord = megazord;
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
                    o1 = api.e3.MegazordWrapper.c;
                case 1:
                    try {
                        o2 = ((api.e3.MegazordWrapper) self).megazord;
                        o2 = ((api.com.adguard.kit.integration.Megazord) o2).L(arg1);
                        o3 = "provideSynchronizedBundlesCrosswise(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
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
                    o3 = api.e3.Utils.a(o3);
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
                    ((api.C3.Logger) o1).error(oA1, o2);
                case 4:
                    return o0;
            }
        }
    }
}
