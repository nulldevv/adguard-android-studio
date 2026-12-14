package androidx.core.text.util;

/** FindAddress.java */
class FindAddress$ZipRange {
    int mException1;
    int mException2;
    int mHigh;
    int mLow;

    public FindAddress$ZipRange(int value, int value2, int value3, int value4) {
        this.mLow = value;
        this.mHigh = value2;
        this.mException1 = value3;
        this.mException2 = value4;
    }

    public boolean matches(String text) {
        String text2 = text.substring(0, 2);
        int value = Integer.parseInt(text2);
        int value2 = this.mLow;
        if (value2 > value) {
            int value3 = this.mException1;
            if (value == value3) {
                return true;
            }
            int value4 = this.mException2;
            if (value != value4) {
                return false;
            }
            return true;
        }
        int value5 = this.mHigh;
        if (value <= value5) {
            return true;
        }
        int value6 = this.mException1;
        if (value == value6) {
            return true;
        }
        int value7 = this.mException2;
        if (value != value7) {
            return false;
        }
        return true;
    }
}
