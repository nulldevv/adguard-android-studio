package androidx.recyclerview.widget;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView$LayoutParams;
import androidx.recyclerview.widget.RecyclerView$Recycler;
import io.sentry.android.core.w0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** RecyclerView.java */
public abstract class RecyclerView$ViewHolder {
    static final int FLAG_ADAPTER_FULLUPDATE = 1024;
    static final int FLAG_ADAPTER_POSITION_UNKNOWN = 512;
    static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
    static final int FLAG_BOUNCED_FROM_HIDDEN_LIST = 8192;
    static final int FLAG_BOUND = 1;
    static final int FLAG_IGNORE = 128;
    static final int FLAG_INVALID = 4;
    static final int FLAG_MOVED = 2048;
    static final int FLAG_NOT_RECYCLABLE = 16;
    static final int FLAG_REMOVED = 8;
    static final int FLAG_RETURNED_FROM_SCRAP = 32;
    static final int FLAG_TMP_DETACHED = 256;
    static final int FLAG_UPDATE = 2;
    private static final List FULLUPDATE_PAYLOADS = Collections.emptyList();
    static final int PENDING_ACCESSIBILITY_STATE_NOT_SET = -1;
    public final View itemView;
    int mFlags;
    boolean mInChangeScrap;
    private int mIsRecyclableCount;
    long mItemId;
    int mItemViewType;
    WeakReference mNestedRecyclerView;
    int mOldPosition;
    RecyclerView mOwnerRecyclerView;
    List mPayloads;
    int mPendingAccessibilityState;
    int mPosition = -1;
    int mPreLayoutPosition;
    RecyclerView$Recycler mScrapContainer;
    RecyclerView$ViewHolder mShadowedHolder;
    RecyclerView$ViewHolder mShadowingHolder;
    List mUnmodifiedPayloads;
    private int mWasImportantForAccessibilityBeforeHidden;

    public RecyclerView$ViewHolder(View itemView2) {
        this.mOldPosition = -1;
        this.mItemId = -1L;
        this.mItemViewType = -1;
        this.mPreLayoutPosition = -1;
        this.mShadowedHolder = null;
        this.mShadowingHolder = null;
        this.mPayloads = null;
        this.mUnmodifiedPayloads = null;
        this.mIsRecyclableCount = 0;
        this.mScrapContainer = null;
        this.mInChangeScrap = false;
        this.mWasImportantForAccessibilityBeforeHidden = 0;
        this.mPendingAccessibilityState = -1;
        if (itemView2 != null) {
            this.itemView = itemView2;
        } else {
            throw new IllegalArgumentException("itemView may not be null");
        }
    }

    private void createPayloadsIfNeeded() {
        if (this.mPayloads == null) {
            ArrayList arrayList = new ArrayList();
            this.mPayloads = arrayList;
            this.mUnmodifiedPayloads = Collections.unmodifiableList(arrayList);
        }
    }

    public void addChangePayload(Object value) {
        if (value == null) {
            this.addFlags(1024);
        } else if ((1024 & this.mFlags) == 0) {
            this.createPayloadsIfNeeded();
            this.mPayloads.add(value);
        }
    }

    public void addFlags(int number) {
        this.mFlags |= number;
    }

    public void clearOldPosition() {
        this.mOldPosition = -1;
        this.mPreLayoutPosition = -1;
    }

    public void clearPayload() {
        List mPayloads = this.mPayloads;
        if (mPayloads != null) {
            mPayloads.clear();
        }

        this.mFlags &= -1025;
    }

    public void clearReturnedFromScrapFlag() {
        this.mFlags &= -33;
    }

    public void clearTmpDetachFlag() {
        this.mFlags &= -257;
    }

    public boolean doesTransientStatePreventRecycling() {
        boolean flag = (this.mFlags & 16) == 0 && ViewCompat.hasTransientState(this.itemView);

        return flag;
    }

    public void flagRemovedAndOffsetPosition(int mPosition, int number, boolean flag) {
        this.addFlags(8);
        this.offsetPosition(number, flag);
        this.mPosition = mPosition;
    }

