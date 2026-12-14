package androidx.media;

/** MediaSessionManagerImplApi21.java */
class MediaSessionManagerImplApi21 extends androidx.media.MediaSessionManagerImplBase {
    public MediaSessionManagerImplApi21(android.content.Context context) {
        super(context);
        this.mContext = context;
    }

    private boolean hasMediaControlPermission(androidx.media.MediaSessionManager$RemoteUserInfoImpl remoteUserInfoImpl) {
        android.content.Context context = this.getContext();
        int value = remoteUserInfoImpl.getPid();
        int value2 = remoteUserInfoImpl.getUid();
        int value3 = context.checkPermission("android.permission.MEDIA_CONTENT_CONTROL", value, value2);
        if (value3 != 0) {
            return false;
        }
        return true;
    }

    public boolean isTrustedForMediaControl(androidx.media.MediaSessionManager$RemoteUserInfoImpl remoteUserInfoImpl) {
        boolean flag = this.hasMediaControlPermission(remoteUserInfoImpl);
        if (flag) {
            return true;
        }
        boolean flag2 = super.isTrustedForMediaControl(remoteUserInfoImpl);
        if (!flag2) {
            return false;
        }
        return true;
    }
}
