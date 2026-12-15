package lowered.z;

/** AdGuardEventsPropertiesProvider.kt (z.b) */
public final class AdGuardEventsPropertiesProvider {
    /** Lx5/c; */
    public Object buildAuthenticity;
    /** LE1/x; */
    public Object generalSettingsStorage;
    /** LE1/L; */
    public Object plusSettingsStorage;
    /** Lkotlin/jvm/functions/Function1; */
    public Object recalculationCallback;

    /** <init>(Lx5/c;LE1/x;LE1/L;Lm3/e;)V */
    public static void initialize(Object self, Object buildAuthenticity, Object generalSettingsStorage, Object plusSettingsStorage, Object bus) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        o0 = "buildAuthenticity";
        api.kotlin.jvm.internal.Intrinsics.g(buildAuthenticity, o0);
        o0 = "generalSettingsStorage";
        api.kotlin.jvm.internal.Intrinsics.g(generalSettingsStorage, o0);
        o0 = "plusSettingsStorage";
        api.kotlin.jvm.internal.Intrinsics.g(plusSettingsStorage, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        ((api.java.lang.Object) self).$init();
        ((api.z.AdGuardEventsPropertiesProvider) self).buildAuthenticity = buildAuthenticity;
        ((api.z.AdGuardEventsPropertiesProvider) self).generalSettingsStorage = generalSettingsStorage;
        ((api.z.AdGuardEventsPropertiesProvider) self).plusSettingsStorage = plusSettingsStorage;
        o6 = api.z.AdGuardEventsPropertiesProvider$a.$allocate();
        ((api.z.AdGuardEventsPropertiesProvider$a) o6).$init(self);
        buildAuthenticity = api.N0.PlusStateChanged.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(buildAuthenticity);
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 1;
        o1 = bus;
        ((api.m3.Bus$e) o1).b(o2, i3, i4, i5, o6);
        return;
    }

