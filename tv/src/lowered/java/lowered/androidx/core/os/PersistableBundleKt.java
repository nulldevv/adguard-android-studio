package lowered.androidx.core.os;

/** androidx.core.os.PersistableBundleKt */
public final class PersistableBundleKt {

    /** persistableBundleOf()Landroid/os/PersistableBundle; */
    public static Object persistableBundleOf() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = api.androidx.core.os.PersistableBundleApi21ImplKt.createPersistableBundle(i0);
        return o0;
    }

    /** persistableBundleOf([Lm6/n;)Landroid/os/PersistableBundle; */
    public static Object persistableBundleOf$2(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = api.androidx.core.os.PersistableBundleApi21ImplKt.createPersistableBundle(i0);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    o4 = ((api.m6.n) o3).a();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o3 = ((api.m6.n) o3).b();
                    api.androidx.core.os.PersistableBundleApi21ImplKt.putValue(o0, o4, o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** toPersistableBundle(Ljava/util/Map;)Landroid/os/PersistableBundle; */
    public static Object toPersistableBundle(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Map) arg1).size();
                    o0 = api.androidx.core.os.PersistableBundleApi21ImplKt.createPersistableBundle(i0);
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    api.androidx.core.os.PersistableBundleApi21ImplKt.putValue(o0, o2, o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }
}
