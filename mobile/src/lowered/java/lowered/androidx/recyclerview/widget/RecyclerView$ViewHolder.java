package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.RecyclerView$ViewHolder */
public final class RecyclerView$ViewHolder {
    public static final int FLAG_ADAPTER_FULLUPDATE = 1024;
    public static final int FLAG_ADAPTER_POSITION_UNKNOWN = 512;
    public static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
    public static final int FLAG_BOUNCED_FROM_HIDDEN_LIST = 8192;
    public static final int FLAG_BOUND = 1;
    public static final int FLAG_IGNORE = 128;
    public static final int FLAG_INVALID = 4;
    public static final int FLAG_MOVED = 2048;
    public static final int FLAG_NOT_RECYCLABLE = 16;
    public static final int FLAG_REMOVED = 8;
    public static final int FLAG_RETURNED_FROM_SCRAP = 32;
    public static final int FLAG_TMP_DETACHED = 256;
    public static final int FLAG_UPDATE = 2;
    /** Ljava/util/List; */
    public static Object FULLUPDATE_PAYLOADS;
    public static final int PENDING_ACCESSIBILITY_STATE_NOT_SET = -1;
    /** Landroid/view/View; */
    public Object itemView;
    public int mFlags;
    public boolean mInChangeScrap;
    public int mIsRecyclableCount;
    public long mItemId;
    public int mItemViewType;
    /** Ljava/lang/ref/WeakReference; */
    public Object mNestedRecyclerView;
    public int mOldPosition;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object mOwnerRecyclerView;
    /** Ljava/util/List; */
    public Object mPayloads;
    public int mPendingAccessibilityState;
    public int mPosition;
    public int mPreLayoutPosition;
    /** Landroidx/recyclerview/widget/RecyclerView$Recycler; */
    public Object mScrapContainer;
    /** Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public Object mShadowedHolder;
    /** Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public Object mShadowingHolder;
    /** Ljava/util/List; */
    public Object mUnmodifiedPayloads;
    public int mWasImportantForAccessibilityBeforeHidden;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Collections.emptyList();
        api.androidx.recyclerview.widget.RecyclerView$ViewHolder.FULLUPDATE_PAYLOADS = o0;
        return;
    }

    /** <init>(Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = -1;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPosition = i0;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mOldPosition = i0;
                    l1 = -1L;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mItemId = l1;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mItemViewType = i0;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPreLayoutPosition = i0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mShadowedHolder = o1;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mShadowingHolder = o1;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPayloads = o1;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mUnmodifiedPayloads = o1;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mIsRecyclableCount = i2;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mScrapContainer = o1;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mInChangeScrap = i2;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mWasImportantForAccessibilityBeforeHidden = i2;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPendingAccessibilityState = i0;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).itemView = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "itemView may not be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** createPayloadsIfNeeded()V */
    public static void createPayloadsIfNeeded(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPayloads;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPayloads = o0;
                    o0 = api.java.util.Collections.unmodifiableList(o0);
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mUnmodifiedPayloads = o0;
                case 2:
                    return;
            }
        }
    }

    /** addChangePayload(Ljava/lang/Object;)V */
    public static void addChangePayload(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1024;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).addFlags(i0);
                    block = 4; continue;
                case 2:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
                    i0 = i0 & i1;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).createPayloadsIfNeeded();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPayloads;
                    ((api.java.util.List) o0).add(arg1);
                case 4:
                    return;
            }
        }
    }

    /** addFlags(I)V */
    public static void addFlags(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
        arg1 = arg1 | i0;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags = arg1;
        return;
    }

    /** clearOldPosition()V */
    public static void clearOldPosition(Object self) throws Throwable {
        int i0 = 0;
        i0 = -1;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mOldPosition = i0;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPreLayoutPosition = i0;
        return;
    }

    /** clearPayload()V */
    public static void clearPayload(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPayloads;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.List) o0).clear();
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
                    i0 = i0 & -1025;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags = i0;
                    return;
            }
        }
    }

    /** clearReturnedFromScrapFlag()V */
    public static void clearReturnedFromScrapFlag(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
        i0 = i0 & -33;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags = i0;
        return;
    }

    /** clearTmpDetachFlag()V */
    public static void clearTmpDetachFlag(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
        i0 = i0 & -257;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags = i0;
        return;
    }

    /** doesTransientStatePreventRecycling()Z */
    public static int doesTransientStatePreventRecycling(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
                    i0 = i0 & 16;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).itemView;
                    i0 = api.androidx.core.view.ViewCompat.hasTransientState(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** flagRemovedAndOffsetPosition(IIZ)V */
    public static void flagRemovedAndOffsetPosition(Object self, int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        i0 = 8;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).addFlags(i0);
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).offsetPosition(arg2, arg3);
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPosition = arg1;
        return;
    }

    /** getAdapterPosition()I */
    public static int getAdapterPosition(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mOwnerRecyclerView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    return i0;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).getAdapterPositionFor(self);
                    return i0;
            }
        }
    }

    /** getItemId()J */
    public static long getItemId(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mItemId;
        return l0;
    }

    /** getItemViewType()I */
    public static int getItemViewType(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mItemViewType;
        return i0;
    }

    /** getLayoutPosition()I */
    public static int getLayoutPosition(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPreLayoutPosition;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPosition;
                case 2:
                    return i0;
            }
        }
    }

    /** getOldPosition()I */
    public static int getOldPosition(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mOldPosition;
        return i0;
    }

    /** getPosition()I */
    public static int getPosition(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPreLayoutPosition;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPosition;
                case 2:
                    return i0;
            }
        }
    }

    /** getUnmodifiedPayloads()Ljava/util/List; */
    public static Object getUnmodifiedPayloads(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
                    i0 = i0 & 1024;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPayloads;
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    i0 = ((api.java.util.List) o0).size();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mUnmodifiedPayloads;
                    return o0;
                case 5:
                    o0 = api.androidx.recyclerview.widget.RecyclerView$ViewHolder.FULLUPDATE_PAYLOADS;
                    return o0;
                case 6:
                    o0 = api.androidx.recyclerview.widget.RecyclerView$ViewHolder.FULLUPDATE_PAYLOADS;
                    return o0;
            }
        }
    }

    /** hasAnyOfTheFlags(I)Z */
    public static int hasAnyOfTheFlags(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
                    arg1 = arg1 & i0;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** isAdapterPositionUnknown()Z */
    public static int isAdapterPositionUnknown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
                    i0 = i0 & 512;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).isInvalid();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** isAttachedToTransitionOverlay()Z */
    public static int isAttachedToTransitionOverlay(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).itemView;
                    o0 = ((api.android.view.View) o0).getParent();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).itemView;
                    o0 = ((api.android.view.View) o0).getParent();
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mOwnerRecyclerView;
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isBound()Z */
    public static int isBound(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** isInvalid()Z */
    public static int isInvalid(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
                    i0 = i0 & 4;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isRecyclable()Z */
    public static int isRecyclable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
                    i0 = i0 & 16;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).itemView;
                    i0 = api.androidx.core.view.ViewCompat.hasTransientState(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isRemoved()Z */
    public static int isRemoved(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
                    i0 = i0 & 8;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isScrap()Z */
    public static int isScrap(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mScrapContainer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isTmpDetached()Z */
    public static int isTmpDetached(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
                    i0 = i0 & 256;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isUpdated()Z */
    public static int isUpdated(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
                    i0 = i0 & 2;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** needsUpdate()Z */
    public static int needsUpdate(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
                    i0 = i0 & 2;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** offsetPosition(IZ)V */
    public static void offsetPosition(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mOldPosition;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPosition;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mOldPosition = i0;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPreLayoutPosition;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPosition;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPreLayoutPosition = i0;
                case 4:
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    arg2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPreLayoutPosition;
                    arg2 = arg2 + arg1;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPreLayoutPosition = arg2;
                case 6:
                    arg2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPosition;
                    arg2 = arg2 + arg1;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPosition = arg2;
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).itemView;
                    oA1 = ((api.android.view.View) oA1).getLayoutParams();
                    if (oA1 == null) { block = 8; continue; }
                case 7:
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).itemView;
                    oA1 = ((api.android.view.View) oA1).getLayoutParams();
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    arg2 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) oA1).mInsetsDirty = arg2;
                case 8:
                    return;
            }
        }
    }

    /** onEnteredHiddenState(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void onEnteredHiddenState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPendingAccessibilityState;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mWasImportantForAccessibilityBeforeHidden = i0;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).itemView;
                    i0 = api.androidx.core.view.ViewCompat.getImportantForAccessibility(o0);
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mWasImportantForAccessibilityBeforeHidden = i0;
                case 3:
                    i0 = 4;
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).setChildImportantForAccessibilityInternal(self, i0);
                    return;
            }
        }
    }

    /** onLeftHiddenState(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void onLeftHiddenState(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mWasImportantForAccessibilityBeforeHidden;
        ((api.androidx.recyclerview.widget.RecyclerView) arg1).setChildImportantForAccessibilityInternal(self, i0);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mWasImportantForAccessibilityBeforeHidden = iA1;
        return;
    }

    /** resetInternal()V */
    public static void resetInternal(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags = i0;
        i1 = -1;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPosition = i1;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mOldPosition = i1;
        l2 = -1L;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mItemId = l2;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPreLayoutPosition = i1;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mIsRecyclableCount = i0;
        i2 = 0;
        o2 = null;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mShadowedHolder = o2;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mShadowingHolder = o2;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).clearPayload();
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mWasImportantForAccessibilityBeforeHidden = i0;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPendingAccessibilityState = i1;
        api.androidx.recyclerview.widget.RecyclerView.clearNestedRecyclerViewIfNotNested(self);
        return;
    }

    /** saveOldPosition()V */
    public static void saveOldPosition(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mOldPosition;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPosition;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mOldPosition = i0;
                case 2:
                    return;
            }
        }
    }

    /** setFlags(II)V */
    public static void setFlags(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
        i1 = ~arg2;
        i0 = i0 & i1;
        arg1 = arg1 & arg2;
        arg1 = arg1 | i0;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags = arg1;
        return;
    }

    /** setIsRecyclable(Z)V */
    public static void setIsRecyclable(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mIsRecyclableCount;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    i1 = i1 - i0;
                    block = 3; continue;
                case 2:
                    i1 = i1 + i0;
                case 3:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mIsRecyclableCount = i1;
                    if (i1 >= 0) { block = 5; continue; }
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mIsRecyclableCount = arg1;
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o0 = "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for ";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    ((api.java.lang.StringBuilder) oA1).append$2(self);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    o0 = "View";
                    api.io.sentry.android.core.w0.d(o0, oA1);
                    block = 11; continue;
                case 5:
                    if (arg1 != 0) { block = 8; continue; }
                case 6:
                    if (i1 != i0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
                    arg1 = arg1 | 16;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags = arg1;
                    block = 11; continue;
                case 8:
                    if (arg1 == 0) { block = 11; continue; }
                case 9:
                    if (i1 != 0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
                    arg1 = arg1 & -17;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags = arg1;
                case 11:
                    return;
            }
        }
    }

    /** setScrapContainer(Landroidx/recyclerview/widget/RecyclerView$Recycler;Z)V */
    public static void setScrapContainer(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mScrapContainer = arg1;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mInChangeScrap = arg2;
        return;
    }

    /** shouldBeKeptAsChild()Z */
    public static int shouldBeKeptAsChild(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
                    i0 = i0 & 16;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** shouldIgnore()Z */
    public static int shouldIgnore(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
                    i0 = i0 & 128;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** stopIgnoring()V */
    public static void stopIgnoring(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
        i0 = i0 & -129;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags = i0;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Object) self).$getClass();
                    i0 = ((api.java.lang.Class) o0).isAnonymousClass();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "ViewHolder";
                    block = 3; continue;
                case 2:
                    o0 = ((api.java.lang.Object) self).$getClass();
                    o0 = ((api.java.lang.Class) o0).getSimpleName();
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = "{";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    i0 = ((api.java.lang.Object) self).$hashCode();
                    o0 = api.java.lang.Integer.toHexString(i0);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = " position=";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPosition;
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    o0 = " id=";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    l3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mItemId;
                    ((api.java.lang.StringBuilder) o2).append(l3);
                    o0 = ", oldPos=";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mOldPosition;
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    o0 = ", pLpos:";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mPreLayoutPosition;
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.StringBuilder) o1).$init$2(o0);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).isScrap();
                    if (i0 == 0) { block = 8; continue; }
                case 4:
                    o0 = " scrap ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mInChangeScrap;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = "[changeScrap]";
                    block = 7; continue;
                case 6:
                    o0 = "[attachedScrap]";
                case 7:
                    ((api.java.lang.StringBuilder) o1).append(o0);
                case 8:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).isInvalid();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = " invalid";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                case 10:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).isBound();
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    o0 = " unbound";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                case 12:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).needsUpdate();
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o0 = " update";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                case 14:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).isRemoved();
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    o0 = " removed";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                case 16:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).shouldIgnore();
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    o0 = " ignored";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                case 18:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).isTmpDetached();
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o0 = " tmpDetached";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                case 20:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).isRecyclable();
                    if (i0 != 0) { block = 22; continue; }
                case 21:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = " not recyclable(";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mIsRecyclableCount;
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    o2 = ")";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                case 22:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).isAdapterPositionUnknown();
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    o0 = " undefined adapter position";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                case 24:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).itemView;
                    o0 = ((api.android.view.View) o0).getParent();
                    if (o0 != null) { block = 26; continue; }
                case 25:
                    o0 = " no parent";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                case 26:
                    o0 = "}";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
            }
        }
    }

    /** unScrap()V */
    public static void unScrap(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mScrapContainer;
        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).unscrapView(self);
        return;
    }

    /** wasReturnedFromScrap()Z */
    public static int wasReturnedFromScrap(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).mFlags;
                    i0 = i0 & 32;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }
}
