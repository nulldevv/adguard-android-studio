package lowered.J3;

/** EventPropertiesBundle.kt (J3.i) */
public final class EventPropertiesBundle {
    /** Ljava/lang/Boolean; */
    public Object loggedIn;
    /** LJ3/f; */
    public Object licenseStatus;
    /** LJ3/m; */
    public Object subscriptionDuration;
    /** LJ3/a; */
    public Object appExclusions;
    /** LJ3/r; */
    public Object websiteExclusions;
    /** LJ3/e; */
    public Object killSwitch;
    /** LJ3/l; */
    public Object retentionCohort;
    public String operatingMode;
    public String experiment1;
    public String experiment2;
    public String experiment3;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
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
        o0 = self;
        ((api.J3.EventPropertiesBundle) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, i12, o13);
        return;
    }

    /** <init>(Ljava/lang/Boolean;LJ3/f;LJ3/m;LJ3/a;LJ3/r;LJ3/e;LJ3/l;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object loggedIn, Object licenseStatus, Object subscriptionDuration, Object appExclusions, Object websiteExclusions, Object killSwitch, Object retentionCohort, Object operatingMode, Object experiment1, Object experiment2, Object experiment3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.J3.EventPropertiesBundle) self).loggedIn = loggedIn;
        ((api.J3.EventPropertiesBundle) self).licenseStatus = licenseStatus;
        ((api.J3.EventPropertiesBundle) self).subscriptionDuration = subscriptionDuration;
        ((api.J3.EventPropertiesBundle) self).appExclusions = appExclusions;
        ((api.J3.EventPropertiesBundle) self).websiteExclusions = websiteExclusions;
        ((api.J3.EventPropertiesBundle) self).killSwitch = killSwitch;
        ((api.J3.EventPropertiesBundle) self).retentionCohort = retentionCohort;
        ((api.J3.EventPropertiesBundle) self).operatingMode = operatingMode;
        ((api.J3.EventPropertiesBundle) self).experiment1 = experiment1;
        ((api.J3.EventPropertiesBundle) self).experiment2 = experiment2;
        ((api.J3.EventPropertiesBundle) self).experiment3 = experiment3;
        return;
    }

    /** <init>(Ljava/lang/Boolean;LJ3/f;LJ3/m;LJ3/a;LJ3/r;LJ3/e;LJ3/l;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, int arg12, Object arg13) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, oA12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg12;
                    i1 = i0 & 1;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = o2;
                    block = 3; continue;
                case 2:
                    o1 = arg1;
                case 3:
                    i3 = i0 & 2;
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = o2;
                    block = 6; continue;
                case 5:
                    o3 = arg2;
                case 6:
                    i4 = i0 & 4;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o4 = o2;
                    block = 9; continue;
                case 8:
                    o4 = arg3;
                case 9:
                    i5 = i0 & 8;
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = o2;
                    block = 12; continue;
                case 11:
                    o5 = arg4;
                case 12:
                    i6 = i0 & 16;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o6 = o2;
                    block = 15; continue;
                case 14:
                    o6 = arg5;
                case 15:
                    i7 = i0 & 32;
                    if (i7 == 0) { block = 17; continue; }
                case 16:
                    o7 = o2;
                    block = 18; continue;
                case 17:
                    o7 = arg6;
                case 18:
                    i8 = i0 & 64;
                    if (i8 == 0) { block = 20; continue; }
                case 19:
                    o8 = o2;
                    block = 21; continue;
                case 20:
                    o8 = arg7;
                case 21:
                    i9 = i0 & 128;
                    if (i9 == 0) { block = 23; continue; }
                case 22:
                    o9 = o2;
                    block = 24; continue;
                case 23:
                    o9 = arg8;
                case 24:
                    i10 = i0 & 256;
                    if (i10 == 0) { block = 26; continue; }
                case 25:
                    o10 = o2;
                    block = 27; continue;
                case 26:
                    o10 = arg9;
                case 27:
                    i11 = i0 & 512;
                    if (i11 == 0) { block = 29; continue; }
                case 28:
                    o11 = o2;
                    block = 30; continue;
                case 29:
                    o11 = arg10;
                case 30:
                    i0 = i0 & 1024;
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    block = 33; continue;
                case 32:
                    o2 = arg11;
                case 33:
                    arg1 = self;
                    arg2 = o1;
                    arg3 = o3;
                    arg4 = o4;
                    arg5 = o5;
                    arg6 = o6;
                    arg7 = o7;
                    arg8 = o8;
                    arg9 = o9;
                    arg10 = o10;
                    arg11 = o11;
                    oA12 = o2;
                    ((api.J3.EventPropertiesBundle) arg1).$init(arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11, oA12);
                    return;
            }
        }
    }

    /** a()LJ3/a; */
    public static Object getAppExclusions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J3.EventPropertiesBundle) self).appExclusions;
        return o0;
    }

    /** b()LJ3/e; */
    public static Object getKillSwitch(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J3.EventPropertiesBundle) self).killSwitch;
        return o0;
    }

    /** c()LJ3/f; */
    public static Object getLicenseStatus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J3.EventPropertiesBundle) self).licenseStatus;
        return o0;
    }

    /** d()Ljava/lang/Boolean; */
    public static Object getLoggedIn(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J3.EventPropertiesBundle) self).loggedIn;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object getOperatingMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J3.EventPropertiesBundle) self).operatingMode;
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
                    i1 = (other instanceof api.J3.EventPropertiesBundle ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.J3.EventPropertiesBundle.class);
                    o1 = ((api.J3.EventPropertiesBundle) self).loggedIn;
                    o3 = ((api.J3.EventPropertiesBundle) other).loggedIn;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.J3.EventPropertiesBundle) self).licenseStatus;
                    o3 = ((api.J3.EventPropertiesBundle) other).licenseStatus;
                    if (o1 == o3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.J3.EventPropertiesBundle) self).subscriptionDuration;
                    o3 = ((api.J3.EventPropertiesBundle) other).subscriptionDuration;
                    if (o1 == o3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.J3.EventPropertiesBundle) self).appExclusions;
                    o3 = ((api.J3.EventPropertiesBundle) other).appExclusions;
                    if (o1 == o3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.J3.EventPropertiesBundle) self).websiteExclusions;
                    o3 = ((api.J3.EventPropertiesBundle) other).websiteExclusions;
                    if (o1 == o3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.J3.EventPropertiesBundle) self).killSwitch;
                    o3 = ((api.J3.EventPropertiesBundle) other).killSwitch;
                    if (o1 == o3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.J3.EventPropertiesBundle) self).retentionCohort;
                    o3 = ((api.J3.EventPropertiesBundle) other).retentionCohort;
                    if (o1 == o3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.J3.EventPropertiesBundle) self).operatingMode;
                    o3 = ((api.J3.EventPropertiesBundle) other).operatingMode;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.J3.EventPropertiesBundle) self).experiment1;
                    o3 = ((api.J3.EventPropertiesBundle) other).experiment1;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.J3.EventPropertiesBundle) self).experiment2;
                    o3 = ((api.J3.EventPropertiesBundle) other).experiment2;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o1 = ((api.J3.EventPropertiesBundle) self).experiment3;
                    other = ((api.J3.EventPropertiesBundle) other).experiment3;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    return i0;
            }
        }
    }

    /** f()LJ3/l; */
    public static Object getRetentionCohort(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J3.EventPropertiesBundle) self).retentionCohort;
        return o0;
    }

    /** g()LJ3/m; */
    public static Object getSubscriptionDuration(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J3.EventPropertiesBundle) self).subscriptionDuration;
        return o0;
    }

    /** h()LJ3/r; */
    public static Object getWebsiteExclusions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J3.EventPropertiesBundle) self).websiteExclusions;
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
                    o0 = ((api.J3.EventPropertiesBundle) self).loggedIn;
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
                    o2 = ((api.J3.EventPropertiesBundle) self).licenseStatus;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.J3.EventPropertiesBundle) self).subscriptionDuration;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.J3.EventPropertiesBundle) self).appExclusions;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.J3.EventPropertiesBundle) self).websiteExclusions;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.J3.EventPropertiesBundle) self).killSwitch;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    i2 = i1;
                    block = 18; continue;
                case 17:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 18:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.J3.EventPropertiesBundle) self).retentionCohort;
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    i2 = i1;
                    block = 21; continue;
                case 20:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 21:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.J3.EventPropertiesBundle) self).operatingMode;
                    if (o2 != null) { block = 23; continue; }
                case 22:
                    i2 = i1;
                    block = 24; continue;
                case 23:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 24:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.J3.EventPropertiesBundle) self).experiment1;
                    if (o2 != null) { block = 26; continue; }
                case 25:
                    i2 = i1;
                    block = 27; continue;
                case 26:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 27:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.J3.EventPropertiesBundle) self).experiment2;
                    if (o2 != null) { block = 29; continue; }
                case 28:
                    i2 = i1;
                    block = 30; continue;
                case 29:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 30:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.J3.EventPropertiesBundle) self).experiment3;
                    if (o2 != null) { block = 32; continue; }
                case 31:
                    block = 33; continue;
                case 32:
                    i1 = ((api.java.lang.String) o2).$hashCode();
                case 33:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i(LJ3/f;)V */
    public static void setLicenseStatus(Object self, Object arg1) throws Throwable {
        ((api.J3.EventPropertiesBundle) self).licenseStatus = arg1;
        return;
    }

    /** j(LJ3/l;)V */
    public static void setRetentionCohort(Object self, Object arg1) throws Throwable {
        ((api.J3.EventPropertiesBundle) self).retentionCohort = arg1;
        return;
    }

    /** k(LJ3/m;)V */
    public static void setSubscriptionDuration(Object self, Object arg1) throws Throwable {
        ((api.J3.EventPropertiesBundle) self).subscriptionDuration = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        o0 = ((api.J3.EventPropertiesBundle) self).loggedIn;
        o1 = ((api.J3.EventPropertiesBundle) self).licenseStatus;
        o2 = ((api.J3.EventPropertiesBundle) self).subscriptionDuration;
        o3 = ((api.J3.EventPropertiesBundle) self).appExclusions;
        o4 = ((api.J3.EventPropertiesBundle) self).websiteExclusions;
        o5 = ((api.J3.EventPropertiesBundle) self).killSwitch;
        o6 = ((api.J3.EventPropertiesBundle) self).retentionCohort;
        o7 = ((api.J3.EventPropertiesBundle) self).operatingMode;
        o8 = ((api.J3.EventPropertiesBundle) self).experiment1;
        o9 = ((api.J3.EventPropertiesBundle) self).experiment2;
        o10 = ((api.J3.EventPropertiesBundle) self).experiment3;
        o11 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o11).$init();
        o12 = "EventPropertiesBundle(loggedIn=";
        ((api.java.lang.StringBuilder) o11).append(o12);
        ((api.java.lang.StringBuilder) o11).append$2(o0);
        o0 = ", licenseStatus=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o1);
        o0 = ", subscriptionDuration=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o2);
        o0 = ", appExclusions=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o3);
        o0 = ", websiteExclusions=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o4);
        o0 = ", killSwitch=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o5);
        o0 = ", retentionCohort=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o6);
        o0 = ", operatingMode=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o7);
        o0 = ", experiment1=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o8);
        o0 = ", experiment2=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o9);
        o0 = ", experiment3=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o10);
        o0 = ")";
        ((api.java.lang.StringBuilder) o11).append(o0);
        o0 = ((api.java.lang.StringBuilder) o11).$toString();
        return o0;
    }
}
