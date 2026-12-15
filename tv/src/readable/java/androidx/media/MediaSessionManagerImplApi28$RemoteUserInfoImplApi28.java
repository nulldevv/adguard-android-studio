package androidx.media;

import android.media.session.MediaSessionManager.RemoteUserInfo;
import androidx.media.MediaSessionManagerImplBase$RemoteUserInfoImplBase;

/** MediaSessionManagerImplApi28.java */
final class MediaSessionManagerImplApi28$RemoteUserInfoImplApi28 extends MediaSessionManagerImplBase$RemoteUserInfoImplBase {
    final RemoteUserInfo mObject;

    public MediaSessionManagerImplApi28$RemoteUserInfoImplApi28(RemoteUserInfo mObject) {
        super(mObject.getPackageName(), mObject.getPid(), mObject.getUid());
        this.mObject = mObject;
    }

    public MediaSessionManagerImplApi28$RemoteUserInfoImplApi28(String text, int number, int number2) {
        super(text, number, number2);
        this.mObject = new RemoteUserInfo(text, number, number2);
    }
}