    public final int getAdapterPosition() {
        RecyclerView mOwnerRecyclerView = this.mOwnerRecyclerView;
        return mOwnerRecyclerView == null ? -1 : mOwnerRecyclerView.getAdapterPositionFor(this);
    }

    public final long getItemId() {
        return this.mItemId;
    }

    public final int getItemViewType() {
        return this.mItemViewType;
    }

    public final int getLayoutPosition() {
        int mPreLayoutPosition = this.mPreLayoutPosition;
        int mPosition = mPreLayoutPosition;
        if (mPreLayoutPosition == -1) {
            mPosition = this.mPosition;
        }

        return mPosition;
    }

    public final int getOldPosition() {
        return this.mOldPosition;
    }

    public final int getPosition() {
        int mPreLayoutPosition = this.mPreLayoutPosition;
        int mPosition = mPreLayoutPosition;
        if (mPreLayoutPosition == -1) {
            mPosition = this.mPosition;
        }

        return mPosition;
    }

    public List getUnmodifiedPayloads() {
        if ((this.mFlags & 1024) == 0) {
            List mPayloads = this.mPayloads;
            return mPayloads != null && mPayloads.size() != 0 ? this.mUnmodifiedPayloads : FULLUPDATE_PAYLOADS;
        } else {
            return FULLUPDATE_PAYLOADS;
        }
    }

    public boolean hasAnyOfTheFlags(int number) {
        boolean flag = (number & this.mFlags) != 0;

        return flag;
    }