    /** d(Lz/b;LN0/l;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.z.AdGuardEventsPropertiesProvider) arg1).f(arg2);
        return;
    }

    /** a(LJ3/i;)LJ3/i; */
    public static Object a(Object self, Object current) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "current";
        api.kotlin.jvm.internal.Intrinsics.g(current, o0);
        o0 = api.J3.EventsRetentionCohortCalculator.a;
        o1 = ((api.z.AdGuardEventsPropertiesProvider) self).generalSettingsStorage;
        o1 = ((api.E1.GeneralSettingsStorage) o1).N3();
        o0 = ((api.J3.EventsRetentionCohortCalculator) o0).a(o1);
        ((api.J3.EventPropertiesBundle) current).setRetentionCohort(o0);
        ((api.z.AdGuardEventsPropertiesProvider) self).g(current);
        return current;
    }

    /** b()LJ3/i; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        o14 = api.J3.EventPropertiesBundle.$allocate();
        i12 = 2047;
        i13 = 0;
        o13 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        i10 = 0;
        o10 = null;
        i11 = 0;
        o11 = null;
        o0 = o14;
        ((api.J3.EventPropertiesBundle) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, i12, o13);
        o0 = api.J3.EventsRetentionCohortCalculator.a;
        o1 = ((api.z.AdGuardEventsPropertiesProvider) self).generalSettingsStorage;
        o1 = ((api.E1.GeneralSettingsStorage) o1).N3();
        o0 = ((api.J3.EventsRetentionCohortCalculator) o0).a(o1);
        ((api.J3.EventPropertiesBundle) o14).setRetentionCohort(o0);
        ((api.z.AdGuardEventsPropertiesProvider) self).g(o14);
        return o14;
    }

    /** c(Lkotlin/jvm/functions/Function1;)V */
    public static void c(Object self, Object callback) throws Throwable {
        Object o0 = null;
        o0 = "callback";
        api.kotlin.jvm.internal.Intrinsics.g(callback, o0);
        ((api.z.AdGuardEventsPropertiesProvider) self).recalculationCallback = callback;
        return;
    }

    /** e()LN0/k; */
    public static Object getCachedPlusState(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.z.AdGuardEventsPropertiesProvider) self).plusSettingsStorage;
                    o0 = ((api.E1.PlusSettingsStorage) o0).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.N0.PlusState$t.e;
                case 2:
                    return o0;
            }
        }
    }

    /** f(LN0/l;)V */
    public static void f(Object self, Object event) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    event = ((api.z.AdGuardEventsPropertiesProvider) self).recalculationCallback;
                    if (event == null) { block = 2; continue; }
                case 1:
                    o0 = api.J3.EventPropertiesRecalculationType.Licensing;
                    ((api.kotlin.jvm.functions.Function1) event).invoke(o0);
                case 2:
                    return;
            }
        }
    }

    /** g(LJ3/i;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.z.AdGuardEventsPropertiesProvider) self).getCachedPlusState();
                    i1 = (o0 instanceof api.N0.PlusState$n ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.N0.PlusState$n.class);
                    o0 = ((api.N0.PlusState$n) o0).b();
                    o1 = api.N0.PlusState$l$a.e;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.J3.EventSubscriptionDuration.Lifetime;
                    block = 44; continue;
                case 3:
                    o1 = api.N0.PlusState$l$b.e;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = (o0 instanceof api.N0.PlusState$l$c ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.J3.EventSubscriptionDuration.Other;
                    block = 44; continue;
                case 7:
                    i0 = (o0 instanceof api.N0.PlusState$l$d ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = api.J3.EventSubscriptionDuration.Other;
                    block = 44; continue;
                case 9:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 10:
                    i1 = (o0 instanceof api.N0.PlusState$o ? 1 : 0);
                    i2 = 2;
                    i3 = 1;
                    if (i1 == 0) { block = 16; continue; }
                case 11:
                    o0 = bridge.Runtime.cast(o0, api.N0.PlusState$o.class);
                    o0 = ((api.N0.PlusState$o) o0).f();
                    o1 = api.z.AdGuardEventsPropertiesProvider$b.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    if (i0 == i3) { block = 15; continue; }
                case 12:
                    if (i0 != i2) { block = 14; continue; }
                case 13:
                    o0 = api.J3.EventSubscriptionDuration.Annual;
                    block = 44; continue;
                case 14:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 15:
                    o0 = api.J3.EventSubscriptionDuration.Monthly;
                    block = 44; continue;
                case 16:
                    i1 = (o0 instanceof api.N0.PlusState$p ? 1 : 0);
                    if (i1 == 0) { block = 22; continue; }
                case 17:
                    o0 = bridge.Runtime.cast(o0, api.N0.PlusState$p.class);
                    o0 = ((api.N0.PlusState$p) o0).f();
                    o1 = api.z.AdGuardEventsPropertiesProvider$b.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    if (i0 == i3) { block = 21; continue; }
                case 18:
                    if (i0 != i2) { block = 20; continue; }
                case 19:
                    o0 = api.J3.EventSubscriptionDuration.Annual;
                    block = 44; continue;
                case 20:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 21:
                    o0 = api.J3.EventSubscriptionDuration.Monthly;
                    block = 44; continue;
                case 22:
                    o1 = api.N0.PlusState$d.e;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    block = 43; continue;
                case 24:
                    o1 = api.N0.PlusState$a.e;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    block = 43; continue;
                case 26:
                    o1 = api.N0.PlusState$t.e;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 28; continue; }
                case 27:
                    block = 43; continue;
                case 28:
                    i1 = (o0 instanceof api.N0.PlusState$j ? 1 : 0);
                    if (i1 == 0) { block = 30; continue; }
                case 29:
                    block = 43; continue;
                case 30:
                    i1 = (o0 instanceof api.N0.PlusState$c ? 1 : 0);
                    if (i1 == 0) { block = 32; continue; }
                case 31:
                    block = 43; continue;
                case 32:
                    i1 = (o0 instanceof api.N0.PlusState$k ? 1 : 0);
                    if (i1 == 0) { block = 34; continue; }
                case 33:
                    block = 43; continue;
                case 34:
                    i1 = (o0 instanceof api.N0.PlusState$i ? 1 : 0);
                    if (i1 == 0) { block = 36; continue; }
                case 35:
                    block = 43; continue;
                case 36:
                    i1 = (o0 instanceof api.N0.PlusState$b ? 1 : 0);
                    if (i1 == 0) { block = 38; continue; }
                case 37:
                    block = 43; continue;
                case 38:
                    i1 = (o0 instanceof api.N0.PlusState$e ? 1 : 0);
                    if (i1 == 0) { block = 40; continue; }
                case 39:
                    block = 43; continue;
                case 40:
                    i1 = (o0 instanceof api.N0.PlusState$s ? 1 : 0);
                    if (i1 == 0) { block = 42; continue; }
                case 41:
                    block = 43; continue;
                case 42:
                    i0 = (o0 instanceof api.N0.PlusState$f ? 1 : 0);
                    if (i0 == 0) { block = 76; continue; }
                case 43:
                    o0 = api.J3.EventSubscriptionDuration.Other;
                case 44:
                    ((api.J3.EventPropertiesBundle) arg1).setSubscriptionDuration(o0);
                    o0 = ((api.z.AdGuardEventsPropertiesProvider) self).buildAuthenticity;
                    o0 = ((api.x5.BuildAuthenticity$c) o0).a();
                    o1 = api.java.lang.Boolean.FALSE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 != 0) { block = 74; continue; }
                case 45:
                    o0 = ((api.z.AdGuardEventsPropertiesProvider) self).getCachedPlusState();
                    o1 = api.N0.PlusState$t.e;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 47; continue; }
                case 46:
                    block = 60; continue;
                case 47:
                    i1 = (o0 instanceof api.N0.PlusState$b ? 1 : 0);
                    if (i1 == 0) { block = 49; continue; }
                case 48:
                    block = 60; continue;
                case 49:
                    o1 = api.N0.PlusState$d.e;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 51; continue; }
                case 50:
                    block = 60; continue;
                case 51:
                    o1 = api.N0.PlusState$a.e;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 53; continue; }
                case 52:
                    block = 60; continue;
                case 53:
                    i1 = (o0 instanceof api.N0.PlusState$i ? 1 : 0);
                    if (i1 == 0) { block = 55; continue; }
                case 54:
                    block = 60; continue;
                case 55:
                    i1 = (o0 instanceof api.N0.PlusState$j ? 1 : 0);
                    if (i1 == 0) { block = 57; continue; }
                case 56:
                    block = 60; continue;
                case 57:
                    i1 = (o0 instanceof api.N0.PlusState$c ? 1 : 0);
                    if (i1 == 0) { block = 59; continue; }
                case 58:
                    block = 60; continue;
                case 59:
                    i1 = (o0 instanceof api.N0.PlusState$k ? 1 : 0);
                    if (i1 == 0) { block = 61; continue; }
                case 60:
                    o0 = api.J3.EventLicenseStatus.Free;
                    block = 75; continue;
                case 61:
                    i1 = (o0 instanceof api.N0.PlusState$f ? 1 : 0);
                    if (i1 == 0) { block = 63; continue; }
                case 62:
                    block = 64; continue;
                case 63:
                    i1 = (o0 instanceof api.N0.PlusState$s ? 1 : 0);
                    if (i1 == 0) { block = 65; continue; }
                case 64:
                    o0 = api.J3.EventLicenseStatus.Trial;
                    block = 75; continue;
                case 65:
                    i1 = (o0 instanceof api.N0.PlusState$n ? 1 : 0);
                    if (i1 == 0) { block = 67; continue; }
                case 66:
                    block = 72; continue;
                case 67:
                    i1 = (o0 instanceof api.N0.PlusState$o ? 1 : 0);
                    if (i1 == 0) { block = 69; continue; }
                case 68:
                    block = 72; continue;
                case 69:
                    i1 = (o0 instanceof api.N0.PlusState$p ? 1 : 0);
                    if (i1 == 0) { block = 71; continue; }
                case 70:
                    block = 72; continue;
                case 71:
                    i0 = (o0 instanceof api.N0.PlusState$e ? 1 : 0);
                    if (i0 == 0) { block = 73; continue; }
                case 72:
                    o0 = api.J3.EventLicenseStatus.Premium;
                    block = 75; continue;
                case 73:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 74:
                    o0 = api.J3.EventLicenseStatus.Mod;
                case 75:
                    ((api.J3.EventPropertiesBundle) arg1).setLicenseStatus(o0);
                    return;
                case 76:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
