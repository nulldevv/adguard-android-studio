package lowered.androidx.core.view;

/** androidx.core.view.DisplayCompat$Api23Impl */
public final class DisplayCompat$Api23Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getMode(Landroid/content/Context;Landroid/view/Display;)Landroidx/core/view/DisplayCompat$ModeCompat; */
    public static Object getMode(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.Display) arg2).getMode();
                    arg1 = api.androidx.core.view.DisplayCompat.getCurrentDisplaySizeFromWorkarounds(arg1, arg2);
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    iA1 = api.androidx.core.view.DisplayCompat$Api23Impl.physicalSizeEquals(o0, arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = api.androidx.core.view.DisplayCompat$ModeCompat.$allocate();
                    ((api.androidx.core.view.DisplayCompat$ModeCompat) arg2).$init(o0, arg1);
                    block = 5; continue;
                case 4:
                    arg2 = api.androidx.core.view.DisplayCompat$ModeCompat.$allocate();
                    iA0 = 1;
                    ((api.androidx.core.view.DisplayCompat$ModeCompat) arg2).$init(o0, iA0);
                case 5:
                    return arg2;
            }
        }
    }

    /** getSupportedModes(Landroid/content/Context;Landroid/view/Display;)[Landroidx/core/view/DisplayCompat$ModeCompat; */
    public static Object getSupportedModes(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.Display) arg2).getSupportedModes();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o1 = new api.androidx.core.view.DisplayCompat$ModeCompat[i1];
                    o2 = ((api.android.view.Display) arg2).getMode();
                    arg1 = api.androidx.core.view.DisplayCompat.getCurrentDisplaySizeFromWorkarounds(arg1, arg2);
                    iA1 = 0;
                    arg2 = null;
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    i3 = api.androidx.core.view.DisplayCompat$Api23Impl.physicalSizeEquals(o2, arg1);
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    i3 = iA1;
                case 4:
                    i4 = java.lang.reflect.Array.getLength(o0);
                    if (i3 >= i4) { block = 11; continue; }
                case 5:
                    o4 = ((Object[]) o0)[i3];
                    i4 = api.androidx.core.view.DisplayCompat$Api23Impl.physicalSizeEquals$2(o4, o2);
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    o4 = api.androidx.core.view.DisplayCompat$ModeCompat.$allocate();
                    o5 = ((Object[]) o0)[i3];
                    ((api.androidx.core.view.DisplayCompat$ModeCompat) o4).$init(o5, arg1);
                    block = 8; continue;
                case 7:
                    o4 = api.androidx.core.view.DisplayCompat$ModeCompat.$allocate();
                    o5 = ((Object[]) o0)[i3];
                    ((api.androidx.core.view.DisplayCompat$ModeCompat) o4).$init(o5, iA1);
                case 8:
                    ((Object[]) o1)[i3] = o4;
                    i3 = i3 + 1;
                    block = 4; continue;
                case 9:
                    iA0 = java.lang.reflect.Array.getLength(o0);
                    if (iA1 >= iA0) { block = 11; continue; }
                case 10:
                    arg1 = ((Object[]) o0)[iA1];
                    iA0 = api.androidx.core.view.DisplayCompat$Api23Impl.physicalSizeEquals$2(arg1, o2);
                    o3 = api.androidx.core.view.DisplayCompat$ModeCompat.$allocate();
                    o4 = ((Object[]) o0)[iA1];
                    ((api.androidx.core.view.DisplayCompat$ModeCompat) o3).$init(o4, iA0);
                    ((Object[]) o1)[iA1] = o3;
                    iA1 = iA1 + 1;
                    block = 9; continue;
                case 11:
                    return o1;
            }
        }
    }

    /** isCurrentModeTheLargestMode(Landroid/view/Display;)Z */
    public static int isCurrentModeTheLargestMode(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.Display) arg1).getMode();
                    arg1 = ((api.android.view.Display) arg1).getSupportedModes();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 7; continue; }
                case 2:
                    o4 = ((Object[]) arg1)[i3];
                    i5 = ((api.android.view.Display$Mode) o0).getPhysicalHeight();
                    i6 = ((api.android.view.Display$Mode) o4).getPhysicalHeight();
                    if (i5 < i6) { block = 6; continue; }
                case 3:
                    i5 = ((api.android.view.Display$Mode) o0).getPhysicalWidth();
                    i4 = ((api.android.view.Display$Mode) o4).getPhysicalWidth();
                    if (i5 >= i4) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 6:
                    return i2;
                case 7:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** physicalSizeEquals(Landroid/view/Display$Mode;Landroid/graphics/Point;)Z */
    public static int physicalSizeEquals(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.Display$Mode) arg1).getPhysicalWidth();
                    i1 = ((api.android.graphics.Point) arg2).x;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.Display$Mode) arg1).getPhysicalHeight();
                    i1 = ((api.android.graphics.Point) arg2).y;
                    if (i0 == i1) { block = 4; continue; }
                case 2:
                    i0 = ((api.android.view.Display$Mode) arg1).getPhysicalWidth();
                    i1 = ((api.android.graphics.Point) arg2).y;
                    if (i0 != i1) { block = 5; continue; }
                case 3:
                    iA0 = ((api.android.view.Display$Mode) arg1).getPhysicalHeight();
                    iA1 = ((api.android.graphics.Point) arg2).x;
                    if (iA0 != iA1) { block = 5; continue; }
                case 4:
                    iA0 = 1;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return iA0;
            }
        }
    }

    /** physicalSizeEquals(Landroid/view/Display$Mode;Landroid/view/Display$Mode;)Z */
    public static int physicalSizeEquals$2(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.Display$Mode) arg1).getPhysicalWidth();
                    i1 = ((api.android.view.Display$Mode) arg2).getPhysicalWidth();
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    iA0 = ((api.android.view.Display$Mode) arg1).getPhysicalHeight();
                    iA1 = ((api.android.view.Display$Mode) arg2).getPhysicalHeight();
                    if (iA0 != iA1) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }
}
