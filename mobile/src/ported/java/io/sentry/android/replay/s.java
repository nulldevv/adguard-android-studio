package io.sentry.android.replay;

/** ScreenshotRecorder.kt */
public final class s {
    public static final io.sentry.android.replay.s$a g;
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final int e;
    public final int f;

    static {
        io.sentry.android.replay.s$a item = new io.sentry.android.replay.s$a((kotlin.jvm.internal.h) null);
        g = item;
    }

    public s(int value, int value2, float value3, float value4, int value5, int value6) {
        this.a = value;
        this.b = value2;
        this.c = value3;
        this.d = value4;
        this.e = value5;
        this.f = value6;
    }

    public final int a() {
        return this.f;
    }

    public final int b() {
        return this.e;
    }

    public final int c() {
        return this.b;
    }

    public final int d() {
        return this.a;
    }

    public final float e() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof io.sentry.android.replay.s;
            if (flag) {
                io.sentry.android.replay.s item = (io.sentry.android.replay.s) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    int value3 = this.b;
                    int value4 = item.b;
                    if (value3 == value4) {
                        float value5 = this.c;
                        float value6 = item.c;
                        int value7 = Float.compare(value5, value6);
                        if (value7 == 0) {
                            float value8 = this.d;
                            float value9 = item.d;
                            int value10 = Float.compare(value8, value9);
                            if (value10 == 0) {
                                int value11 = this.e;
                                int value12 = item.e;
                                if (value11 == value12) {
                                    int value13 = this.f;
                                    int value14 = item.f;
                                    if (value13 == value14) {
                                        return true;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final float f() {
        return this.d;
    }

    public int hashCode() {
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        int value4 = this.b;
        int value5 = Integer.hashCode(value4);
        int value6 = (value3 + value5);
        int value7 = (value6 * 31);
        float value8 = this.c;
        int value9 = Float.hashCode(value8);
        int value10 = (value7 + value9);
        int value11 = (value10 * 31);
        float value12 = this.d;
        int value13 = Float.hashCode(value12);
        int value14 = (value11 + value13);
        int value15 = (value14 * 31);
        int value16 = this.e;
        int value17 = Integer.hashCode(value16);
        int value18 = (value15 + value17);
        int value19 = (value18 * 31);
        int value20 = this.f;
        int value21 = Integer.hashCode(value20);
        return (value19 + value21);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ScreenshotRecorderConfig(recordingWidth=");
        int value = this.a;
        stringBuilder.append(value);
        stringBuilder.append(", recordingHeight=");
        int value2 = this.b;
        stringBuilder.append(value2);
        stringBuilder.append(", scaleFactorX=");
        float value3 = this.c;
        stringBuilder.append(value3);
        stringBuilder.append(", scaleFactorY=");
        float value4 = this.d;
        stringBuilder.append(value4);
        stringBuilder.append(", frameRate=");
        int value5 = this.e;
        stringBuilder.append(value5);
        stringBuilder.append(", bitRate=");
        int value6 = this.f;
        stringBuilder.append(value6);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
