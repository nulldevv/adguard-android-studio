package androidx.core.provider;

import android.content.ContentResolver;
import android.net.Uri;
import android.provider.DocumentsContract;

/** DocumentsContractCompat.java */
class DocumentsContractCompat$DocumentsContractApi24Impl {
    private DocumentsContractCompat$DocumentsContractApi24Impl() {
    }

    public static boolean isTreeUri(Uri uri) {
        return DocumentsContract.isTreeUri(uri);
    }

    public static boolean removeDocument(ContentResolver contentResolver, Uri uri, Uri uri2) throws java.io.FileNotFoundException {
        return DocumentsContract.removeDocument(contentResolver, uri, uri2);
    }
}
