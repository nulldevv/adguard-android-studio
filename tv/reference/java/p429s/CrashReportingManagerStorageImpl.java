package p429s;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.dnslibs.BuildConfig;
import p181U0.SettingsManager;
import p431s1.Configurations;
import p433s3.InterfaceC7058a;
import p441t1.DevSettingsStorage;
import p472w2.CrashReportingManagerStorage;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s.b, reason: use source file name */
/* JADX INFO: compiled from: CrashReportingManagerStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0015R\u0014\u0010\u001e\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0015R\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0015R\u0014\u0010 \u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0015R\u0014\u0010\"\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0015R\u0014\u0010$\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0015R\u0016\u0010%\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0015¨\u0006&"}, m19802d2 = {"Ls/b;", "Lw2/c;", "Lt1/e;", "devSettingsStorage", "LU0/a;", "settingsManager", "Ls1/a;", "configurations", "Ls3/a;", "loggerConfiguratorStorage", "<init>", "(Lt1/e;LU0/a;Ls1/a;Ls3/a;)V", "a", "Lt1/e;", "b", "LU0/a;", "c", "Ls1/a;", DateTokenConverter.CONVERTER_KEY, "Ls3/a;", "", "()Ljava/lang/String;", "dsnUrl", "", IntegerTokenConverter.CONVERTER_KEY, "()Z", "crashReportingAndInteraction", "h", BuildConfig.BUILD_TYPE, "f", "environment", "developerName", "versionTitle", "e", "versionCode", "g", "multiKitVersion", "currentLogFilePath", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class CrashReportingManagerStorageImpl implements CrashReportingManagerStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DevSettingsStorage devSettingsStorage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final InterfaceC7058a loggerConfiguratorStorage;

    public CrashReportingManagerStorageImpl(DevSettingsStorage devSettingsStorage, SettingsManager settingsManager, Configurations configurations, InterfaceC7058a loggerConfiguratorStorage) {
        Intrinsics.m19859f(devSettingsStorage, "devSettingsStorage");
        Intrinsics.m19859f(settingsManager, "settingsManager");
        Intrinsics.m19859f(configurations, "configurations");
        Intrinsics.m19859f(loggerConfiguratorStorage, "loggerConfiguratorStorage");
        this.devSettingsStorage = devSettingsStorage;
        this.settingsManager = settingsManager;
        this.configurations = configurations;
        this.loggerConfiguratorStorage = loggerConfiguratorStorage;
    }

    @Override // p472w2.CrashReportingManagerStorage
    /* JADX INFO: renamed from: a */
    public String mo23829a() {
        return this.devSettingsStorage.mo24464a();
    }

    @Override // p472w2.CrashReportingManagerStorage
    /* JADX INFO: renamed from: b */
    public String mo23830b() {
        return this.loggerConfiguratorStorage.mo23868b();
    }

    @Override // p472w2.CrashReportingManagerStorage
    /* JADX INFO: renamed from: c */
    public String mo23831c() {
        return this.configurations.mo15038c();
    }

    @Override // p472w2.CrashReportingManagerStorage
    /* JADX INFO: renamed from: d */
    public String mo23832d() {
        return "https://4ad379578f284b35843cc02b06e369b0:5a1199281ca343cbb08b41fce8ee6120@s10.adtidy.net/40";
    }

    @Override // p472w2.CrashReportingManagerStorage
    /* JADX INFO: renamed from: e */
    public String mo23833e() {
        return String.valueOf(this.configurations.mo15040e());
    }

    @Override // p472w2.CrashReportingManagerStorage
    /* JADX INFO: renamed from: f */
    public String mo23834f() {
        return "production";
    }

    @Override // p472w2.CrashReportingManagerStorage
    /* JADX INFO: renamed from: g */
    public String mo23835g() {
        return "4.0.24";
    }

    @Override // p472w2.CrashReportingManagerStorage
    /* JADX INFO: renamed from: h */
    public String mo23836h() {
        return this.configurations.mo15050o();
    }

    @Override // p472w2.CrashReportingManagerStorage
    /* JADX INFO: renamed from: i */
    public boolean mo23837i() {
        return this.settingsManager.mo6450f();
    }
}
