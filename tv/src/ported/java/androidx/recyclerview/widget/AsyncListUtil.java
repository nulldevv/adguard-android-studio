package androidx.recyclerview.widget;

/** AsyncListUtil.java */
public class AsyncListUtil {
    static final boolean DEBUG = false;
    static final String TAG = "AsyncListUtil";
    boolean mAllowScrollHints;
    private final androidx.recyclerview.widget.ThreadUtil$BackgroundCallback mBackgroundCallback;
    final androidx.recyclerview.widget.ThreadUtil$BackgroundCallback mBackgroundProxy;
    final androidx.recyclerview.widget.AsyncListUtil$DataCallback mDataCallback;
    int mDisplayedGeneration;
    int mItemCount;
    private final androidx.recyclerview.widget.ThreadUtil$MainThreadCallback mMainThreadCallback;
    final androidx.recyclerview.widget.ThreadUtil$MainThreadCallback mMainThreadProxy;
    final android.util.SparseIntArray mMissingPositions;
    final int[] mPrevRange;
    int mRequestedGeneration;
    private int mScrollHint;
    final Class mTClass;
    final androidx.recyclerview.widget.TileList mTileList;
    final int mTileSize;
    final int[] mTmpRange;
    final int[] mTmpRangeExtended;
    final androidx.recyclerview.widget.AsyncListUtil$ViewCallback mViewCallback;

    public AsyncListUtil(Class type, int value, androidx.recyclerview.widget.AsyncListUtil$DataCallback dataCallback, androidx.recyclerview.widget.AsyncListUtil$ViewCallback viewCallback) {
        int[] array = new int[2];
        this.mTmpRange = array;
        int[] array2 = new int[2];
        this.mPrevRange = array2;
        int[] array3 = new int[2];
        this.mTmpRangeExtended = array3;
        this.mScrollHint = 0;
        this.mItemCount = 0;
        this.mDisplayedGeneration = 0;
        this.mRequestedGeneration = 0;
        android.util.SparseIntArray sparseIntArray = new android.util.SparseIntArray();
        this.mMissingPositions = sparseIntArray;
        androidx.recyclerview.widget.AsyncListUtil$1 item = new androidx.recyclerview.widget.AsyncListUtil$1(this);
        this.mMainThreadCallback = item;
        androidx.recyclerview.widget.AsyncListUtil$2 item2 = new androidx.recyclerview.widget.AsyncListUtil$2(this);
        this.mBackgroundCallback = item2;
        this.mTClass = type;
        this.mTileSize = value;
        this.mDataCallback = dataCallback;
        this.mViewCallback = viewCallback;
        androidx.recyclerview.widget.TileList tileList = new androidx.recyclerview.widget.TileList(value);
        this.mTileList = tileList;
        androidx.recyclerview.widget.MessageThreadUtil messageThreadUtil = new androidx.recyclerview.widget.MessageThreadUtil();
        androidx.recyclerview.widget.ThreadUtil$MainThreadCallback mainThreadCallback = ((androidx.recyclerview.widget.ThreadUtil) messageThreadUtil).getMainThreadProxy((androidx.recyclerview.widget.ThreadUtil$MainThreadCallback) item);
        this.mMainThreadProxy = mainThreadCallback;
        androidx.recyclerview.widget.ThreadUtil$BackgroundCallback backgroundCallback = ((androidx.recyclerview.widget.ThreadUtil) messageThreadUtil).getBackgroundProxy((androidx.recyclerview.widget.ThreadUtil$BackgroundCallback) item2);
        this.mBackgroundProxy = backgroundCallback;
        this.refresh();
    }

    private boolean isRefreshPending() {
        int value = this.mRequestedGeneration;
        int value2 = this.mDisplayedGeneration;
        if (value == value2) {
            return false;
        }
        return true;
    }

