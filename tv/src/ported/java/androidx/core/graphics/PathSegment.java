package androidx.core.graphics;

/** PathSegment.java */
public final class PathSegment {
    private final android.graphics.PointF mEnd;
    private final float mEndFraction;
    private final android.graphics.PointF mStart;
    private final float mStartFraction;

    public PathSegment(android.graphics.PointF pointF, float value, android.graphics.PointF pointF2, float value2) {
        Object object = androidx.core.util.Preconditions.checkNotNull((Object) pointF, (Object) "start == null");
        android.graphics.PointF pointF3 = (android.graphics.PointF) object;
        this.mStart = pointF3;
        this.mStartFraction = value;
        Object object2 = androidx.core.util.Preconditions.checkNotNull((Object) pointF2, (Object) "end == null");
        android.graphics.PointF pointF4 = (android.graphics.PointF) object2;
        this.mEnd = pointF4;
        this.mEndFraction = value2;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.core.graphics.PathSegment;
            if (flag) {
                androidx.core.graphics.PathSegment pathSegment = (androidx.core.graphics.PathSegment) object;
                float value = this.mStartFraction;
                float value2 = pathSegment.mStartFraction;
                int value3 = Float.compare(value, value2);
                if (value3 != 0) {
                    return false;
                }
                float value4 = this.mEndFraction;
                float value5 = pathSegment.mEndFraction;
                int value6 = Float.compare(value4, value5);
                if (value6 != 0) {
                    return false;
                }
                android.graphics.PointF pointF = this.mStart;
                android.graphics.PointF pointF2 = pathSegment.mStart;
                boolean flag2 = pointF.equals((Object) pointF2);
                if (!flag2) {
                    return false;
                }
                android.graphics.PointF pointF3 = this.mEnd;
                android.graphics.PointF pointF4 = pathSegment.mEnd;
                boolean flag3 = pointF3.equals((Object) pointF4);
                if (!flag3) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public android.graphics.PointF getEnd() {
        return this.mEnd;
    }

    public float getEndFraction() {
        return this.mEndFraction;
    }

    public android.graphics.PointF getStart() {
        return this.mStart;
    }

    public float getStartFraction() {
        return this.mStartFraction;
    }

    public int hashCode() {
        android.graphics.PointF pointF = this.mStart;
        int value = pointF.hashCode();
        int value2 = (value * 31);
        float value3 = this.mStartFraction;
        int value4 = (value3 == 0.0f ? 0 : value3 > 0.0f ? 1 : -1);
        if (value4 == 0) {
            int value5 = (value2 + 0);
            int value6 = (value5 * 31);
            android.graphics.PointF pointF2 = this.mEnd;
            int value7 = pointF2.hashCode();
            int value8 = (value6 + value7);
            int value9 = (value8 * 31);
            float value10 = this.mEndFraction;
            int value11 = (value10 == 0.0f ? 0 : value10 > 0.0f ? 1 : -1);
            if (value11 == 0) {
                return (value9 + 0);
            }
            int value12 = Float.floatToIntBits(value10);
            return (value9 + value12);
        }
        int value13 = Float.floatToIntBits(value3);
        int value14 = (value2 + value13);
        int value15 = (value14 * 31);
        android.graphics.PointF pointF3 = this.mEnd;
        int value16 = pointF3.hashCode();
        int value17 = (value15 + value16);
        int value18 = (value17 * 31);
        float value19 = this.mEndFraction;
        int value20 = (value19 == 0.0f ? 0 : value19 > 0.0f ? 1 : -1);
        if (value20 == 0) {
            return (value18 + 0);
        }
        int value21 = Float.floatToIntBits(value19);
        return (value18 + value21);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PathSegment{start=");
        android.graphics.PointF pointF = this.mStart;
        stringBuilder.append((Object) pointF);
        stringBuilder.append(", startFraction=");
        float value = this.mStartFraction;
        stringBuilder.append(value);
        stringBuilder.append(", end=");
        android.graphics.PointF pointF2 = this.mEnd;
        stringBuilder.append((Object) pointF2);
        stringBuilder.append(", endFraction=");
        float value2 = this.mEndFraction;
        stringBuilder.append(value2);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
