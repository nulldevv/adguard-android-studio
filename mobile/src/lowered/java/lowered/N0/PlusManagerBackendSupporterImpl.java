package lowered.N0;

/** PlusManagerBackendSupporterImpl.kt (N0.h) */
public final class PlusManagerBackendSupporterImpl {
    /** LN0/h$a; */
    public static Object h;
    /** LC3/n; */
    public static Object i;
    /** LD1/h; */
    public Object links;
    /** La1/a; */
    public Object settingsManager;
    /** Landroid/content/Context; */
    public Object context;
    /** LF5/f; */
    public Object localization;
    /** LN0/a; */
    public Object activeProtectionState;
    /** LQ3/a; */
    public Object httpClient;
    /** LX3/c; */
    public Object jsonSerializer;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.N0.PlusManagerBackendSupporterImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.N0.PlusManagerBackendSupporterImpl$a) o0).$init(o1);
        api.N0.PlusManagerBackendSupporterImpl.h = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.N0.PlusManagerBackendSupporterImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.N0.PlusManagerBackendSupporterImpl.i = o0;
        return;
    }

    /** <init>(LD1/h;La1/a;Landroid/content/Context;LF5/f;LN0/a;LQ3/a;LX3/c;)V */
    public static void initialize(Object self, Object links, Object settingsManager, Object context, Object localization, Object activeProtectionState, Object httpClient, Object jsonSerializer) throws Throwable {
        Object o0 = null;
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o0);
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.g(localization, o0);
        o0 = "activeProtectionState";
        api.kotlin.jvm.internal.Intrinsics.g(activeProtectionState, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.Intrinsics.g(httpClient, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.g(jsonSerializer, o0);
        ((api.java.lang.Object) self).$init();
        ((api.N0.PlusManagerBackendSupporterImpl) self).links = links;
        ((api.N0.PlusManagerBackendSupporterImpl) self).settingsManager = settingsManager;
        ((api.N0.PlusManagerBackendSupporterImpl) self).context = context;
        ((api.N0.PlusManagerBackendSupporterImpl) self).localization = localization;
        ((api.N0.PlusManagerBackendSupporterImpl) self).activeProtectionState = activeProtectionState;
        ((api.N0.PlusManagerBackendSupporterImpl) self).httpClient = httpClient;
        ((api.N0.PlusManagerBackendSupporterImpl) self).jsonSerializer = jsonSerializer;
        return;
    }

    /** c(LN0/h;)LN0/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.N0.PlusManagerBackendSupporterImpl) arg1).activeProtectionState;
        return arg1;
    }

    /** d(LN0/h;)Landroid/content/Context; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.N0.PlusManagerBackendSupporterImpl) arg1).context;
        return arg1;
    }

    /** e(LN0/h;)LD1/h; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.N0.PlusManagerBackendSupporterImpl) arg1).links;
        return arg1;
    }

    /** f(LN0/h;)LF5/f; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.N0.PlusManagerBackendSupporterImpl) arg1).localization;
        return arg1;
    }

    /** g(LN0/h;)La1/a; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.N0.PlusManagerBackendSupporterImpl) arg1).settingsManager;
        return arg1;
    }

    /** Y1(Ljava/lang/String;)LN0/f; */
    public static Object Y1(Object self, Object licenseKey) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "licenseKey";
                    api.kotlin.jvm.internal.Intrinsics.g(licenseKey, o0);
                    o0 = ((api.N0.PlusManagerBackendSupporterImpl) self).httpClient;
                    o1 = ((api.N0.PlusManagerBackendSupporterImpl) self).links;
                    o1 = ((api.D1.Links) o1).h();
                    o2 = api.N0.PlusManagerBackendSupporterImpl$c.$allocate();
                    i3 = 2000;
                    ((api.N0.PlusManagerBackendSupporterImpl$c) o2).$init(self, i3, licenseKey);
                    o0 = ((api.Q3.HttpClient) o0).b(o1, o2);
                    o1 = api.N0.PlusManagerBackendSupporterImpl.i;
                    api.x3.HttpResponseExtensions.a(o0, o1);
                    o1 = api.L0.MobileStatusResponse.u;
                    o2 = ((api.N0.PlusManagerBackendSupporterImpl) self).jsonSerializer;
                    o0 = api.Q3.HttpResponseJsonResult.a(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.L0.MobileStatusResponse.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    licenseKey = api.N0.LicenseActivationState$f.a;
                    return licenseKey;
                case 2:
                    o1 = ((api.L0.MobileStatusResponse) o0).getStatus();
                    i2 = -1;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    i1 = i2;
                    block = 5; continue;
                case 4:
                    o3 = api.N0.PlusManagerBackendSupporterImpl$b.a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o3)[i1];
                case 5:
                    if (i1 == i2) { block = 27; continue; }
                case 6:
                    i3 = 1;
                    if (i1 == i3) { block = 26; continue; }
                case 7:
                    i4 = 2;
                    if (i1 == i4) { block = 25; continue; }
                case 8:
                    i5 = 3;
                    if (i1 == i5) { block = 21; continue; }
                case 9:
                    o0 = ((api.L0.MobileStatusResponse) o0).getLicenseKeyStatus();
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o1 = api.N0.PlusManagerBackendSupporterImpl$b.b;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i2 = ((int[]) o1)[i0];
                case 12:
                    if (i2 == i3) { block = 20; continue; }
                case 13:
                    if (i2 == i4) { block = 19; continue; }
                case 14:
                    if (i2 == i5) { block = 18; continue; }
                case 15:
                    i0 = 4;
                    if (i2 == i0) { block = 17; continue; }
                case 16:
                    licenseKey = api.N0.LicenseActivationState$f.a;
                    return licenseKey;
                case 17:
                    o0 = api.N0.LicenseActivationState$c.$allocate();
                    ((api.N0.LicenseActivationState$c) o0).$init(licenseKey);
                    return o0;
                case 18:
                    o0 = api.N0.LicenseActivationState$b.$allocate();
                    ((api.N0.LicenseActivationState$b) o0).$init(licenseKey);
                    return o0;
                case 19:
                    licenseKey = api.N0.LicenseActivationState$d.a;
                    return licenseKey;
                case 20:
                    o0 = api.N0.LicenseActivationState$a.$allocate();
                    ((api.N0.LicenseActivationState$a) o0).$init(licenseKey);
                    return o0;
                case 21:
                    licenseKey = api.N0.LicenseActivationState$e.$allocate();
                    i0 = ((api.L0.MobileStatusResponse) o0).getTrial();
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    o0 = api.w2.ActivationStrategy.Trial;
                    block = 24; continue;
                case 23:
                    o0 = api.w2.ActivationStrategy.License;
                case 24:
                    ((api.N0.LicenseActivationState$e) licenseKey).$init(o0);
                    return licenseKey;
                case 25:
                    licenseKey = api.N0.LicenseActivationState$e.$allocate();
                    o0 = api.w2.ActivationStrategy.Trial;
                    ((api.N0.LicenseActivationState$e) licenseKey).$init(o0);
                    return licenseKey;
                case 26:
                    o0 = api.N0.LicenseActivationState$b.$allocate();
                    ((api.N0.LicenseActivationState$b) o0).$init(licenseKey);
                    return o0;
                case 27:
                    licenseKey = api.N0.LicenseActivationState$f.a;
                    return licenseKey;
            }
        }
    }

    /** a(Ljava/lang/String;)LN0/k; */
    public static Object a(Object self, Object licenseKey) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N0.PlusManagerBackendSupporterImpl) self).q(licenseKey);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    licenseKey = api.N0.PlusState$t.e;
                    o0 = api.N0.PlusManagerBackendSupporterImpl.i;
                    o1 = "The Backend response is null, let\'s provide the Unknown Plus state";
                    ((api.C3.Logger) o0).debug(o1);
                    return licenseKey;
                case 2:
                    o1 = ((api.L0.MobileStatusResponse) o0).getStatus();
                    o2 = api.L0.MobileStatus.Error;
                    if (o1 == o2) { block = 20; continue; }
                case 3:
                    o1 = ((api.L0.MobileStatusResponse) o0).getLicenseKeyStatus();
                    o2 = api.L0.LicenseKeyStatus.Blocked;
                    if (o1 != o2) { block = 5; continue; }
                case 4:
                    block = 20; continue;
                case 5:
                    o1 = ((api.N0.PlusManagerBackendSupporterImpl) self).p(o0);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    o1 = ((api.N0.PlusManagerBackendSupporterImpl) self).o(o0);
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    return o1;
                case 9:
                    licenseKey = ((api.N0.PlusManagerBackendSupporterImpl) self).n(o0, licenseKey);
                    if (licenseKey == null) { block = 11; continue; }
                case 10:
                    return licenseKey;
                case 11:
                    licenseKey = ((api.L0.MobileStatusResponse) o0).getStatus();
                    o1 = api.L0.MobileStatus.Trial;
                    if (licenseKey == o1) { block = 19; continue; }
                case 12:
                    iA1 = ((api.L0.MobileStatusResponse) o0).getTrial();
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    block = 19; continue;
                case 14:
                    licenseKey = ((api.L0.MobileStatusResponse) o0).getStatus();
                    o1 = api.L0.MobileStatus.Premium;
                    if (licenseKey != o1) { block = 18; continue; }
                case 15:
                    licenseKey = ((api.N0.PlusManagerBackendSupporterImpl) self).i(o0);
                    if (licenseKey != null) { block = 17; continue; }
                case 16:
                    licenseKey = ((api.N0.PlusManagerBackendSupporterImpl) self).h(o0);
                case 17:
                    return licenseKey;
                case 18:
                    licenseKey = api.N0.PlusState$k.$allocate();
                    o1 = ((api.L0.MobileStatusResponse) o0).getLicenseKey();
                    o0 = ((api.L0.MobileStatusResponse) o0).getExtTrialInfo();
                    ((api.N0.PlusState$k) licenseKey).$init(o1, o0);
                    return licenseKey;
                case 19:
                    licenseKey = api.N0.PlusState$s.$allocate();
                    o3 = ((api.L0.MobileStatusResponse) o0).getLicenseKey();
                    o4 = ((api.L0.MobileStatusResponse) o0).getExpirationDate();
                    o5 = ((api.L0.MobileStatusResponse) o0).getLicenseKeyOwner();
                    o6 = ((api.L0.MobileStatusResponse) o0).getExtTrialInfo();
                    i7 = ((api.L0.MobileStatusResponse) o0).getLicenseDevicesCount();
                    i8 = ((api.L0.MobileStatusResponse) o0).getLicenseMaxDevicesCount();
                    o2 = licenseKey;
                    ((api.N0.PlusState$s) o2).$init(o3, o4, o5, o6, i7, i8);
                    return licenseKey;
                case 20:
                    licenseKey = ((api.N0.PlusManagerBackendSupporterImpl) self).k(o0);
                    if (licenseKey != null) { block = 23; continue; }
                case 21:
                    licenseKey = ((api.N0.PlusManagerBackendSupporterImpl) self).l(o0);
                    if (licenseKey != null) { block = 23; continue; }
                case 22:
                    licenseKey = ((api.N0.PlusManagerBackendSupporterImpl) self).m(o0);
                case 23:
                    return licenseKey;
            }
        }
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N0.PlusManagerBackendSupporterImpl) self).httpClient;
                    o1 = ((api.N0.PlusManagerBackendSupporterImpl) self).links;
                    o1 = ((api.D1.Links) o1).Q();
                    o2 = api.N0.PlusManagerBackendSupporterImpl$e.$allocate();
                    ((api.N0.PlusManagerBackendSupporterImpl$e) o2).$init(self);
                    o0 = ((api.Q3.HttpClient) o0).b(o1, o2);
                    i0 = ((api.Q3.HttpResponse) o0).c();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = ((api.java.lang.Number) o0).intValue();
                    i2 = 200;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = 1;
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    return i0;
            }
        }
    }

    /** h(LL0/f;)LN0/k; */
    public static Object h(Object self, Object response) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i1 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.L0.MobileStatusResponse) response).getLicenseKey();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o0 = api.N0.PlusState$k.$allocate();
                    i1 = 0;
                    o1 = null;
                    response = ((api.L0.MobileStatusResponse) response).getExtTrialInfo();
                    ((api.N0.PlusState$k) o0).$init(o1, response);
                    response = api.N0.PlusManagerBackendSupporterImpl.i;
                    o1 = "We didn\'t receive the license key and can\'t inflate the \'Paid license\' plus state. Let\'s provide a \'Free\' plus state";
                    ((api.C3.Logger) response).warn(o1);
                    return o0;
                case 2:
                    o7 = api.N0.PlusState$n.$allocate();
                    o0 = ((api.L0.MobileStatusResponse) response).getLicenseType();
                    o2 = ((api.N0.PlusManagerBackendSupporterImpl) self).r(o0);
                    o3 = ((api.N0.PlusManagerBackendSupporterImpl) self).j(response);
                    i4 = ((api.L0.MobileStatusResponse) response).getLicenseDevicesCount();
                    i5 = ((api.L0.MobileStatusResponse) response).getLicenseMaxDevicesCount();
                    o6 = ((api.L0.MobileStatusResponse) response).getLicenseKeyOwner();
                    o0 = o7;
                    ((api.N0.PlusState$n) o0).$init(o1, o2, o3, i4, i5, o6);
                    return o7;
            }
        }
    }

    /** i(LL0/f;)LN0/k; */
    public static Object i(Object self, Object response) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.L0.MobileStatusResponse) response).getLifetime();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.L0.MobileStatusResponse) response).getSubscriptionStatusResponse();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o0 = ((api.L0.MobileStatusResponse) response).getSubscriptionStatusResponse();
                    o0 = ((api.L0.SubscriptionStatusResponse) o0).c();
                    o2 = api.L0.SubscriptionStatusResponse$c.Active;
                    if (o0 == o2) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    o0 = ((api.L0.MobileStatusResponse) response).getSubscriptionStatusResponse();
                    o0 = ((api.L0.SubscriptionStatusResponse) o0).a();
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    return o1;
                case 8:
                    o9 = ((api.L0.MobileStatusResponse) response).getExpirationDate();
                    if (o9 != null) { block = 10; continue; }
                case 9:
                    return o1;
                case 10:
                    o3 = ((api.L0.MobileStatusResponse) response).getLicenseKey();
                    if (o3 != null) { block = 12; continue; }
                case 11:
                    o0 = api.N0.PlusState$k.$allocate();
                    response = ((api.L0.MobileStatusResponse) response).getExtTrialInfo();
                    ((api.N0.PlusState$k) o0).$init(o1, response);
                    response = api.N0.PlusManagerBackendSupporterImpl.i;
                    o1 = "We didn\'t receive the license key and can\'t inflate the \'Paid Subscription\' plus state. Let\'s provide a \'Free\' plus state";
                    ((api.C3.Logger) response).warn(o1);
                    return o0;
                case 12:
                    o1 = api.N0.PlusState$o.$allocate();
                    o2 = ((api.L0.MobileStatusResponse) response).getLicenseType();
                    o4 = ((api.N0.PlusManagerBackendSupporterImpl) self).t(o2);
                    o5 = ((api.N0.PlusManagerBackendSupporterImpl) self).s(o0);
                    o6 = ((api.N0.PlusManagerBackendSupporterImpl) self).j(response);
                    i7 = ((api.L0.MobileStatusResponse) response).getLicenseDevicesCount();
                    i8 = ((api.L0.MobileStatusResponse) response).getLicenseMaxDevicesCount();
                    o10 = ((api.L0.MobileStatusResponse) response).getLicenseKeyOwner();
                    o2 = o1;
                    ((api.N0.PlusState$o) o2).$init(o3, o4, o5, o6, i7, i8, o9, o10);
                    return o1;
            }
        }
    }

    /** j(LL0/f;)LN0/k$l; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.L0.MobileStatusResponse) arg1).getLifetime();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.N0.PlusState$l$a.e;
                    block = 11; continue;
                case 2:
                    o0 = ((api.L0.MobileStatusResponse) arg1).getSubscriptionStatusResponse();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.L0.SubscriptionStatusResponse) o0).b();
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    o0 = api.N0.PlusState$l$d.$allocate();
                    arg1 = ((api.L0.MobileStatusResponse) arg1).getSubscriptionStatusResponse();
                    arg1 = ((api.L0.SubscriptionStatusResponse) arg1).b();
                    ((api.N0.PlusState$l$d) o0).$init(arg1);
                case 7:
                    arg1 = o0;
                    block = 11; continue;
                case 8:
                    o0 = ((api.L0.MobileStatusResponse) arg1).getExpirationDate();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = api.N0.PlusState$l$c.$allocate();
                    arg1 = ((api.L0.MobileStatusResponse) arg1).getExpirationDate();
                    ((api.N0.PlusState$l$c) o0).$init(arg1);
                    block = 7; continue;
                case 10:
                    arg1 = api.N0.PlusState$l$b.e;
                    o0 = api.N0.PlusManagerBackendSupporterImpl.i;
                    o1 = "We received a license without expiration. Let\'s call it \'Unknown\'";
                    ((api.C3.Logger) o0).warn(o1);
                case 11:
                    return arg1;
            }
        }
    }

    /** k(LL0/f;)LN0/k; */
    public static Object k(Object self, Object response) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L0.MobileStatusResponse) response).getStatus();
                    o1 = api.L0.MobileStatus.Error;
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    o0 = ((api.L0.MobileStatusResponse) response).getLicenseKeyStatus();
                    o1 = api.L0.LicenseKeyStatus.Blocked;
                    if (o0 != o1) { block = 4; continue; }
                case 2:
                    response = ((api.L0.MobileStatusResponse) response).getLicenseKey();
                    if (response != null) { block = 4; continue; }
                case 3:
                    response = api.N0.PlusState$a.e;
                    return response;
                case 4:
                    iA1 = 0;
                    response = null;
                    return response;
            }
        }
    }

    /** l(LL0/f;)LN0/k; */
    public static Object l(Object self, Object response) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null;
        int i0 = 0, i2 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L0.MobileStatusResponse) response).getStatus();
                    o1 = api.L0.MobileStatus.Error;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 8; continue; }
                case 1:
                    o0 = ((api.L0.MobileStatusResponse) response).getLicenseKeyStatus();
                    o1 = api.L0.LicenseKeyStatus.Blocked;
                    if (o0 != o1) { block = 8; continue; }
                case 2:
                    o0 = ((api.L0.MobileStatusResponse) response).getLicenseKey();
                    if (o0 == null) { block = 8; continue; }
                case 3:
                    i0 = ((api.L0.MobileStatusResponse) response).getTrial();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    o0 = ((api.L0.MobileStatusResponse) response).getLicenseType();
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = api.N0.PlusState$k.$allocate();
                    response = ((api.L0.MobileStatusResponse) response).getExtTrialInfo();
                    ((api.N0.PlusState$k) o0).$init(o2, response);
                    response = api.N0.PlusManagerBackendSupporterImpl.i;
                    o1 = "We didn\'t receive license type and can\'t inflate \'Blocked license\' plus state. Let\'s provide a \'Free\' state";
                    ((api.C3.Logger) response).warn(o1);
                    return o0;
                case 7:
                    o1 = api.N0.PlusState$b.$allocate();
                    o3 = ((api.L0.MobileStatusResponse) response).getLicenseKey();
                    o4 = ((api.N0.PlusManagerBackendSupporterImpl) self).r(o0);
                    o5 = ((api.N0.PlusManagerBackendSupporterImpl) self).j(response);
                    i6 = ((api.L0.MobileStatusResponse) response).getLicenseDevicesCount();
                    i7 = ((api.L0.MobileStatusResponse) response).getLicenseMaxDevicesCount();
                    o8 = ((api.L0.MobileStatusResponse) response).getLicenseKeyOwner();
                    o2 = o1;
                    ((api.N0.PlusState$b) o2).$init(o3, o4, o5, i6, i7, o8);
                    return o1;
                case 8:
                    return o2;
            }
        }
    }

    /** m(LL0/f;)LN0/k; */
    public static Object m(Object self, Object response) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L0.MobileStatusResponse) response).getStatus();
                    o1 = api.L0.MobileStatus.Error;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 7; continue; }
                case 1:
                    o0 = ((api.L0.MobileStatusResponse) response).getLicenseKeyStatus();
                    o1 = api.L0.LicenseKeyStatus.Blocked;
                    if (o0 != o1) { block = 7; continue; }
                case 2:
                    i0 = ((api.L0.MobileStatusResponse) response).getTrial();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o0 = ((api.L0.MobileStatusResponse) response).getLicenseType();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.N0.PlusState$k.$allocate();
                    response = ((api.L0.MobileStatusResponse) response).getExtTrialInfo();
                    ((api.N0.PlusState$k) o0).$init(o2, response);
                    response = api.N0.PlusManagerBackendSupporterImpl.i;
                    o1 = "We didn\'t receive license type and can\'t inflate \'Blocked trial\' plus state. Let\'s provide a \'Free\' state";
                    ((api.C3.Logger) response).warn(o1);
                    return o0;
                case 6:
                    o0 = api.N0.PlusState$c.$allocate();
                    o3 = ((api.L0.MobileStatusResponse) response).getLicenseKey();
                    o4 = ((api.L0.MobileStatusResponse) response).getExpirationDate();
                    o5 = ((api.L0.MobileStatusResponse) response).getLicenseKeyOwner();
                    o6 = ((api.L0.MobileStatusResponse) response).getExtTrialInfo();
                    i7 = ((api.L0.MobileStatusResponse) response).getLicenseDevicesCount();
                    i8 = ((api.L0.MobileStatusResponse) response).getLicenseMaxDevicesCount();
                    o2 = o0;
                    ((api.N0.PlusState$c) o2).$init(o3, o4, o5, o6, i7, i8);
                    return o0;
                case 7:
                    return o2;
            }
        }
    }

    /** n(LL0/f;Ljava/lang/String;)LN0/k; */
    public static Object n(Object self, Object response, Object currentLicenseKey) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L0.MobileStatusResponse) response).getStatus();
                    o1 = api.L0.MobileStatus.Expired;
                    i2 = 0;
                    o2 = null;
                    if (o0 == o1) { block = 3; continue; }
                case 1:
                    o0 = ((api.L0.MobileStatusResponse) response).getStatus();
                    o1 = api.L0.MobileStatus.Error;
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    return o2;
                case 3:
                    o0 = ((api.L0.MobileStatusResponse) response).getLicenseKey();
                    if (o0 != null) { block = 6; continue; }
                case 4:
                    if (currentLicenseKey != null) { block = 7; continue; }
                case 5:
                    currentLicenseKey = api.N0.PlusState$k.$allocate();
                    response = ((api.L0.MobileStatusResponse) response).getExtTrialInfo();
                    ((api.N0.PlusState$k) currentLicenseKey).$init(o2, response);
                    response = api.N0.PlusManagerBackendSupporterImpl.i;
                    o0 = "We didn\'t receive the license key and can\'t inflate the \'Expired license\' plus state. Let\'s provide a \'Free\' plus state";
                    ((api.C3.Logger) response).warn(o0);
                    return currentLicenseKey;
                case 6:
                    currentLicenseKey = o0;
                case 7:
                    o0 = ((api.L0.MobileStatusResponse) response).getExpirationDate();
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    currentLicenseKey = api.N0.PlusState$k.$allocate();
                    response = ((api.L0.MobileStatusResponse) response).getExtTrialInfo();
                    ((api.N0.PlusState$k) currentLicenseKey).$init(o2, response);
                    response = api.N0.PlusManagerBackendSupporterImpl.i;
                    o0 = "We didn\'t receive the expiration date and can\'t inflate the \'Expired license\' plus state. Let\'s provide a \'Free\' plus state";
                    ((api.C3.Logger) response).warn(o0);
                    return currentLicenseKey;
                case 9:
                    o0 = api.N0.PlusState$i.$allocate();
                    o1 = ((api.L0.MobileStatusResponse) response).getLicenseType();
                    o3 = ((api.N0.PlusManagerBackendSupporterImpl) self).r(o1);
                    i4 = ((api.L0.MobileStatusResponse) response).getLicenseDevicesCount();
                    i5 = ((api.L0.MobileStatusResponse) response).getLicenseMaxDevicesCount();
                    o6 = ((api.N0.PlusManagerBackendSupporterImpl) self).j(response);
                    o7 = ((api.L0.MobileStatusResponse) response).getLicenseKeyOwner();
                    o1 = o0;
                    o2 = currentLicenseKey;
                    ((api.N0.PlusState$i) o1).$init(o2, o3, i4, i5, o6, o7);
                    return o0;
            }
        }
    }

    /** o(LL0/f;)LN0/k; */
    public static Object o(Object self, Object response) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L0.MobileStatusResponse) response).getStatus();
                    o1 = api.L0.MobileStatus.Expired;
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    i0 = ((api.L0.MobileStatusResponse) response).getTrial();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.N0.PlusState$j.$allocate();
                    o2 = ((api.L0.MobileStatusResponse) response).getLicenseKey();
                    o3 = ((api.L0.MobileStatusResponse) response).getExpirationDate();
                    o4 = ((api.L0.MobileStatusResponse) response).getLicenseKeyOwner();
                    o5 = ((api.L0.MobileStatusResponse) response).getExtTrialInfo();
                    i6 = ((api.L0.MobileStatusResponse) response).getLicenseDevicesCount();
                    i7 = ((api.L0.MobileStatusResponse) response).getLicenseMaxDevicesCount();
                    o1 = o0;
                    ((api.N0.PlusState$j) o1).$init(o2, o3, o4, o5, i6, i7);
                    return o0;
                case 4:
                    iA1 = 0;
                    response = null;
                    return response;
            }
        }
    }

    /** p(LL0/f;)LN0/k; */
    public static Object p(Object self, Object response) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L0.MobileStatusResponse) response).getSubscriptionStatusResponse();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.L0.SubscriptionStatusResponse) o0).c();
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = api.L0.SubscriptionStatusResponse$c.PastDue;
                    if (o0 == o2) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    o0 = ((api.L0.MobileStatusResponse) response).getSubscriptionStatusResponse();
                    o0 = ((api.L0.SubscriptionStatusResponse) o0).a();
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = api.N0.PlusState$k.$allocate();
                    response = ((api.L0.MobileStatusResponse) response).getExtTrialInfo();
                    ((api.N0.PlusState$k) o0).$init(o1, response);
                    response = api.N0.PlusManagerBackendSupporterImpl.i;
                    o1 = "We didn\'t receive the subscription duration and can\'t inflate the \'Past Due Subscription\' plus state. Let\'s provide a \'Free\' plus state";
                    ((api.C3.Logger) response).warn(o1);
                    return o0;
                case 7:
                    o2 = ((api.L0.MobileStatusResponse) response).getSubscriptionStatusResponse();
                    o8 = ((api.L0.SubscriptionStatusResponse) o2).b();
                    if (o8 != null) { block = 9; continue; }
                case 8:
                    o0 = api.N0.PlusState$k.$allocate();
                    response = ((api.L0.MobileStatusResponse) response).getExtTrialInfo();
                    ((api.N0.PlusState$k) o0).$init(o1, response);
                    response = api.N0.PlusManagerBackendSupporterImpl.i;
                    o1 = "We didn\'t receive the subscription\'s expiration date and can\'t inflate the \'Past Due Subscription\' plus state. Let\'s provide a \'Free\' plus state";
                    ((api.C3.Logger) response).warn(o1);
                    return o0;
                case 9:
                    o4 = ((api.L0.MobileStatusResponse) response).getLicenseKey();
                    if (o4 != null) { block = 11; continue; }
                case 10:
                    o0 = api.N0.PlusState$k.$allocate();
                    response = ((api.L0.MobileStatusResponse) response).getExtTrialInfo();
                    ((api.N0.PlusState$k) o0).$init(o1, response);
                    response = api.N0.PlusManagerBackendSupporterImpl.i;
                    o1 = "We didn\'t receive the license key and can\'t inflate the \'Past Due Subscription\' plus state. Let\'s provide a \'Free\' plus state";
                    ((api.C3.Logger) response).warn(o1);
                    return o0;
                case 11:
                    o1 = api.N0.PlusState$p.$allocate();
                    o2 = ((api.L0.MobileStatusResponse) response).getLicenseType();
                    o5 = ((api.N0.PlusManagerBackendSupporterImpl) self).t(o2);
                    i6 = ((api.L0.MobileStatusResponse) response).getLicenseDevicesCount();
                    i7 = ((api.L0.MobileStatusResponse) response).getLicenseMaxDevicesCount();
                    o9 = ((api.N0.PlusManagerBackendSupporterImpl) self).s(o0);
                    o10 = ((api.N0.PlusManagerBackendSupporterImpl) self).j(response);
                    o11 = ((api.L0.MobileStatusResponse) response).getLicenseKeyOwner();
                    o3 = o1;
                    ((api.N0.PlusState$p) o3).$init(o4, o5, i6, i7, o8, o9, o10, o11);
                    return o1;
            }
        }
    }

    /** q(Ljava/lang/String;)LL0/f; */
    public static Object q(Object self, Object licenseKey) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i4 = 0, i6 = 0, i7 = 0;
        o0 = ((api.N0.PlusManagerBackendSupporterImpl) self).httpClient;
        o1 = ((api.N0.PlusManagerBackendSupporterImpl) self).links;
        o1 = ((api.D1.Links) o1).w();
        o8 = api.N0.PlusManagerBackendSupporterImpl$d.$allocate();
        i4 = 2000;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o2 = o8;
        o3 = self;
        o5 = licenseKey;
        ((api.N0.PlusManagerBackendSupporterImpl$d) o2).$init(o3, i4, o5, o6, o7);
        licenseKey = ((api.Q3.HttpClient) o0).b(o1, o8);
        o0 = api.N0.PlusManagerBackendSupporterImpl.i;
        api.x3.HttpResponseExtensions.a(licenseKey, o0);
        o0 = api.L0.MobileStatusResponse.u;
        o1 = ((api.N0.PlusManagerBackendSupporterImpl) self).jsonSerializer;
        licenseKey = api.Q3.HttpResponseJsonResult.a(licenseKey, o0, o1);
        licenseKey = bridge.Runtime.cast(licenseKey, api.L0.MobileStatusResponse.class);
        return licenseKey;
    }

    /** r(LL0/d;)LN0/k$m; */
    public static Object r(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    block = 3; continue;
                case 2:
                    o0 = api.N0.PlusManagerBackendSupporterImpl$b.c;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                case 3:
                    i0 = 1;
                    if (iA1 == i0) { block = 13; continue; }
                case 4:
                    i0 = 2;
                    if (iA1 == i0) { block = 12; continue; }
                case 5:
                    i0 = 3;
                    if (iA1 == i0) { block = 11; continue; }
                case 6:
                    i0 = 4;
                    if (iA1 == i0) { block = 10; continue; }
                case 7:
                    i0 = 5;
                    if (iA1 == i0) { block = 9; continue; }
                case 8:
                    arg1 = api.N0.PlusState$m.Custom;
                    block = 14; continue;
                case 9:
                    arg1 = api.N0.PlusState$m.Bonus;
                    block = 14; continue;
                case 10:
                    arg1 = api.N0.PlusState$m.Beta;
                    block = 14; continue;
                case 11:
                    arg1 = api.N0.PlusState$m.Standard;
                    block = 14; continue;
                case 12:
                    arg1 = api.N0.PlusState$m.Family;
                    block = 14; continue;
                case 13:
                    arg1 = api.N0.PlusState$m.Personal;
                case 14:
                    return arg1;
            }
        }
    }

    /** s(LL0/g$b;)LN0/k$q; */
    public static Object s(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N0.PlusManagerBackendSupporterImpl$b.d;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = api.N0.PlusState$q.Yearly;
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.N0.PlusState$q.Monthly;
                case 5:
                    return arg1;
            }
        }
    }

    /** t(LL0/d;)LN0/k$r; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    block = 3; continue;
                case 2:
                    o0 = api.N0.PlusManagerBackendSupporterImpl$b.c;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                case 3:
                    i0 = 1;
                    if (iA1 == i0) { block = 13; continue; }
                case 4:
                    i0 = 2;
                    if (iA1 == i0) { block = 12; continue; }
                case 5:
                    i0 = 3;
                    if (iA1 == i0) { block = 11; continue; }
                case 6:
                    i0 = 4;
                    if (iA1 == i0) { block = 10; continue; }
                case 7:
                    i0 = 5;
                    if (iA1 == i0) { block = 9; continue; }
                case 8:
                    arg1 = api.N0.PlusState$r.Custom;
                    block = 14; continue;
                case 9:
                    arg1 = api.N0.PlusState$r.Bonus;
                    block = 14; continue;
                case 10:
                    arg1 = api.N0.PlusState$r.Beta;
                    block = 14; continue;
                case 11:
                    arg1 = api.N0.PlusState$r.Standard;
                    block = 14; continue;
                case 12:
                    arg1 = api.N0.PlusState$r.Family;
                    block = 14; continue;
                case 13:
                    arg1 = api.N0.PlusState$r.Personal;
                case 14:
                    return arg1;
            }
        }
    }
}
