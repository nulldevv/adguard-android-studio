package io.sentry.android.replay;

/** ReplayCache.kt */
public final class b {
    public final java.io.File a;
    public final int b;
    public final long c;

    static {

    }

    public b(java.io.File video, int value, long value2) {
        kotlin.jvm.internal.p.g((Object) video, "video");
        this.a = video;
        this.b = value;
        this.c = value2;
    }

    public final java.io.File a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public final long c() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof io.sentry.android.replay.b;
            if (flag) {
                io.sentry.android.replay.b item = (io.sentry.android.replay.b) object;
                java.io.File file = this.a;
                java.io.File file2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) file, (Object) file2);
                if (flag2) {
                    int value = this.b;
                    int value2 = item.b;
                    if (value == value2) {
                        long value3 = this.c;
                        long value4 = item.c;
                        int value5 = Long.compare(value3, value4);
                        if (value5 == 0) {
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
        return true;
    }

    public int hashCode() {
        java.io.File file = this.a;
        int value = file.hashCode();
        int value2 = (value * 31);
        int value3 = this.b;
        int value4 = Integer.hashCode(value3);
        int value5 = (value2 + value4);
        int value6 = (value5 * 31);
        long value7 = this.c;
        int value8 = Long.hashCode(value7);
        return (value6 + value8);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GeneratedVideo(video=");
        java.io.File file = this.a;
        stringBuilder.append((Object) file);
        stringBuilder.append(", frameCount=");
        int value = this.b;
        stringBuilder.append(value);
        stringBuilder.append(", duration=");
        long value2 = this.c;
        stringBuilder.append(value2);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
