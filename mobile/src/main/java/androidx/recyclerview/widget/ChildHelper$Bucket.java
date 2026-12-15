package androidx.recyclerview.widget;

/** ChildHelper.java */
class ChildHelper$Bucket {
    static final int BITS_PER_WORD = 64;
    static final long LAST_BIT = Long.MIN_VALUE;
    long mData = 0L;
    ChildHelper$Bucket mNext;

    public ChildHelper$Bucket() {
    }

    private void ensureNext() {
        if (this.mNext == null) {
            this.mNext = new ChildHelper$Bucket();
        }
    }

    public void clear(int number) {
        if (number >= 64) {
            ChildHelper$Bucket mNext = this.mNext;
            if (mNext != null) {
                mNext.clear(number - 64);
            }
        } else {
            this.mData &= ~(1L << number);
        }
    }

    public int countOnesBefore(int number) {
        ChildHelper$Bucket mNext = this.mNext;
        if (mNext == null) {
            return number >= 64 ? Long.bitCount(this.mData) : Long.bitCount(this.mData & (1L << number) - 1L);
        } else {
            return number < 64 ? Long.bitCount(this.mData & (1L << number) - 1L) : mNext.countOnesBefore(number - 64) + Long.bitCount(this.mData);
        }
    }

    public boolean get(int number) {
        if (number >= 64) {
            this.ensureNext();
            return this.mNext.get(number - 64);
        } else {
            boolean flag = (this.mData & 1L << number) != 0L;

            return flag;
        }
    }

    public void insert(int number, boolean flag) {
        if (number >= 64) {
            this.ensureNext();
            this.mNext.insert(number - 64, flag);
        } else {
            long mData = this.mData;
            boolean flag2 = (Long.MIN_VALUE & mData) != 0L;

            long number2 = (1L << number) - 1L;
            this.mData = (mData & ~number2) << 1 | mData & number2;
            if (flag) {
                this.set(number);
            } else {
                this.clear(number);
            }

            if (flag2 || this.mNext != null) {
                this.ensureNext();
                this.mNext.insert(0, flag2);
            }
        }
    }

    public boolean remove(int number) {
        if (number >= 64) {
            this.ensureNext();
            return this.mNext.remove(number - 64);
        } else {
            long number2 = 1L << number;
            long mData = this.mData;
            boolean flag = (mData & number2) != 0L;

            mData &= ~number2;
            this.mData = mData;
            this.mData = mData & --number2 | Long.rotateRight(~number2 & mData, 1);
            ChildHelper$Bucket mNext = this.mNext;
            if (mNext != null) {
                if (mNext.get(0)) {
                    this.set(63);
                }

                this.mNext.remove(0);
            }

            return flag;
        }
    }

    public void reset() {
        this.mData = 0L;
        ChildHelper$Bucket mNext = this.mNext;
        if (mNext != null) {
            mNext.reset();
        }
    }

    public void set(int number) {
        if (number >= 64) {
            this.ensureNext();
            this.mNext.set(number - 64);
        } else {
            this.mData |= 1L << number;
        }
    }

    public String toString() {
        String text;
        if (this.mNext == null) {
            text = Long.toBinaryString(this.mData);
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append(this.mNext.toString());
            builder.append("xx");
            builder.append(Long.toBinaryString(this.mData));
            text = builder.toString();
        }

        return text;
    }
}
