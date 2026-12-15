package lowered.o2;

/** CatalogSupply.kt (o2.m$c) */
public final class CatalogSupply$c {
    /** Lo2/m; */
    public Object e;
    /** Ln0/b$a; */
    public Object i;

    /** <init>(Lo2/m;Ln0/b$a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.o2.CatalogSupply$c) self).e = arg1;
        ((api.o2.CatalogSupply$c) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.o2.CatalogSupply$c) self).invoke();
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
                    o0 = ((api.o2.CatalogSupply$c) self).e;
                    o0 = api.o2.CatalogSupply.d(o0);
                    o0 = ((api.java.util.LinkedHashMap) o0).values();
                    o1 = "<get-values>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = ((api.o2.CatalogSupply$c) self).i;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.o2.CatalogRow.class);
                    o4 = ((api.o2.CatalogRow) o4).a();
                    o4 = ((api.o2.SettingDescriptor) o4).getDynamic();
                    if (o4 == null) { block = 4; continue; }
                case 3:
                    o4 = ((api.o2.RowDynamic) o4).getEvents();
                    block = 5; continue;
                case 4:
                    i4 = 0;
                    o4 = null;
                case 5:
                    if (o4 != null) { block = 7; continue; }
                case 6:
                    o4 = api.f7.V.d();
                case 7:
                    o5 = ((api.java.lang.Object) o1).$getClass();
                    o5 = api.kotlin.jvm.internal.Reflection.b(o5);
                    i4 = ((api.java.util.Set) o4).contains(o5);
                    if (i4 == 0) { block = 1; continue; }
                case 8:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 9:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(o2, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = ((api.java.lang.Iterable) o2).iterator();
                case 10:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.o2.CatalogRow.class);
                    o2 = ((api.o2.CatalogRow) o2).a();
                    o2 = ((api.o2.SettingDescriptor) o2).getKey();
                    ((api.java.util.Collection) o0).add(o2);
                    block = 10; continue;
                case 12:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i2 = 1;
                    i1 = i1 ^ i2;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o1 = ((api.o2.CatalogSupply$c) self).e;
                    api.o2.CatalogSupply.k(o1, o0, i2);
                case 14:
                    return;
            }
        }
    }
}
