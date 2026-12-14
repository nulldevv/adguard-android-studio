package lowered.android.support.v4.media;

/** android.support.v4.media.RatingCompat$a */
public final class RatingCompat$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroid/os/Parcel;)Landroid/support/v4/media/RatingCompat; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = api.android.support.v4.media.RatingCompat.$allocate();
        i1 = ((api.android.os.Parcel) arg1).readInt();
        iA1 = Float.floatToRawIntBits(((api.android.os.Parcel) arg1).readFloat());
        ((api.android.support.v4.media.RatingCompat) o0).$init(i1, Float.intBitsToFloat(iA1));
        return o0;
    }

    /** b(I)[Landroid/support/v4/media/RatingCompat; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = new api.android.support.v4.media.RatingCompat[arg1];
        return oA1;
    }

    /** createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object; */
    public static Object createFromParcel(Object self, Object arg1) throws Throwable {
        arg1 = ((api.android.support.v4.media.RatingCompat$a) self).a(arg1);
        return arg1;
    }

    /** newArray(I)[Ljava/lang/Object; */
    public static Object newArray(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.android.support.v4.media.RatingCompat$a) self).b(arg1);
        return oA1;
    }
}
