package androidx.core.provider;

import android.content.ContentResolver;
import android.net.Uri;
import android.provider.DocumentsContract;

/** DocumentsContractCompat.java */
class DocumentsContractCompat$DocumentsContractApi21Impl {
    private DocumentsContractCompat$DocumentsContractApi21Impl() {
    }

    public static Uri buildChildDocumentsUri(String text, String text2) {
        return DocumentsContract.buildChildDocumentsUri(text, text2);
    }

    public static Uri buildChildDocumentsUriUsingTree(Uri uri, String text) {
        return DocumentsContract.buildChildDocumentsUriUsingTree(uri, text);
    }

    public static Uri buildDocumentUriUsingTree(Uri uri, String text) {
        return DocumentsContract.buildDocumentUriUsingTree(uri, text);
    }

    public static Uri buildTreeDocumentUri(String text, String text2) {
        return DocumentsContract.buildTreeDocumentUri(text, text2);
    }

    public static Uri createDocument(ContentResolver contentResolver, Uri uri, String text, String text2) throws java.io.FileNotFoundException {
        return DocumentsContract.createDocument(contentResolver, uri, text, text2);
    }

    public static String getTreeDocumentId(Uri uri) {
        return DocumentsContract.getTreeDocumentId(uri);
    }

    public static Uri renameDocument(ContentResolver contentResolver, Uri uri, String text) throws java.io.FileNotFoundException {
        return DocumentsContract.renameDocument(contentResolver, uri, text);
    }
}
