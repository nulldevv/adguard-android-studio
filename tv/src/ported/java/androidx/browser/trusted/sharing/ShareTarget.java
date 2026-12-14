package androidx.browser.trusted.sharing;

/** ShareTarget.java */
public final class ShareTarget {
    public static final String ENCODING_TYPE_MULTIPART = "multipart/form-data";
    public static final String ENCODING_TYPE_URL_ENCODED = "application/x-www-form-urlencoded";
    public static final String KEY_ACTION = "androidx.browser.trusted.sharing.KEY_ACTION";
    public static final String KEY_ENCTYPE = "androidx.browser.trusted.sharing.KEY_ENCTYPE";
    public static final String KEY_METHOD = "androidx.browser.trusted.sharing.KEY_METHOD";
    public static final String KEY_PARAMS = "androidx.browser.trusted.sharing.KEY_PARAMS";
    public static final String METHOD_GET = "GET";
    public static final String METHOD_POST = "POST";
    public final String action;
    public final String encodingType;
    public final String method;
    public final androidx.browser.trusted.sharing.ShareTarget$Params params;

    public ShareTarget(String text, String text2, String text3, androidx.browser.trusted.sharing.ShareTarget$Params params) {
        this.action = text;
        this.method = text2;
        this.encodingType = text3;
        this.params = params;
    }

    public static androidx.browser.trusted.sharing.ShareTarget fromBundle(android.os.Bundle bundle) {
        String text = ((android.os.BaseBundle) bundle).getString("androidx.browser.trusted.sharing.KEY_ACTION");
        String text2 = ((android.os.BaseBundle) bundle).getString("androidx.browser.trusted.sharing.KEY_METHOD");
        String text3 = ((android.os.BaseBundle) bundle).getString("androidx.browser.trusted.sharing.KEY_ENCTYPE");
        android.os.Bundle bundle2 = bundle.getBundle("androidx.browser.trusted.sharing.KEY_PARAMS");
        androidx.browser.trusted.sharing.ShareTarget$Params params = androidx.browser.trusted.sharing.ShareTarget$Params.fromBundle(bundle2);
        if (text == null) {
            return null;
        }
        if (params != null) {
            return new androidx.browser.trusted.sharing.ShareTarget(text, text2, text3, params);
        }
        return null;
    }

    public android.os.Bundle toBundle() {
        android.os.Bundle bundle = new android.os.Bundle();
        String text = this.action;
        ((android.os.BaseBundle) bundle).putString("androidx.browser.trusted.sharing.KEY_ACTION", text);
        String text2 = this.method;
        ((android.os.BaseBundle) bundle).putString("androidx.browser.trusted.sharing.KEY_METHOD", text2);
        String text3 = this.encodingType;
        ((android.os.BaseBundle) bundle).putString("androidx.browser.trusted.sharing.KEY_ENCTYPE", text3);
        androidx.browser.trusted.sharing.ShareTarget$Params params2 = this.params;
        android.os.Bundle bundle2 = params2.toBundle();
        bundle.putBundle("androidx.browser.trusted.sharing.KEY_PARAMS", bundle2);
        return bundle;
    }
}
