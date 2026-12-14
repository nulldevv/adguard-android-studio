package c5;

/** StoryPosition.kt */
public final class p {
    public final int a;
    public final int b;
    public final int c;

    public p(int value, int value2, int value3) {
        this.a = value;
        this.b = value2;
        this.c = value3;
    }

    public final boolean a() {
        int value = this.a;
        int value2 = this.c;
        int value3 = (value2 - 1);
        if (value >= value3) {
            return false;
        }
        return true;
    }

    public final boolean b() {
        int value = this.a;
        if (value <= 0) {
            return false;
        }
        return true;
    }

    public final int c() {
        return this.a;
    }

    public final int d() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof c5.p;
            if (flag) {
                c5.p item = (c5.p) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    int value3 = this.b;
                    int value4 = item.b;
                    if (value3 == value4) {
                        int value5 = this.c;
                        int value6 = item.c;
                        if (value5 == value6) {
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
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        int value4 = this.b;
        int value5 = Integer.hashCode(value4);
        int value6 = (value3 + value5);
        int value7 = (value6 * 31);
        int value8 = this.c;
        int value9 = Integer.hashCode(value8);
        return (value7 + value9);
    }

    public String toString() {
        int value = this.a;
        int value2 = this.b;
        int value3 = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("StoryPosition(groupIndex=");
        stringBuilder.append(value);
        stringBuilder.append(", pageIndex=");
        stringBuilder.append(value2);
        stringBuilder.append(", groupCount=");
        stringBuilder.append(value3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
