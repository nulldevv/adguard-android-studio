package androidx.core.util;

/** Pair.java */
public class Pair {
    public final Object first;
    public final Object second;

    public Pair(Object object, Object object2) {
        this.first = object;
        this.second = object2;
    }

    public static androidx.core.util.Pair create(Object object, Object object2) {
        return new androidx.core.util.Pair(object, object2);
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof androidx.core.util.Pair;
        if (flag) {
            androidx.core.util.Pair pair = (androidx.core.util.Pair) object;
            Object object2 = pair.first;
            Object object3 = this.first;
            boolean flag2 = androidx.core.util.ObjectsCompat.equals(object2, object3);
            if (!flag2) {
                return false;
            }
            Object object4 = pair.second;
            Object object5 = this.second;
            boolean flag3 = androidx.core.util.ObjectsCompat.equals(object4, object5);
            if (!flag3) {
                return false;
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        Object object = this.first;
        if (object != null) {
            int value = object.hashCode();
            Object object2 = this.second;
            if (object2 != null) {
                int value2 = object2.hashCode();
                return (value ^ value2);
            }
            return (value ^ 0);
        }
        Object object3 = this.second;
        if (object3 != null) {
            int value3 = object3.hashCode();
            return (0 ^ value3);
        }
        return (0 ^ 0);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Pair{");
        Object object = this.first;
        stringBuilder.append(object);
        stringBuilder.append(" ");
        Object object2 = this.second;
        stringBuilder.append(object2);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}
