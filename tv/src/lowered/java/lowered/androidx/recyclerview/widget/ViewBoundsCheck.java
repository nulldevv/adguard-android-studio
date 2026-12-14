package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.ViewBoundsCheck */
public final class ViewBoundsCheck {
    public static final int CVE_PVE_POS = 12;
    public static final int CVE_PVS_POS = 8;
    public static final int CVS_PVE_POS = 4;
    public static final int CVS_PVS_POS = 0;
    public static final int EQ = 2;
    public static final int FLAG_CVE_EQ_PVE = 8192;
    public static final int FLAG_CVE_EQ_PVS = 512;
    public static final int FLAG_CVE_GT_PVE = 4096;
    public static final int FLAG_CVE_GT_PVS = 256;
    public static final int FLAG_CVE_LT_PVE = 16384;
    public static final int FLAG_CVE_LT_PVS = 1024;
    public static final int FLAG_CVS_EQ_PVE = 32;
    public static final int FLAG_CVS_EQ_PVS = 2;
    public static final int FLAG_CVS_GT_PVE = 16;
    public static final int FLAG_CVS_GT_PVS = 1;
    public static final int FLAG_CVS_LT_PVE = 64;
    public static final int FLAG_CVS_LT_PVS = 4;
    public static final int GT = 1;
    public static final int LT = 4;
    public static final int MASK = 7;
    /** Landroidx/recyclerview/widget/ViewBoundsCheck$BoundFlags; */
    public Object mBoundFlags;
    /** Landroidx/recyclerview/widget/ViewBoundsCheck$Callback; */
    public Object mCallback;

    /** <init>(Landroidx/recyclerview/widget/ViewBoundsCheck$Callback;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mCallback = arg1;
        arg1 = api.androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags.$allocate();
        ((api.androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags) arg1).$init();
        ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mBoundFlags = arg1;
        return;
    }

    /** findOneViewWithinBoundFlags(IIII)Landroid/view/View; */
    public static Object findOneViewWithinBoundFlags(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mCallback;
                    i0 = ((api.androidx.recyclerview.widget.ViewBoundsCheck$Callback) o0).getParentStart();
                    o1 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mCallback;
                    i1 = ((api.androidx.recyclerview.widget.ViewBoundsCheck$Callback) o1).getParentEnd();
                    if (arg2 <= arg1) { block = 2; continue; }
                case 1:
                    i2 = 1;
                    block = 3; continue;
                case 2:
                    i2 = -1;
                case 3:
                    i3 = 0;
                    o3 = null;
                case 4:
                    if (arg1 == arg2) { block = 12; continue; }
                case 5:
                    o4 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mCallback;
                    o4 = ((api.androidx.recyclerview.widget.ViewBoundsCheck$Callback) o4).getChildAt(arg1);
                    o5 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mCallback;
                    i5 = ((api.androidx.recyclerview.widget.ViewBoundsCheck$Callback) o5).getChildStart(o4);
                    o6 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mCallback;
                    i6 = ((api.androidx.recyclerview.widget.ViewBoundsCheck$Callback) o6).getChildEnd(o4);
                    o7 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mBoundFlags;
                    ((api.androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags) o7).setBounds(i0, i1, i5, i6);
                    if (arg3 == 0) { block = 8; continue; }
                case 6:
                    o5 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mBoundFlags;
                    ((api.androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags) o5).resetFlags();
                    o5 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mBoundFlags;
                    ((api.androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags) o5).addFlags(arg3);
                    o5 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mBoundFlags;
                    i5 = ((api.androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags) o5).boundsMatch();
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    return o4;
                case 8:
                    if (arg4 == 0) { block = 11; continue; }
                case 9:
                    o5 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mBoundFlags;
                    ((api.androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags) o5).resetFlags();
                    o5 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mBoundFlags;
                    ((api.androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags) o5).addFlags(arg4);
                    o5 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mBoundFlags;
                    i5 = ((api.androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags) o5).boundsMatch();
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o3 = o4;
                case 11:
                    arg1 = arg1 + i2;
                    block = 4; continue;
                case 12:
                    return o3;
            }
        }
    }

    /** isViewWithinBoundFlags(Landroid/view/View;I)Z */
    public static int isViewWithinBoundFlags(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mBoundFlags;
                    o1 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mCallback;
                    i1 = ((api.androidx.recyclerview.widget.ViewBoundsCheck$Callback) o1).getParentStart();
                    o2 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mCallback;
                    i2 = ((api.androidx.recyclerview.widget.ViewBoundsCheck$Callback) o2).getParentEnd();
                    o3 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mCallback;
                    i3 = ((api.androidx.recyclerview.widget.ViewBoundsCheck$Callback) o3).getChildStart(arg1);
                    o4 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mCallback;
                    iA1 = ((api.androidx.recyclerview.widget.ViewBoundsCheck$Callback) o4).getChildEnd(arg1);
                    ((api.androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags) o0).setBounds(i1, i2, i3, iA1);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mBoundFlags;
                    ((api.androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags) arg1).resetFlags();
                    arg1 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mBoundFlags;
                    ((api.androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags) arg1).addFlags(arg2);
                    arg1 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) self).mBoundFlags;
                    iA1 = ((api.androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags) arg1).boundsMatch();
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }
}
