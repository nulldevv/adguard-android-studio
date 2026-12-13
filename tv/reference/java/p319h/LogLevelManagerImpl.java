package p319h;

import com.adguard.android.storage.LogLevel;
import p181U0.SettingsManager;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h.h, reason: use source file name */
/* JADX INFO: compiled from: LogLevelManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"Lh/h;", "Lh/g;", "Lh/k;", "loggerConfigurator", "LU0/a;", "settingsManager", "<init>", "(Lh/k;LU0/a;)V", "Lcom/adguard/android/storage/LogLevel;", "logLevel", "Lm6/E;", "a", "(Lcom/adguard/android/storage/LogLevel;)V", "Lh/k;", "b", "LU0/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LogLevelManagerImpl implements LogLevelManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LoggerConfigurator2 loggerConfigurator;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    public LogLevelManagerImpl(LoggerConfigurator2 loggerConfigurator, SettingsManager settingsManager) {
        Intrinsics.m19859f(loggerConfigurator, "loggerConfigurator");
        Intrinsics.m19859f(settingsManager, "settingsManager");
        this.loggerConfigurator = loggerConfigurator;
        this.settingsManager = settingsManager;
    }

    @Override // p319h.LogLevelManager
    /* JADX INFO: renamed from: a */
    public void mo15320a(LogLevel logLevel) {
        Intrinsics.m19859f(logLevel, "logLevel");
        this.loggerConfigurator.m15326f(logLevel);
        this.settingsManager.mo6460t0(logLevel);
    }
}
