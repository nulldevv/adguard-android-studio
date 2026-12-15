package lowered.android.support.v4.media;

/** MediaDescriptionCompat.java (android.support.v4.media.MediaDescriptionCompat) */
public final class MediaDescriptionCompat {
    /** Landroid/os/Parcelable$Creator; */
    public static Object CREATOR;
    public String e;
    /** Ljava/lang/CharSequence; */
    public Object i;
    /** Ljava/lang/CharSequence; */
    public Object j;
    /** Ljava/lang/CharSequence; */
    public Object k;
    /** Landroid/graphics/Bitmap; */
    public Object l;
    /** Landroid/net/Uri; */
    public Object m;
    /** Landroid/os/Bundle; */
    public Object n;
    /** Landroid/net/Uri; */
    public Object o;
    /** Landroid/media/MediaDescription; */
    public Object p;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.support.v4.media.MediaDescriptionCompat$a.$allocate();
        ((api.android.support.v4.media.MediaDescriptionCompat$a) o0).$init();
        api.android.support.v4.media.MediaDescriptionCompat.CREATOR = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/graphics/Bitmap;Landroid/net/Uri;Landroid/os/Bundle;Landroid/net/Uri;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.android.support.v4.media.MediaDescriptionCompat) self).e = arg1;
        ((api.android.support.v4.media.MediaDescriptionCompat) self).i = arg2;
        ((api.android.support.v4.media.MediaDescriptionCompat) self).j = arg3;
        ((api.android.support.v4.media.MediaDescriptionCompat) self).k = arg4;
        ((api.android.support.v4.media.MediaDescriptionCompat) self).l = arg5;
        ((api.android.support.v4.media.MediaDescriptionCompat) self).m = arg6;
        ((api.android.support.v4.media.MediaDescriptionCompat) self).n = arg7;
        ((api.android.support.v4.media.MediaDescriptionCompat) self).o = arg8;
        return;
    }

    /** a(Ljava/lang/Object;)Landroid/support/v4/media/MediaDescriptionCompat; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 16; continue; }
                case 1:
                    o1 = api.android.support.v4.media.MediaDescriptionCompat$b.$allocate();
                    ((api.android.support.v4.media.MediaDescriptionCompat$b) o1).$init();
                    arg1 = bridge.Runtime.cast(arg1, api.android.media.MediaDescription.class);
                    o2 = ((api.android.media.MediaDescription) arg1).getMediaId();
                    ((api.android.support.v4.media.MediaDescriptionCompat$b) o1).f(o2);
                    o2 = ((api.android.media.MediaDescription) arg1).getTitle();
                    ((api.android.support.v4.media.MediaDescriptionCompat$b) o1).i(o2);
                    o2 = ((api.android.media.MediaDescription) arg1).getSubtitle();
                    ((api.android.support.v4.media.MediaDescriptionCompat$b) o1).h(o2);
                    o2 = ((api.android.media.MediaDescription) arg1).getDescription();
                    ((api.android.support.v4.media.MediaDescriptionCompat$b) o1).b(o2);
                    o2 = ((api.android.media.MediaDescription) arg1).getIconBitmap();
                    ((api.android.support.v4.media.MediaDescriptionCompat$b) o1).d(o2);
                    o2 = ((api.android.media.MediaDescription) arg1).getIconUri();
                    ((api.android.support.v4.media.MediaDescriptionCompat$b) o1).e(o2);
                    o2 = ((api.android.media.MediaDescription) arg1).getExtras();
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    o2 = api.android.support.v4.media.session.MediaSessionCompat.c(o2);
                case 3:
                    o3 = "android.support.v4.media.description.MEDIA_URI";
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o4 = ((api.android.os.Bundle) o2).getParcelable(o3);
                    o4 = bridge.Runtime.cast(o4, api.android.net.Uri.class);
                    block = 6; continue;
                case 5:
                    o4 = o0;
                case 6:
                    if (o4 == null) { block = 11; continue; }
                case 7:
                    o5 = "android.support.v4.media.description.NULL_BUNDLE_FLAG";
                    i6 = ((api.android.os.BaseBundle) o2).containsKey(o5);
                    if (i6 == 0) { block = 10; continue; }
                case 8:
                    i6 = ((api.android.os.BaseBundle) o2).size();
                    i7 = 2;
                    if (i6 != i7) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    ((api.android.os.Bundle) o2).remove(o3);
                    ((api.android.os.Bundle) o2).remove(o5);
                case 11:
                    o0 = o2;
                case 12:
                    ((api.android.support.v4.media.MediaDescriptionCompat$b) o1).c(o0);
                    if (o4 == null) { block = 14; continue; }
                case 13:
                    ((api.android.support.v4.media.MediaDescriptionCompat$b) o1).g(o4);
                    block = 15; continue;
                case 14:
                    o0 = ((api.android.media.MediaDescription) arg1).getMediaUri();
                    ((api.android.support.v4.media.MediaDescriptionCompat$b) o1).g(o0);
                case 15:
                    o0 = ((api.android.support.v4.media.MediaDescriptionCompat$b) o1).a();
                    ((api.android.support.v4.media.MediaDescriptionCompat) o0).p = arg1;
                case 16:
                    return o0;
            }
        }
    }

    /** b()Ljava/lang/Object; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.media.MediaDescriptionCompat) self).p;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.media.MediaDescription$Builder.$allocate();
                    ((api.android.media.MediaDescription$Builder) o0).$init();
                    o1 = ((api.android.support.v4.media.MediaDescriptionCompat) self).e;
                    ((api.android.media.MediaDescription$Builder) o0).setMediaId(o1);
                    o1 = ((api.android.support.v4.media.MediaDescriptionCompat) self).i;
                    ((api.android.media.MediaDescription$Builder) o0).setTitle(o1);
                    o1 = ((api.android.support.v4.media.MediaDescriptionCompat) self).j;
                    ((api.android.media.MediaDescription$Builder) o0).setSubtitle(o1);
                    o1 = ((api.android.support.v4.media.MediaDescriptionCompat) self).k;
                    ((api.android.media.MediaDescription$Builder) o0).setDescription(o1);
                    o1 = ((api.android.support.v4.media.MediaDescriptionCompat) self).l;
                    ((api.android.media.MediaDescription$Builder) o0).setIconBitmap(o1);
                    o1 = ((api.android.support.v4.media.MediaDescriptionCompat) self).m;
                    ((api.android.media.MediaDescription$Builder) o0).setIconUri(o1);
                    o1 = ((api.android.support.v4.media.MediaDescriptionCompat) self).n;
                    ((api.android.media.MediaDescription$Builder) o0).setExtras(o1);
                    o1 = ((api.android.support.v4.media.MediaDescriptionCompat) self).o;
                    ((api.android.media.MediaDescription$Builder) o0).setMediaUri(o1);
                    o0 = ((api.android.media.MediaDescription$Builder) o0).build();
                    ((api.android.support.v4.media.MediaDescriptionCompat) self).p = o0;
                case 2:
                    return o0;
            }
        }
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.MediaDescriptionCompat) self).e;
        return o0;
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
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.android.support.v4.media.MediaDescriptionCompat) self).i;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o2 = ((api.android.support.v4.media.MediaDescriptionCompat) self).j;
        ((api.java.lang.StringBuilder) o0).append$2(o2);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.android.support.v4.media.MediaDescriptionCompat) self).k;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** writeToParcel(Landroid/os/Parcel;I)V */
    public static void writeToParcel(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.support.v4.media.MediaDescriptionCompat) self).b();
        o0 = bridge.Runtime.cast(o0, api.android.media.MediaDescription.class);
        ((api.android.media.MediaDescription) o0).writeToParcel(arg1, arg2);
        return;
    }
}
