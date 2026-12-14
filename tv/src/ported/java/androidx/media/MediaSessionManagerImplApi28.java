package androidx.media;

/** MediaSessionManagerImplApi28.java */
class MediaSessionManagerImplApi28 extends androidx.media.MediaSessionManagerImplApi21 {
    android.media.session.MediaSessionManager mObject;

    public MediaSessionManagerImplApi28(android.content.Context context) {
        super(context);
        Object object = context.getSystemService("media_session");
        android.media.session.MediaSessionManager mediaSessionManager = (android.media.session.MediaSessionManager) object;
        this.mObject = mediaSessionManager;
    }

    public boolean isTrustedForMediaControl(androidx.media.MediaSessionManager$RemoteUserInfoImpl remoteUserInfoImpl) {
        return super.isTrustedForMediaControl(remoteUserInfoImpl);
    }
}
