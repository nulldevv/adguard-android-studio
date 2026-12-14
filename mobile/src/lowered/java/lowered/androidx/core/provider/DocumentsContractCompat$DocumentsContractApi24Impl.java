package lowered.androidx.core.provider;

/** androidx.core.provider.DocumentsContractCompat$DocumentsContractApi24Impl */
public final class DocumentsContractCompat$DocumentsContractApi24Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** isTreeUri(Landroid/net/Uri;)Z */
    public static int isTreeUri(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.android.provider.DocumentsContract.isTreeUri(arg1);
        return iA0;
    }

    /** removeDocument(Landroid/content/ContentResolver;Landroid/net/Uri;Landroid/net/Uri;)Z */
    public static int removeDocument(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.android.provider.DocumentsContract.removeDocument(arg1, arg2, arg3);
        return iA0;
    }
}
