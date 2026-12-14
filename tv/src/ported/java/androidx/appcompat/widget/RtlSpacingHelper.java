package androidx.appcompat.widget;

/** RtlSpacingHelper.java */
class RtlSpacingHelper {
    public static final int UNDEFINED = -2147483648;
    private int mEnd;
    private int mExplicitLeft;
    private int mExplicitRight;
    private boolean mIsRelative;
    private boolean mIsRtl;
    private int mLeft;
    private int mRight;
    private int mStart;

    public RtlSpacingHelper() {
        this.mLeft = 0;
        this.mRight = 0;
        this.mStart = -2147483648;
        this.mEnd = -2147483648;
        this.mExplicitLeft = 0;
        this.mExplicitRight = 0;
        this.mIsRtl = false;
        this.mIsRelative = false;
    }

    public int getEnd() {
        boolean flag = this.mIsRtl;
        if (!flag) {
            return this.mRight;
        }
        int value = this.mLeft;
        return value;
    }

    public int getLeft() {
        return this.mLeft;
    }

    public int getRight() {
        return this.mRight;
    }

    public int getStart() {
        boolean flag = this.mIsRtl;
        if (!flag) {
            return this.mLeft;
        }
        int value = this.mRight;
        return value;
    }

    public void setAbsolute(int value, int value2) {
        this.mIsRelative = false;
        if (value == -2147483648) {
            if (value2 == -2147483648) {
                return;
            }
            this.mExplicitRight = value2;
            this.mRight = value2;
            return;
        }
        this.mExplicitLeft = value;
        this.mLeft = value;
        if (value2 == -2147483648) {
            return;
        }
        this.mExplicitRight = value2;
        this.mRight = value2;
    }

    public void setDirection(boolean flag) {
        boolean flag2 = this.mIsRtl;
        if (flag != flag2) {
            this.mIsRtl = flag;
            boolean flag3 = this.mIsRelative;
            if (!flag3) {
                int value = this.mExplicitLeft;
                this.mLeft = value;
                int value2 = this.mExplicitRight;
                this.mRight = value2;
                return;
            }
            if (!flag) {
                int value3 = this.mStart;
                if (value3 == -2147483648) {
                    int value4 = this.mExplicitLeft;
                    this.mLeft = value4;
                    int value5 = this.mEnd;
                    if (value5 == -2147483648) {
                        int value6 = this.mExplicitRight;
                        this.mRight = value6;
                        return;
                    }
                    this.mRight = value5;
                    return;
                }
                this.mLeft = value3;
                int value7 = this.mEnd;
                if (value7 == -2147483648) {
                    int value8 = this.mExplicitRight;
                    this.mRight = value8;
                    return;
                }
                this.mRight = value7;
                return;
            }
            int value9 = this.mEnd;
            if (value9 == -2147483648) {
                int value10 = this.mExplicitLeft;
                this.mLeft = value10;
                int value11 = this.mStart;
                if (value11 == -2147483648) {
                    int value12 = this.mExplicitRight;
                    this.mRight = value12;
                    return;
                }
                this.mRight = value11;
                return;
            }
            this.mLeft = value9;
            int value13 = this.mStart;
            if (value13 == -2147483648) {
                int value14 = this.mExplicitRight;
                this.mRight = value14;
                return;
            }
            this.mRight = value13;
            return;
        }
    }

    public void setRelative(int value, int value2) {
        this.mStart = value;
        this.mEnd = value2;
        this.mIsRelative = true;
        boolean flag = this.mIsRtl;
        if (!flag) {
            if (value == -2147483648) {
                if (value2 == -2147483648) {
                    return;
                }
                this.mRight = value2;
                return;
            }
            this.mLeft = value;
            if (value2 == -2147483648) {
                return;
            }
            this.mRight = value2;
            return;
        }
        if (value2 == -2147483648) {
            if (value == -2147483648) {
                return;
            }
            this.mRight = value;
            return;
        }
        this.mLeft = value2;
        if (value == -2147483648) {
            return;
        }
        this.mRight = value;
    }
}
