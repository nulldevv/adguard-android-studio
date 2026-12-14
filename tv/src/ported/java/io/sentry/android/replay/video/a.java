package io.sentry.android.replay.video;

/** SimpleVideoEncoder.kt */
public final class a {
    public final java.io.File a;
    public int b;
    public int c;
    public final int d;
    public final int e;
    public final String f;

    public a(java.io.File file, int value, int value2, int value3, int value4, String mimeType) {
        kotlin.jvm.internal.p.f((Object) file, "file");
        kotlin.jvm.internal.p.f((Object) mimeType, "mimeType");
        this.a = file;
        this.b = value;
        this.c = value2;
        this.d = value3;
        this.e = value4;
        this.f = mimeType;
    }

    public a(java.io.File file, int value, int value2, int value3, int value4, String text, int value5, kotlin.jvm.internal.h item) {
        this(file, value, value2, value3, value4, ((value5 & 32) != 0 ? "video/avc" : text));
    }

    public final int a() {
        return this.e;
    }

    public final java.io.File b() {
        return this.a;
    }

    public final int c() {
        return this.d;
    }

    public final String d() {
        return this.f;
    }

    public final int e() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof io.sentry.android.replay.video.a;
            if (flag) {
                io.sentry.android.replay.video.a item = (io.sentry.android.replay.video.a) object;
                java.io.File file = this.a;
                java.io.File file2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) file, (Object) file2);
                if (flag2) {
                    int value = this.b;
                    int value2 = item.b;
                    if (value == value2) {
                        int value3 = this.c;
                        int value4 = item.c;
                        if (value3 == value4) {
                            int value5 = this.d;
                            int value6 = item.d;
                            if (value5 == value6) {
                                int value7 = this.e;
                                int value8 = item.e;
                                if (value7 == value8) {
                                    String text = this.f;
                                    String text2 = item.f;
                                    boolean flag3 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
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
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int f() {
        return this.b;
    }

    public int hashCode() {
        java.io.File file = this.a;
        int value = file.hashCode();
        int value2 = (value * 31);
        int value3 = this.b;
        int value4 = Integer.hashCode(value3);
        int value5 = (value2 + value4);
        int value6 = (value5 * 31);
        int value7 = this.c;
        int value8 = Integer.hashCode(value7);
        int value9 = (value6 + value8);
        int value10 = (value9 * 31);
        int value11 = this.d;
        int value12 = Integer.hashCode(value11);
        int value13 = (value10 + value12);
        int value14 = (value13 * 31);
        int value15 = this.e;
        int value16 = Integer.hashCode(value15);
        int value17 = (value14 + value16);
        int value18 = (value17 * 31);
        String text = this.f;
        int value19 = text.hashCode();
        return (value18 + value19);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MuxerConfig(file=");
        java.io.File file = this.a;
        stringBuilder.append((Object) file);
        stringBuilder.append(", recordingWidth=");
        int value = this.b;
        stringBuilder.append(value);
        stringBuilder.append(", recordingHeight=");
        int value2 = this.c;
        stringBuilder.append(value2);
        stringBuilder.append(", frameRate=");
        int value3 = this.d;
        stringBuilder.append(value3);
        stringBuilder.append(", bitRate=");
        int value4 = this.e;
        stringBuilder.append(value4);
        stringBuilder.append(", mimeType=");
        String text = this.f;
        stringBuilder.append(text);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
