package lowered.o2;

/** SettingsCatalog.kt (o2.G0$a) */
public final class SettingsCatalog$a {

    /** a(Lo2/G0;Lo2/l;)Ljava/util/List; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "store";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg1 = ((api.o2.SettingsCatalog$G0) arg1).a();
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.o2.SettingDescriptor.class);
                    o2 = api.o2.CatalogRow.$allocate();
                    o3 = api.o2.SettingsCatalog$H0.a(o1, arg2);
                    ((api.o2.CatalogRow) o2).$init(o1, o3);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }
}
