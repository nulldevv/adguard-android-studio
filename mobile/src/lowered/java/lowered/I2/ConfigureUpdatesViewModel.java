package lowered.I2;

/** ConfigureUpdatesViewModel.kt (I2.q) */
public final class ConfigureUpdatesViewModel {
    /** LI2/q$a; */
    public static Object i;
    /** Lj1/c; */
    public Object uiSettingsManager;
    /** La1/a; */
    public Object settingsManager;
    /** Lo/a; */
    public Object androidPermissionManager;
    /** Lg5/l; */
    public Object configureUpdatesLiveData;
    public boolean isFixAutoUpdatesSnackShown;
    /** LC5/b; */
    public Object configurationHolder;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.ConfigureUpdatesViewModel$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.ConfigureUpdatesViewModel$a) o0).$init(o1);
        api.I2.ConfigureUpdatesViewModel.i = o0;
        return;
    }

    /** <init>(Lj1/c;La1/a;Lo/a;Lo2/O0;Lm3/e;LJ3/t;Lo2/l;Lm3/N;)V */
    public static void initialize(Object self, Object uiSettingsManager, Object settingsManager, Object androidPermissionManager, Object catalog, Object bus, Object eventsManager, Object store, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0;
        o7 = self;
        o8 = uiSettingsManager;
        o9 = settingsManager;
        o10 = androidPermissionManager;
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(uiSettingsManager, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o0);
        o0 = "androidPermissionManager";
        api.kotlin.jvm.internal.Intrinsics.g(androidPermissionManager, o0);
        o0 = "catalog";
        o5 = catalog;
        api.kotlin.jvm.internal.Intrinsics.g(catalog, o0);
        o0 = "bus";
        o2 = bus;
        api.kotlin.jvm.internal.Intrinsics.g(o2, o0);
        o0 = "eventsManager";
        o1 = eventsManager;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "store";
        o3 = store;
        api.kotlin.jvm.internal.Intrinsics.g(o3, o0);
        o0 = "threading";
        o6 = threading;
        api.kotlin.jvm.internal.Intrinsics.g(o6, o0);
        o4 = "configure-updates-view-model";
        o0 = self;
        ((api.I2.CatalogViewModel) o0).$init$2(o1, o2, o3, o4, o5, o6);
        ((api.I2.ConfigureUpdatesViewModel) o7).uiSettingsManager = o8;
        ((api.I2.ConfigureUpdatesViewModel) o7).settingsManager = o9;
        ((api.I2.ConfigureUpdatesViewModel) o7).androidPermissionManager = o10;
        o0 = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) o0).$init();
        ((api.I2.ConfigureUpdatesViewModel) o7).configureUpdatesLiveData = o0;
        o0 = api.C5.OptionalHolder.$allocate();
        i1 = 0;
        o1 = null;
        i2 = 1;
        ((api.C5.OptionalHolder) o0).$init(o1, i2, o1);
        ((api.I2.ConfigureUpdatesViewModel) o7).configurationHolder = o0;
        return;
    }

    /** g(LI2/q;)Lj1/c; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.ConfigureUpdatesViewModel) arg1).uiSettingsManager;
        return arg1;
    }

    /** e(Lo2/n;)V */
    public static void e(Object self, Object updated) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "updated";
                    api.kotlin.jvm.internal.Intrinsics.g(updated, o0);
                    o0 = ((api.I2.ConfigureUpdatesViewModel) self).androidPermissionManager;
                    i0 = ((api.o.AndroidPermissionManager) o0).a();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.I2.ConfigureUpdatesViewModel) self).androidPermissionManager;
                    i0 = ((api.o.AndroidPermissionManager) o0).b();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = i2;
                    block = 4; continue;
                case 3:
                    i0 = i1;
                case 4:
                    o3 = ((api.I2.ConfigureUpdatesViewModel) self).uiSettingsManager;
                    o3 = ((api.j1.UiSettingsManager) o3).X2();
                    o4 = "snack about updating filters";
                    i3 = ((api.java.util.Set) o3).contains(o4);
                    i3 = i3 ^ i2;
                    o4 = ((api.I2.ConfigureUpdatesViewModel) self).settingsManager;
                    i4 = ((api.a1.SettingsManager) o4).getAutoUpdateEnabled();
                    o5 = ((api.I2.ConfigureUpdatesViewModel) self).configurationHolder;
                    o6 = api.I2.ConfigureUpdatesViewModel$b.$allocate();
                    updated = ((api.o2.CatalogSupplyUpdated) updated).b();
                    i7 = ((api.I2.ConfigureUpdatesViewModel) self).isFixAutoUpdatesSnackShown;
                    if (i7 != 0) { block = 8; continue; }
                case 5:
                    if (i0 != 0) { block = 8; continue; }
                case 6:
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    i8 = i2;
                    block = 9; continue;
                case 8:
                    i8 = i1;
                case 9:
                    if (i7 == 0) { block = 13; continue; }
                case 10:
                    if (i0 != 0) { block = 13; continue; }
                case 11:
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    i1 = i2;
                case 13:
                    o0 = api.X4.ViewColorStrategyExtensions.j(i4);
                    ((api.I2.ConfigureUpdatesViewModel$b) o6).$init(updated, i8, i1, o0);
                    ((api.C5.OptionalHolder) o5).e(o6);
                    updated = ((api.I2.ConfigureUpdatesViewModel) self).configureUpdatesLiveData;
                    o0 = ((api.I2.ConfigureUpdatesViewModel) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) updated).postValue(o0);
                    return;
            }
        }
    }

    /** h()Lg5/l; */
    public static Object getConfigureUpdatesLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.ConfigureUpdatesViewModel) self).configureUpdatesLiveData;
        return o0;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.CatalogViewModel) self).getSupply();
        o0 = ((api.o2.CatalogSupply) o0).getSingleThread();
        o1 = api.I2.ConfigureUpdatesViewModel$c.$allocate();
        ((api.I2.ConfigureUpdatesViewModel$c) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** j(Z)V */
    public static void setIsFixAutoUpdatesSnackShown(Object self, int arg1) throws Throwable {
        ((api.I2.ConfigureUpdatesViewModel) self).isFixAutoUpdatesSnackShown = arg1;
        return;
    }
}