    public Object getItem(int value) {
        if (value < 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(value);
            stringBuilder.append(" is not within 0 and ");
            int value2 = this.mItemCount;
            stringBuilder.append(value2);
            String text = stringBuilder.toString();
            IndexOutOfBoundsException indexOutOfBoundsException = new IndexOutOfBoundsException(text);
            throw indexOutOfBoundsException;
        }
        int value3 = this.mItemCount;
        if (value >= value3) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(value);
            stringBuilder2.append(" is not within 0 and ");
            int value4 = this.mItemCount;
            stringBuilder2.append(value4);
            String text2 = stringBuilder2.toString();
            IndexOutOfBoundsException indexOutOfBoundsException2 = new IndexOutOfBoundsException(text2);
            throw indexOutOfBoundsException2;
        }
        androidx.recyclerview.widget.TileList tileList = this.mTileList;
        Object object = tileList.getItemAt(value);
        if (object != null) {
            return object;
        }
        boolean flag = this.isRefreshPending();
        if (flag) {
            return object;
        }
        android.util.SparseIntArray sparseIntArray = this.mMissingPositions;
        sparseIntArray.put(value, 0);
        return object;
    }

    public int getItemCount() {
        return this.mItemCount;
    }

    public void log(String text, Object[] array) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[MAIN] ");
        String text2 = String.format(text, array);
        stringBuilder.append(text2);
        String text3 = stringBuilder.toString();
        android.util.Log.d("AsyncListUtil", text3);
    }

    public void onRangeChanged() {
        boolean flag = this.isRefreshPending();
        if (!flag) {
            this.updateRange();
            this.mAllowScrollHints = true;
            return;
        }
    }

    public void refresh() {
        android.util.SparseIntArray sparseIntArray = this.mMissingPositions;
        sparseIntArray.clear();
        androidx.recyclerview.widget.ThreadUtil$BackgroundCallback backgroundCallback = this.mBackgroundProxy;
        int value = this.mRequestedGeneration;
        int value2 = (value + 1);
        this.mRequestedGeneration = value2;
        backgroundCallback.refresh(value2);
    }

    public void updateRange() {
        androidx.recyclerview.widget.AsyncListUtil$ViewCallback viewCallback = this.mViewCallback;
        int[] array = this.mTmpRange;
        viewCallback.getItemRangeInto(array);
        int[] array2 = this.mTmpRange;
        int value = array2[0];
        int value2 = array2[1];
        if (value > value2) {
            return;
        }
        if (value >= 0) {
            int value3 = this.mItemCount;
            if (value2 < value3) {
                boolean flag = this.mAllowScrollHints;
                if (flag) {
                    int[] array3 = this.mPrevRange;
                    int value4 = array3[1];
                    if (value > value4) {
                        this.mScrollHint = 0;
                        int[] array4 = this.mPrevRange;
                        array4[0] = value;
                        array4[1] = value2;
                        androidx.recyclerview.widget.AsyncListUtil$ViewCallback viewCallback2 = this.mViewCallback;
                        int[] array5 = this.mTmpRangeExtended;
                        int value5 = this.mScrollHint;
                        viewCallback2.extendRangeInto(array2, array5, value5);
                        int[] array6 = this.mTmpRangeExtended;
                        int[] array7 = this.mTmpRange;
                        int value6 = array7[0];
                        int value7 = array6[0];
                        int value8 = Math.max(value7, 0);
                        int value9 = Math.min(value6, value8);
                        array6[0] = value9;
                        int[] array8 = this.mTmpRangeExtended;
                        int[] array9 = this.mTmpRange;
                        int value10 = array9[1];
                        int value11 = array8[1];
                        int value12 = this.mItemCount;
                        int value13 = (value12 - 1);
                        int value14 = Math.min(value11, value13);
                        int value15 = Math.max(value10, value14);
                        array8[1] = value15;
                        androidx.recyclerview.widget.ThreadUtil$BackgroundCallback backgroundCallback = this.mBackgroundProxy;
                        int[] array10 = this.mTmpRange;
                        int value16 = array10[0];
                        int value17 = array10[1];
                        int[] array11 = this.mTmpRangeExtended;
                        int value18 = array11[0];
                        int value19 = array11[1];
                        int value20 = this.mScrollHint;
                        backgroundCallback.updateRange(value16, value17, value18, value19, value20);
                        return;
                    }
                    int value21 = array3[0];
                    if (value21 <= value2) {
                        if (value >= value21) {
                            if (value <= value21) {
                                int[] array12 = this.mPrevRange;
                                array12[0] = value;
                                array12[1] = value2;
                                androidx.recyclerview.widget.AsyncListUtil$ViewCallback viewCallback3 = this.mViewCallback;
                                int[] array13 = this.mTmpRangeExtended;
                                int value22 = this.mScrollHint;
                                viewCallback3.extendRangeInto(array2, array13, value22);
                                int[] array14 = this.mTmpRangeExtended;
                                int[] array15 = this.mTmpRange;
                                int value23 = array15[0];
                                int value24 = array14[0];
                                int value25 = Math.max(value24, 0);
                                int value26 = Math.min(value23, value25);
                                array14[0] = value26;
                                int[] array16 = this.mTmpRangeExtended;
                                int[] array17 = this.mTmpRange;
                                int value27 = array17[1];
                                int value28 = array16[1];
                                int value29 = this.mItemCount;
                                int value30 = (value29 - 1);
                                int value31 = Math.min(value28, value30);
                                int value32 = Math.max(value27, value31);
                                array16[1] = value32;
                                androidx.recyclerview.widget.ThreadUtil$BackgroundCallback backgroundCallback2 = this.mBackgroundProxy;
                                int[] array18 = this.mTmpRange;
                                int value33 = array18[0];
                                int value34 = array18[1];
                                int[] array19 = this.mTmpRangeExtended;
                                int value35 = array19[0];
                                int value36 = array19[1];
                                int value37 = this.mScrollHint;
                                backgroundCallback2.updateRange(value33, value34, value35, value36, value37);
                                return;
                            }
                            this.mScrollHint = 2;
                            int[] array20 = this.mPrevRange;
                            array20[0] = value;
                            array20[1] = value2;
                            androidx.recyclerview.widget.AsyncListUtil$ViewCallback viewCallback4 = this.mViewCallback;
                            int[] array21 = this.mTmpRangeExtended;
                            int value38 = this.mScrollHint;
                            viewCallback4.extendRangeInto(array2, array21, value38);
                            int[] array22 = this.mTmpRangeExtended;
                            int[] array23 = this.mTmpRange;
                            int value39 = array23[0];
                            int value40 = array22[0];
                            int value41 = Math.max(value40, 0);
                            int value42 = Math.min(value39, value41);
                            array22[0] = value42;
                            int[] array24 = this.mTmpRangeExtended;
                            int[] array25 = this.mTmpRange;
                            int value43 = array25[1];
                            int value44 = array24[1];
                            int value45 = this.mItemCount;
                            int value46 = (value45 - 1);
                            int value47 = Math.min(value44, value46);
                            int value48 = Math.max(value43, value47);
                            array24[1] = value48;
                            androidx.recyclerview.widget.ThreadUtil$BackgroundCallback backgroundCallback3 = this.mBackgroundProxy;
                            int[] array26 = this.mTmpRange;
                            int value49 = array26[0];
                            int value50 = array26[1];
                            int[] array27 = this.mTmpRangeExtended;
                            int value51 = array27[0];
                            int value52 = array27[1];
                            int value53 = this.mScrollHint;
                            backgroundCallback3.updateRange(value49, value50, value51, value52, value53);
                            return;
                        }
                        this.mScrollHint = 1;
                        int[] array28 = this.mPrevRange;
                        array28[0] = value;
                        array28[1] = value2;
                        androidx.recyclerview.widget.AsyncListUtil$ViewCallback viewCallback5 = this.mViewCallback;
                        int[] array29 = this.mTmpRangeExtended;
                        int value54 = this.mScrollHint;
                        viewCallback5.extendRangeInto(array2, array29, value54);
                        int[] array30 = this.mTmpRangeExtended;
                        int[] array31 = this.mTmpRange;
                        int value55 = array31[0];
                        int value56 = array30[0];
                        int value57 = Math.max(value56, 0);
                        int value58 = Math.min(value55, value57);
                        array30[0] = value58;
                        int[] array32 = this.mTmpRangeExtended;
                        int[] array33 = this.mTmpRange;
                        int value59 = array33[1];
                        int value60 = array32[1];
                        int value61 = this.mItemCount;
                        int value62 = (value61 - 1);
                        int value63 = Math.min(value60, value62);
                        int value64 = Math.max(value59, value63);
                        array32[1] = value64;
                        androidx.recyclerview.widget.ThreadUtil$BackgroundCallback backgroundCallback4 = this.mBackgroundProxy;
                        int[] array34 = this.mTmpRange;
                        int value65 = array34[0];
                        int value66 = array34[1];
                        int[] array35 = this.mTmpRangeExtended;
                        int value67 = array35[0];
                        int value68 = array35[1];
                        int value69 = this.mScrollHint;
                        backgroundCallback4.updateRange(value65, value66, value67, value68, value69);
                        return;
                    }
                    this.mScrollHint = 0;
                    int[] array36 = this.mPrevRange;
                    array36[0] = value;
                    array36[1] = value2;
                    androidx.recyclerview.widget.AsyncListUtil$ViewCallback viewCallback6 = this.mViewCallback;
                    int[] array37 = this.mTmpRangeExtended;
                    int value70 = this.mScrollHint;
                    viewCallback6.extendRangeInto(array2, array37, value70);
                    int[] array38 = this.mTmpRangeExtended;
                    int[] array39 = this.mTmpRange;
                    int value71 = array39[0];
                    int value72 = array38[0];
                    int value73 = Math.max(value72, 0);
                    int value74 = Math.min(value71, value73);
                    array38[0] = value74;
                    int[] array40 = this.mTmpRangeExtended;
                    int[] array41 = this.mTmpRange;
                    int value75 = array41[1];
                    int value76 = array40[1];
                    int value77 = this.mItemCount;
                    int value78 = (value77 - 1);
                    int value79 = Math.min(value76, value78);
                    int value80 = Math.max(value75, value79);
                    array40[1] = value80;
                    androidx.recyclerview.widget.ThreadUtil$BackgroundCallback backgroundCallback5 = this.mBackgroundProxy;
                    int[] array42 = this.mTmpRange;
                    int value81 = array42[0];
                    int value82 = array42[1];
                    int[] array43 = this.mTmpRangeExtended;
                    int value83 = array43[0];
                    int value84 = array43[1];
                    int value85 = this.mScrollHint;
                    backgroundCallback5.updateRange(value81, value82, value83, value84, value85);
                    return;
                }
                this.mScrollHint = 0;
                int[] array44 = this.mPrevRange;
                array44[0] = value;
                array44[1] = value2;
                androidx.recyclerview.widget.AsyncListUtil$ViewCallback viewCallback7 = this.mViewCallback;
                int[] array45 = this.mTmpRangeExtended;
                int value86 = this.mScrollHint;
                viewCallback7.extendRangeInto(array2, array45, value86);
                int[] array46 = this.mTmpRangeExtended;
                int[] array47 = this.mTmpRange;
                int value87 = array47[0];
                int value88 = array46[0];
                int value89 = Math.max(value88, 0);
                int value90 = Math.min(value87, value89);
                array46[0] = value90;
                int[] array48 = this.mTmpRangeExtended;
                int[] array49 = this.mTmpRange;
                int value91 = array49[1];
                int value92 = array48[1];
                int value93 = this.mItemCount;
                int value94 = (value93 - 1);
                int value95 = Math.min(value92, value94);
                int value96 = Math.max(value91, value95);
                array48[1] = value96;
                androidx.recyclerview.widget.ThreadUtil$BackgroundCallback backgroundCallback6 = this.mBackgroundProxy;
                int[] array50 = this.mTmpRange;
                int value97 = array50[0];
                int value98 = array50[1];
                int[] array51 = this.mTmpRangeExtended;
                int value99 = array51[0];
                int value100 = array51[1];
                int value101 = this.mScrollHint;
                backgroundCallback6.updateRange(value97, value98, value99, value100, value101);
                return;
            }
            return;
        }
    }
}
