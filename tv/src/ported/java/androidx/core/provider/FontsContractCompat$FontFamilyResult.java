package androidx.core.provider;

/** FontsContractCompat.java */
public class FontsContractCompat$FontFamilyResult {
    public static final int STATUS_OK = 0;
    public static final int STATUS_UNEXPECTED_DATA_PROVIDED = 2;
    public static final int STATUS_WRONG_CERTIFICATES = 1;
    private final androidx.core.provider.FontsContractCompat$FontInfo[] mFonts;
    private final int mStatusCode;

    public FontsContractCompat$FontFamilyResult(int value, androidx.core.provider.FontsContractCompat$FontInfo[] array) {
        this.mStatusCode = value;
        this.mFonts = array;
    }

    public static androidx.core.provider.FontsContractCompat$FontFamilyResult create(int value, androidx.core.provider.FontsContractCompat$FontInfo[] array) {
        return new androidx.core.provider.FontsContractCompat$FontFamilyResult(value, array);
    }

    public androidx.core.provider.FontsContractCompat$FontInfo[] getFonts() {
        return this.mFonts;
    }

    public int getStatusCode() {
        return this.mStatusCode;
    }
}
