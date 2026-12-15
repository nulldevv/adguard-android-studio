package lowered.E1;

/** ExtensionsSettingsStorageImpl.kt (E1.o$e) */
public final class ExtensionsSettingsStorageImpl$e {
    /** LC/a; */
    public Object e;

    /** <init>(LC/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.E1.ExtensionsSettingsStorageImpl$e) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.E1.ExtensionsSettingsStorageImpl$e) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$updateExtensionInfos";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.E1.ExtensionsSettingsStorageImpl$e) self).e;
                    o1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.z1.ExtensionInfo.class);
                    o3 = ((api.z1.ExtensionInfo) o3).d();
                    o4 = ((api.C.Extension) o0).d();
                    o4 = ((api.C.ExtensionMeta) o4).getName();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.z1.ExtensionInfo.class);
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    ((api.java.util.List) arg1).remove(o2);
                    return;
            }
        }
    }
}
