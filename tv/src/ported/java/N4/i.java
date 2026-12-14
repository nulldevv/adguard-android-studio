package N4;

/** MutablePair.java */
public class i {
    public Object a;
    public Object b;

    public i() {}

    public static boolean a(Object object, Object object2) {
        if (object == object2) {
            return true;
        }
        if (object == null) {
            return false;
        }
        boolean flag = object.equals(object2);
        if (!flag) {
            return false;
        }
        return true;
    }

    public void b(Object object, Object object2) {
        this.a = object;
        this.b = object2;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof androidx.core.util.Pair;
        if (flag) {
            androidx.core.util.Pair pair = (androidx.core.util.Pair) object;
            Object object2 = pair.first;
            Object object3 = this.a;
            boolean flag2 = N4.i.a(object2, object3);
            if (!flag2) {
                return false;
            }
            Object object4 = pair.second;
            Object object5 = this.b;
            boolean flag3 = N4.i.a(object4, object5);
            if (!flag3) {
                return false;
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        Object object = this.a;
        if (object != null) {
            int value = object.hashCode();
            Object object2 = this.b;
            if (object2 != null) {
                int value2 = object2.hashCode();
                return (value ^ value2);
            }
            return (value ^ 0);
        }
        Object object3 = this.b;
        if (object3 != null) {
            int value3 = object3.hashCode();
            return (0 ^ value3);
        }
        return (0 ^ 0);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Pair{");
        Object object = this.a;
        stringBuilder.append(object);
        stringBuilder.append(" ");
        Object object2 = this.b;
        stringBuilder.append(object2);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}
