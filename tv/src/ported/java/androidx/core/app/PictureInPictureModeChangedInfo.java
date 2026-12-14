package androidx.core.app;

/** PictureInPictureModeChangedInfo.kt */
public final class PictureInPictureModeChangedInfo {
    private final boolean isInPictureInPictureMode;
    private android.content.res.Configuration newConfiguration;

    public PictureInPictureModeChangedInfo(boolean flag) {
        this.isInPictureInPictureMode = flag;
    }

    public PictureInPictureModeChangedInfo(boolean flag, android.content.res.Configuration newConfig) {
        this(flag);
        kotlin.jvm.internal.p.f((Object) newConfig, "newConfig");
        this.newConfiguration = newConfig;
    }

    public final android.content.res.Configuration getNewConfig() {
        android.content.res.Configuration configuration = this.newConfiguration;
        if (configuration == null) {
            String text = "PictureInPictureModeChangedInfo must be constructed with the constructor that takes a Configuration to access the newConfig. Are you running on an API 26 or higher device that makes this information available?".toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        return configuration;
    }

    public final boolean isInPictureInPictureMode() {
        return this.isInPictureInPictureMode;
    }
}
