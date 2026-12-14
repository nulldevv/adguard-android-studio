package lowered.androidx.media;

/** androidx.media.VolumeProviderCompat$1 */
public final class VolumeProviderCompat$1 {
    /** Landroidx/media/VolumeProviderCompat; */
    public Object this$0;

    /** <init>(Landroidx/media/VolumeProviderCompat;IIILjava/lang/String;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        ((api.androidx.media.VolumeProviderCompat$1) self).this$0 = arg1;
        ((api.android.media.VolumeProvider) self).$init(arg2, arg3, arg4, arg5);
        return;
    }

    /** onAdjustVolume(I)V */
    public static void onAdjustVolume(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.media.VolumeProviderCompat$1) self).this$0;
        ((api.androidx.media.VolumeProviderCompat) o0).onAdjustVolume(arg1);
        return;
    }

    /** onSetVolumeTo(I)V */
    public static void onSetVolumeTo(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.media.VolumeProviderCompat$1) self).this$0;
        ((api.androidx.media.VolumeProviderCompat) o0).onSetVolumeTo(arg1);
        return;
    }
}
