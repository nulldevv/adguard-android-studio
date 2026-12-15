package lowered.o2;

/** LowLevelSettingsCatalog.kt (o2.a0$l) */
public final class LowLevelSettingsCatalog$l {
    /** Lo2/a0; */
    public Object e;

    /** <init>(Lo2/a0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.o2.LowLevelSettingsCatalog$l) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Lo2/F0; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = ((api.o2.LowLevelSettingsCatalog$l) self).e;
        o1 = api.o2.a0.i(o0);
        i1 = ((api.y.DnsFilteringManager) o1).d2();
        o2 = ((api.o2.LowLevelSettingsCatalog$l) self).e;
        o2 = api.o2.a0.n(o2);
        o2 = ((api.Y0.ProtectionSettingsManager) o2).w3();
        o3 = ((api.o2.LowLevelSettingsCatalog$l) self).e;
        o3 = api.o2.a0.m(o3);
        i4 = 1;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o3 = api.w3.PrivateDnsConflictManager$a.a(o3, i6, i4, o5);
        i3 = (o3 instanceof api.w3.PrivateDnsConflict$b ? 1 : 0);
        o0 = api.o2.a0.y(o0, i1, o2, i3);
        return o0;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.LowLevelSettingsCatalog$l) self).a();
        return o0;
    }
}
