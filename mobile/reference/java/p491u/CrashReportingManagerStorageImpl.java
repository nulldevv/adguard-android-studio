package p491u;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.dnslibs.BuildConfig;
import p032D1.Configurations;
import p042E1.DevSettingsStorage;
import p262a1.SettingsManager;
import p441p4.InterfaceC9929a;
import p484t3.CrashReportingManagerStorage;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: u.b, reason: use source file name */
/* JADX INFO: compiled from: CrashReportingManagerStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0015R\u0014\u0010\u001e\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0015R\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0015R\u0014\u0010 \u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0015R\u0014\u0010\"\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0015R\u0014\u0010$\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0015R\u0016\u0010%\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0015¨\u0006&"}, m34209d2 = {"Lu/b;", "Lt3/c;", "LE1/e;", "devSettingsStorage", "La1/a;", "settingsManager", "LD1/a;", "configurations", "Lp4/a;", "loggerConfiguratorStorage", "<init>", "(LE1/e;La1/a;LD1/a;Lp4/a;)V", "a", "LE1/e;", "b", "La1/a;", "c", "LD1/a;", DateTokenConverter.CONVERTER_KEY, "Lp4/a;", "", "()Ljava/lang/String;", "dsnUrl", "", IntegerTokenConverter.CONVERTER_KEY, "()Z", "crashReportingAndInteraction", "h", BuildConfig.BUILD_TYPE, "f", "environment", "developerName", "versionTitle", "e", "versionCode", "g", "multiKitVersion", "currentLogFilePath", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CrashReportingManagerStorageImpl implements CrashReportingManagerStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DevSettingsStorage devSettingsStorage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final InterfaceC9929a loggerConfiguratorStorage;

    public CrashReportingManagerStorageImpl(DevSettingsStorage devSettingsStorage, SettingsManager settingsManager, Configurations configurations, InterfaceC9929a loggerConfiguratorStorage) {
        Intrinsics3.m34267g(devSettingsStorage, "devSettingsStorage");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(configurations, "configurations");
        Intrinsics3.m34267g(loggerConfiguratorStorage, "loggerConfiguratorStorage");
        this.devSettingsStorage = devSettingsStorage;
        this.settingsManager = settingsManager;
        this.configurations = configurations;
        this.loggerConfiguratorStorage = loggerConfiguratorStorage;
    }

    @Override // p484t3.CrashReportingManagerStorage
    /* JADX INFO: renamed from: a */
    public String mo38072a() {
        return this.devSettingsStorage.mo2531a();
    }

    @Override // p484t3.CrashReportingManagerStorage
    /* JADX INFO: renamed from: b */
    public String mo38073b() {
        return this.loggerConfiguratorStorage.mo37248b();
    }

    @Override // p484t3.CrashReportingManagerStorage
    /* JADX INFO: renamed from: c */
    public String mo38074c() {
        return this.configurations.mo1592c();
    }

    @Override // p484t3.CrashReportingManagerStorage
    /* JADX INFO: renamed from: d */
    public String mo38075d() {
        return "https://4ad379578f284b35843cc02b06e369b0:5a1199281ca343cbb08b41fce8ee6120@s10.adtidy.net/40";
    }

    @Override // p484t3.CrashReportingManagerStorage
    /* JADX INFO: renamed from: e */
    public String mo38076e() {
        return String.valueOf(this.configurations.mo1594e());
    }

    @Override // p484t3.CrashReportingManagerStorage
    /* JADX INFO: renamed from: f */
    public String mo38077f() {
        return "production";
    }

    @Override // p484t3.CrashReportingManagerStorage
    /* JADX INFO: renamed from: g */
    public String mo38078g() {
        return "4.0.24";
    }

    @Override // p484t3.CrashReportingManagerStorage
    /* JADX INFO: renamed from: h */
    public String mo38079h() {
        return this.configurations.mo1609t();
    }

    @Override // p484t3.CrashReportingManagerStorage
    /* JADX INFO: renamed from: i */
    public boolean mo38080i() {
        return this.settingsManager.mo14274f();
    }
}
