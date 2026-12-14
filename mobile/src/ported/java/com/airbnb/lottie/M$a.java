package com.airbnb.lottie;

/** PerformanceTracker.java */
public class M$a implements java.util.Comparator {
    public final com.airbnb.lottie.M e;

    public M$a(com.airbnb.lottie.M item) {
        this.e = item;
    }

    public int a(androidx.core.util.Pair pair, androidx.core.util.Pair pair2) {
        Object object = pair.second;
        Float item = (Float) object;
        float value = item.floatValue();
        Object object2 = pair2.second;
        Float item2 = (Float) object2;
        float value2 = item2.floatValue();
        int value3 = (value2 == value ? 0 : value2 > value ? 1 : -1);
        if (value3 <= 0) {
            int value4 = (value == value2 ? 0 : value > value2 ? 1 : -1);
            if (value4 <= 0) {
                return 0;
            }
            return -1;
        }
        return 1;
    }

    public int compare(Object object, Object object2) {
        androidx.core.util.Pair pair = (androidx.core.util.Pair) object;
        androidx.core.util.Pair pair2 = (androidx.core.util.Pair) object2;
        return this.a(pair, pair2);
    }
}
