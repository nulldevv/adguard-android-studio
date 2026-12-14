package androidx.media;

/** MediaSessionManagerImplBase.java */
class MediaSessionManagerImplBase$RemoteUserInfoImplBase implements androidx.media.MediaSessionManager$RemoteUserInfoImpl {
    private String mPackageName;
    private int mPid;
    private int mUid;

    public MediaSessionManagerImplBase$RemoteUserInfoImplBase(String text, int value, int value2) {
        this.mPackageName = text;
        this.mPid = value;
        this.mUid = value2;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.media.MediaSessionManagerImplBase$RemoteUserInfoImplBase;
            if (flag) {
                androidx.media.MediaSessionManagerImplBase$RemoteUserInfoImplBase remoteUserInfoImplBase = (androidx.media.MediaSessionManagerImplBase$RemoteUserInfoImplBase) object;
                int value = this.mPid;
                if (value < 0) {
                    String text = this.mPackageName;
                    String text2 = remoteUserInfoImplBase.mPackageName;
                    boolean flag2 = android.text.TextUtils.equals((CharSequence) text, (CharSequence) text2);
                    if (!flag2) {
                        return false;
                    }
                    int value2 = this.mUid;
                    int value3 = remoteUserInfoImplBase.mUid;
                    if (value2 != value3) {
                        return false;
                    }
                    return true;
                }
                int value4 = remoteUserInfoImplBase.mPid;
                if (value4 >= 0) {
                    String text3 = this.mPackageName;
                    String text4 = remoteUserInfoImplBase.mPackageName;
                    boolean flag3 = android.text.TextUtils.equals((CharSequence) text3, (CharSequence) text4);
                    if (!flag3) {
                        return false;
                    }
                    int value5 = this.mPid;
                    int value6 = remoteUserInfoImplBase.mPid;
                    if (value5 != value6) {
                        return false;
                    }
                    int value7 = this.mUid;
                    int value8 = remoteUserInfoImplBase.mUid;
                    if (value7 != value8) {
                        return false;
                    }
                    return true;
                }
                String text5 = this.mPackageName;
                String text6 = remoteUserInfoImplBase.mPackageName;
                boolean flag4 = android.text.TextUtils.equals((CharSequence) text5, (CharSequence) text6);
                if (!flag4) {
                    return false;
                }
                int value9 = this.mUid;
                int value10 = remoteUserInfoImplBase.mUid;
                if (value9 != value10) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public int getPid() {
        return this.mPid;
    }

    public int getUid() {
        return this.mUid;
    }

    public int hashCode() {
        String text = this.mPackageName;
        int value = this.mUid;
        Integer integer = Integer.valueOf(value);
        Object[] array = new Object[] {text, integer};
        return androidx.core.util.ObjectsCompat.hash(array);
    }
}
