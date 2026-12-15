package lowered.v1;

/** PlatformRespawnConfigurator.kt (v1.e$a$X) */
public final class PlatformRespawnConfigurator$a$X {
    /** Lv3/e; */
    public Object e;

    /** <init>(Lv3/e;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.v1.PlatformRespawnConfigurator$a$X) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Lo2/I0; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o2.SettingsScreen.getEntries();
                    o1 = ((api.v1.PlatformRespawnConfigurator$a$X) self).e;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.o2.SettingsScreen.class);
                    o3 = ((api.o2.SettingsScreen) o3).getCatalogClass();
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    o3 = api.v3.DIDependencyBundle.c(o1, o3, o5, i4, o5);
                    o3 = bridge.Runtime.cast(o3, api.o2.SettingsCatalog$G0.class);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 3:
                    o0 = api.o2.SettingsCatalogRegistry.$allocate();
                    ((api.o2.SettingsCatalogRegistry) o0).$init(o2);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.v1.PlatformRespawnConfigurator$a$X) self).a();
        return o0;
    }
}
