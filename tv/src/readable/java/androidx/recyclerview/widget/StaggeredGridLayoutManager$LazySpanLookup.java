package androidx.recyclerview.widget;

import androidx.recyclerview.widget.StaggeredGridLayoutManager$Span;
import androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** StaggeredGridLayoutManager.java */
class StaggeredGridLayoutManager$LazySpanLookup {
    private static final int MIN_SIZE = 10;
    int[] mData;
    List mFullSpanItems;

    public StaggeredGridLayoutManager$LazySpanLookup() {
    }

    private int invalidateFullSpansAfter(int number) {
        if (this.mFullSpanItems == null) {
            return -1;
        } else {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem fullSpanItem = this.getFullSpanItem(number);
            if (fullSpanItem != null) {
                this.mFullSpanItems.remove(fullSpanItem);
            }

            int number2 = this.mFullSpanItems.size();
            int number3 = 0;

            while (true) {
                if (number3 >= number2) {
                    number3 = -1;
                    break;
                }

                if (((StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem)this.mFullSpanItems.get(number3)).mPosition >= number) {
                    break;
                }

                number3++;
            }

            if (number3 != -1) {
                fullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem)this.mFullSpanItems.get(number3);
                this.mFullSpanItems.remove(number3);
                return fullSpanItem.mPosition;
            } else {
                return -1;
            }
        }
    }

    private void offsetFullSpansForAddition(int number, int number2) {
        List mFullSpanItems = this.mFullSpanItems;
        if (mFullSpanItems != null) {
            for (int index = mFullSpanItems.size() - 1; index >= 0; index--) {
                StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem fullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem)this.mFullSpanItems.get(index);
                int number3 = fullSpanItem.mPosition;
                if (number3 >= number) {
                    fullSpanItem.mPosition = number3 + number2;
                }
            }
        }
    }

    private void offsetFullSpansForRemoval(int number, int number2) {
        List mFullSpanItems = this.mFullSpanItems;
        if (mFullSpanItems != null) {
            for (int index = mFullSpanItems.size() - 1; index >= 0; index--) {
                StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem fullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem)this.mFullSpanItems.get(index);
                int number3 = fullSpanItem.mPosition;
                if (number3 >= number) {
                    if (number3 < number + number2) {
                        this.mFullSpanItems.remove(index);
                    } else {
                        fullSpanItem.mPosition = number3 - number2;
                    }
                }
            }
        }
    }

    public void addFullSpanItem(StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem fullSpanItem) {
        if (this.mFullSpanItems == null) {
            this.mFullSpanItems = new ArrayList();
        }

        int number = this.mFullSpanItems.size();

        for (int index = 0; index < number; index++) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem fullSpanItem2 = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem)this.mFullSpanItems.get(index);
            if (fullSpanItem2.mPosition == fullSpanItem.mPosition) {
                this.mFullSpanItems.remove(index);
            }

            if (fullSpanItem2.mPosition >= fullSpanItem.mPosition) {
                this.mFullSpanItems.add(index, fullSpanItem);
                return;
            }
        }

        this.mFullSpanItems.add(fullSpanItem);
    }

    public void clear() {
        int[] mData = this.mData;
        if (mData != null) {
            Arrays.fill(mData, -1);
        }

        this.mFullSpanItems = null;
    }

    public void ensureSize(int number) {
        int[] mData = this.mData;
        if (mData == null) {
            mData = new int[Math.max(number, 10) + 1];
            this.mData = mData;
            Arrays.fill(mData, -1);
        } else if (number >= mData.length) {
            int[] mData2 = new int[this.sizeForPosition(number)];
            this.mData = mData2;
            System.arraycopy(mData, 0, mData2, 0, mData.length);
            mData2 = this.mData;
            Arrays.fill(mData2, mData.length, mData2.length, -1);
        }
    }

    public int forceInvalidateAfter(int number) {
        List mFullSpanItems = this.mFullSpanItems;
        if (mFullSpanItems != null) {
            for (int index = mFullSpanItems.size() - 1; index >= 0; index--) {
                if (((StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem)this.mFullSpanItems.get(index)).mPosition >= number) {
                    this.mFullSpanItems.remove(index);
                }
            }
        }

        return this.invalidateAfter(number);
    }

    public StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem getFirstFullSpanItemInRange(int number, int number2, int number3, boolean flag) {
        List mFullSpanItems = this.mFullSpanItems;
        if (mFullSpanItems == null) {
            return null;
        } else {
            int number4 = mFullSpanItems.size();

            for (int index = 0; index < number4; index++) {
                StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem fullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem)this.mFullSpanItems.get(index);
                int number5 = fullSpanItem.mPosition;
                if (number5 >= number2) {
                    return null;
                }

                if (number5 >= number && (number3 == 0 || fullSpanItem.mGapDir == number3 || flag && fullSpanItem.mHasUnwantedGapAfter)) {
                    return fullSpanItem;
                }
            }

            return null;
        }
    }

    public StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem getFullSpanItem(int number) {
        List mFullSpanItems = this.mFullSpanItems;
        if (mFullSpanItems == null) {
            return null;
        } else {
            for (int index = mFullSpanItems.size() - 1; index >= 0; index--) {
                StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem fullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem)this.mFullSpanItems.get(index);
                if (fullSpanItem.mPosition == number) {
                    return fullSpanItem;
                }
            }

            return null;
        }
    }

    public int getSpan(int number) {
        int[] mData = this.mData;
        return mData != null && number < mData.length ? mData[number] : -1;
    }

    public int invalidateAfter(int number) {
        int[] mData = this.mData;
        if (mData == null) {
            return -1;
        } else if (number >= mData.length) {
            return -1;
        } else {
            int number2 = this.invalidateFullSpansAfter(number);
            if (number2 == -1) {
                mData = this.mData;
                Arrays.fill(mData, number, mData.length, -1);
                return this.mData.length;
            } else {
                mData = this.mData;
                Arrays.fill(mData, number, ++number2, -1);
                return number2;
            }
        }
    }

    public void offsetForAddition(int number, int number2) {
        int[] mData = this.mData;
        if (mData != null && number < mData.length) {
            int number3 = number + number2;
            this.ensureSize(number3);
            mData = this.mData;
            System.arraycopy(mData, number, mData, number3, mData.length - number - number2);
            Arrays.fill(this.mData, number, number3, -1);
            this.offsetFullSpansForAddition(number, number2);
        }
    }

    public void offsetForRemoval(int number, int number2) {
        int[] mData = this.mData;
        if (mData != null && number < mData.length) {
            int number3 = number + number2;
            this.ensureSize(number3);
            mData = this.mData;
            System.arraycopy(mData, number3, mData, number, mData.length - number - number2);
            mData = this.mData;
            Arrays.fill(mData, mData.length - number2, mData.length, -1);
            this.offsetFullSpansForRemoval(number, number2);
        }
    }

    public void setSpan(int number, StaggeredGridLayoutManager$Span span) {
        this.ensureSize(number);
        this.mData[number] = span.mIndex;
    }

    public int sizeForPosition(int number) {
        int number2 = this.mData.length;

        while (number2 <= number) {
            number2 *= 2;
        }

        return number2;
    }
}
