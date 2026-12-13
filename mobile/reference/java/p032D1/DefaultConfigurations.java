package p032D1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.UpdateChannel;
import java.util.Map;
import p315e.C7996l;
import p323e7.Tuples3;
import p334f7.MapsJVM;
import p546z1.FlavorBuildChannel;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: D1.b, reason: use source file name */
/* JADX INFO: compiled from: DefaultConfigurations.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\u000f\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u0012\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u001a\u0010\u0015\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001a\u0010\u0017\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u001a\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u001a\u0010\u001d\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u001a\u0010\u001e\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001a\u0010 \u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u001a\u0010!\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001a\u0010\"\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010$\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u001a\u0010%\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\r\u0010\bR\u001a\u0010(\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b&\u0010\u0006\u001a\u0004\b'\u0010\bR\u001a\u0010-\u001a\u00020)8\u0016X\u0096D¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\u0013\u0010,R\u001a\u0010/\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b.\u0010\u0006\u001a\u0004\b&\u0010\bR\u001a\u00100\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001b\u0010\bR&\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020)018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\b.\u00103R\u001a\u00108\u001a\u0002058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u00106\u001a\u0004\b*\u00107R\u001a\u0010<\u001a\u0002098\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010:\u001a\u0004\b#\u0010;¨\u0006="}, m34209d2 = {"LD1/b;", "LD1/a;", "<init>", "()V", "", "a", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "vpnSessionName", "b", "s", "httpsCAFileName", "c", "u", "intermediateHttpsCAFileName", DateTokenConverter.CONVERTER_KEY, "f", "rootCaName", "e", "k", "intermediateRootCaName", "n", "certificateNameInSystem", "g", "j", "intermediateCertificateNameInSystem", "h", "r", "appPackageName", "appName", "l", "apkName", "developerName", "appVersion", "m", "appVersionToUpdate", "versionTitle", "o", "t", "milestone", "", "p", "I", "()I", "versionCode", "q", "defaultLanguageCode", "defaultAppLanguage", "", "Ljava/util/Map;", "()Ljava/util/Map;", "supportedLanguages", "Lcom/adguard/android/storage/UpdateChannel;", "Lcom/adguard/android/storage/UpdateChannel;", "()Lcom/adguard/android/storage/UpdateChannel;", "defaultUpdateChannel", "Lz1/i;", "Lz1/i;", "()Lz1/i;", "flavorBuildChannel", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DefaultConfigurations implements Configurations {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String vpnSessionName = "VPN Base";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String httpsCAFileName = "base";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String intermediateHttpsCAFileName = "secondary";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String rootCaName = "Base CA";

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String intermediateRootCaName = "Secondary CA";

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String certificateNameInSystem = "Base Certificate";

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String intermediateCertificateNameInSystem = "Secondary Certificate";

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final String appPackageName = "com.adguard.android";

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String appName = "VPN Base";

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String apkName = "some.apk";

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final String developerName = "";

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final String appVersion = "3.99.99";

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final String appVersionToUpdate = "3.99.99.0";

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final String versionTitle = "4.0 beta 1";

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final String milestone = "4.3.2";

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final int versionCode = 12345678;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final String defaultLanguageCode = "en";

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final String defaultAppLanguage = "en";

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Map<String, Integer> supportedLanguages = MapsJVM.m28275e(Tuples3.m27680a("en", Integer.valueOf(C7996l.f29384U1)));

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final UpdateChannel defaultUpdateChannel = UpdateChannel.Release;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final FlavorBuildChannel flavorBuildChannel = FlavorBuildChannel.Production;

    @Override // p032D1.Configurations
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getDeveloperName() {
        return this.developerName;
    }

    @Override // p032D1.Configurations
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getAppVersion() {
        return this.appVersion;
    }

    @Override // p032D1.Configurations
    /* JADX INFO: renamed from: c, reason: from getter */
    public String getVersionTitle() {
        return this.versionTitle;
    }

    @Override // p032D1.Configurations
    /* JADX INFO: renamed from: d, reason: from getter */
    public String getAppName() {
        return this.appName;
    }

    @Override // p032D1.Configurations
    /* JADX INFO: renamed from: e, reason: from getter */
    public int getVersionCode() {
        return this.versionCode;
    }

    @Override // p032D1.Configurations
    /* JADX INFO: renamed from: f, reason: from getter */
    public String getRootCaName() {
        return this.rootCaName;
    }

    @Override // p032D1.Configurations
    /* JADX INFO: renamed from: g, reason: from getter */
    public String getAppVersionToUpdate() {
        return this.appVersionToUpdate;
    }

    @Override // p032D1.Configurations
    /* JADX INFO: renamed from: h, reason: from getter */
    public String getDefaultAppLanguage() {
        return this.defaultAppLanguage;
    }

    @Override // p032D1.Configurations
    /* JADX INFO: renamed from: i, reason: from getter */
    public String getVpnSessionName() {
        return this.vpnSessionName;
    }

    @Override // p032D1.Configurations
    /* JADX INFO: renamed from: j, reason: from getter */
    public String getIntermediateCertificateNameInSystem() {
        return this.intermediateCertificateNameInSystem;
    }

    @Override // p032D1.Configurations
    /* JADX INFO: renamed from: k, reason: from getter */
    public String getIntermediateRootCaName() {
        return this.intermediateRootCaName;
    }

    @Override // p032D1.Configurations
    /* JADX INFO: renamed from: l, reason: from getter */
    public String getApkName() {
        return this.apkName;
    }

    @Override // p032D1.Configurations
    /* JADX INFO: renamed from: m, reason: from getter */
    public FlavorBuildChannel getFlavorBuildChannel() {
        return this.flavorBuildChannel;
    }

    @Override // p032D1.Configurations
    /* JADX INFO: renamed from: n, reason: from getter */
    public String getCertificateNameInSystem() {
        return this.certificateNameInSystem;
    }

    @Override // p032D1.Configurations
    /* JADX INFO: renamed from: o, reason: from getter */
    public String getDefaultLanguageCode() {
        return this.defaultLanguageCode;
    }

    @Override // p032D1.Configurations
    /* JADX INFO: renamed from: p, reason: from getter */
    public UpdateChannel getDefaultUpdateChannel() {
        return this.defaultUpdateChannel;
    }

    @Override // p032D1.Configurations
    /* JADX INFO: renamed from: q */
    public Map<String, Integer> mo1606q() {
        return this.supportedLanguages;
    }

    @Override // p032D1.Configurations
    /* JADX INFO: renamed from: r, reason: from getter */
    public String getAppPackageName() {
        return this.appPackageName;
    }

    @Override // p032D1.Configurations
    /* JADX INFO: renamed from: s, reason: from getter */
    public String getHttpsCAFileName() {
        return this.httpsCAFileName;
    }

    @Override // p032D1.Configurations
    /* JADX INFO: renamed from: t, reason: from getter */
    public String getMilestone() {
        return this.milestone;
    }

    @Override // p032D1.Configurations
    /* JADX INFO: renamed from: u, reason: from getter */
    public String getIntermediateHttpsCAFileName() {
        return this.intermediateHttpsCAFileName;
    }
}
