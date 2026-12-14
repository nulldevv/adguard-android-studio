package androidx.activity;

/** PipHintTracker.kt */
public final class Api26Impl {
    public static final androidx.activity.Api26Impl INSTANCE;

    static {
        androidx.activity.Api26Impl api26Impl = new androidx.activity.Api26Impl();
        INSTANCE = api26Impl;
    }

    private Api26Impl() {}

    public final void setPipParamsSourceRectHint(android.app.Activity activity, android.graphics.Rect rect) {
        android.app.PictureInPictureParams.Builder builder = new android.app.PictureInPictureParams.Builder();
        android.app.PictureInPictureParams.Builder builder2 = builder.setSourceRectHint(rect);
        android.app.PictureInPictureParams pictureInPictureParams = builder2.build();
        activity.setPictureInPictureParams(pictureInPictureParams);
    }
}
