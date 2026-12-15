package lowered.E1;

/** ExtensionsSettingsStorageImpl.kt (E1.o$f) */
public final class ExtensionsSettingsStorageImpl$f {
    public boolean e;
    /** LC/a; */
    public Object i;

    /** <init>(ZLC/a;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        ((api.E1.ExtensionsSettingsStorageImpl$f) self).e = arg1;
        ((api.E1.ExtensionsSettingsStorageImpl$f) self).i = arg2;
        arg1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.E1.ExtensionsSettingsStorageImpl$f) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$updateExtensionInfos";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.E1.ExtensionsSettingsStorageImpl$f) self).i;
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.z1.ExtensionInfo.class);
                    o2 = ((api.z1.ExtensionInfo) o2).d();
                    o3 = ((api.C.Extension) o0).d();
                    o3 = ((api.C.ExtensionMeta) o3).getName();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.z1.ExtensionInfo.class);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    iA1 = ((api.E1.ExtensionsSettingsStorageImpl$f) self).e;
                    ((api.z1.ExtensionInfo) o1).g(iA1);
                case 8:
                    return;
            }
        }
    }
}
