package androidx.core.provider;

/** DocumentsContractCompat.java */
public final class DocumentsContractCompat {
    private static final String PATH_TREE = "tree";

    private DocumentsContractCompat() {}

    public static android.net.Uri buildChildDocumentsUri(String text, String text2) {
        return androidx.core.provider.DocumentsContractCompat$DocumentsContractApi21Impl.buildChildDocumentsUri(text, text2);
    }

    public static android.net.Uri buildChildDocumentsUriUsingTree(android.net.Uri uri, String text) {
        return androidx.core.provider.DocumentsContractCompat$DocumentsContractApi21Impl.buildChildDocumentsUriUsingTree(uri, text);
    }

    public static android.net.Uri buildDocumentUri(String text, String text2) {
        return android.provider.DocumentsContract.buildDocumentUri(text, text2);
    }

    public static android.net.Uri buildDocumentUriUsingTree(android.net.Uri uri, String text) {
        return androidx.core.provider.DocumentsContractCompat$DocumentsContractApi21Impl.buildDocumentUriUsingTree(uri, text);
    }

    public static android.net.Uri buildTreeDocumentUri(String text, String text2) {
        return androidx.core.provider.DocumentsContractCompat$DocumentsContractApi21Impl.buildTreeDocumentUri(text, text2);
    }

    public static android.net.Uri createDocument(android.content.ContentResolver contentResolver, android.net.Uri uri, String text, String text2) throws java.io.FileNotFoundException {
        return androidx.core.provider.DocumentsContractCompat$DocumentsContractApi21Impl.createDocument(contentResolver, uri, text, text2);
    }

    public static String getDocumentId(android.net.Uri uri) {
        return android.provider.DocumentsContract.getDocumentId(uri);
    }

    public static String getTreeDocumentId(android.net.Uri uri) {
        return androidx.core.provider.DocumentsContractCompat$DocumentsContractApi21Impl.getTreeDocumentId(uri);
    }

    public static boolean isDocumentUri(android.content.Context context, android.net.Uri uri) {
        return android.provider.DocumentsContract.isDocumentUri(context, uri);
    }

    public static boolean isTreeUri(android.net.Uri uri) {
        return androidx.core.provider.DocumentsContractCompat$DocumentsContractApi24Impl.isTreeUri(uri);
    }

    public static boolean removeDocument(android.content.ContentResolver contentResolver, android.net.Uri uri, android.net.Uri uri2) throws java.io.FileNotFoundException {
        return androidx.core.provider.DocumentsContractCompat$DocumentsContractApi24Impl.removeDocument(contentResolver, uri, uri2);
    }

    public static android.net.Uri renameDocument(android.content.ContentResolver contentResolver, android.net.Uri uri, String text) throws java.io.FileNotFoundException {
        return androidx.core.provider.DocumentsContractCompat$DocumentsContractApi21Impl.renameDocument(contentResolver, uri, text);
    }
}