    public boolean isAdapterPositionUnknown() {
        boolean flag;
        if ((this.mFlags & 512) == 0 && !this.isInvalid()) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public boolean isAttachedToTransitionOverlay() {
        boolean flag = this.itemView.getParent() != null && this.itemView.getParent() != this.mOwnerRecyclerView;

        return flag;
    }

    public boolean isBound() {
        int mFlags = this.mFlags;
        boolean flag = true;
        if ((mFlags & 1) == 0) {
            flag = false;
        }

        return flag;
    }

    public boolean isInvalid() {
        boolean flag = (this.mFlags & 4) != 0;

        return flag;
    }

    public final boolean isRecyclable() {
        boolean flag = (this.mFlags & 16) == 0 && !ViewCompat.hasTransientState(this.itemView);

        return flag;
    }

    public boolean isRemoved() {
        boolean flag = (this.mFlags & 8) != 0;

        return flag;
    }

    public boolean isScrap() {
        boolean flag = this.mScrapContainer != null;

        return flag;
    }

    public boolean isTmpDetached() {
        boolean flag = (this.mFlags & 256) != 0;

        return flag;
    }

    public boolean isUpdated() {
        boolean flag = (this.mFlags & 2) != 0;

        return flag;
    }

    public boolean needsUpdate() {
        boolean flag = (this.mFlags & 2) != 0;

        return flag;
    }

    public void offsetPosition(int number, boolean flag) {
        if (this.mOldPosition == -1) {
            this.mOldPosition = this.mPosition;
        }

        if (this.mPreLayoutPosition == -1) {
            this.mPreLayoutPosition = this.mPosition;
        }

        if (flag) {
            this.mPreLayoutPosition += number;
        }

        this.mPosition += number;
        if (this.itemView.getLayoutParams() != null) {
            ((RecyclerView$LayoutParams)this.itemView.getLayoutParams()).mInsetsDirty = true;
        }
    }

    public void onEnteredHiddenState(RecyclerView recyclerView) {
        int mPendingAccessibilityState = this.mPendingAccessibilityState;
        if (mPendingAccessibilityState != -1) {
            this.mWasImportantForAccessibilityBeforeHidden = mPendingAccessibilityState;
        } else {
            this.mWasImportantForAccessibilityBeforeHidden = ViewCompat.getImportantForAccessibility(this.itemView);
        }

        recyclerView.setChildImportantForAccessibilityInternal(this, 4);
    }

    public void onLeftHiddenState(RecyclerView recyclerView) {
        recyclerView.setChildImportantForAccessibilityInternal(this, this.mWasImportantForAccessibilityBeforeHidden);
        this.mWasImportantForAccessibilityBeforeHidden = 0;
    }

    public void resetInternal() {
        this.mFlags = 0;
        this.mPosition = -1;
        this.mOldPosition = -1;
        this.mItemId = -1L;
        this.mPreLayoutPosition = -1;
        this.mIsRecyclableCount = 0;
        this.mShadowedHolder = null;
        this.mShadowingHolder = null;
        this.clearPayload();
        this.mWasImportantForAccessibilityBeforeHidden = 0;
        this.mPendingAccessibilityState = -1;
        RecyclerView.clearNestedRecyclerViewIfNotNested(this);
    }

    public void saveOldPosition() {
        if (this.mOldPosition == -1) {
            this.mOldPosition = this.mPosition;
        }
    }

    public void setFlags(int number, int number2) {
        this.mFlags = number & number2 | this.mFlags & ~number2;
    }

    public final void setIsRecyclable(boolean flag) {
        int mIsRecyclableCount = this.mIsRecyclableCount;
        if (flag) {
            mIsRecyclableCount--;
        } else {
            mIsRecyclableCount++;
        }

        this.mIsRecyclableCount = mIsRecyclableCount;
        if (mIsRecyclableCount < 0) {
            this.mIsRecyclableCount = 0;
            StringBuilder builder = new StringBuilder();
            builder.append("isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for ");
            builder.append(this);
            w0.d("View", builder.toString());
        } else if (!flag && mIsRecyclableCount == 1) {
            this.mFlags |= 16;
        } else if (flag && mIsRecyclableCount == 0) {
            this.mFlags &= -17;
        }
    }

    public void setScrapContainer(RecyclerView$Recycler mScrapContainer, boolean mInChangeScrap) {
        this.mScrapContainer = mScrapContainer;
        this.mInChangeScrap = mInChangeScrap;
    }

    public boolean shouldBeKeptAsChild() {
        boolean flag = (this.mFlags & 16) != 0;

        return flag;
    }

    public boolean shouldIgnore() {
        boolean flag = (this.mFlags & 128) != 0;

        return flag;
    }

    public void stopIgnoring() {
        this.mFlags &= -129;
    }

    public String toString() {
        String text;
        if (this.getClass().isAnonymousClass()) {
            text = "ViewHolder";
        } else {
            text = this.getClass().getSimpleName();
        }

        StringBuilder builder = new StringBuilder();
        builder.append(text);
        builder.append("{");
        builder.append(Integer.toHexString(this.hashCode()));
        builder.append(" position=");
        builder.append(this.mPosition);
        builder.append(" id=");
        builder.append(this.mItemId);
        builder.append(", oldPos=");
        builder.append(this.mOldPosition);
        builder.append(", pLpos:");
        builder.append(this.mPreLayoutPosition);
        builder = new StringBuilder(builder.toString());
        if (this.isScrap()) {
            builder.append(" scrap ");
            if (this.mInChangeScrap) {
                text = "[changeScrap]";
            } else {
                text = "[attachedScrap]";
            }

            builder.append(text);
        }

        if (this.isInvalid()) {
            builder.append(" invalid");
        }

        if (!this.isBound()) {
            builder.append(" unbound");
        }

        if (this.needsUpdate()) {
            builder.append(" update");
        }

        if (this.isRemoved()) {
            builder.append(" removed");
        }

        if (this.shouldIgnore()) {
            builder.append(" ignored");
        }

        if (this.isTmpDetached()) {
            builder.append(" tmpDetached");
        }

        if (!this.isRecyclable()) {
            StringBuilder builder2 = new StringBuilder();
            builder2.append(" not recyclable(");
            builder2.append(this.mIsRecyclableCount);
            builder2.append(")");
            builder.append(builder2.toString());
        }

        if (this.isAdapterPositionUnknown()) {
            builder.append(" undefined adapter position");
        }

        if (this.itemView.getParent() == null) {
            builder.append(" no parent");
        }

        builder.append("}");
        return builder.toString();
    }

    public void unScrap() {
        this.mScrapContainer.unscrapView(this);
    }

    public boolean wasReturnedFromScrap() {
        boolean flag = (this.mFlags & 32) != 0;

        return flag;
    }
}
