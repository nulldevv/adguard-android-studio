package lowered.androidx.core.provider;

/** androidx.core.provider.DocumentsContractCompat$DocumentsContractApi21Impl */
public final class DocumentsContractCompat$DocumentsContractApi21Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** buildChildDocumentsUri(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri; */
    public static Object buildChildDocumentsUri(Object arg1, Object arg2) throws Throwable {
        arg1 = api.android.provider.DocumentsContract.buildChildDocumentsUri(arg1, arg2);
        return arg1;
    }

    /** buildChildDocumentsUriUsingTree(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri; */
    public static Object buildChildDocumentsUriUsingTree(Object arg1, Object arg2) throws Throwable {
        arg1 = api.android.provider.DocumentsContract.buildChildDocumentsUriUsingTree(arg1, arg2);
        return arg1;
    }

    /** buildDocumentUriUsingTree(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri; */
    public static Object buildDocumentUriUsingTree(Object arg1, Object arg2) throws Throwable {
        arg1 = api.android.provider.DocumentsContract.buildDocumentUriUsingTree(arg1, arg2);
        return arg1;
    }

    /** buildTreeDocumentUri(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri; */
    public static Object buildTreeDocumentUri(Object arg1, Object arg2) throws Throwable {
        arg1 = api.android.provider.DocumentsContract.buildTreeDocumentUri(arg1, arg2);
        return arg1;
    }

    /** createDocument(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri; */
    public static Object createDocument(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = api.android.provider.DocumentsContract.createDocument(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** getTreeDocumentId(Landroid/net/Uri;)Ljava/lang/String; */
    public static Object getTreeDocumentId(Object arg1) throws Throwable {
        arg1 = api.android.provider.DocumentsContract.getTreeDocumentId(arg1);
        return arg1;
    }

    /** renameDocument(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri; */
    public static Object renameDocument(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.android.provider.DocumentsContract.renameDocument(arg1, arg2, arg3);
        return arg1;
    }
}
