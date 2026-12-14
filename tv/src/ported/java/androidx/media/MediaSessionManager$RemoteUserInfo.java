package androidx.media;

/** MediaSessionManager.java */
public final class MediaSessionManager$RemoteUserInfo {
    public static final String LEGACY_CONTROLLER = "android.media.session.MediaController";
    public static final int UNKNOWN_PID = -1;
    public static final int UNKNOWN_UID = -1;
    androidx.media.MediaSessionManager$RemoteUserInfoImpl mImpl;

    public MediaSessionManager$RemoteUserInfo(android.media.session.MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        androidx.media.MediaSessionManagerImplApi28$RemoteUserInfoImplApi28 remoteUserInfoImplApi28 = new androidx.media.MediaSessionManagerImplApi28$RemoteUserInfoImplApi28(remoteUserInfo);
        this.mImpl = remoteUserInfoImplApi28;
    }

    public MediaSessionManager$RemoteUserInfo(String text, int value, int value2) {
        androidx.media.MediaSessionManagerImplApi28$RemoteUserInfoImplApi28 remoteUserInfoImplApi28 = new androidx.media.MediaSessionManagerImplApi28$RemoteUserInfoImplApi28(text, value, value2);
        this.mImpl = remoteUserInfoImplApi28;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.media.MediaSessionManager$RemoteUserInfo;
            if (flag) {
                androidx.media.MediaSessionManager$RemoteUserInfoImpl remoteUserInfoImpl = this.mImpl;
                androidx.media.MediaSessionManager$RemoteUserInfo remoteUserInfo = (androidx.media.MediaSessionManager$RemoteUserInfo) object;
                androidx.media.MediaSessionManager$RemoteUserInfoImpl remoteUserInfoImpl2 = remoteUserInfo.mImpl;
                return remoteUserInfoImpl.equals((Object) remoteUserInfoImpl2);
            }
            return false;
        }
        return true;
    }

    public String getPackageName() {
        androidx.media.MediaSessionManager$RemoteUserInfoImpl remoteUserInfoImpl = this.mImpl;
        return remoteUserInfoImpl.getPackageName();
    }

    public int getPid() {
        androidx.media.MediaSessionManager$RemoteUserInfoImpl remoteUserInfoImpl = this.mImpl;
        return remoteUserInfoImpl.getPid();
    }

    public int getUid() {
        androidx.media.MediaSessionManager$RemoteUserInfoImpl remoteUserInfoImpl = this.mImpl;
        return remoteUserInfoImpl.getUid();
    }

    public int hashCode() {
        androidx.media.MediaSessionManager$RemoteUserInfoImpl remoteUserInfoImpl = this.mImpl;
        return remoteUserInfoImpl.hashCode();
    }
}
