package lowered.o2;

/** CatalogSupply.kt (o2.m$e) */
public final class CatalogSupply$e {
    /** Lo2/m; */
    public Object e;
    /** Le4/b; */
    public Object i;

    /** <init>(Lo2/m;Le4/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.o2.CatalogSupply$e) self).e = arg1;
        ((api.o2.CatalogSupply$e) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.CatalogSupply$e) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.CatalogSupply$e) self).e;
                    o0 = api.o2.CatalogSupply.d(o0);
                    o0 = ((api.java.util.LinkedHashMap) o0).values();
                    o1 = "<get-values>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = ((api.o2.CatalogSupply$e) self).i;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 8; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.o2.CatalogRow.class);
                    o5 = ((api.o2.CatalogRow) o5).a();
                    o5 = ((api.o2.SettingDescriptor) o5).getDynamic();
                    if (o5 == null) { block = 4; continue; }
                case 3:
                    o4 = ((api.o2.RowDynamic) o5).getStorageKeys();
                case 4:
                    if (o4 != null) { block = 6; continue; }
                case 5:
                    o4 = api.f7.V.d();
                case 6:
                    o5 = ((api.e4.StorageChanged) o1).a();
                    i4 = api.f7.q.b0(o4, o5);
                    if (i4 == 0) { block = 1; continue; }
                case 7:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 8:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(o2, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = ((api.java.lang.Iterable) o2).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.o2.CatalogRow.class);
                    o2 = ((api.o2.CatalogRow) o2).a();
                    o2 = ((api.o2.SettingDescriptor) o2).getKey();
                    ((api.java.util.Collection) o0).add(o2);
                    block = 9; continue;
                case 11:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    o1 = ((api.o2.CatalogSupply$e) self).e;
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    api.o2.CatalogSupply.B(o1, o0, i2, i3, o4);
                case 13:
                    o0 = ((api.o2.CatalogSupply$e) self).e;
                    api.o2.CatalogSupply.l(o0);
                    return;
            }
        }
    }
}
