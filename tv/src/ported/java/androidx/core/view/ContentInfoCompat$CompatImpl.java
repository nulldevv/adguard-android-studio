package androidx.core.view;

/** ContentInfoCompat.java */
final class ContentInfoCompat$CompatImpl implements androidx.core.view.ContentInfoCompat$Compat {
    private final android.content.ClipData mClip;
    private final android.os.Bundle mExtras;
    private final int mFlags;
    private final android.net.Uri mLinkUri;
    private final int mSource;

    public ContentInfoCompat$CompatImpl(androidx.core.view.ContentInfoCompat$BuilderCompatImpl builderCompatImpl) {
        android.content.ClipData clipData = builderCompatImpl.mClip;
        Object object = androidx.core.util.Preconditions.checkNotNull((Object) clipData);
        android.content.ClipData clipData2 = (android.content.ClipData) object;
        this.mClip = clipData2;
        int value = builderCompatImpl.mSource;
        int value2 = androidx.core.util.Preconditions.checkArgumentInRange(value, 0, 5, "source");
        this.mSource = value2;
        int value3 = builderCompatImpl.mFlags;
        int value4 = androidx.core.util.Preconditions.checkFlagsArgument(value3, 1);
        this.mFlags = value4;
        android.net.Uri uri = builderCompatImpl.mLinkUri;
        this.mLinkUri = uri;
        android.os.Bundle bundle = builderCompatImpl.mExtras;
        this.mExtras = bundle;
    }

    public android.content.ClipData getClip() {
        return this.mClip;
    }

    public android.os.Bundle getExtras() {
        return this.mExtras;
    }

    public int getFlags() {
        return this.mFlags;
    }

    public android.net.Uri getLinkUri() {
        return this.mLinkUri;
    }

    public int getSource() {
        return this.mSource;
    }

    public android.view.ContentInfo getWrapped() {
        return null;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ContentInfoCompat{clip=");
        android.content.ClipData clipData = this.mClip;
        android.content.ClipDescription clipDescription = clipData.getDescription();
        stringBuilder.append((Object) clipDescription);
        stringBuilder.append(", source=");
        int value = this.mSource;
        String text = androidx.core.view.ContentInfoCompat.sourceToString(value);
        stringBuilder.append(text);
        stringBuilder.append(", flags=");
        int value2 = this.mFlags;
        String text2 = androidx.core.view.ContentInfoCompat.flagsToString(value2);
        stringBuilder.append(text2);
        android.net.Uri uri = this.mLinkUri;
        if (uri != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(", hasLinkUri(");
            android.net.Uri uri2 = this.mLinkUri;
            String text3 = uri2.toString();
            int value3 = text3.length();
            stringBuilder2.append(value3);
            stringBuilder2.append(")");
            String text4 = stringBuilder2.toString();
            stringBuilder.append(text4);
            android.os.Bundle bundle = this.mExtras;
            if (bundle != null) {
                stringBuilder.append(", hasExtras");
                stringBuilder.append("}");
                return stringBuilder.toString();
            }
            stringBuilder.append("");
            stringBuilder.append("}");
            return stringBuilder.toString();
        }
        stringBuilder.append("");
        android.os.Bundle bundle2 = this.mExtras;
        if (bundle2 != null) {
            stringBuilder.append(", hasExtras");
            stringBuilder.append("}");
            return stringBuilder.toString();
        }
        stringBuilder.append("");
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}
