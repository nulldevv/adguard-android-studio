package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo */
public final class StaggeredGridLayoutManager$AnchorInfo {
    public boolean mInvalidateOffsets;
    public boolean mLayoutFromEnd;
    public int mOffset;
    public int mPosition;
    /** [I */
    public int[] mSpanReferenceLines;
    public boolean mValid;
    /** Landroidx/recyclerview/widget/StaggeredGridLayoutManager; */
    public Object this$0;

    /** <init>(Landroidx/recyclerview/widget/StaggeredGridLayoutManager;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) self).reset();
        return;
    }

    /** assignCoordinateFromPadding()V */
    public static void assignCoordinateFromPadding(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) self).mLayoutFromEnd;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o0).mPrimaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getEndAfterPadding();
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o0).mPrimaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getStartAfterPadding();
                case 3:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) self).mOffset = i0;
                    return;
            }
        }
    }

    /** assignCoordinateFromPadding(I)V */
    public static void assignCoordinateFromPadding$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) self).mLayoutFromEnd;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o0).mPrimaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getEndAfterPadding();
                    i0 = i0 - arg1;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) self).mOffset = i0;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o0).mPrimaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getStartAfterPadding();
                    i0 = i0 + arg1;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) self).mOffset = i0;
                case 3:
                    return;
            }
        }
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) self).mPosition = i0;
                    i1 = -2147483648;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) self).mOffset = i1;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) self).mLayoutFromEnd = i1;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) self).mInvalidateOffsets = i1;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) self).mValid = i1;
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) self).mSpanReferenceLines;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    api.java.util.Arrays.fill$2(o1, i0);
                case 2:
                    return;
            }
        }
    }

    /** saveSpanReferenceLines([Landroidx/recyclerview/widget/StaggeredGridLayoutManager$Span;)V */
    public static void saveSpanReferenceLines(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) self).mSpanReferenceLines;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o1);
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) self).this$0;
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o1).mSpans;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    o1 = new int[i1];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) self).mSpanReferenceLines = o1;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    if (i1 >= i0) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) self).mSpanReferenceLines;
                    o3 = ((Object[]) arg1)[i1];
                    i4 = -2147483648;
                    i3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o3).getStartLine(i4);
                    ((int[]) o2)[i1] = i3;
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }
}
