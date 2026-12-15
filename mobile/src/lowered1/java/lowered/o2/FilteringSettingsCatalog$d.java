package lowered.o2;

/** FilteringSettingsCatalog.kt (o2.s$d) */
public final class FilteringSettingsCatalog$d {
    /** Lo2/s; */
    public Object e;

    /** <init>(Lo2/s;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.o2.FilteringSettingsCatalog$d) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Lo2/F0; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.FilteringSettingsCatalog$d) self).e;
                    o0 = api.o2.FilteringSettingsCatalog.f(o0);
                    o0 = ((api.K0.PlusManager) o0).cb();
                    i0 = api.M0.PlusStateExtensions.a(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.o2.SettingText$e.a;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.FilteringSettingsCatalog$d) self).a();
        return o0;
    }
}
