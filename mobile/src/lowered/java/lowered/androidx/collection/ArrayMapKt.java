package lowered.androidx.collection;

/** androidx.collection.ArrayMapKt */
public final class ArrayMapKt {

    /** arrayMapOf()Landroidx/collection/ArrayMap; */
    public static Object arrayMapOf() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.collection.ArrayMap.$allocate();
        ((api.androidx.collection.ArrayMap) o0).$init();
        return o0;
    }

    /** arrayMapOf([Le7/n;)Landroidx/collection/ArrayMap; */
    public static Object arrayMapOf$2(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "pairs";
                    api.kotlin.jvm.internal.p.h(arg1, o0);
                    o0 = api.androidx.collection.ArrayMap.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.androidx.collection.ArrayMap) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    o4 = ((api.e7.n) o3).c();
                    o3 = ((api.e7.n) o3).d();
                    ((api.java.util.Map) o0).put(o4, o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }
}
