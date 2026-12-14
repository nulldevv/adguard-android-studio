package lowered.android.support.v4.media;

/** android.support.v4.media.RatingCompat */
public final class RatingCompat {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    public int e;
    public float i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.support.v4.media.RatingCompat$a.$allocate();
        ((api.android.support.v4.media.RatingCompat$a) o0).$init();
        api.android.support.v4.media.RatingCompat.CREATOR = o0;
        return;
    }

    /** <init>(IF)V */
    public static void initialize(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        ((api.java.lang.Object) self).$init();
        ((api.android.support.v4.media.RatingCompat) self).e = arg1;
        ((api.android.support.v4.media.RatingCompat) self).i = Float.intBitsToFloat(bits2);
        return;
    }

    /** describeContents()I */
    public static int describeContents(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.android.support.v4.media.RatingCompat) self).e;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Rating:style=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.android.support.v4.media.RatingCompat) self).e;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = " rating=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = Float.floatToRawIntBits(((api.android.support.v4.media.RatingCompat) self).i);
                    i2 = 0;
                    o2 = null;
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i2 >= 0) { block = 2; continue; }
                case 1:
                    o1 = "unrated";
                    block = 3; continue;
                case 2:
                    o1 = api.java.lang.String.valueOf(Float.intBitsToFloat(i1));
                case 3:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        arg2 = ((api.android.support.v4.media.RatingCompat) self).e;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        arg2 = Float.floatToRawIntBits(((api.android.support.v4.media.RatingCompat) self).i);
        ((api.android.os.Parcel) arg1).writeFloat(Float.intBitsToFloat(arg2));
        return;
    }
}
