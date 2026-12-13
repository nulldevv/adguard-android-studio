package p348h;

import com.adguard.android.storage.LogLevel;
import p262a1.SettingsManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: h.h, reason: use source file name */
/* JADX INFO: compiled from: LogLevelManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lh/h;", "Lh/g;", "Lh/k;", "loggerConfigurator", "La1/a;", "settingsManager", "<init>", "(Lh/k;La1/a;)V", "Lcom/adguard/android/storage/LogLevel;", "logLevel", "Le7/E;", "a", "(Lcom/adguard/android/storage/LogLevel;)V", "Lh/k;", "b", "La1/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LogLevelManagerImpl implements LogLevelManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LoggerConfigurator2 loggerConfigurator;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    public LogLevelManagerImpl(LoggerConfigurator2 loggerConfigurator, SettingsManager settingsManager) {
        Intrinsics3.m34267g(loggerConfigurator, "loggerConfigurator");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        this.loggerConfigurator = loggerConfigurator;
        this.settingsManager = settingsManager;
    }

    @Override // p348h.LogLevelManager
    /* JADX INFO: renamed from: a */
    public void mo29425a(LogLevel logLevel) {
        Intrinsics3.m34267g(logLevel, "logLevel");
        this.loggerConfigurator.m29431f(logLevel);
        this.settingsManager.mo14240C3(logLevel);
    }
}
