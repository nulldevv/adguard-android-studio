package h;

import a1.a;
import com.adguard.android.storage.LogLevel;
import kotlin.jvm.internal.p;

/** LogLevelManagerImpl.kt */
@kotlin.Metadata(
    d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016\u00a2\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0010"},
    d2 = {"Lh/h;", "Lh/g;", "Lh/k;", "loggerConfigurator", "La1/a;", "settingsManager", "<init>", "(Lh/k;La1/a;)V", "Lcom/adguard/android/storage/LogLevel;", "logLevel", "Le7/E;", "a", "(Lcom/adguard/android/storage/LogLevel;)V", "Lh/k;", "settingsManager", "La1/a;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class h implements g {
    public final k a;
    public final a settingsManager;

    public h(k loggerConfigurator, a settingsManager) {
        p.g(loggerConfigurator, "loggerConfigurator");
        p.g(settingsManager, "settingsManager");
        this.a = loggerConfigurator;
        this.settingsManager = settingsManager;
    }

    public void a(LogLevel logLevel) {
        p.g(logLevel, "logLevel");
        this.a.f(logLevel);
        this.settingsManager.C3(logLevel);
    }
}
