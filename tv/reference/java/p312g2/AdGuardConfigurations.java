package p312g2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.UpdateChannel;
import java.util.Locale;
import java.util.Map;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Tuples3;
import p386n6.Maps2;
import p391o1.FlavorBuildChannel;
import p431s1.Configurations;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g2.a, reason: use source file name */
/* JADX INFO: compiled from: AdGuardConfigurations.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\u000f\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u0012\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u001a\u0010\u0015\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001a\u0010\u0017\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u001a\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u001a\u0010\u001d\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u001a\u0010\u001e\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001a\u0010 \u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u001a\u0010!\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010#\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\"\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u001a\u0010%\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b\r\u0010\bR\u001a\u0010'\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b&\u0010\bR\u001a\u0010+\u001a\u00020(8\u0016X\u0096D¢\u0006\f\n\u0004\b&\u0010)\u001a\u0004\b\u0013\u0010*R\u001a\u0010-\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b,\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001a\u0010/\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b.\u0010\u0006\u001a\u0004\b,\u0010\bR\u001a\u00101\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b0\u0010\u0006\u001a\u0004\b\u001b\u0010\bR&\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020(028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b$\u00105R\u001a\u0010;\u001a\u0002078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b.\u0010:R\u001a\u0010@\u001a\u00020<8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b\"\u0010?¨\u0006A"}, m19802d2 = {"Lg2/a;", "Ls1/a;", "<init>", "()V", "", "a", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "vpnSessionName", "b", "getHttpsCAFileName", "httpsCAFileName", "c", "getIntermediateHttpsCAFileName", "intermediateHttpsCAFileName", DateTokenConverter.CONVERTER_KEY, "f", "rootCaName", "e", "j", "intermediateRootCaName", "getCertificateNameInSystem", "certificateNameInSystem", "g", "getIntermediateCertificateNameInSystem", "intermediateCertificateNameInSystem", "h", "n", "appPackageName", "appName", "k", "apkName", "appVersion", "l", "appVersionToUpdate", "m", "versionTitle", "o", "milestone", "", "I", "()I", "versionCode", "p", "developerName", "q", "defaultLanguageCode", "r", "defaultAppLanguage", "", "s", "Ljava/util/Map;", "()Ljava/util/Map;", "supportedLanguages", "Lo1/i;", "t", "Lo1/i;", "()Lo1/i;", "flavorBuildChannel", "Lcom/adguard/android/storage/UpdateChannel;", "u", "Lcom/adguard/android/storage/UpdateChannel;", "()Lcom/adguard/android/storage/UpdateChannel;", "defaultUpdateChannel", "app_productionProdBackendTvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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
    public final int versionCode = 42422002;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final String developerName = "";

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final String defaultLanguageCode = "system";

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final String defaultAppLanguage = "en";

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Map<String, Integer> supportedLanguages = Maps2.m21989k(Tuples3.m21624a(getDefaultLanguageCode(), Integer.valueOf(C5442d.f13385L)), Tuples3.m21624a("en", Integer.valueOf(C5442d.f13400k)), Tuples3.m21624a("ru", Integer.valueOf(C5442d.f13379F)), Tuples3.m21624a("de", Integer.valueOf(C5442d.f13404o)), Tuples3.m21624a("da", Integer.valueOf(C5442d.f13398i)), Tuples3.m21624a("uk", Integer.valueOf(C5442d.f13388O)), Tuples3.m21624a("pt-PT", Integer.valueOf(C5442d.f13377D)), Tuples3.m21624a("pt", Integer.valueOf(C5442d.f13376C)), Tuples3.m21624a("hy", Integer.valueOf(C5442d.f13391b)), Tuples3.m21624a("ko", Integer.valueOf(C5442d.f13411v)), Tuples3.m21624a("ku", Integer.valueOf(C5442d.f13412w)), Tuples3.m21624a("pl", Integer.valueOf(C5442d.f13375B)), Tuples3.m21624a("zh-CN", Integer.valueOf(C5442d.f13394e)), Tuples3.m21624a("zh-TW", Integer.valueOf(C5442d.f13395f)), Tuples3.m21624a("id", Integer.valueOf(C5442d.f13408s)), Tuples3.m21624a("it", Integer.valueOf(C5442d.f13409t)), Tuples3.m21624a("cs", Integer.valueOf(C5442d.f13397h)), Tuples3.m21624a("sk", Integer.valueOf(C5442d.f13381H)), Tuples3.m21624a("bg", Integer.valueOf(C5442d.f13393d)), Tuples3.m21624a("es", Integer.valueOf(C5442d.f13383J)), Tuples3.m21624a("sr", Integer.valueOf(C5442d.f13380G)), Tuples3.m21624a("tr", Integer.valueOf(C5442d.f13387N)), Tuples3.m21624a("fr", Integer.valueOf(C5442d.f13403n)), Tuples3.m21624a("et", Integer.valueOf(C5442d.f13401l)), Tuples3.m21624a("lt", Integer.valueOf(C5442d.f13413x)), Tuples3.m21624a("sv", Integer.valueOf(C5442d.f13384K)), Tuples3.m21624a("hu", Integer.valueOf(C5442d.f13407r)), Tuples3.m21624a("fi", Integer.valueOf(C5442d.f13402m)), Tuples3.m21624a("vi", Integer.valueOf(C5442d.f13389P)), Tuples3.m21624a("hr", Integer.valueOf(C5442d.f13396g)), Tuples3.m21624a("nl", Integer.valueOf(C5442d.f13399j)), Tuples3.m21624a("nb", Integer.valueOf(C5442d.f13415z)), Tuples3.m21624a("fa", Integer.valueOf(C5442d.f13374A)), Tuples3.m21624a("ja", Integer.valueOf(C5442d.f13410u)), Tuples3.m21624a("ar", Integer.valueOf(C5442d.f13390a)), Tuples3.m21624a("be", Integer.valueOf(C5442d.f13392c)), Tuples3.m21624a("hi", Integer.valueOf(C5442d.f13406q)), Tuples3.m21624a("he", Integer.valueOf(C5442d.f13405p)), Tuples3.m21624a("sl", Integer.valueOf(C5442d.f13382I)), Tuples3.m21624a("ro", Integer.valueOf(C5442d.f13378E)), Tuples3.m21624a("th", Integer.valueOf(C5442d.f13386M)), Tuples3.m21624a("mk", Integer.valueOf(C5442d.f13414y)));

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final FlavorBuildChannel flavorBuildChannel;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final UpdateChannel defaultUpdateChannel;

    /* JADX INFO: renamed from: g2.a$a */
    /* JADX INFO: compiled from: AdGuardConfigurations.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13370a;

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
            f13370a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0299  */
    public AdGuardConfigurations() {
        FlavorBuildChannel flavorBuildChannel;
        UpdateChannel updateChannel;
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.m19858e(ENGLISH, "ENGLISH");
        String lowerCase = "production".toLowerCase(ENGLISH);
        Intrinsics.m19858e(lowerCase, "toLowerCase(...)");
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
        int i9 = a.f13370a[getFlavorBuildChannel().ordinal()];
        if (i9 == 1) {
            updateChannel = UpdateChannel.Nightly;
        } else if (i9 == 2 || i9 == 3) {
            updateChannel = UpdateChannel.Beta;
        } else {
            if (i9 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            updateChannel = UpdateChannel.Release;
        }
        this.defaultUpdateChannel = updateChannel;
    }

    @Override // p431s1.Configurations
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getDeveloperName() {
        return this.developerName;
    }

    @Override // p431s1.Configurations
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getAppVersion() {
        return this.appVersion;
    }

    @Override // p431s1.Configurations
    /* JADX INFO: renamed from: c, reason: from getter */
    public String getVersionTitle() {
        return this.versionTitle;
    }

    @Override // p431s1.Configurations
    /* JADX INFO: renamed from: d, reason: from getter */
    public String getAppName() {
        return this.appName;
    }

    @Override // p431s1.Configurations
    /* JADX INFO: renamed from: e, reason: from getter */
    public int getVersionCode() {
        return this.versionCode;
    }

    @Override // p431s1.Configurations
    /* JADX INFO: renamed from: f, reason: from getter */
    public String getRootCaName() {
        return this.rootCaName;
    }

    @Override // p431s1.Configurations
    /* JADX INFO: renamed from: g, reason: from getter */
    public String getAppVersionToUpdate() {
        return this.appVersionToUpdate;
    }

    @Override // p431s1.Configurations
    /* JADX INFO: renamed from: h, reason: from getter */
    public String getDefaultAppLanguage() {
        return this.defaultAppLanguage;
    }

    @Override // p431s1.Configurations
    /* JADX INFO: renamed from: i, reason: from getter */
    public String getVpnSessionName() {
        return this.vpnSessionName;
    }

    @Override // p431s1.Configurations
    /* JADX INFO: renamed from: j, reason: from getter */
    public String getIntermediateRootCaName() {
        return this.intermediateRootCaName;
    }

    @Override // p431s1.Configurations
    /* JADX INFO: renamed from: k, reason: from getter */
    public String getApkName() {
        return this.apkName;
    }

    @Override // p431s1.Configurations
    /* JADX INFO: renamed from: l, reason: from getter */
    public UpdateChannel getDefaultUpdateChannel() {
        return this.defaultUpdateChannel;
    }

    @Override // p431s1.Configurations
    /* JADX INFO: renamed from: m */
    public Map<String, Integer> mo15048m() {
        return this.supportedLanguages;
    }

    @Override // p431s1.Configurations
    /* JADX INFO: renamed from: n, reason: from getter */
    public String getAppPackageName() {
        return this.appPackageName;
    }

    @Override // p431s1.Configurations
    /* JADX INFO: renamed from: o, reason: from getter */
    public String getMilestone() {
        return this.milestone;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public String getDefaultLanguageCode() {
        return this.defaultLanguageCode;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public FlavorBuildChannel getFlavorBuildChannel() {
        return this.flavorBuildChannel;
    }
}
