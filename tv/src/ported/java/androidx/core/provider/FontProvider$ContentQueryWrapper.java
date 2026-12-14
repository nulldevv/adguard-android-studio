package androidx.core.provider;

/** FontProvider.java */
interface FontProvider$ContentQueryWrapper {
    static androidx.core.provider.FontProvider$ContentQueryWrapper make(android.content.Context context, android.net.Uri uri) {
        androidx.core.provider.FontProvider$ContentQueryWrapperApi24Impl contentQueryWrapperApi24Impl = new androidx.core.provider.FontProvider$ContentQueryWrapperApi24Impl(context, uri);
        return contentQueryWrapperApi24Impl;
    }

    void close();

    android.database.Cursor query(android.net.Uri uri, String[] array, String text, String[] array2, String text2, android.os.CancellationSignal cancellationSignal);
}
