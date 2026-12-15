package lowered.L0;

/** MobileStatusResponse.kt (L0.f) */
public final class MobileStatusResponse {
    /** LL0/f$a; */
    public static Object u;
    /** LL0/e; */
    public Object status;
    /** LL0/c; */
    public Object licenseKeyStatus;
    public String licenseKey;
    public String licenseKeyOwner;
    /** LL0/d; */
    public Object licenseType;
    public int licenseDevicesCount;
    public int licenseMaxDevicesCount;
    public boolean lifetime;
    public boolean trial;
    public String countryCode;
    /** Ljava/util/Date; */
    public Object expirationDate;
    /** LL0/g; */
    public Object subscriptionStatusResponse;
    /** LL0/a; */
    public Object extTrialInfo;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.L0.MobileStatusResponse$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.L0.MobileStatusResponse$a) o0).$init(o1);
        api.L0.MobileStatusResponse.u = o0;
        return;
    }

    /** <init>(LL0/e;LL0/c;Ljava/lang/String;Ljava/lang/String;LL0/d;IIZZLjava/lang/String;Ljava/util/Date;LL0/g;LL0/a;)V */
    public static void initialize(Object self, Object status, Object licenseKeyStatus, Object licenseKey, Object licenseKeyOwner, Object licenseType, int licenseDevicesCount, int licenseMaxDevicesCount, int lifetime, int trial, Object countryCode, Object expirationDate, Object subscriptionStatusResponse, Object extTrialInfo) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.L0.MobileStatusResponse) self).status = status;
        ((api.L0.MobileStatusResponse) self).licenseKeyStatus = licenseKeyStatus;
        ((api.L0.MobileStatusResponse) self).licenseKey = licenseKey;
        ((api.L0.MobileStatusResponse) self).licenseKeyOwner = licenseKeyOwner;
        ((api.L0.MobileStatusResponse) self).licenseType = licenseType;
        ((api.L0.MobileStatusResponse) self).licenseDevicesCount = licenseDevicesCount;
        ((api.L0.MobileStatusResponse) self).licenseMaxDevicesCount = licenseMaxDevicesCount;
        ((api.L0.MobileStatusResponse) self).lifetime = lifetime;
        ((api.L0.MobileStatusResponse) self).trial = trial;
        ((api.L0.MobileStatusResponse) self).countryCode = countryCode;
        ((api.L0.MobileStatusResponse) self).expirationDate = expirationDate;
        ((api.L0.MobileStatusResponse) self).subscriptionStatusResponse = subscriptionStatusResponse;
        ((api.L0.MobileStatusResponse) self).extTrialInfo = extTrialInfo;
        return;
    }

    /** a()Ljava/util/Date; */
    public static Object getExpirationDate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L0.MobileStatusResponse) self).expirationDate;
        return o0;
    }

    /** b()LL0/a; */
    public static Object getExtTrialInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L0.MobileStatusResponse) self).extTrialInfo;
        return o0;
    }

    /** c()I */
    public static int getLicenseDevicesCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.L0.MobileStatusResponse) self).licenseDevicesCount;
        return i0;
    }

    /** d()Ljava/lang/String; */
    public static Object getLicenseKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L0.MobileStatusResponse) self).licenseKey;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object getLicenseKeyOwner(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L0.MobileStatusResponse) self).licenseKeyOwner;
        return o0;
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
                    i1 = (other instanceof api.L0.MobileStatusResponse ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.L0.MobileStatusResponse.class);
                    o1 = ((api.L0.MobileStatusResponse) self).status;
                    o3 = ((api.L0.MobileStatusResponse) other).status;
                    if (o1 == o3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.L0.MobileStatusResponse) self).licenseKeyStatus;
                    o3 = ((api.L0.MobileStatusResponse) other).licenseKeyStatus;
                    if (o1 == o3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.L0.MobileStatusResponse) self).licenseKey;
                    o3 = ((api.L0.MobileStatusResponse) other).licenseKey;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.L0.MobileStatusResponse) self).licenseKeyOwner;
                    o3 = ((api.L0.MobileStatusResponse) other).licenseKeyOwner;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.L0.MobileStatusResponse) self).licenseType;
                    o3 = ((api.L0.MobileStatusResponse) other).licenseType;
                    if (o1 == o3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.L0.MobileStatusResponse) self).licenseDevicesCount;
                    i3 = ((api.L0.MobileStatusResponse) other).licenseDevicesCount;
                    if (i1 == i3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i1 = ((api.L0.MobileStatusResponse) self).licenseMaxDevicesCount;
                    i3 = ((api.L0.MobileStatusResponse) other).licenseMaxDevicesCount;
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.L0.MobileStatusResponse) self).lifetime;
                    i3 = ((api.L0.MobileStatusResponse) other).lifetime;
                    if (i1 == i3) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    i1 = ((api.L0.MobileStatusResponse) self).trial;
                    i3 = ((api.L0.MobileStatusResponse) other).trial;
                    if (i1 == i3) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.L0.MobileStatusResponse) self).countryCode;
                    o3 = ((api.L0.MobileStatusResponse) other).countryCode;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o1 = ((api.L0.MobileStatusResponse) self).expirationDate;
                    o3 = ((api.L0.MobileStatusResponse) other).expirationDate;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    o1 = ((api.L0.MobileStatusResponse) self).subscriptionStatusResponse;
                    o3 = ((api.L0.MobileStatusResponse) other).subscriptionStatusResponse;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    o1 = ((api.L0.MobileStatusResponse) self).extTrialInfo;
                    other = ((api.L0.MobileStatusResponse) other).extTrialInfo;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    return i0;
            }
        }
    }

    /** f()LL0/c; */
    public static Object getLicenseKeyStatus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L0.MobileStatusResponse) self).licenseKeyStatus;
        return o0;
    }

    /** g()I */
    public static int getLicenseMaxDevicesCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.L0.MobileStatusResponse) self).licenseMaxDevicesCount;
        return i0;
    }

    /** h()LL0/d; */
    public static Object getLicenseType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L0.MobileStatusResponse) self).licenseType;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L0.MobileStatusResponse) self).status;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.L0.MobileStatusResponse) self).licenseKeyStatus;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L0.MobileStatusResponse) self).licenseKey;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L0.MobileStatusResponse) self).licenseKeyOwner;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L0.MobileStatusResponse) self).licenseType;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i2 = ((api.L0.MobileStatusResponse) self).licenseDevicesCount;
                    i2 = api.java.lang.Integer.$hashCode(i2);
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i2 = ((api.L0.MobileStatusResponse) self).licenseMaxDevicesCount;
                    i2 = api.java.lang.Integer.$hashCode(i2);
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i2 = ((api.L0.MobileStatusResponse) self).lifetime;
                    i2 = api.java.lang.Boolean.$hashCode(i2);
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i2 = ((api.L0.MobileStatusResponse) self).trial;
                    i2 = api.java.lang.Boolean.$hashCode(i2);
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L0.MobileStatusResponse) self).countryCode;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    i2 = i1;
                    block = 18; continue;
                case 17:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 18:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L0.MobileStatusResponse) self).expirationDate;
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    i2 = i1;
                    block = 21; continue;
                case 20:
                    i2 = ((api.java.util.Date) o2).$hashCode();
                case 21:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L0.MobileStatusResponse) self).subscriptionStatusResponse;
                    if (o2 != null) { block = 23; continue; }
                case 22:
                    i2 = i1;
                    block = 24; continue;
                case 23:
                    i2 = ((api.L0.SubscriptionStatusResponse) o2).$hashCode();
                case 24:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L0.MobileStatusResponse) self).extTrialInfo;
                    if (o2 != null) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    i1 = ((api.L0.ExtTrialInfo) o2).$hashCode();
                case 27:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Z */
    public static int getLifetime(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.L0.MobileStatusResponse) self).lifetime;
        return i0;
    }

    /** j()LL0/e; */
    public static Object getStatus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L0.MobileStatusResponse) self).status;
        return o0;
    }

    /** k()LL0/g; */
    public static Object getSubscriptionStatusResponse(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L0.MobileStatusResponse) self).subscriptionStatusResponse;
        return o0;
    }

    /** l()Z */
    public static int getTrial(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.L0.MobileStatusResponse) self).trial;
        return i0;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = "license_key";
                    o1 = ((api.L0.MobileStatusResponse) self).licenseKey;
                    ((api.c4.SerializedJsonView) view).e(o0, o1);
                    o0 = "license_key_owner";
                    o1 = ((api.L0.MobileStatusResponse) self).licenseKeyOwner;
                    ((api.c4.SerializedJsonView) view).e(o0, o1);
                    i0 = ((api.L0.MobileStatusResponse) self).licenseDevicesCount;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "license_devices_count";
                    ((api.c4.SerializedJsonView) view).j(o1, o0);
                    i0 = ((api.L0.MobileStatusResponse) self).licenseMaxDevicesCount;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "license_max_devices_count";
                    ((api.c4.SerializedJsonView) view).j(o1, o0);
                    i0 = ((api.L0.MobileStatusResponse) self).lifetime;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "lifetime";
                    ((api.c4.SerializedJsonView) view).o(o1, o0);
                    i0 = ((api.L0.MobileStatusResponse) self).trial;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "license_trial";
                    ((api.c4.SerializedJsonView) view).o(o1, o0);
                    o0 = "country_code";
                    o1 = ((api.L0.MobileStatusResponse) self).countryCode;
                    ((api.c4.SerializedJsonView) view).e(o0, o1);
                    o0 = ((api.L0.MobileStatusResponse) self).expirationDate;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.util.Date) o0).getTime();
                    o0 = api.java.lang.Long.valueOf(l0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = "expiration_time_millis";
                    ((api.c4.SerializedJsonView) view).f(o1, o0);
                    o0 = ((api.L0.MobileStatusResponse) self).subscriptionStatusResponse;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = "subscription";
                    ((api.c4.SerializedJsonView) view).c(o1, o0);
                case 5:
                    o0 = ((api.L0.MobileStatusResponse) self).extTrialInfo;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o1 = "ext_trial_info";
                    ((api.c4.SerializedJsonView) view).c(o1, o0);
                case 7:
                    o0 = ((api.L0.MobileStatusResponse) self).licenseKeyStatus;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o1 = "license_key_status";
                    o0 = ((api.L0.LicenseKeyStatus) o0).getWire();
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                case 9:
                    o0 = ((api.L0.MobileStatusResponse) self).licenseType;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o1 = "license_type";
                    o0 = ((api.L0.MobileLicenseType) o0).getWire();
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                case 11:
                    o0 = ((api.L0.MobileStatusResponse) self).status;
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    o1 = "status";
                    o0 = ((api.L0.MobileStatus) o0).getWire();
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                case 13:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = ((api.L0.MobileStatusResponse) self).status;
        o1 = ((api.L0.MobileStatusResponse) self).licenseKeyStatus;
        o2 = ((api.L0.MobileStatusResponse) self).licenseKey;
        o3 = ((api.L0.MobileStatusResponse) self).licenseKeyOwner;
        o4 = ((api.L0.MobileStatusResponse) self).licenseType;
        i5 = ((api.L0.MobileStatusResponse) self).licenseDevicesCount;
        i6 = ((api.L0.MobileStatusResponse) self).licenseMaxDevicesCount;
        i7 = ((api.L0.MobileStatusResponse) self).lifetime;
        i8 = ((api.L0.MobileStatusResponse) self).trial;
        o9 = ((api.L0.MobileStatusResponse) self).countryCode;
        o10 = ((api.L0.MobileStatusResponse) self).expirationDate;
        o11 = ((api.L0.MobileStatusResponse) self).subscriptionStatusResponse;
        o12 = ((api.L0.MobileStatusResponse) self).extTrialInfo;
        o13 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o13).$init();
        o14 = "MobileStatusResponse(status=";
        ((api.java.lang.StringBuilder) o13).append(o14);
        ((api.java.lang.StringBuilder) o13).append$2(o0);
        o0 = ", licenseKeyStatus=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append$2(o1);
        o0 = ", licenseKey=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(o2);
        o0 = ", licenseKeyOwner=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(o3);
        o0 = ", licenseType=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append$2(o4);
        o0 = ", licenseDevicesCount=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(i5);
        o0 = ", licenseMaxDevicesCount=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(i6);
        o0 = ", lifetime=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append$2(i7);
        o0 = ", trial=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append$2(i8);
        o0 = ", countryCode=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(o9);
        o0 = ", expirationDate=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append$2(o10);
        o0 = ", subscriptionStatusResponse=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append$2(o11);
        o0 = ", extTrialInfo=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append$2(o12);
        o0 = ")";
        ((api.java.lang.StringBuilder) o13).append(o0);
        o0 = ((api.java.lang.StringBuilder) o13).$toString();
        return o0;
    }
}
