package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.ViewBoundsCheck$BoundFlags;
import androidx.recyclerview.widget.ViewBoundsCheck$Callback;

class ViewBoundsCheck {
    static final int CVE_PVE_POS = 12;
    static final int CVE_PVS_POS = 8;
    static final int CVS_PVE_POS = 4;
    static final int CVS_PVS_POS = 0;
    static final int EQ = 2;
    static final int FLAG_CVE_EQ_PVE = 8192;
    static final int FLAG_CVE_EQ_PVS = 512;
    static final int FLAG_CVE_GT_PVE = 4096;
    static final int FLAG_CVE_GT_PVS = 256;
    static final int FLAG_CVE_LT_PVE = 16384;
    static final int FLAG_CVE_LT_PVS = 1024;
    static final int FLAG_CVS_EQ_PVE = 32;
    static final int FLAG_CVS_EQ_PVS = 2;
    static final int FLAG_CVS_GT_PVE = 16;
    static final int FLAG_CVS_GT_PVS = 1;
    static final int FLAG_CVS_LT_PVE = 64;
    static final int FLAG_CVS_LT_PVS = 4;
    static final int GT = 1;
    static final int LT = 4;
    static final int MASK = 7;
    ViewBoundsCheck$BoundFlags mBoundFlags;
    final ViewBoundsCheck$Callback mCallback;

    public ViewBoundsCheck(ViewBoundsCheck$Callback mCallback) {
        this.mCallback = mCallback;
        this.mBoundFlags = new ViewBoundsCheck$BoundFlags();
    }

    public View findOneViewWithinBoundFlags(int number, int number2, int number3, int number4) {
        int parentStart = this.mCallback.getParentStart();
        int parentEnd = this.mCallback.getParentEnd();
        byte octet;
        if (number2 > number) {
            octet = 1;
        } else {
            octet = -1;
        }

        View view = null;

        while (number != number2) {
            View childAt = this.mCallback.getChildAt(number);
            int childStart = this.mCallback.getChildStart(childAt);
            int childEnd = this.mCallback.getChildEnd(childAt);
            this.mBoundFlags.setBounds(parentStart, parentEnd, childStart, childEnd);
            if (number3 != 0) {
                this.mBoundFlags.resetFlags();
                this.mBoundFlags.addFlags(number3);
                if (this.mBoundFlags.boundsMatch()) {
                    return childAt;
                }
            }

            View view2 = view;
            if (number4 != 0) {
                this.mBoundFlags.resetFlags();
                this.mBoundFlags.addFlags(number4);
                view2 = view;
                if (this.mBoundFlags.boundsMatch()) {
                    view2 = childAt;
                }
            }

            number += octet;
            view = view2;
        }

        return view;
    }

    public boolean isViewWithinBoundFlags(View view, int number) {
        this.mBoundFlags
            .setBounds(this.mCallback.getParentStart(), this.mCallback.getParentEnd(), this.mCallback.getChildStart(view), this.mCallback.getChildEnd(view));
        if (number != 0) {
            this.mBoundFlags.resetFlags();
            this.mBoundFlags.addFlags(number);
            return this.mBoundFlags.boundsMatch();
        } else {
            return false;
        }
    }
}
