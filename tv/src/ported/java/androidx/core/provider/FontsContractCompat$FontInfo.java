package androidx.core.provider;

/** FontsContractCompat.java */
public class FontsContractCompat$FontInfo {
    private final boolean mItalic;
    private final int mResultCode;
    private final int mTtcIndex;
    private final android.net.Uri mUri;
    private final int mWeight;

    public FontsContractCompat$FontInfo(android.net.Uri uri, int value, int value2, boolean flag, int value3) {
        Object object = androidx.core.util.Preconditions.checkNotNull((Object) uri);
        android.net.Uri uri2 = (android.net.Uri) object;
        this.mUri = uri2;
        this.mTtcIndex = value;
        this.mWeight = value2;
        this.mItalic = flag;
        this.mResultCode = value3;
    }

    public static androidx.core.provider.FontsContractCompat$FontInfo create(android.net.Uri uri, int value, int value2, boolean flag, int value3) {
        androidx.core.provider.FontsContractCompat$FontInfo fontInfo = new androidx.core.provider.FontsContractCompat$FontInfo(uri, value, value2, flag, value3);
        return fontInfo;
    }

    public int getResultCode() {
        return this.mResultCode;
    }

    public int getTtcIndex() {
        return this.mTtcIndex;
    }

    public android.net.Uri getUri() {
        return this.mUri;
    }

    public int getWeight() {
        return this.mWeight;
    }

    public boolean isItalic() {
        return this.mItalic;
    }
}
