package lowered.android.support.v4.media.session;

/** PlaybackStateCompat.java (android.support.v4.media.session.PlaybackStateCompat) */
public final class PlaybackStateCompat {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    public int e;
    public long i;
    public long j;
    public float k;
    public long l;
    public int m;
    /** Ljava/lang/CharSequence; */
    public Object n;
    public long o;
    /** Ljava/util/List; */
    public Object p;
    public long q;
    /** Landroid/os/Bundle; */
    public Object r;
    /** Landroid/media/session/PlaybackState; */
    public Object s;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.support.v4.media.session.PlaybackStateCompat$a.$allocate();
        ((api.android.support.v4.media.session.PlaybackStateCompat$a) o0).$init();
        api.android.support.v4.media.session.PlaybackStateCompat.CREATOR = o0;
        return;
    }

    /** <init>(IJJFJILjava/lang/CharSequence;JLjava/util/List;JLandroid/os/Bundle;)V */
    public static void initialize(Object self, int arg1, long arg2, long arg3, float arg4, long arg5, int arg6, Object arg7, long arg8, Object arg9, long arg10, Object arg11) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = self;
        ((api.java.lang.Object) self).$init();
        i1 = arg1;
        ((api.android.support.v4.media.session.PlaybackStateCompat) o0).e = i1;
        l1 = arg2;
        ((api.android.support.v4.media.session.PlaybackStateCompat) o0).i = l1;
        l1 = arg3;
        ((api.android.support.v4.media.session.PlaybackStateCompat) o0).j = l1;
        i1 = bits4;
        ((api.android.support.v4.media.session.PlaybackStateCompat) o0).k = Float.intBitsToFloat(i1);
        l1 = arg5;
        ((api.android.support.v4.media.session.PlaybackStateCompat) o0).l = l1;
        i1 = arg6;
        ((api.android.support.v4.media.session.PlaybackStateCompat) o0).m = i1;
        o1 = arg7;
        ((api.android.support.v4.media.session.PlaybackStateCompat) o0).n = o1;
        l1 = arg8;
        ((api.android.support.v4.media.session.PlaybackStateCompat) o0).o = l1;
        o1 = api.java.util.ArrayList.$allocate();
        o2 = arg9;
        ((api.java.util.ArrayList) o1).$init(o2);
        ((api.android.support.v4.media.session.PlaybackStateCompat) o0).p = o1;
        l1 = arg10;
        ((api.android.support.v4.media.session.PlaybackStateCompat) o0).q = l1;
        o1 = arg11;
        ((api.android.support.v4.media.session.PlaybackStateCompat) o0).r = o1;
        return;
    }

    /** <init>(Landroid/os/Parcel;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        i0 = ((api.android.os.Parcel) arg1).readInt();
        ((api.android.support.v4.media.session.PlaybackStateCompat) self).e = i0;
        l0 = ((api.android.os.Parcel) arg1).readLong();
        ((api.android.support.v4.media.session.PlaybackStateCompat) self).i = l0;
        i0 = Float.floatToRawIntBits(((api.android.os.Parcel) arg1).readFloat());
        ((api.android.support.v4.media.session.PlaybackStateCompat) self).k = Float.intBitsToFloat(i0);
        l0 = ((api.android.os.Parcel) arg1).readLong();
        ((api.android.support.v4.media.session.PlaybackStateCompat) self).o = l0;
        l0 = ((api.android.os.Parcel) arg1).readLong();
        ((api.android.support.v4.media.session.PlaybackStateCompat) self).j = l0;
        l0 = ((api.android.os.Parcel) arg1).readLong();
        ((api.android.support.v4.media.session.PlaybackStateCompat) self).l = l0;
        o0 = api.android.text.TextUtils.CHAR_SEQUENCE_CREATOR;
        o0 = ((api.android.os.Parcelable$Creator) o0).createFromParcel(arg1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.CharSequence.class);
        ((api.android.support.v4.media.session.PlaybackStateCompat) self).n = o0;
        o0 = api.android.support.v4.media.session.PlaybackStateCompat$CustomAction.CREATOR;
        o0 = ((api.android.os.Parcel) arg1).createTypedArrayList(o0);
        ((api.android.support.v4.media.session.PlaybackStateCompat) self).p = o0;
        l0 = ((api.android.os.Parcel) arg1).readLong();
        ((api.android.support.v4.media.session.PlaybackStateCompat) self).q = l0;
        o0 = api.android.support.v4.media.session.MediaSessionCompat.class;
        o0 = ((api.java.lang.Class) o0).getClassLoader();
        o0 = ((api.android.os.Parcel) arg1).readBundle(o0);
        ((api.android.support.v4.media.session.PlaybackStateCompat) self).r = o0;
        iA1 = ((api.android.os.Parcel) arg1).readInt();
        ((api.android.support.v4.media.session.PlaybackStateCompat) self).m = iA1;
        return;
    }

    /** a(Ljava/lang/Object;)Landroid/support/v4/media/session/PlaybackStateCompat; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o13 = null, o14 = null, o17 = null, o20 = null;
        int i0 = 0, i3 = 0, i5 = 0, i10 = 0, i13 = 0;
        long l6 = 0L, l8 = 0L, l11 = 0L, l15 = 0L, l18 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.android.media.session.PlaybackState.class);
                    o2 = ((api.android.media.session.PlaybackState) o1).getCustomActions();
                    if (o2 == null) { block = 5; continue; }
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    i3 = ((api.java.util.List) o2).size();
                    ((api.java.util.ArrayList) o0).$init(i3);
                    o2 = ((api.java.util.List) o2).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = api.android.support.v4.media.session.PlaybackStateCompat$CustomAction.a(o3);
                    ((api.java.util.List) o0).add(o3);
                    block = 3; continue;
                case 5:
                    o17 = o0;
                    o20 = ((api.android.media.session.PlaybackState) o1).getExtras();
                    api.android.support.v4.media.session.MediaSessionCompat.b(o20);
                    o0 = api.android.support.v4.media.session.PlaybackStateCompat.$allocate();
                    o4 = o0;
                    i5 = ((api.android.media.session.PlaybackState) o1).getState();
                    l6 = ((api.android.media.session.PlaybackState) o1).getPosition();
                    l8 = ((api.android.media.session.PlaybackState) o1).getBufferedPosition();
                    i10 = Float.floatToRawIntBits(((api.android.media.session.PlaybackState) o1).getPlaybackSpeed());
                    l11 = ((api.android.media.session.PlaybackState) o1).getActions();
                    o14 = ((api.android.media.session.PlaybackState) o1).getErrorMessage();
                    l15 = ((api.android.media.session.PlaybackState) o1).getLastPositionUpdateTime();
                    l18 = ((api.android.media.session.PlaybackState) o1).getActiveQueueItemId();
                    i13 = 0;
                    o13 = null;
                    ((api.android.support.v4.media.session.PlaybackStateCompat) o4).$init(i5, l6, l8, Float.intBitsToFloat(i10), l11, i13, o14, l15, o17, l18, o20);
                    ((api.android.support.v4.media.session.PlaybackStateCompat) o0).s = o1;
                case 6:
                    return o0;
            }
        }
    }

    /** i(J)I */
    public static int i(long arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0, iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 4L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 126;
                    return iA0;
                case 2:
                    l0 = 2L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA0 = 127;
                    return iA0;
                case 4:
                    l0 = 32L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    iA0 = 87;
                    return iA0;
                case 6:
                    l0 = 16L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    iA0 = 88;
                    return iA0;
                case 8:
                    l0 = 1L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    iA0 = 86;
                    return iA0;
                case 10:
                    l0 = 64L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    iA0 = 90;
                    return iA0;
                case 12:
                    l0 = 8L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    iA0 = 89;
                    return iA0;
                case 14:
                    l0 = 512L;
                    iA0 = Long.compare(arg1, l0);
                    if (iA0 != 0) { block = 16; continue; }
                case 15:
                    iA0 = 85;
                    return iA0;
                case 16:
                    iA0 = 0;
                    oA0 = null;
                    return iA0;
            }
        }
    }

    /** b()J */
    public static long b(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).l;
        return l0;
    }

    /** d()J */
    public static long d(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).o;
        return l0;
    }

    /** describeContents()I */
    public static int describeContents(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** e()F */
    public static float e(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.android.support.v4.media.session.PlaybackStateCompat) self).k);
        return Float.intBitsToFloat(i0);
    }

    /** f()Ljava/lang/Object; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i5 = 0;
        long l1 = 0L, l3 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).s;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = api.android.media.session.PlaybackState$Builder.$allocate();
                    ((api.android.media.session.PlaybackState$Builder) o0).$init();
                    i2 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).e;
                    l3 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).i;
                    i5 = Float.floatToRawIntBits(((api.android.support.v4.media.session.PlaybackStateCompat) self).k);
                    l6 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).o;
                    o1 = o0;
                    ((api.android.media.session.PlaybackState$Builder) o1).setState(i2, l3, Float.intBitsToFloat(i5), l6);
                    l1 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).j;
                    ((api.android.media.session.PlaybackState$Builder) o0).setBufferedPosition(l1);
                    l1 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).l;
                    ((api.android.media.session.PlaybackState$Builder) o0).setActions(l1);
                    o1 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).n;
                    ((api.android.media.session.PlaybackState$Builder) o0).setErrorMessage(o1);
                    o1 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).p;
                    o1 = ((api.java.util.List) o1).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.android.support.v4.media.session.PlaybackStateCompat$CustomAction.class);
                    o2 = ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) o2).b();
                    o2 = bridge.Runtime.cast(o2, api.android.media.session.PlaybackState$CustomAction.class);
                    ((api.android.media.session.PlaybackState$Builder) o0).addCustomAction(o2);
                    block = 2; continue;
                case 4:
                    l1 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).q;
                    ((api.android.media.session.PlaybackState$Builder) o0).setActiveQueueItemId(l1);
                    o1 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).r;
                    ((api.android.media.session.PlaybackState$Builder) o0).setExtras(o1);
                    o0 = ((api.android.media.session.PlaybackState$Builder) o0).build();
                    ((api.android.support.v4.media.session.PlaybackStateCompat) self).s = o0;
                case 5:
                    o0 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).s;
                    return o0;
            }
        }
    }

    /** g()J */
    public static long g(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).i;
        return l0;
    }

    /** h()I */
    public static int h(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).e;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = api.java.lang.StringBuilder.$allocate();
        o1 = "PlaybackState {";
        ((api.java.lang.StringBuilder) o0).$init$2(o1);
        o1 = "state=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).e;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", position=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).i;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", buffered position=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).j;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", speed=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = Float.floatToRawIntBits(((api.android.support.v4.media.session.PlaybackStateCompat) self).k);
        ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i1));
        o1 = ", updated=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).o;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", actions=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).l;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", error code=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).m;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", error message=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).n;
        ((api.java.lang.StringBuilder) o0).append$3(o1);
        o1 = ", custom actions=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).p;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", active item id=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).q;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = "}";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        long l0 = 0L;
        i0 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).e;
        ((api.android.os.Parcel) arg1).writeInt(i0);
        l0 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).i;
        ((api.android.os.Parcel) arg1).writeLong(l0);
        i0 = Float.floatToRawIntBits(((api.android.support.v4.media.session.PlaybackStateCompat) self).k);
        ((api.android.os.Parcel) arg1).writeFloat(Float.intBitsToFloat(i0));
        l0 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).o;
        ((api.android.os.Parcel) arg1).writeLong(l0);
        l0 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).j;
        ((api.android.os.Parcel) arg1).writeLong(l0);
        l0 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).l;
        ((api.android.os.Parcel) arg1).writeLong(l0);
        o0 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).n;
        api.android.text.TextUtils.writeToParcel(o0, arg1, arg2);
        oA2 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).p;
        ((api.android.os.Parcel) arg1).writeTypedList(oA2);
        l0 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).q;
        ((api.android.os.Parcel) arg1).writeLong(l0);
        oA2 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).r;
        ((api.android.os.Parcel) arg1).writeBundle(oA2);
        arg2 = ((api.android.support.v4.media.session.PlaybackStateCompat) self).m;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        return;
    }
}
