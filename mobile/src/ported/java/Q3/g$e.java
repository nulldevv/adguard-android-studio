package Q3;

/** HttpRequestBody.kt */
public final class g$e implements Q3.g {
    public final byte[] a;
    public final String b;

    public g$e(byte[] bytes, String text) {
        kotlin.jvm.internal.p.g((Object) bytes, "bytes");
        this.a = bytes;
        this.b = text;
    }

    public g$e(byte[] array, String text, int value, kotlin.jvm.internal.h item) {
        this(array, ((value & 2) != 0 ? null : text));
    }

    public final byte[] a() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof Q3.g$e;
        if (!flag) {
            return false;
        }
        Q3.g$e item = (Q3.g$e) object;
        String text = item.getContentType();
        String text2 = this.getContentType();
        boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
        if (!flag2) {
            return false;
        }
        byte[] array = item.a;
        byte[] array2 = this.a;
        boolean flag3 = java.util.Arrays.equals(array, array2);
        if (!flag3) {
            return false;
        }
        return true;
    }

    public String getContentType() {
        return this.b;
    }

    public int hashCode() {
        byte[] array = this.a;
        int value = java.util.Arrays.hashCode(array);
        int value2 = (value * 31);
        String text = this.getContentType();
        if (text == null) {
            return (value2 + 0);
        }
        int value3 = text.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        byte[] array = this.a;
        int length = array.length;
        String text = this.getContentType();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Raw(bytes=");
        stringBuilder.append(length);
        stringBuilder.append(" bytes, contentType=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
