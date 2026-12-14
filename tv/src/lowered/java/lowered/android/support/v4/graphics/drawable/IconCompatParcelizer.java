package lowered.android.support.v4.graphics.drawable;

/** android.support.v4.graphics.drawable.IconCompatParcelizer */
public final class IconCompatParcelizer {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.core.graphics.drawable.IconCompatParcelizer) self).$init();
        return;
    }

    /** read(Landroidx/versionedparcelable/VersionedParcel;)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object read(Object arg1) throws Throwable {
        arg1 = api.androidx.core.graphics.drawable.IconCompatParcelizer.read(arg1);
        return arg1;
    }

    /** write(Landroidx/core/graphics/drawable/IconCompat;Landroidx/versionedparcelable/VersionedParcel;)V */
    public static void write(Object arg1, Object arg2) throws Throwable {
        api.androidx.core.graphics.drawable.IconCompatParcelizer.write(arg1, arg2);
        return;
    }
}
