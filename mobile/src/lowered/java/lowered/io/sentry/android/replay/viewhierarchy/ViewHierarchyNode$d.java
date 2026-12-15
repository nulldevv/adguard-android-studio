package lowered.io.sentry.android.replay.viewhierarchy;

/** ViewHierarchyNode.kt (io.sentry.android.replay.viewhierarchy.b$d) */
public final class ViewHierarchyNode$d {
    /** Lio/sentry/android/replay/util/o; */
    public Object layout;
    /** Ljava/lang/Integer; */
    public Object dominantColor;
    public int paddingLeft;
    public int paddingTop;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Lio/sentry/android/replay/util/o;Ljava/lang/Integer;IIFFIIFILio/sentry/android/replay/viewhierarchy/b;ZZZLandroid/graphics/Rect;)V */
    public static void initialize(Object self, Object layout, Object dominantColor, int paddingLeft, int paddingTop, float arg5, float arg6, int width, int height, float elevation, int distance, Object parent, int shouldMask, int isImportantForContentCapture, int isVisible, Object visibleRect) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits6 = Float.floatToRawIntBits(arg6);
        int bits9 = Float.floatToRawIntBits(elevation);
        Object o0 = null, o7 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0;
        o13 = self;
        i12 = 0;
        o12 = null;
        o0 = self;
        i1 = bits5;
        i2 = bits6;
        i3 = width;
        i4 = height;
        i5 = bits9;
        i6 = distance;
        o7 = parent;
        i8 = shouldMask;
        i9 = isImportantForContentCapture;
        i10 = isVisible;
        o11 = visibleRect;
        ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode) o0).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), i3, i4, Float.intBitsToFloat(i5), i6, o7, i8, i9, i10, o11, o12);
        o0 = layout;
        ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$d) o13).layout = o0;
        o0 = dominantColor;
        ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$d) o13).dominantColor = o0;
        i0 = paddingLeft;
        ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$d) o13).paddingLeft = i0;
        i0 = paddingTop;
        ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$d) o13).paddingTop = i0;
        return;
    }

    /** <init>(Lio/sentry/android/replay/util/o;Ljava/lang/Integer;IIFFIIFILio/sentry/android/replay/viewhierarchy/b;ZZZLandroid/graphics/Rect;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, int arg4, float arg5, float arg6, int arg7, int arg8, float arg9, int arg10, Object arg11, int arg12, int arg13, int arg14, Object arg15, int arg16, Object arg17) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits6 = Float.floatToRawIntBits(arg6);
        int bits9 = Float.floatToRawIntBits(arg9);
        Object o2 = null, o3 = null, o4 = null, o5 = null, o14 = null, o18 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg16;
                    i1 = i0 & 1;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o4 = o2;
                    block = 3; continue;
                case 2:
                    o4 = arg1;
                case 3:
                    i1 = i0 & 2;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o5 = o2;
                    block = 6; continue;
                case 5:
                    o5 = arg2;
                case 6:
                    i1 = i0 & 4;
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i6 = i3;
                    block = 9; continue;
                case 8:
                    i6 = arg3;
                case 9:
                    i1 = i0 & 8;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    i7 = i3;
                    block = 12; continue;
                case 11:
                    i7 = arg4;
                case 12:
                    i1 = i0 & 1024;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o14 = o2;
                    block = 15; continue;
                case 14:
                    o14 = arg11;
                case 15:
                    i1 = i0 & 2048;
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    i15 = i3;
                    block = 18; continue;
                case 17:
                    i15 = arg12;
                case 18:
                    i1 = i0 & 4096;
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    i16 = i3;
                    block = 21; continue;
                case 20:
                    i16 = arg13;
                case 21:
                    i1 = i0 & 8192;
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    i17 = i3;
                    block = 24; continue;
                case 23:
                    i17 = arg14;
                case 24:
                    i0 = i0 & 16384;
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    o18 = o2;
                    block = 27; continue;
                case 26:
                    o18 = arg15;
                case 27:
                    o3 = self;
                    i8 = bits5;
                    i9 = bits6;
                    i10 = arg7;
                    i11 = arg8;
                    i12 = bits9;
                    i13 = arg10;
                    ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$d) o3).$init(o4, o5, i6, i7, Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), i10, i11, Float.intBitsToFloat(i12), i13, o14, i15, i16, i17, o18);
                    return;
            }
        }
    }

    /** i()Ljava/lang/Integer; */
    public static Object getDominantColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$d) self).dominantColor;
        return o0;
    }

    /** j()Lio/sentry/android/replay/util/o; */
    public static Object getLayout(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$d) self).layout;
        return o0;
    }

    /** k()I */
    public static int getPaddingLeft(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$d) self).paddingLeft;
        return i0;
    }

    /** l()I */
    public static int getPaddingTop(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.android.replay.viewhierarchy.ViewHierarchyNode$d) self).paddingTop;
        return i0;
    }
}
