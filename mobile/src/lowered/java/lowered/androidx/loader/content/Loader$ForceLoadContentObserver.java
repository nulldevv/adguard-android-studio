package lowered.androidx.loader.content;

/** androidx.loader.content.Loader$ForceLoadContentObserver */
public final class Loader$ForceLoadContentObserver {
    /** Landroidx/loader/content/Loader; */
    public Object this$0;

    /** <init>(Landroidx/loader/content/Loader;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.loader.content.Loader$ForceLoadContentObserver) self).this$0 = arg1;
        arg1 = api.android.os.Handler.$allocate();
        ((api.android.os.Handler) arg1).$init();
        ((api.android.database.ContentObserver) self).$init(arg1);
        return;
    }

    /** deliverSelfNotifications()Z */
    public static int deliverSelfNotifications(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** onChange(Z)V */
    public static void onChange(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.loader.content.Loader$ForceLoadContentObserver) self).this$0;
        ((api.androidx.loader.content.Loader) oA1).onContentChanged();
        return;
    }
}
