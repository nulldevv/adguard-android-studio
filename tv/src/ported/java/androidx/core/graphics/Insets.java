package androidx.core.graphics;

/** Insets.java */
public final class Insets {
    public static final androidx.core.graphics.Insets NONE;
    public final int bottom;
    public final int left;
    public final int right;
    public final int top;

    static {
        androidx.core.graphics.Insets insets = new androidx.core.graphics.Insets(0, 0, 0, 0);
        NONE = insets;
    }

    private Insets(int value, int value2, int value3, int value4) {
        this.left = value;
        this.top = value2;
        this.right = value3;
        this.bottom = value4;
    }

    public static androidx.core.graphics.Insets add(androidx.core.graphics.Insets insets, androidx.core.graphics.Insets insets2) {
        int value = insets.left;
        int value2 = insets2.left;
        int value3 = (value + value2);
        int value4 = insets.top;
        int value5 = insets2.top;
        int value6 = (value4 + value5);
        int value7 = insets.right;
        int value8 = insets2.right;
        int value9 = (value7 + value8);
        int value10 = insets.bottom;
        int value11 = insets2.bottom;
        int value12 = (value10 + value11);
        return androidx.core.graphics.Insets.of(value3, value6, value9, value12);
    }

    public static androidx.core.graphics.Insets max(androidx.core.graphics.Insets insets, androidx.core.graphics.Insets insets2) {
        int value = insets.left;
        int value2 = insets2.left;
        int value3 = Math.max(value, value2);
        int value4 = insets.top;
        int value5 = insets2.top;
        int value6 = Math.max(value4, value5);
        int value7 = insets.right;
        int value8 = insets2.right;
        int value9 = Math.max(value7, value8);
        int value10 = insets.bottom;
        int value11 = insets2.bottom;
        int value12 = Math.max(value10, value11);
        return androidx.core.graphics.Insets.of(value3, value6, value9, value12);
    }

    public static androidx.core.graphics.Insets min(androidx.core.graphics.Insets insets, androidx.core.graphics.Insets insets2) {
        int value = insets.left;
        int value2 = insets2.left;
        int value3 = Math.min(value, value2);
        int value4 = insets.top;
        int value5 = insets2.top;
        int value6 = Math.min(value4, value5);
        int value7 = insets.right;
        int value8 = insets2.right;
        int value9 = Math.min(value7, value8);
        int value10 = insets.bottom;
        int value11 = insets2.bottom;
        int value12 = Math.min(value10, value11);
        return androidx.core.graphics.Insets.of(value3, value6, value9, value12);
    }

    public static androidx.core.graphics.Insets of(int value, int value2, int value3, int value4) {
        if (value != 0) {
            return new androidx.core.graphics.Insets(value, value2, value3, value4);
        }
        if (value2 != 0) {
            return new androidx.core.graphics.Insets(value, value2, value3, value4);
        }
        if (value3 != 0) {
            return new androidx.core.graphics.Insets(value, value2, value3, value4);
        }
        if (value4 != 0) {
            return new androidx.core.graphics.Insets(value, value2, value3, value4);
        }
        return androidx.core.graphics.Insets.NONE;
    }

    public static androidx.core.graphics.Insets of(android.graphics.Rect rect) {
        int value = rect.left;
        int value2 = rect.top;
        int value3 = rect.right;
        int value4 = rect.bottom;
        return androidx.core.graphics.Insets.of(value, value2, value3, value4);
    }

    public static androidx.core.graphics.Insets subtract(androidx.core.graphics.Insets insets, androidx.core.graphics.Insets insets2) {
        int value = insets.left;
        int value2 = insets2.left;
        int value3 = (value - value2);
        int value4 = insets.top;
        int value5 = insets2.top;
        int value6 = (value4 - value5);
        int value7 = insets.right;
        int value8 = insets2.right;
        int value9 = (value7 - value8);
        int value10 = insets.bottom;
        int value11 = insets2.bottom;
        int value12 = (value10 - value11);
        return androidx.core.graphics.Insets.of(value3, value6, value9, value12);
    }

    public static androidx.core.graphics.Insets toCompatInsets(android.graphics.Insets insets) {
        int value = androidx.appcompat.widget.j.a(insets);
        int value2 = androidx.appcompat.widget.k.a(insets);
        int value3 = androidx.appcompat.widget.l.a(insets);
        int value4 = androidx.appcompat.widget.m.a(insets);
        return androidx.core.graphics.Insets.of(value, value2, value3, value4);
    }

    public static androidx.core.graphics.Insets wrap(android.graphics.Insets insets) {
        return androidx.core.graphics.Insets.toCompatInsets(insets);
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object == null) {
                return false;
            }
            Class type = object.getClass();
            Class type2 = androidx.core.graphics.Insets.class;
            if (type2 == type) {
                androidx.core.graphics.Insets insets = (androidx.core.graphics.Insets) object;
                int value = this.bottom;
                int value2 = insets.bottom;
                if (value == value2) {
                    int value3 = this.left;
                    int value4 = insets.left;
                    if (value3 == value4) {
                        int value5 = this.right;
                        int value6 = insets.right;
                        if (value5 == value6) {
                            int value7 = this.top;
                            int value8 = insets.top;
                            if (value7 == value8) {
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
        int value = this.left;
        int value2 = (value * 31);
        int value3 = this.top;
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        int value6 = this.right;
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        int value9 = this.bottom;
        return (value8 + value9);
    }

    public android.graphics.Insets toPlatformInsets() {
        int value = this.left;
        int value2 = this.top;
        int value3 = this.right;
        int value4 = this.bottom;
        return androidx.core.graphics.Insets$Api29Impl.of(value, value2, value3, value4);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Insets{left=");
        int value = this.left;
        stringBuilder.append(value);
        stringBuilder.append(", top=");
        int value2 = this.top;
        stringBuilder.append(value2);
        stringBuilder.append(", right=");
        int value3 = this.right;
        stringBuilder.append(value3);
        stringBuilder.append(", bottom=");
        int value4 = this.bottom;
        stringBuilder.append(value4);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
