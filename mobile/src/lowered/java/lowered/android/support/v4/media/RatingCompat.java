package lowered.android.support.v4.media;

/** RatingCompat.java (android.support.v4.media.RatingCompat) */
public final class RatingCompat {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    public int e;
    public float i;
    /** Ljava/lang/Object; */
    public Object j;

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

    /** a(Ljava/lang/Object;)Landroid/support/v4/media/RatingCompat; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.android.media.Rating.class);
                    i2 = ((api.android.media.Rating) o1).getRatingStyle();
                    i3 = ((api.android.media.Rating) o1).isRated();
                    if (i3 == 0) { block = 8; continue; }
                case 2:
                    switch (i2) {
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 5; continue;
                        case 5: block = 5; continue;
                        case 6: block = 4; continue;
                    }
                case 3:
                    return o0;
                case 4:
                    i0 = Float.floatToRawIntBits(((api.android.media.Rating) o1).getPercentRating());
                    o0 = api.android.support.v4.media.RatingCompat.d(Float.intBitsToFloat(i0));
                    block = 9; continue;
                case 5:
                    i0 = Float.floatToRawIntBits(((api.android.media.Rating) o1).getStarRating());
                    o0 = api.android.support.v4.media.RatingCompat.e(i2, Float.intBitsToFloat(i0));
                    block = 9; continue;
                case 6:
                    i0 = ((api.android.media.Rating) o1).isThumbUp();
                    o0 = api.android.support.v4.media.RatingCompat.f(i0);
                    block = 9; continue;
                case 7:
                    i0 = ((api.android.media.Rating) o1).hasHeart();
                    o0 = api.android.support.v4.media.RatingCompat.b(i0);
                    block = 9; continue;
                case 8:
                    o0 = api.android.support.v4.media.RatingCompat.g(i2);
                case 9:
                    ((api.android.support.v4.media.RatingCompat) o0).j = arg1;
                case 10:
                    return o0;
            }
        }
    }

    /** b(Z)Landroid/support/v4/media/RatingCompat; */
    public static Object b(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.support.v4.media.RatingCompat.$allocate();
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 0x3f800000;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA0 = null;
                case 3:
                    i1 = 1;
                    ((api.android.support.v4.media.RatingCompat) o0).$init(i1, Float.intBitsToFloat(arg1));
                    return o0;
            }
        }
    }

    /** d(F)Landroid/support/v4/media/RatingCompat; */
    public static Object d(float arg1) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits0), Float.intBitsToFloat(i0));
                    if (i0 < 0) { block = 4; continue; }
                case 1:
                    i0 = 0x42c80000;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits0), Float.intBitsToFloat(i0));
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.android.support.v4.media.RatingCompat.$allocate();
                    i1 = 6;
                    ((api.android.support.v4.media.RatingCompat) o0).$init(i1, Float.intBitsToFloat(bits0));
                    return o0;
                case 4:
                    oA0 = "Rating";
                    o0 = "Invalid percentage-based rating value";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(oA0, o0);
                    bits0 = 0;
                    oA0 = null;
                    return oA0;
            }
        }
    }

    /** e(IF)Landroid/support/v4/media/RatingCompat; */
    public static Object e(int arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    i1 = 0;
                    o1 = null;
                    o2 = "Rating";
                    if (arg1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 4;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 5;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o0 = "Invalid rating style (";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    ((api.java.lang.StringBuilder) oA1).append(arg1);
                    oA0 = ") for a star rating";
                    ((api.java.lang.StringBuilder) oA1).append(oA0);
                    oA0 = ((api.java.lang.StringBuilder) oA1).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o2, oA0);
                    return o1;
                case 4:
                    i0 = 0x40a00000;
                    block = 7; continue;
                case 5:
                    i0 = 0x40800000;
                    block = 7; continue;
                case 6:
                    i0 = 0x40400000;
                case 7:
                    i3 = 0;
                    o3 = null;
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i3));
                    if (i3 < 0) { block = 11; continue; }
                case 8:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 <= 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = api.android.support.v4.media.RatingCompat.$allocate();
                    ((api.android.support.v4.media.RatingCompat) o0).$init(arg1, Float.intBitsToFloat(bits1));
                    return o0;
                case 11:
                    oA0 = "Trying to set out of range star-based rating";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o2, oA0);
                    return o1;
            }
        }
    }

    /** f(Z)Landroid/support/v4/media/RatingCompat; */
    public static Object f(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.support.v4.media.RatingCompat.$allocate();
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 0x3f800000;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA0 = null;
                case 3:
                    i1 = 2;
                    ((api.android.support.v4.media.RatingCompat) o0).$init(i1, Float.intBitsToFloat(arg1));
                    return o0;
            }
        }
    }

    /** g(I)Landroid/support/v4/media/RatingCompat; */
    public static Object g(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 1: block = 2; continue;
                        case 2: block = 2; continue;
                        case 3: block = 2; continue;
                        case 4: block = 2; continue;
                        case 5: block = 2; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    arg1 = 0;
                    oA0 = null;
                    return oA0;
                case 2:
                    o0 = api.android.support.v4.media.RatingCompat.$allocate();
                    i1 = -1082130432;
                    ((api.android.support.v4.media.RatingCompat) o0).$init(arg1, Float.intBitsToFloat(i1));
                    return o0;
            }
        }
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
