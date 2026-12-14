package lowered.androidx.work;

/** androidx.work.DataKt */
public final class DataKt {

    /** hasKeyWithValueOfType(Landroidx/work/Data;Ljava/lang/String;)Z */
    public static int hasKeyWithValueOfType(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "key";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        i0 = 4;
        o1 = "T";
        api.kotlin.jvm.internal.p.l(i0, o1);
        o0 = api.java.lang.Object.class;
        iA0 = ((api.androidx.work.Data) arg1).hasKeyWithValueOfType(arg2, o0);
        return iA0;
    }

    /** workDataOf([Lm6/n;)Landroidx/work/Data; */
    public static Object workDataOf(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "pairs";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.androidx.work.Data$Builder.$allocate();
                    ((api.androidx.work.Data$Builder) o0).$init();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    o4 = ((api.m6.n) o3).c();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o3 = ((api.m6.n) o3).d();
                    ((api.androidx.work.Data$Builder) o0).put(o4, o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.androidx.work.Data$Builder) o0).build();
                    o0 = "dataBuilder.build()";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    return arg1;
            }
        }
    }
}
