package androidx.core.content;

/** FileProvider.java */
interface FileProvider$PathStrategy {
    java.io.File getFileForUri(android.net.Uri uri);

    android.net.Uri getUriForFile(java.io.File file);
}
