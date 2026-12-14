package lowered.android.support.v4.media;

/** android.support.v4.media.MediaMetadataCompat$b */
public final class MediaMetadataCompat$b {
    /** Landroid/os/Bundle; */
    public Object a;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        ((api.android.support.v4.media.MediaMetadataCompat$b) self).a = o0;
        return;
    }

    /** a()Landroid/support/v4/media/MediaMetadataCompat; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.support.v4.media.MediaMetadataCompat.$allocate();
        o1 = ((api.android.support.v4.media.MediaMetadataCompat$b) self).a;
        ((api.android.support.v4.media.MediaMetadataCompat) o0).$init$2(o1);
        return o0;
    }

    /** b(Ljava/lang/String;Landroid/graphics/Bitmap;)Landroid/support/v4/media/MediaMetadataCompat$b; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.support.v4.media.MediaMetadataCompat.j;
                    i1 = ((api.androidx.collection.SimpleArrayMap) o0).containsKey(arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "The ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " key cannot be used to put a Bitmap";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 4:
                    o0 = ((api.android.support.v4.media.MediaMetadataCompat$b) self).a;
                    ((api.android.os.Bundle) o0).putParcelable(arg1, arg2);
                    return self;
            }
        }
    }

    /** c(Ljava/lang/String;J)Landroid/support/v4/media/MediaMetadataCompat$b; */
    public static Object c(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.support.v4.media.MediaMetadataCompat.j;
                    i1 = ((api.androidx.collection.SimpleArrayMap) o0).containsKey(arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "The ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = " key cannot be used to put a long";
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
                case 4:
                    o0 = ((api.android.support.v4.media.MediaMetadataCompat$b) self).a;
                    ((api.android.os.BaseBundle) o0).putLong(arg1, arg2);
                    return self;
            }
        }
    }

    /** d(Ljava/lang/String;Ljava/lang/String;)Landroid/support/v4/media/MediaMetadataCompat$b; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.support.v4.media.MediaMetadataCompat.j;
                    i1 = ((api.androidx.collection.SimpleArrayMap) o0).containsKey(arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "The ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " key cannot be used to put a String";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 4:
                    o0 = ((api.android.support.v4.media.MediaMetadataCompat$b) self).a;
                    ((api.android.os.Bundle) o0).putCharSequence(arg1, arg2);
                    return self;
            }
        }
    }
}
