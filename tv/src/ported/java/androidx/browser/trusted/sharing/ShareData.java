package androidx.browser.trusted.sharing;

/** ShareData.java */
public final class ShareData {
    public static final String KEY_TEXT = "androidx.browser.trusted.sharing.KEY_TEXT";
    public static final String KEY_TITLE = "androidx.browser.trusted.sharing.KEY_TITLE";
    public static final String KEY_URIS = "androidx.browser.trusted.sharing.KEY_URIS";
    public final String text;
    public final String title;
    public final java.util.List uris;

    public ShareData(String text, String text2, java.util.List list) {
        this.title = text;
        this.text = text2;
        this.uris = list;
    }

    public static androidx.browser.trusted.sharing.ShareData fromBundle(android.os.Bundle bundle) {
        String text = ((android.os.BaseBundle) bundle).getString("androidx.browser.trusted.sharing.KEY_TITLE");
        String text2 = ((android.os.BaseBundle) bundle).getString("androidx.browser.trusted.sharing.KEY_TEXT");
        java.util.ArrayList arrayList = bundle.getParcelableArrayList("androidx.browser.trusted.sharing.KEY_URIS");
        return new androidx.browser.trusted.sharing.ShareData(text, text2, (java.util.List) arrayList);
    }

    public android.os.Bundle toBundle() {
        android.os.Bundle bundle = new android.os.Bundle();
        String text = this.title;
        ((android.os.BaseBundle) bundle).putString("androidx.browser.trusted.sharing.KEY_TITLE", text);
        String text2 = this.text;
        ((android.os.BaseBundle) bundle).putString("androidx.browser.trusted.sharing.KEY_TEXT", text2);
        java.util.List list = this.uris;
        if (list == null) {
            return bundle;
        }
        java.util.List list2 = this.uris;
        java.util.ArrayList arrayList = new java.util.ArrayList((java.util.Collection) list2);
        bundle.putParcelableArrayList("androidx.browser.trusted.sharing.KEY_URIS", arrayList);
        return bundle;
    }
}
