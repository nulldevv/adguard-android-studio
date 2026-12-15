package lowered.o2;

/** FilteringSettingsCatalog.kt (o2.s$c) */
public final class FilteringSettingsCatalog$c {
    /** Lo2/s; */
    public Object e;

    /** <init>(Lo2/s;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.o2.FilteringSettingsCatalog$c) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Lo2/F0; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.FilteringSettingsCatalog$c) self).e;
                    o0 = api.o2.FilteringSettingsCatalog.f(o0);
                    o0 = ((api.K0.PlusManager) o0).cb();
                    i0 = api.M0.PlusStateExtensions.a(o0);
                    o1 = ((api.o2.FilteringSettingsCatalog$c) self).e;
                    o1 = api.o2.FilteringSettingsCatalog.d(o1);
                    o1 = ((api.C.d) o1).U8();
                    i2 = (o1 instanceof api.java.util.Collection ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    i2 = ((api.java.util.Collection) o1).isEmpty();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.C.Extension.class);
                    i2 = ((api.C.Extension) o2).b();
                    if (i2 == 0) { block = 4; continue; }
                case 6:
                    i3 = i3 + 1;
                    if (i3 >= 0) { block = 4; continue; }
                case 7:
                    api.f7.q.v();
                    block = 4; continue;
                case 8:
                    if (i0 == 0) { block = 13; continue; }
                case 9:
                    o0 = ((api.o2.FilteringSettingsCatalog$c) self).e;
                    o0 = api.o2.FilteringSettingsCatalog.d(o0);
                    i0 = ((api.C.d) o0).V0();
                    if (i0 == 0) { block = 13; continue; }
                case 10:
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o0 = api.o2.SettingText$g.$allocate();
                    i1 = api.e.l.ok;
                    o2 = api.java.lang.Integer.valueOf(i3);
                    o3 = ((api.o2.FilteringSettingsCatalog$c) self).e;
                    o3 = api.o2.FilteringSettingsCatalog.d(o3);
                    o3 = ((api.C.d) o3).U8();
                    i3 = ((api.java.util.List) o3).size();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o2 = new api.java.lang.Integer[] {(api.java.lang.Integer) o2, (api.java.lang.Integer) o3};
                    o2 = api.f7.q.p(o2);
                    ((api.o2.SettingText$g) o0).$init(i1, o2);
                    block = 14; continue;
                case 13:
                    o0 = api.o2.SettingText$g.$allocate();
                    i1 = api.e.l.pk;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    ((api.o2.SettingText$g) o0).$init(i1, o3, i2, o3);
                case 14:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.FilteringSettingsCatalog$c) self).a();
        return o0;
    }
}
