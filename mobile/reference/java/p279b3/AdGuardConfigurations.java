package p279b3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.UpdateChannel;
import java.util.Locale;
import java.util.Map;
import p032D1.Configurations;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples3;
import p334f7.Maps2;
import p546z1.FlavorBuildChannel;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b3.a, reason: use source file name */
/* JADX INFO: compiled from: AdGuardConfigurations.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\u000f\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u0012\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u001a\u0010\u0015\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001a\u0010\u0017\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u001a\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u001a\u0010\u001d\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u001a\u0010\u001e\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001a\u0010 \u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u001a\u0010!\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\"\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u001a\u0010$\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b\r\u0010\bR\u001a\u0010&\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b%\u0010\bR\u001a\u0010+\u001a\u00020'8\u0016X\u0096D¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u0013\u0010*R\u001a\u0010-\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b,\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001a\u0010/\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b.\u0010\u0006\u001a\u0004\b(\u0010\bR\u001a\u00100\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001b\u0010\bR&\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020'018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\b.\u00103R\u001a\u00108\u001a\u0002058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u00106\u001a\u0004\b#\u00107R\u001a\u0010<\u001a\u0002098\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010:\u001a\u0004\b,\u0010;¨\u0006="}, m34209d2 = {"Lb3/a;", "LD1/a;", "<init>", "()V", "", "a", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "vpnSessionName", "b", "s", "httpsCAFileName", "c", "u", "intermediateHttpsCAFileName", DateTokenConverter.CONVERTER_KEY, "f", "rootCaName", "e", "k", "intermediateRootCaName", "n", "certificateNameInSystem", "g", "j", "intermediateCertificateNameInSystem", "h", "r", "appPackageName", "appName", "l", "apkName", "appVersion", "appVersionToUpdate", "m", "versionTitle", "t", "milestone", "", "o", "I", "()I", "versionCode", "p", "developerName", "q", "defaultLanguageCode", "defaultAppLanguage", "", "Ljava/util/Map;", "()Ljava/util/Map;", "supportedLanguages", "Lz1/i;", "Lz1/i;", "()Lz1/i;", "flavorBuildChannel", "Lcom/adguard/android/storage/UpdateChannel;", "Lcom/adguard/android/storage/UpdateChannel;", "()Lcom/adguard/android/storage/UpdateChannel;", "defaultUpdateChannel", "app_productionProdBackendMobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AdGuardConfigurations implements Configurations {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String vpnSessionName = "AdGuard";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String httpsCAFileName = "adguard";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String intermediateHttpsCAFileName = "adguard secondary";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String rootCaName = "AdGuard Personal CA";

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String intermediateRootCaName = "AdGuard Personal Intermediate";

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String certificateNameInSystem = "AdGuard Certificate";

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String intermediateCertificateNameInSystem = "Adguard Certificate Secondary";

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final String appPackageName = "com.adguard.android";

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String appName = "AdGuard";

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String apkName = "adguard.apk";

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final String appVersion = "4.16.2";

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final String appVersionToUpdate = "4.16.2.1";

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final String versionTitle = "4.16.2";

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final String milestone = "4.16.2";

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final int versionCode = 42422001;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final String developerName = "";

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final String defaultLanguageCode = "system";

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final String defaultAppLanguage = "en";

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Map<String, Integer> supportedLanguages = Maps2.m28281k(Tuples3.m27680a(getDefaultLanguageCode(), Integer.valueOf(C4155d.f14210L)), Tuples3.m27680a("en", Integer.valueOf(C4155d.f14225k)), Tuples3.m27680a("ru", Integer.valueOf(C4155d.f14204F)), Tuples3.m27680a("de", Integer.valueOf(C4155d.f14229o)), Tuples3.m27680a("da", Integer.valueOf(C4155d.f14223i)), Tuples3.m27680a("uk", Integer.valueOf(C4155d.f14213O)), Tuples3.m27680a("pt-PT", Integer.valueOf(C4155d.f14202D)), Tuples3.m27680a("pt", Integer.valueOf(C4155d.f14201C)), Tuples3.m27680a("hy", Integer.valueOf(C4155d.f14216b)), Tuples3.m27680a("ko", Integer.valueOf(C4155d.f14236v)), Tuples3.m27680a("ku", Integer.valueOf(C4155d.f14237w)), Tuples3.m27680a("pl", Integer.valueOf(C4155d.f14200B)), Tuples3.m27680a("zh-CN", Integer.valueOf(C4155d.f14219e)), Tuples3.m27680a("zh-TW", Integer.valueOf(C4155d.f14220f)), Tuples3.m27680a("id", Integer.valueOf(C4155d.f14233s)), Tuples3.m27680a("it", Integer.valueOf(C4155d.f14234t)), Tuples3.m27680a("cs", Integer.valueOf(C4155d.f14222h)), Tuples3.m27680a("sk", Integer.valueOf(C4155d.f14206H)), Tuples3.m27680a("bg", Integer.valueOf(C4155d.f14218d)), Tuples3.m27680a("es", Integer.valueOf(C4155d.f14208J)), Tuples3.m27680a("sr", Integer.valueOf(C4155d.f14205G)), Tuples3.m27680a("tr", Integer.valueOf(C4155d.f14212N)), Tuples3.m27680a("fr", Integer.valueOf(C4155d.f14228n)), Tuples3.m27680a("et", Integer.valueOf(C4155d.f14226l)), Tuples3.m27680a("lt", Integer.valueOf(C4155d.f14238x)), Tuples3.m27680a("sv", Integer.valueOf(C4155d.f14209K)), Tuples3.m27680a("hu", Integer.valueOf(C4155d.f14232r)), Tuples3.m27680a("fi", Integer.valueOf(C4155d.f14227m)), Tuples3.m27680a("vi", Integer.valueOf(C4155d.f14214P)), Tuples3.m27680a("hr", Integer.valueOf(C4155d.f14221g)), Tuples3.m27680a("nl", Integer.valueOf(C4155d.f14224j)), Tuples3.m27680a("nb", Integer.valueOf(C4155d.f14240z)), Tuples3.m27680a("fa", Integer.valueOf(C4155d.f14199A)), Tuples3.m27680a("ja", Integer.valueOf(C4155d.f14235u)), Tuples3.m27680a("ar", Integer.valueOf(C4155d.f14215a)), Tuples3.m27680a("be", Integer.valueOf(C4155d.f14217c)), Tuples3.m27680a("hi", Integer.valueOf(C4155d.f14231q)), Tuples3.m27680a("he", Integer.valueOf(C4155d.f14230p)), Tuples3.m27680a("sl", Integer.valueOf(C4155d.f14207I)), Tuples3.m27680a("ro", Integer.valueOf(C4155d.f14203E)), Tuples3.m27680a("th", Integer.valueOf(C4155d.f14211M)), Tuples3.m27680a("mk", Integer.valueOf(C4155d.f14239y)));

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final FlavorBuildChannel flavorBuildChannel;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final UpdateChannel defaultUpdateChannel;

    /* JADX INFO: renamed from: b3.a$a */
    /* JADX INFO: compiled from: AdGuardConfigurations.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14195a;

        static {
            int[] iArr = new int[FlavorBuildChannel.values().length];
            try {
                iArr[FlavorBuildChannel.Nightly.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlavorBuildChannel.Beta.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FlavorBuildChannel.RC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FlavorBuildChannel.Production.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f14195a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x028f  */
    public AdGuardConfigurations() {
        FlavorBuildChannel flavorBuildChannel;
        UpdateChannel updateChannel;
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics3.m34266f(ENGLISH, "ENGLISH");
        String lowerCase = "production".toLowerCase(ENGLISH);
        Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != 3633) {
            if (iHashCode != 3020272) {
                if (iHashCode == 1945553829 && lowerCase.equals("nightly")) {
                    flavorBuildChannel = FlavorBuildChannel.Nightly;
                } else {
                    flavorBuildChannel = FlavorBuildChannel.Production;
                }
            } else if (lowerCase.equals("beta")) {
                flavorBuildChannel = FlavorBuildChannel.Beta;
            } else {
                flavorBuildChannel = FlavorBuildChannel.Production;
            }
        } else if (lowerCase.equals("rc")) {
            flavorBuildChannel = FlavorBuildChannel.RC;
        } else {
            flavorBuildChannel = FlavorBuildChannel.Production;
        }
        this.flavorBuildChannel = flavorBuildChannel;
        int i10 = a.f14195a[getFlavorBuildChannel().ordinal()];
        if (i10 == 1) {
            updateChannel = UpdateChannel.Nightly;
        } else if (i10 == 2 || i10 == 3) {
            updateChannel = UpdateChannel.Beta;
        } else {
            if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            updateChannel = UpdateChannel.Release;
        }
        this.defaultUpdateChannel = updateChannel;
    }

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
