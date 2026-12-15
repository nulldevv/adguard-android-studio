package androidx.recyclerview.widget;

import androidx.recyclerview.widget.StaggeredGridLayoutManager$Span;
import java.util.Arrays;

/** StaggeredGridLayoutManager.java */
class StaggeredGridLayoutManager$AnchorInfo {
    boolean mInvalidateOffsets;
    boolean mLayoutFromEnd;
    int mOffset;
    int mPosition;
    int[] mSpanReferenceLines;
    boolean mValid;
    final StaggeredGridLayoutManager this$0;

    public StaggeredGridLayoutManager$AnchorInfo(StaggeredGridLayoutManager this$0) {
        this.this$0 = this$0;
        this.reset();
    }

    public void assignCoordinateFromPadding() {
        int endAfterPadding;
        if (this.mLayoutFromEnd) {
            endAfterPadding = this.this$0.mPrimaryOrientation.getEndAfterPadding();
        } else {
            endAfterPadding = this.this$0.mPrimaryOrientation.getStartAfterPadding();
        }

        this.mOffset = endAfterPadding;
    }

    public void assignCoordinateFromPadding(int number) {
        if (this.mLayoutFromEnd) {
            this.mOffset = this.this$0.mPrimaryOrientation.getEndAfterPadding() - number;
        } else {
            this.mOffset = this.this$0.mPrimaryOrientation.getStartAfterPadding() + number;
        }
    }

    public void reset() {
        this.mPosition = -1;
        this.mOffset = Integer.MIN_VALUE;
        this.mLayoutFromEnd = false;
        this.mInvalidateOffsets = false;
        this.mValid = false;
        int[] mSpanReferenceLines = this.mSpanReferenceLines;
        if (mSpanReferenceLines != null) {
            Arrays.fill(mSpanReferenceLines, -1);
        }
    }

    public void saveSpanReferenceLines(StaggeredGridLayoutManager$Span[] values) {
        int number = values.length;
        int[] mSpanReferenceLines = this.mSpanReferenceLines;
        if (mSpanReferenceLines == null || mSpanReferenceLines.length < number) {
            this.mSpanReferenceLines = new int[this.this$0.mSpans.length];
        }

        for (int index = 0; index < number; index++) {
            this.mSpanReferenceLines[index] = values[index].getStartLine(Integer.MIN_VALUE);
        }
    }
}
