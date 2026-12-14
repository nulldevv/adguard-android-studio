package lowered.android.support.v4.app;

/** android.support.v4.app.RemoteActionCompatParcelizer */
public final class RemoteActionCompatParcelizer {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.core.app.RemoteActionCompatParcelizer) self).$init();
        return;
    }

    /** read(Landroidx/versionedparcelable/VersionedParcel;)Landroidx/core/app/RemoteActionCompat; */
    public static Object read(Object arg1) throws Throwable {
        arg1 = api.androidx.core.app.RemoteActionCompatParcelizer.read(arg1);
        return arg1;
    }

    /** write(Landroidx/core/app/RemoteActionCompat;Landroidx/versionedparcelable/VersionedParcel;)V */
    public static void write(Object arg1, Object arg2) throws Throwable {
        api.androidx.core.app.RemoteActionCompatParcelizer.write(arg1, arg2);
        return;
    }
}
