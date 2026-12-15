package androidx.core.provider;

import android.graphics.Typeface;

/** FontsContractCompat.java */
public class FontsContractCompat$FontRequestCallback {
    public static final int FAIL_REASON_FONT_LOAD_ERROR = -3;
    public static final int FAIL_REASON_FONT_NOT_FOUND = 1;
    public static final int FAIL_REASON_FONT_UNAVAILABLE = 2;
    public static final int FAIL_REASON_MALFORMED_QUERY = 3;
    public static final int FAIL_REASON_PROVIDER_NOT_FOUND = -1;
    public static final int FAIL_REASON_SECURITY_VIOLATION = -4;
    public static final int FAIL_REASON_WRONG_CERTIFICATES = -2;
    public static final int RESULT_OK = 0;
    static final int RESULT_SUCCESS = 0;

    public void onTypefaceRequestFailed(int number) {
    }

    public void onTypefaceRetrieved(Typeface typeface) {
    }
}
