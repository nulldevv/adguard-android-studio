package androidx.core.app;

/** MultiWindowModeChangedInfo.kt */
public final class MultiWindowModeChangedInfo {
    private final boolean isInMultiWindowMode;
    private android.content.res.Configuration newConfiguration;

    public MultiWindowModeChangedInfo(boolean flag) {
        this.isInMultiWindowMode = flag;
    }

    public MultiWindowModeChangedInfo(boolean flag, android.content.res.Configuration newConfig) {
        this(flag);
        kotlin.jvm.internal.p.f((Object) newConfig, "newConfig");
        this.newConfiguration = newConfig;
    }

    public final android.content.res.Configuration getNewConfig() {
        android.content.res.Configuration configuration = this.newConfiguration;
        if (configuration == null) {
            String text = "MultiWindowModeChangedInfo must be constructed with the constructor that takes a Configuration to access the newConfig. Are you running on an API 26 or higher device that makes this information available?".toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        return configuration;
    }

    public final boolean isInMultiWindowMode() {
        return this.isInMultiWindowMode;
    }
}
