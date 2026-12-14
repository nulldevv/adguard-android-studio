package lowered.androidx.collection;

/** androidx.collection.ArraySetKt */
public final class ArraySetKt {

    /** arraySetOf()Landroidx/collection/ArraySet; */
    public static Object arraySetOf() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.collection.ArraySet.$allocate();
        ((api.androidx.collection.ArraySet) o0).$init();
        return o0;
    }

    /** arraySetOf([Ljava/lang/Object;)Landroidx/collection/ArraySet; */
    public static Object arraySetOf$2(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "values";
                    api.kotlin.jvm.internal.p.h(arg1, o0);
                    o0 = api.androidx.collection.ArraySet.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.androidx.collection.ArraySet) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    ((api.androidx.collection.ArraySet) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }
}
