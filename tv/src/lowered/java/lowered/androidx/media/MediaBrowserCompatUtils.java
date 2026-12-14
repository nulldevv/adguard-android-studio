package lowered.androidx.media;

/** androidx.media.MediaBrowserCompatUtils */
public final class MediaBrowserCompatUtils {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** areSameOptions(Landroid/os/Bundle;Landroid/os/Bundle;)Z */
    public static int areSameOptions(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    o2 = "android.media.browse.extra.PAGE_SIZE";
                    o3 = "android.media.browse.extra.PAGE";
                    i4 = -1;
                    if (arg1 != null) { block = 8; continue; }
                case 3:
                    iA0 = ((api.android.os.BaseBundle) arg2).getInt(o3, i4);
                    if (iA0 != i4) { block = 6; continue; }
                case 4:
                    iA0 = ((api.android.os.BaseBundle) arg2).getInt(o2, i4);
                    if (iA0 != i4) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = i1;
                case 7:
                    return i0;
                case 8:
                    if (arg2 != null) { block = 14; continue; }
                case 9:
                    iA1 = ((api.android.os.BaseBundle) arg1).getInt(o3, i4);
                    if (iA1 != i4) { block = 12; continue; }
                case 10:
                    iA0 = ((api.android.os.BaseBundle) arg1).getInt(o2, i4);
                    if (iA0 != i4) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i0 = i1;
                case 13:
                    return i0;
                case 14:
                    i5 = ((api.android.os.BaseBundle) arg1).getInt(o3, i4);
                    i3 = ((api.android.os.BaseBundle) arg2).getInt(o3, i4);
                    if (i5 != i3) { block = 17; continue; }
                case 15:
                    iA0 = ((api.android.os.BaseBundle) arg1).getInt(o2, i4);
                    iA1 = ((api.android.os.BaseBundle) arg2).getInt(o2, i4);
                    if (iA0 != iA1) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i0 = i1;
                case 18:
                    return i0;
            }
        }
    }

    /** hasDuplicatedItems(Landroid/os/Bundle;Landroid/os/Bundle;)Z */
    public static int hasDuplicatedItems(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "android.media.browse.extra.PAGE";
                    i1 = -1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i2 = i1;
                    block = 3; continue;
                case 2:
                    i2 = ((api.android.os.BaseBundle) arg1).getInt(o0, i1);
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    i0 = i1;
                    block = 6; continue;
                case 5:
                    i0 = ((api.android.os.BaseBundle) arg2).getInt(o0, i1);
                case 6:
                    o3 = "android.media.browse.extra.PAGE_SIZE";
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    iA0 = i1;
                    block = 9; continue;
                case 8:
                    iA0 = ((api.android.os.BaseBundle) arg1).getInt(o3, i1);
                case 9:
                    if (arg2 != null) { block = 11; continue; }
                case 10:
                    iA1 = i1;
                    block = 12; continue;
                case 11:
                    iA1 = ((api.android.os.BaseBundle) arg2).getInt(o3, i1);
                case 12:
                    i3 = 0x7fffffff;
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    if (i2 == i1) { block = 16; continue; }
                case 13:
                    if (iA0 != i1) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i2 = i2 * iA0;
                    iA0 = iA0 + i2;
                    iA0 = iA0 - i5;
                    block = 17; continue;
                case 16:
                    iA0 = i3;
                    i2 = i4;
                case 17:
                    if (i0 == i1) { block = 21; continue; }
                case 18:
                    if (iA1 != i1) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i0 = i0 * iA1;
                    iA1 = iA1 + i0;
                    i3 = iA1 + -1;
                    block = 22; continue;
                case 21:
                    i0 = i4;
                case 22:
                    if (iA0 < i0) { block = 25; continue; }
                case 23:
                    if (i3 < i2) { block = 25; continue; }
                case 24:
                    i4 = i5;
                case 25:
                    return i4;
            }
        }
    }
}
