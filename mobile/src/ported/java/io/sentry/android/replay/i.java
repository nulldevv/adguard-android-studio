package io.sentry.android.replay;

/** ReplayCache.kt */
public final class i {
    public final java.io.File a;
    public final long b;
    public final String c;

    public i(java.io.File screenshot, long value, String text) {
        kotlin.jvm.internal.p.g((Object) screenshot, "screenshot");
        this.a = screenshot;
        this.b = value;
        this.c = text;
    }

    public final String a() {
        return this.c;
    }

    public final java.io.File b() {
        return this.a;
    }

    public final long c() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof io.sentry.android.replay.i;
            if (flag) {
                io.sentry.android.replay.i item = (io.sentry.android.replay.i) object;
                java.io.File file = this.a;
                java.io.File file2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) file, (Object) file2);
                if (flag2) {
                    long value = this.b;
                    long value2 = item.b;
                    int value3 = Long.compare(value, value2);
                    if (value3 == 0) {
                        String text = this.c;
                        String text2 = item.c;
                        boolean flag3 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                        if (flag3) {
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
        long value3 = this.b;
        int value4 = Long.hashCode(value3);
        int value5 = (value2 + value4);
        int value6 = (value5 * 31);
        String text = this.c;
        if (text != null) {
            int value7 = text.hashCode();
            return (value6 + value7);
        }
        return (value6 + 0);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ReplayFrame(screenshot=");
        java.io.File file = this.a;
        stringBuilder.append((Object) file);
        stringBuilder.append(", timestamp=");
        long value = this.b;
        stringBuilder.append(value);
        stringBuilder.append(", screen=");
        String text = this.c;
        stringBuilder.append(text);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
