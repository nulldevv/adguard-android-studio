package androidx.core.content;

/** ContentProviderCompat.java */
public final class ContentProviderCompat {
    private ContentProviderCompat() {}

    public static android.content.Context requireContext(android.content.ContentProvider contentProvider) {
        android.content.Context context = contentProvider.getContext();
        if (context == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Cannot find context from the provider.");
            throw illegalStateException;
        }
        return context;
    }
}
