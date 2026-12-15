package lowered.E1;

/** ExtensionsSettingsStorageImpl.kt (E1.o$g) */
public final class ExtensionsSettingsStorageImpl$g {
    /** LC/a; */
    public Object e;
    /** Lz1/g; */
    public Object i;

    /** <init>(LC/a;Lz1/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.E1.ExtensionsSettingsStorageImpl$g) self).e = arg1;
        ((api.E1.ExtensionsSettingsStorageImpl$g) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.E1.ExtensionsSettingsStorageImpl$g) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$updateExtensionInfos";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.E1.ExtensionsSettingsStorageImpl$g) self).e;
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
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.E1.ExtensionsSettingsStorageImpl$g) self).i;
                    o0 = ((api.z1.ExtensionInfo) arg1).f();
                    ((api.z1.ExtensionInfo) o1).k(o0);
                    o0 = ((api.z1.ExtensionInfo) arg1).e();
                    ((api.z1.ExtensionInfo) o1).j(o0);
                    o0 = ((api.z1.ExtensionInfo) arg1).c();
                    ((api.z1.ExtensionInfo) o1).i(o0);
                    l2 = ((api.z1.ExtensionInfo) arg1).b();
                    ((api.z1.ExtensionInfo) o1).h(l2);
                case 7:
                    return;
            }
        }
    }
}
