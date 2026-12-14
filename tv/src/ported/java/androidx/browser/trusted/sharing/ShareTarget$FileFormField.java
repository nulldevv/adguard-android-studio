package androidx.browser.trusted.sharing;

/** ShareTarget.java */
public final class ShareTarget$FileFormField {
    public static final String KEY_ACCEPTED_TYPES = "androidx.browser.trusted.sharing.KEY_ACCEPTED_TYPES";
    public static final String KEY_NAME = "androidx.browser.trusted.sharing.KEY_FILE_NAME";
    public final java.util.List acceptedTypes;
    public final String name;

    public ShareTarget$FileFormField(String text, java.util.List list) {
        this.name = text;
        java.util.List list2 = java.util.Collections.unmodifiableList(list);
        this.acceptedTypes = list2;
    }

    public static androidx.browser.trusted.sharing.ShareTarget$FileFormField fromBundle(android.os.Bundle bundle) {
        if (bundle != null) {
            String text = ((android.os.BaseBundle) bundle).getString("androidx.browser.trusted.sharing.KEY_FILE_NAME");
            java.util.ArrayList arrayList = bundle.getStringArrayList("androidx.browser.trusted.sharing.KEY_ACCEPTED_TYPES");
            if (text == null) {
                return null;
            }
            if (arrayList != null) {
                return new androidx.browser.trusted.sharing.ShareTarget$FileFormField(text, (java.util.List) arrayList);
            }
            return null;
        }
        return null;
    }

    public android.os.Bundle toBundle() {
        android.os.Bundle bundle = new android.os.Bundle();
        String text = this.name;
        ((android.os.BaseBundle) bundle).putString("androidx.browser.trusted.sharing.KEY_FILE_NAME", text);
        java.util.List list = this.acceptedTypes;
        java.util.ArrayList arrayList = new java.util.ArrayList((java.util.Collection) list);
        bundle.putStringArrayList("androidx.browser.trusted.sharing.KEY_ACCEPTED_TYPES", arrayList);
        return bundle;
    }
}
