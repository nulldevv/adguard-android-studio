package lowered.I2;

/** PermissionsForAutoUpdateViewModel.kt (I2.O$a) */
public final class PermissionsForAutoUpdateViewModel$a {
    /** Lz/d; */
    public Object eventName;
    /** Lz/e; */
    public Object refererPage;

    /** <init>(Lz/d;Lz/e;)V */
    public static void initialize(Object self, Object eventName, Object refererPage) throws Throwable {
        Object o0 = null;
        o0 = "eventName";
        api.kotlin.jvm.internal.Intrinsics.g(eventName, o0);
        o0 = "refererPage";
        api.kotlin.jvm.internal.Intrinsics.g(refererPage, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I2.PermissionsForAutoUpdateViewModel$a) self).eventName = eventName;
        ((api.I2.PermissionsForAutoUpdateViewModel$a) self).refererPage = refererPage;
        return;
    }

    /** a()Lz/d; */
    public static Object getEventName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.PermissionsForAutoUpdateViewModel$a) self).eventName;
        return o0;
    }

    /** b()Lz/e; */
    public static Object getRefererPage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.PermissionsForAutoUpdateViewModel$a) self).refererPage;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.I2.PermissionsForAutoUpdateViewModel$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.I2.PermissionsForAutoUpdateViewModel$a.class);
                    o1 = ((api.I2.PermissionsForAutoUpdateViewModel$a) self).eventName;
                    o3 = ((api.I2.PermissionsForAutoUpdateViewModel$a) other).eventName;
                    if (o1 == o3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.I2.PermissionsForAutoUpdateViewModel$a) self).refererPage;
                    other = ((api.I2.PermissionsForAutoUpdateViewModel$a) other).refererPage;
                    if (o1 == other) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.I2.PermissionsForAutoUpdateViewModel$a) self).eventName;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.I2.PermissionsForAutoUpdateViewModel$a) self).refererPage;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.I2.PermissionsForAutoUpdateViewModel$a) self).eventName;
        o1 = ((api.I2.PermissionsForAutoUpdateViewModel$a) self).refererPage;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "BatterySettingsDialogShownEvent(eventName=";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(o0);
        o0 = ", refererPage=";
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append$2(o1);
        o0 = ")";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }
}
