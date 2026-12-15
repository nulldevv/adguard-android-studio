package lowered.N0;

/** PlusState.kt (N0.k$c) */
public final class PlusState$c {
    public String licenseKey;
    /** Ljava/util/Date; */
    public Object expirationDate;
    public String licenseKeyOwner;
    /** LL0/a; */
    public Object extTrialInfo;
    public int licenseDevicesCount;
    public int licenseMaxDevicesCount;

    /** <init>(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;LL0/a;II)V */
    public static void initialize(Object self, Object licenseKey, Object expirationDate, Object licenseKeyOwner, Object extTrialInfo, int licenseDevicesCount, int licenseMaxDevicesCount) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.N0.PlusState$c) self).licenseKey = licenseKey;
        ((api.N0.PlusState$c) self).expirationDate = expirationDate;
        ((api.N0.PlusState$c) self).licenseKeyOwner = licenseKeyOwner;
        ((api.N0.PlusState$c) self).extTrialInfo = extTrialInfo;
        ((api.N0.PlusState$c) self).licenseDevicesCount = licenseDevicesCount;
        ((api.N0.PlusState$c) self).licenseMaxDevicesCount = licenseMaxDevicesCount;
        return;
    }

    /** a()Ljava/util/Date; */
    public static Object getExpirationDate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.PlusState$c) self).expirationDate;
        return o0;
    }

    /** b()I */
    public static int getLicenseDevicesCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.N0.PlusState$c) self).licenseDevicesCount;
        return i0;
    }

    /** c()Ljava/lang/String; */
    public static Object getLicenseKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.PlusState$c) self).licenseKey;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object getLicenseKeyOwner(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.PlusState$c) self).licenseKeyOwner;
        return o0;
    }

    /** e()I */
    public static int getLicenseMaxDevicesCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.N0.PlusState$c) self).licenseMaxDevicesCount;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.N0.PlusState$c ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.N0.PlusState$c.class);
                    o1 = ((api.N0.PlusState$c) self).licenseKey;
                    o3 = ((api.N0.PlusState$c) other).licenseKey;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.N0.PlusState$c) self).expirationDate;
                    o3 = ((api.N0.PlusState$c) other).expirationDate;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.N0.PlusState$c) self).licenseKeyOwner;
                    o3 = ((api.N0.PlusState$c) other).licenseKeyOwner;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.N0.PlusState$c) self).extTrialInfo;
                    o3 = ((api.N0.PlusState$c) other).extTrialInfo;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    i1 = ((api.N0.PlusState$c) self).licenseDevicesCount;
                    i3 = ((api.N0.PlusState$c) other).licenseDevicesCount;
                    if (i1 == i3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.N0.PlusState$c) self).licenseMaxDevicesCount;
                    iA1 = ((api.N0.PlusState$c) other).licenseMaxDevicesCount;
                    if (i1 == iA1) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N0.PlusState$c) self).licenseKey;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.String) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.N0.PlusState$c) self).expirationDate;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.util.Date) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.N0.PlusState$c) self).licenseKeyOwner;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.N0.PlusState$c) self).extTrialInfo;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i1 = ((api.L0.ExtTrialInfo) o2).$hashCode();
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.N0.PlusState$c) self).licenseDevicesCount;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.N0.PlusState$c) self).licenseMaxDevicesCount;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        api.N0.PlusState$h.a(self, arg1);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i4 = 0, i5 = 0;
        o0 = ((api.N0.PlusState$c) self).licenseKey;
        o1 = ((api.N0.PlusState$c) self).expirationDate;
        o2 = ((api.N0.PlusState$c) self).licenseKeyOwner;
        o3 = ((api.N0.PlusState$c) self).extTrialInfo;
        i4 = ((api.N0.PlusState$c) self).licenseDevicesCount;
        i5 = ((api.N0.PlusState$c) self).licenseMaxDevicesCount;
        o6 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o6).$init();
        o7 = "BlockedTrial(licenseKey=";
        ((api.java.lang.StringBuilder) o6).append(o7);
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ", expirationDate=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o1);
        o0 = ", licenseKeyOwner=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append(o2);
        o0 = ", extTrialInfo=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o3);
        o0 = ", licenseDevicesCount=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append(i4);
        o0 = ", licenseMaxDevicesCount=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append(i5);
        o0 = ")";
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ((api.java.lang.StringBuilder) o6).$toString();
        return o0;
    }
}
