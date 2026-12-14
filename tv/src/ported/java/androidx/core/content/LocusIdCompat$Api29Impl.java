package androidx.core.content;

/** LocusIdCompat.java */
class LocusIdCompat$Api29Impl {
    private LocusIdCompat$Api29Impl() {}

    public static android.content.LocusId create(String text) {
        return new android.content.LocusId(text);
    }

    public static String getId(android.content.LocusId locusId) {
        return locusId.getId();
    }
}
