package lowered.P7;

/** modifierChecks.kt (P7.b) */
public abstract class b {

    /** b()Ljava/util/List; */
    public abstract Object b();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LR6/y;)LP7/g; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "functionDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.P7.b) self).b();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.P7.h.class);
                    i2 = ((api.P7.h) o1).b(arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    arg1 = ((api.P7.h) o1).a(arg1);
                    return arg1;
                case 4:
                    arg1 = api.P7.g$a.b;
                    return arg1;
            }
        }
    }
}
