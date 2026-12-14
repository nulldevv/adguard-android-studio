package androidx.room;

/** AmbiguousColumnResolver.kt */
final class AmbiguousColumnResolver$ResultColumn {
    private final int index;
    private final String name;

    public AmbiguousColumnResolver$ResultColumn(String name, int value) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        this.name = name;
        this.index = value;
    }

    public static androidx.room.AmbiguousColumnResolver$ResultColumn copy$default(androidx.room.AmbiguousColumnResolver$ResultColumn resultColumn, String text, int value, int value2, Object object) {
        int value3 = (value2 & 1);
        if (value3 == 0) {
            int value4 = (value2 & 2);
            if (value4 == 0) {
                return resultColumn.copy(text, value);
            }
            int value5 = resultColumn.index;
            return resultColumn.copy(text, value5);
        }
        String text2 = resultColumn.name;
        int value6 = (value2 & 2);
        if (value6 == 0) {
            return resultColumn.copy(text2, value);
        }
        int value7 = resultColumn.index;
        return resultColumn.copy(text2, value7);
    }

    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.index;
    }

    public final androidx.room.AmbiguousColumnResolver$ResultColumn copy(String name, int value) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        return new androidx.room.AmbiguousColumnResolver$ResultColumn(name, value);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.room.AmbiguousColumnResolver$ResultColumn;
            if (flag) {
                androidx.room.AmbiguousColumnResolver$ResultColumn resultColumn = (androidx.room.AmbiguousColumnResolver$ResultColumn) object;
                String text = this.name;
                String text2 = resultColumn.name;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                if (flag2) {
                    int value = this.index;
                    int value2 = resultColumn.index;
                    if (value == value2) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        String text = this.name;
        int value = text.hashCode();
        int value2 = (value * 31);
        int value3 = this.index;
        int value4 = Integer.hashCode(value3);
        return (value2 + value4);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ResultColumn(name=");
        String text = this.name;
        stringBuilder.append(text);
        stringBuilder.append(", index=");
        int value = this.index;
        stringBuilder.append(value);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
