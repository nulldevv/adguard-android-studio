package r4;

/** ZipEntryInfo.kt */
public final class i {
    public final String a;
    public final boolean b;
    public final long c;
    public final long d;

    public i(String path, boolean flag, long value, long value2) {
        kotlin.jvm.internal.p.g((Object) path, "path");
        this.a = path;
        this.b = flag;
        this.c = value;
        this.d = value2;
    }

    public final String a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof r4.i;
            if (flag) {
                r4.i item = (r4.i) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    boolean flag3 = this.b;
                    boolean flag4 = item.b;
                    if (flag3 == flag4) {
                        long value = this.c;
                        long value2 = item.c;
                        int value3 = Long.compare(value, value2);
                        if (value3 == 0) {
                            long value4 = this.d;
                            long value5 = item.d;
                            int value6 = Long.compare(value4, value5);
                            if (value6 == 0) {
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
        return true;
    }

    public int hashCode() {
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        boolean flag = this.b;
        int value3 = Boolean.hashCode(flag);
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        long value6 = this.c;
        int value7 = Long.hashCode(value6);
        int value8 = (value5 + value7);
        int value9 = (value8 * 31);
        long value10 = this.d;
        int value11 = Long.hashCode(value10);
        return (value9 + value11);
    }

    public String toString() {
        String text = this.a;
        boolean flag = this.b;
        long value = this.c;
        long value2 = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ZipEntryInfo(path=");
        stringBuilder.append(text);
        stringBuilder.append(", isDirectory=");
        stringBuilder.append(flag);
        stringBuilder.append(", compressedSize=");
        stringBuilder.append(value);
        stringBuilder.append(", uncompressedSize=");
        stringBuilder.append(value2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
