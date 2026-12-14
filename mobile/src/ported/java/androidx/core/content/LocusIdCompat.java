package androidx.core.content;

/** LocusIdCompat.java */
public final class LocusIdCompat {
    private final String mId;
    private final android.content.LocusId mWrapped;

    public LocusIdCompat(String text) {
        CharSequence charSequence = androidx.core.util.Preconditions.checkStringNotEmpty((CharSequence) text, (Object) "id cannot be empty");
        String text2 = (String) charSequence;
        this.mId = text2;
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 29) {
            this.mWrapped = null;
            return;
        }
        android.content.LocusId locusId = androidx.core.content.LocusIdCompat$Api29Impl.create(text);
        this.mWrapped = locusId;
    }

    private String getSanitizedId() {
        String text = this.mId;
        int value = text.length();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(value);
        stringBuilder.append("_chars");
        return stringBuilder.toString();
    }

    public static androidx.core.content.LocusIdCompat toLocusIdCompat(android.content.LocusId locusId) {
        androidx.core.util.Preconditions.checkNotNull((Object) locusId, (Object) "locusId cannot be null");
        String text = androidx.core.content.LocusIdCompat$Api29Impl.getId(locusId);
        CharSequence charSequence = androidx.core.util.Preconditions.checkStringNotEmpty((CharSequence) text, (Object) "id cannot be empty");
        String text2 = (String) charSequence;
        return new androidx.core.content.LocusIdCompat(text2);
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object != null) {
                Class type = object.getClass();
                Class type2 = androidx.core.content.LocusIdCompat.class;
                if (type2 == type) {
                    androidx.core.content.LocusIdCompat locusIdCompat = (androidx.core.content.LocusIdCompat) object;
                    String text = this.mId;
                    if (text != null) {
                        String text2 = locusIdCompat.mId;
                        return text.equals((Object) text2);
                    }
                    String text3 = locusIdCompat.mId;
                    if (text3 != null) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public String getId() {
        return this.mId;
    }

    public int hashCode() {
        String text = this.mId;
        if (text != null) {
            int value = text.hashCode();
            return (31 + value);
        }
        return (31 + 0);
    }

    public android.content.LocusId toLocusId() {
        return this.mWrapped;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LocusIdCompat[");
        String text = this.getSanitizedId();
        stringBuilder.append(text);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
