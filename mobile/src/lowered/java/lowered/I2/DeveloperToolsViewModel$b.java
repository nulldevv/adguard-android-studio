package lowered.I2;

/** DeveloperToolsViewModel.kt (I2.s$b) */
public final class DeveloperToolsViewModel$b {
    /** Lcom/adguard/android/storage/LogLevel; */
    public Object logLevel;
    public String developerName;
    public boolean writeHar;
    public boolean showToastAfterProtectionRestart;
    public boolean proxyEnabled;
    public boolean userFiltersEnabled;
    public boolean adBlockingEnabled;
    public boolean dnsFilteringEnabled;
    public boolean dnsUserFiltersEnabled;
    public boolean usagePermission;
    public boolean firewallEnabled;
    public boolean fullFunctionalityAvailable;
    public boolean extensionsEnabled;
    public boolean trackingProtectionEnabled;
    public boolean annoyancesEnabled;
    /** Ljava/util/List; */
    public Object annoyances;
    public boolean dnsProtectionEnabled;
    public String filterPolicyUrl;
    public String privacyUrl;

    /** <init>(Lcom/adguard/android/storage/LogLevel;Ljava/lang/String;ZZZZZZZZZZZZZLjava/util/List;ZLjava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object logLevel, Object developerName, int writeHar, int showToastAfterProtectionRestart, int proxyEnabled, int userFiltersEnabled, int adBlockingEnabled, int dnsFilteringEnabled, int dnsUserFiltersEnabled, int usagePermission, int firewallEnabled, int fullFunctionalityAvailable, int extensionsEnabled, int trackingProtectionEnabled, int annoyancesEnabled, Object annoyances, int dnsProtectionEnabled, Object filterPolicyUrl, Object privacyUrl) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0;
        o0 = self;
        o1 = logLevel;
        o2 = developerName;
        o3 = annoyances;
        o4 = filterPolicyUrl;
        o5 = privacyUrl;
        o6 = "logLevel";
        api.kotlin.jvm.internal.Intrinsics.g(logLevel, o6);
        o6 = "developerName";
        api.kotlin.jvm.internal.Intrinsics.g(developerName, o6);
        o6 = "annoyances";
        api.kotlin.jvm.internal.Intrinsics.g(o3, o6);
        o6 = "filterPolicyUrl";
        api.kotlin.jvm.internal.Intrinsics.g(o4, o6);
        o6 = "privacyUrl";
        api.kotlin.jvm.internal.Intrinsics.g(o5, o6);
        ((api.java.lang.Object) self).$init();
        ((api.I2.DeveloperToolsViewModel$b) o0).logLevel = o1;
        ((api.I2.DeveloperToolsViewModel$b) o0).developerName = o2;
        i1 = writeHar;
        ((api.I2.DeveloperToolsViewModel$b) o0).writeHar = i1;
        i1 = showToastAfterProtectionRestart;
        ((api.I2.DeveloperToolsViewModel$b) o0).showToastAfterProtectionRestart = i1;
        i1 = proxyEnabled;
        ((api.I2.DeveloperToolsViewModel$b) o0).proxyEnabled = i1;
        i1 = userFiltersEnabled;
        ((api.I2.DeveloperToolsViewModel$b) o0).userFiltersEnabled = i1;
        i1 = adBlockingEnabled;
        ((api.I2.DeveloperToolsViewModel$b) o0).adBlockingEnabled = i1;
        i1 = dnsFilteringEnabled;
        ((api.I2.DeveloperToolsViewModel$b) o0).dnsFilteringEnabled = i1;
        i1 = dnsUserFiltersEnabled;
        ((api.I2.DeveloperToolsViewModel$b) o0).dnsUserFiltersEnabled = i1;
        i1 = usagePermission;
        ((api.I2.DeveloperToolsViewModel$b) o0).usagePermission = i1;
        i1 = firewallEnabled;
        ((api.I2.DeveloperToolsViewModel$b) o0).firewallEnabled = i1;
        i1 = fullFunctionalityAvailable;
        ((api.I2.DeveloperToolsViewModel$b) o0).fullFunctionalityAvailable = i1;
        i1 = extensionsEnabled;
        ((api.I2.DeveloperToolsViewModel$b) o0).extensionsEnabled = i1;
        i1 = trackingProtectionEnabled;
        ((api.I2.DeveloperToolsViewModel$b) o0).trackingProtectionEnabled = i1;
        i1 = annoyancesEnabled;
        ((api.I2.DeveloperToolsViewModel$b) o0).annoyancesEnabled = i1;
        ((api.I2.DeveloperToolsViewModel$b) o0).annoyances = o3;
        i1 = dnsProtectionEnabled;
        ((api.I2.DeveloperToolsViewModel$b) o0).dnsProtectionEnabled = i1;
        ((api.I2.DeveloperToolsViewModel$b) o0).filterPolicyUrl = o4;
        ((api.I2.DeveloperToolsViewModel$b) o0).privacyUrl = o5;
        return;
    }

    /** a()Z */
    public static int getAdBlockingEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.DeveloperToolsViewModel$b) self).adBlockingEnabled;
        return i0;
    }

    /** b()Ljava/util/List; */
    public static Object getAnnoyances(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.DeveloperToolsViewModel$b) self).annoyances;
        return o0;
    }

    /** c()Z */
    public static int getAnnoyancesEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.DeveloperToolsViewModel$b) self).annoyancesEnabled;
        return i0;
    }

    /** d()Z */
    public static int getDnsFilteringEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.DeveloperToolsViewModel$b) self).dnsFilteringEnabled;
        return i0;
    }

    /** e()Z */
    public static int getDnsProtectionEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.DeveloperToolsViewModel$b) self).dnsProtectionEnabled;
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
                    i1 = (other instanceof api.I2.DeveloperToolsViewModel$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.I2.DeveloperToolsViewModel$b.class);
                    o1 = ((api.I2.DeveloperToolsViewModel$b) self).logLevel;
                    o3 = ((api.I2.DeveloperToolsViewModel$b) other).logLevel;
                    if (o1 == o3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.I2.DeveloperToolsViewModel$b) self).developerName;
                    o3 = ((api.I2.DeveloperToolsViewModel$b) other).developerName;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = ((api.I2.DeveloperToolsViewModel$b) self).writeHar;
                    i3 = ((api.I2.DeveloperToolsViewModel$b) other).writeHar;
                    if (i1 == i3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = ((api.I2.DeveloperToolsViewModel$b) self).showToastAfterProtectionRestart;
                    i3 = ((api.I2.DeveloperToolsViewModel$b) other).showToastAfterProtectionRestart;
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    i1 = ((api.I2.DeveloperToolsViewModel$b) self).proxyEnabled;
                    i3 = ((api.I2.DeveloperToolsViewModel$b) other).proxyEnabled;
                    if (i1 == i3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.I2.DeveloperToolsViewModel$b) self).userFiltersEnabled;
                    i3 = ((api.I2.DeveloperToolsViewModel$b) other).userFiltersEnabled;
                    if (i1 == i3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i1 = ((api.I2.DeveloperToolsViewModel$b) self).adBlockingEnabled;
                    i3 = ((api.I2.DeveloperToolsViewModel$b) other).adBlockingEnabled;
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.I2.DeveloperToolsViewModel$b) self).dnsFilteringEnabled;
                    i3 = ((api.I2.DeveloperToolsViewModel$b) other).dnsFilteringEnabled;
                    if (i1 == i3) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    i1 = ((api.I2.DeveloperToolsViewModel$b) self).dnsUserFiltersEnabled;
                    i3 = ((api.I2.DeveloperToolsViewModel$b) other).dnsUserFiltersEnabled;
                    if (i1 == i3) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    i1 = ((api.I2.DeveloperToolsViewModel$b) self).usagePermission;
                    i3 = ((api.I2.DeveloperToolsViewModel$b) other).usagePermission;
                    if (i1 == i3) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    i1 = ((api.I2.DeveloperToolsViewModel$b) self).firewallEnabled;
                    i3 = ((api.I2.DeveloperToolsViewModel$b) other).firewallEnabled;
                    if (i1 == i3) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    i1 = ((api.I2.DeveloperToolsViewModel$b) self).fullFunctionalityAvailable;
                    i3 = ((api.I2.DeveloperToolsViewModel$b) other).fullFunctionalityAvailable;
                    if (i1 == i3) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    i1 = ((api.I2.DeveloperToolsViewModel$b) self).extensionsEnabled;
                    i3 = ((api.I2.DeveloperToolsViewModel$b) other).extensionsEnabled;
                    if (i1 == i3) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    i1 = ((api.I2.DeveloperToolsViewModel$b) self).trackingProtectionEnabled;
                    i3 = ((api.I2.DeveloperToolsViewModel$b) other).trackingProtectionEnabled;
                    if (i1 == i3) { block = 32; continue; }
                case 31:
                    return i2;
                case 32:
                    i1 = ((api.I2.DeveloperToolsViewModel$b) self).annoyancesEnabled;
                    i3 = ((api.I2.DeveloperToolsViewModel$b) other).annoyancesEnabled;
                    if (i1 == i3) { block = 34; continue; }
                case 33:
                    return i2;
                case 34:
                    o1 = ((api.I2.DeveloperToolsViewModel$b) self).annoyances;
                    o3 = ((api.I2.DeveloperToolsViewModel$b) other).annoyances;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 36; continue; }
                case 35:
                    return i2;
                case 36:
                    i1 = ((api.I2.DeveloperToolsViewModel$b) self).dnsProtectionEnabled;
                    i3 = ((api.I2.DeveloperToolsViewModel$b) other).dnsProtectionEnabled;
                    if (i1 == i3) { block = 38; continue; }
                case 37:
                    return i2;
                case 38:
                    o1 = ((api.I2.DeveloperToolsViewModel$b) self).filterPolicyUrl;
                    o3 = ((api.I2.DeveloperToolsViewModel$b) other).filterPolicyUrl;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 40; continue; }
                case 39:
                    return i2;
                case 40:
                    o1 = ((api.I2.DeveloperToolsViewModel$b) self).privacyUrl;
                    other = ((api.I2.DeveloperToolsViewModel$b) other).privacyUrl;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 42; continue; }
                case 41:
                    return i2;
                case 42:
                    return i0;
            }
        }
    }

    /** f()Z */
    public static int getDnsUserFiltersEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.DeveloperToolsViewModel$b) self).dnsUserFiltersEnabled;
        return i0;
    }

    /** g()Z */
    public static int getExtensionsEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.DeveloperToolsViewModel$b) self).extensionsEnabled;
        return i0;
    }

    /** h()Ljava/lang/String; */
    public static Object getFilterPolicyUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.DeveloperToolsViewModel$b) self).filterPolicyUrl;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.I2.DeveloperToolsViewModel$b) self).logLevel;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.I2.DeveloperToolsViewModel$b) self).developerName;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.DeveloperToolsViewModel$b) self).writeHar;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.DeveloperToolsViewModel$b) self).showToastAfterProtectionRestart;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.DeveloperToolsViewModel$b) self).proxyEnabled;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.DeveloperToolsViewModel$b) self).userFiltersEnabled;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.DeveloperToolsViewModel$b) self).adBlockingEnabled;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.DeveloperToolsViewModel$b) self).dnsFilteringEnabled;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.DeveloperToolsViewModel$b) self).dnsUserFiltersEnabled;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.DeveloperToolsViewModel$b) self).usagePermission;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.DeveloperToolsViewModel$b) self).firewallEnabled;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.DeveloperToolsViewModel$b) self).fullFunctionalityAvailable;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.DeveloperToolsViewModel$b) self).extensionsEnabled;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.DeveloperToolsViewModel$b) self).trackingProtectionEnabled;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.DeveloperToolsViewModel$b) self).annoyancesEnabled;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.DeveloperToolsViewModel$b) self).annoyances;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.DeveloperToolsViewModel$b) self).dnsProtectionEnabled;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.DeveloperToolsViewModel$b) self).filterPolicyUrl;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.DeveloperToolsViewModel$b) self).privacyUrl;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** i()Z */
    public static int getFirewallEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.DeveloperToolsViewModel$b) self).firewallEnabled;
        return i0;
    }

    /** j()Z */
    public static int getFullFunctionalityAvailable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.DeveloperToolsViewModel$b) self).fullFunctionalityAvailable;
        return i0;
    }

    /** k()Lcom/adguard/android/storage/LogLevel; */
    public static Object getLogLevel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.DeveloperToolsViewModel$b) self).logLevel;
        return o0;
    }

    /** l()Ljava/lang/String; */
    public static Object getPrivacyUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.DeveloperToolsViewModel$b) self).privacyUrl;
        return o0;
    }

    /** m()Z */
    public static int getProxyEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.DeveloperToolsViewModel$b) self).proxyEnabled;
        return i0;
    }

    /** n()Z */
    public static int getTrackingProtectionEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.DeveloperToolsViewModel$b) self).trackingProtectionEnabled;
        return i0;
    }

    /** o()Z */
    public static int getUsagePermission(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.DeveloperToolsViewModel$b) self).usagePermission;
        return i0;
    }

    /** p()Z */
    public static int getUserFiltersEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.DeveloperToolsViewModel$b) self).userFiltersEnabled;
        return i0;
    }

    /** q()Z */
    public static int getWriteHar(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.DeveloperToolsViewModel$b) self).writeHar;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o15 = null, o17 = null, o19 = null, o20 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i18 = 0;
        o0 = self;
        o1 = ((api.I2.DeveloperToolsViewModel$b) o0).logLevel;
        o2 = ((api.I2.DeveloperToolsViewModel$b) o0).developerName;
        i3 = ((api.I2.DeveloperToolsViewModel$b) o0).writeHar;
        i4 = ((api.I2.DeveloperToolsViewModel$b) o0).showToastAfterProtectionRestart;
        i5 = ((api.I2.DeveloperToolsViewModel$b) o0).proxyEnabled;
        i6 = ((api.I2.DeveloperToolsViewModel$b) o0).userFiltersEnabled;
        i7 = ((api.I2.DeveloperToolsViewModel$b) o0).adBlockingEnabled;
        i8 = ((api.I2.DeveloperToolsViewModel$b) o0).dnsFilteringEnabled;
        i9 = ((api.I2.DeveloperToolsViewModel$b) o0).dnsUserFiltersEnabled;
        i10 = ((api.I2.DeveloperToolsViewModel$b) o0).usagePermission;
        i11 = ((api.I2.DeveloperToolsViewModel$b) o0).firewallEnabled;
        i12 = ((api.I2.DeveloperToolsViewModel$b) o0).fullFunctionalityAvailable;
        i13 = ((api.I2.DeveloperToolsViewModel$b) o0).extensionsEnabled;
        i14 = ((api.I2.DeveloperToolsViewModel$b) o0).trackingProtectionEnabled;
        i15 = ((api.I2.DeveloperToolsViewModel$b) o0).annoyancesEnabled;
        i16 = i15;
        o15 = ((api.I2.DeveloperToolsViewModel$b) o0).annoyances;
        o17 = o15;
        i15 = ((api.I2.DeveloperToolsViewModel$b) o0).dnsProtectionEnabled;
        i18 = i15;
        o15 = ((api.I2.DeveloperToolsViewModel$b) o0).filterPolicyUrl;
        o19 = o15;
        o15 = ((api.I2.DeveloperToolsViewModel$b) o0).privacyUrl;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o20 = o15;
        o15 = "Configuration(logLevel=";
        ((api.java.lang.StringBuilder) o0).append(o15);
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", developerName=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(o2);
        o1 = ", writeHar=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i3);
        o1 = ", showToastAfterProtectionRestart=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i4);
        o1 = ", proxyEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i5);
        o1 = ", userFiltersEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i6);
        o1 = ", adBlockingEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i7);
        o1 = ", dnsFilteringEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i8);
        o1 = ", dnsUserFiltersEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i9);
        o1 = ", usagePermission=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i10);
        o1 = ", firewallEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i11);
        o1 = ", fullFunctionalityAvailable=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i12);
        o1 = ", extensionsEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i13);
        o1 = ", trackingProtectionEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i14);
        o1 = ", annoyancesEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i16;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", annoyances=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o17;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", dnsProtectionEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i18;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", filterPolicyUrl=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o19;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", privacyUrl=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o20;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
