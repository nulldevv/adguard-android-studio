package lowered.android.support.v4.media.session;

/** PlaybackStateCompat.java (android.support.v4.media.session.PlaybackStateCompat$CustomAction) */
public final class PlaybackStateCompat$CustomAction {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    public String e;
    /** Ljava/lang/CharSequence; */
    public Object i;
    public int j;
    /** Landroid/os/Bundle; */
    public Object k;
    /** Landroid/media/session/PlaybackState$CustomAction; */
    public Object l;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.support.v4.media.session.PlaybackStateCompat$CustomAction$a.$allocate();
        ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction$a) o0).$init();
        api.android.support.v4.media.session.PlaybackStateCompat$CustomAction.CREATOR = o0;
        return;
    }

    /** <init>(Landroid/os/Parcel;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = ((api.android.os.Parcel) arg1).readString();
        ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) self).e = o0;
        o0 = api.android.text.TextUtils.CHAR_SEQUENCE_CREATOR;
        o0 = ((api.android.os.Parcelable$Creator) o0).createFromParcel(arg1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.CharSequence.class);
        ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) self).i = o0;
        i0 = ((api.android.os.Parcel) arg1).readInt();
        ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) self).j = i0;
        o0 = api.android.support.v4.media.session.MediaSessionCompat.class;
        o0 = ((api.java.lang.Class) o0).getClassLoader();
        arg1 = ((api.android.os.Parcel) arg1).readBundle(o0);
        ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) self).k = arg1;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/CharSequence;ILandroid/os/Bundle;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) self).e = arg1;
        ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) self).i = arg2;
        ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) self).j = arg3;
        ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) self).k = arg4;
        return;
    }

    /** a(Ljava/lang/Object;)Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.media.session.PlaybackState$CustomAction.class);
                    o0 = ((api.android.media.session.PlaybackState$CustomAction) arg1).getExtras();
                    api.android.support.v4.media.session.MediaSessionCompat.b(o0);
                    o1 = api.android.support.v4.media.session.PlaybackStateCompat$CustomAction.$allocate();
                    o2 = ((api.android.media.session.PlaybackState$CustomAction) arg1).getAction();
                    o3 = ((api.android.media.session.PlaybackState$CustomAction) arg1).getName();
                    i4 = ((api.android.media.session.PlaybackState$CustomAction) arg1).getIcon();
                    ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) o1).$init(o2, o3, i4, o0);
                    ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) o1).l = arg1;
                    return o1;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** b()Ljava/lang/Object; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) self).l;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.media.session.PlaybackState$CustomAction$Builder.$allocate();
                    o1 = ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) self).e;
                    o2 = ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) self).i;
                    i3 = ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) self).j;
                    ((api.android.media.session.PlaybackState$CustomAction$Builder) o0).$init(o1, o2, i3);
                    o1 = ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) self).k;
                    ((api.android.media.session.PlaybackState$CustomAction$Builder) o0).setExtras(o1);
                    o0 = ((api.android.media.session.PlaybackState$CustomAction$Builder) o0).build();
                case 2:
                    return o0;
            }
        }
    }

    /** describeContents()I */
    public static int describeContents(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Action:mName=\'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) self).i;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", mIcon=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) self).j;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", mExtras=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) self).k;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) self).e;
        ((api.android.os.Parcel) arg1).writeString(o0);
        o0 = ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) self).i;
        api.android.text.TextUtils.writeToParcel(o0, arg1, arg2);
        arg2 = ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) self).j;
        ((api.android.os.Parcel) arg1).writeInt(arg2);
        oA2 = ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) self).k;
        ((api.android.os.Parcel) arg1).writeBundle(oA2);
        return;
    }
}
