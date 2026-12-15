package lowered.D1;

/** DefaultConfigurations.kt (D1.b) */
public final class DefaultConfigurations {
    public String vpnSessionName;
    public String httpsCAFileName;
    public String intermediateHttpsCAFileName;
    public String rootCaName;
    public String intermediateRootCaName;
    public String certificateNameInSystem;
    public String intermediateCertificateNameInSystem;
    public String appPackageName;
    public String appName;
    public String apkName;
    public String developerName;
    public String appVersion;
    public String appVersionToUpdate;
    public String versionTitle;
    public String milestone;
    public int versionCode;
    public String defaultLanguageCode;
    public String defaultAppLanguage;
    /** Ljava/util/Map; */
    public Object supportedLanguages;
    /** Lcom/adguard/android/storage/UpdateChannel; */
    public Object defaultUpdateChannel;
    /** Lz1/i; */
    public Object flavorBuildChannel;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = "VPN Base";
        ((api.D1.DefaultConfigurations) self).vpnSessionName = o0;
        o1 = "base";
        ((api.D1.DefaultConfigurations) self).httpsCAFileName = o1;
        o1 = "secondary";
        ((api.D1.DefaultConfigurations) self).intermediateHttpsCAFileName = o1;
        o1 = "Base CA";
        ((api.D1.DefaultConfigurations) self).rootCaName = o1;
        o1 = "Secondary CA";
        ((api.D1.DefaultConfigurations) self).intermediateRootCaName = o1;
        o1 = "Base Certificate";
        ((api.D1.DefaultConfigurations) self).certificateNameInSystem = o1;
        o1 = "Secondary Certificate";
        ((api.D1.DefaultConfigurations) self).intermediateCertificateNameInSystem = o1;
        o1 = "com.adguard.android";
        ((api.D1.DefaultConfigurations) self).appPackageName = o1;
        ((api.D1.DefaultConfigurations) self).appName = o0;
        o0 = "some.apk";
        ((api.D1.DefaultConfigurations) self).apkName = o0;
        o0 = "";
        ((api.D1.DefaultConfigurations) self).developerName = o0;
        o0 = "3.99.99";
        ((api.D1.DefaultConfigurations) self).appVersion = o0;
        o0 = "3.99.99.0";
        ((api.D1.DefaultConfigurations) self).appVersionToUpdate = o0;
        o0 = "4.0 beta 1";
        ((api.D1.DefaultConfigurations) self).versionTitle = o0;
        o0 = "4.3.2";
        ((api.D1.DefaultConfigurations) self).milestone = o0;
        i0 = 0xbc614e;
        ((api.D1.DefaultConfigurations) self).versionCode = i0;
        o0 = "en";
        ((api.D1.DefaultConfigurations) self).defaultLanguageCode = o0;
        ((api.D1.DefaultConfigurations) self).defaultAppLanguage = o0;
        i1 = api.e.l.U1;
        o1 = api.java.lang.Integer.valueOf(i1);
        o0 = api.e7.Tuples$t.a(o0, o1);
        o0 = api.f7.L.e(o0);
        ((api.D1.DefaultConfigurations) self).supportedLanguages = o0;
        o0 = api.com.adguard.android.storage.UpdateChannel.Release;
        ((api.D1.DefaultConfigurations) self).defaultUpdateChannel = o0;
        o0 = api.z1.FlavorBuildChannel.Production;
        ((api.D1.DefaultConfigurations) self).flavorBuildChannel = o0;
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object getDeveloperName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D1.DefaultConfigurations) self).developerName;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object getAppVersion(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D1.DefaultConfigurations) self).appVersion;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object getVersionTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D1.DefaultConfigurations) self).versionTitle;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object getAppName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D1.DefaultConfigurations) self).appName;
        return o0;
    }

    /** e()I */
    public static int getVersionCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.D1.DefaultConfigurations) self).versionCode;
        return i0;
    }

    /** f()Ljava/lang/String; */
    public static Object getRootCaName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D1.DefaultConfigurations) self).rootCaName;
        return o0;
    }

    /** g()Ljava/lang/String; */
    public static Object getAppVersionToUpdate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D1.DefaultConfigurations) self).appVersionToUpdate;
        return o0;
    }

    /** h()Ljava/lang/String; */
    public static Object getDefaultAppLanguage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D1.DefaultConfigurations) self).defaultAppLanguage;
        return o0;
    }

    /** i()Ljava/lang/String; */
    public static Object getVpnSessionName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D1.DefaultConfigurations) self).vpnSessionName;
        return o0;
    }

    /** j()Ljava/lang/String; */
    public static Object getIntermediateCertificateNameInSystem(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D1.DefaultConfigurations) self).intermediateCertificateNameInSystem;
        return o0;
    }

    /** k()Ljava/lang/String; */
    public static Object getIntermediateRootCaName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D1.DefaultConfigurations) self).intermediateRootCaName;
        return o0;
    }

    /** l()Ljava/lang/String; */
    public static Object getApkName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D1.DefaultConfigurations) self).apkName;
        return o0;
    }

    /** m()Lz1/i; */
    public static Object getFlavorBuildChannel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D1.DefaultConfigurations) self).flavorBuildChannel;
        return o0;
    }

    /** n()Ljava/lang/String; */
    public static Object getCertificateNameInSystem(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D1.DefaultConfigurations) self).certificateNameInSystem;
        return o0;
    }

    /** o()Ljava/lang/String; */
    public static Object getDefaultLanguageCode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D1.DefaultConfigurations) self).defaultLanguageCode;
        return o0;
    }

    /** p()Lcom/adguard/android/storage/UpdateChannel; */
    public static Object getDefaultUpdateChannel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D1.DefaultConfigurations) self).defaultUpdateChannel;
        return o0;
    }

    /** q()Ljava/util/Map; */
    public static Object getSupportedLanguages(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D1.DefaultConfigurations) self).supportedLanguages;
        return o0;
    }

    /** r()Ljava/lang/String; */
    public static Object getAppPackageName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D1.DefaultConfigurations) self).appPackageName;
        return o0;
    }

    /** s()Ljava/lang/String; */
    public static Object getHttpsCAFileName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D1.DefaultConfigurations) self).httpsCAFileName;
        return o0;
    }

    /** t()Ljava/lang/String; */
    public static Object getMilestone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D1.DefaultConfigurations) self).milestone;
        return o0;
    }

    /** u()Ljava/lang/String; */
    public static Object getIntermediateHttpsCAFileName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D1.DefaultConfigurations) self).intermediateHttpsCAFileName;
        return o0;
    }
}
