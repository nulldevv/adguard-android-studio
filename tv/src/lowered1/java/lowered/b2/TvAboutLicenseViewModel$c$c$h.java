package lowered.b2;

/** TvAboutLicenseViewModel.kt (b2.a$c$c$h) */
public final class TvAboutLicenseViewModel$c$c$h {
    /** Ljava/util/Date; */
    public Object expirationDate;
    /** Ljava/lang/Integer; */
    public Object licenseDeviceCount;
    /** Ljava/lang/Integer; */
    public Object licenseMaxDeviceCount;
    public String licenseKeyOwner;
    public String licenseKey;

    /** <init>(Ljava/util/Date;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object expirationDate, Object licenseDeviceCount, Object licenseMaxDeviceCount, Object licenseKeyOwner, Object licenseKey) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.b2.TvAboutLicenseViewModel$c$c) self).$init(o0);
        ((api.b2.TvAboutLicenseViewModel$c$c$h) self).expirationDate = expirationDate;
        ((api.b2.TvAboutLicenseViewModel$c$c$h) self).licenseDeviceCount = licenseDeviceCount;
        ((api.b2.TvAboutLicenseViewModel$c$c$h) self).licenseMaxDeviceCount = licenseMaxDeviceCount;
        ((api.b2.TvAboutLicenseViewModel$c$c$h) self).licenseKeyOwner = licenseKeyOwner;
        ((api.b2.TvAboutLicenseViewModel$c$c$h) self).licenseKey = licenseKey;
        return;
    }

    /** a()Ljava/util/Date; */
    public static Object getExpirationDate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvAboutLicenseViewModel$c$c$h) self).expirationDate;
        return o0;
    }

    /** b()Ljava/lang/Integer; */
    public static Object getLicenseDeviceCount(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvAboutLicenseViewModel$c$c$h) self).licenseDeviceCount;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object getLicenseKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvAboutLicenseViewModel$c$c$h) self).licenseKey;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object getLicenseKeyOwner(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvAboutLicenseViewModel$c$c$h) self).licenseKeyOwner;
        return o0;
    }

    /** e()Ljava/lang/Integer; */
    public static Object getLicenseMaxDeviceCount(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvAboutLicenseViewModel$c$c$h) self).licenseMaxDeviceCount;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.b2.TvAboutLicenseViewModel$c$c$h ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.b2.TvAboutLicenseViewModel$c$c$h.class);
                    o1 = ((api.b2.TvAboutLicenseViewModel$c$c$h) self).expirationDate;
                    o3 = ((api.b2.TvAboutLicenseViewModel$c$c$h) other).expirationDate;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.b2.TvAboutLicenseViewModel$c$c$h) self).licenseDeviceCount;
                    o3 = ((api.b2.TvAboutLicenseViewModel$c$c$h) other).licenseDeviceCount;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.b2.TvAboutLicenseViewModel$c$c$h) self).licenseMaxDeviceCount;
                    o3 = ((api.b2.TvAboutLicenseViewModel$c$c$h) other).licenseMaxDeviceCount;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.b2.TvAboutLicenseViewModel$c$c$h) self).licenseKeyOwner;
                    o3 = ((api.b2.TvAboutLicenseViewModel$c$c$h) other).licenseKeyOwner;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.b2.TvAboutLicenseViewModel$c$c$h) self).licenseKey;
                    other = ((api.b2.TvAboutLicenseViewModel$c$c$h) other).licenseKey;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
                    if (iA1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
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
                    o0 = ((api.b2.TvAboutLicenseViewModel$c$c$h) self).expirationDate;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.util.Date) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.b2.TvAboutLicenseViewModel$c$c$h) self).licenseDeviceCount;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.b2.TvAboutLicenseViewModel$c$c$h) self).licenseMaxDeviceCount;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.b2.TvAboutLicenseViewModel$c$c$h) self).licenseKeyOwner;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.b2.TvAboutLicenseViewModel$c$c$h) self).licenseKey;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i1 = ((api.java.lang.String) o2).$hashCode();
                case 15:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = ((api.b2.TvAboutLicenseViewModel$c$c$h) self).expirationDate;
        o1 = ((api.b2.TvAboutLicenseViewModel$c$c$h) self).licenseDeviceCount;
        o2 = ((api.b2.TvAboutLicenseViewModel$c$c$h) self).licenseMaxDeviceCount;
        o3 = ((api.b2.TvAboutLicenseViewModel$c$c$h) self).licenseKeyOwner;
        o4 = ((api.b2.TvAboutLicenseViewModel$c$c$h) self).licenseKey;
        o5 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o5).$init();
        o6 = "Trial(expirationDate=";
        ((api.java.lang.StringBuilder) o5).append(o6);
        ((api.java.lang.StringBuilder) o5).append$2(o0);
        o0 = ", licenseDeviceCount=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o1);
        o0 = ", licenseMaxDeviceCount=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o2);
        o0 = ", licenseKeyOwner=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append(o3);
        o0 = ", licenseKey=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append(o4);
        o0 = ")";
        ((api.java.lang.StringBuilder) o5).append(o0);
        o0 = ((api.java.lang.StringBuilder) o5).$toString();
        return o0;
    }
}
