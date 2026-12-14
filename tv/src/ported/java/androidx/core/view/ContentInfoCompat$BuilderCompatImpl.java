package androidx.core.view;

/** ContentInfoCompat.java */
final class ContentInfoCompat$BuilderCompatImpl implements androidx.core.view.ContentInfoCompat$BuilderCompat {
    android.content.ClipData mClip;
    android.os.Bundle mExtras;
    int mFlags;
    android.net.Uri mLinkUri;
    int mSource;

    public ContentInfoCompat$BuilderCompatImpl(android.content.ClipData clipData, int value) {
        this.mClip = clipData;
        this.mSource = value;
    }

    public ContentInfoCompat$BuilderCompatImpl(androidx.core.view.ContentInfoCompat contentInfoCompat) {
        android.content.ClipData clipData = contentInfoCompat.getClip();
        this.mClip = clipData;
        int value = contentInfoCompat.getSource();
        this.mSource = value;
        int value2 = contentInfoCompat.getFlags();
        this.mFlags = value2;
        android.net.Uri uri = contentInfoCompat.getLinkUri();
        this.mLinkUri = uri;
        android.os.Bundle bundle = contentInfoCompat.getExtras();
        this.mExtras = bundle;
    }

    public androidx.core.view.ContentInfoCompat build() {
        androidx.core.view.ContentInfoCompat$CompatImpl compatImpl = new androidx.core.view.ContentInfoCompat$CompatImpl(this);
        return new androidx.core.view.ContentInfoCompat((androidx.core.view.ContentInfoCompat$Compat) compatImpl);
    }

    public void setClip(android.content.ClipData clipData) {
        this.mClip = clipData;
    }

    public void setExtras(android.os.Bundle bundle) {
        this.mExtras = bundle;
    }

    public void setFlags(int value) {
        this.mFlags = value;
    }

    public void setLinkUri(android.net.Uri uri) {
        this.mLinkUri = uri;
    }

    public void setSource(int value) {
        this.mSource = value;
    }
}
