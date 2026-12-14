package j6;

/** SerializationRegistry.java */
public class r$d {
    public final Class a;
    public final Class b;

    public r$d(Class type, Class type2) {
        this.a = type;
        this.b = type2;
    }

    public r$d(Class type, Class type2, j6.r$a item) {
        this(type, type2);
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof j6.r$d;
        if (flag) {
            j6.r$d item = (j6.r$d) object;
            Class type = item.a;
            Class type2 = this.a;
            boolean flag2 = type.equals((Object) type2);
            if (!flag2) {
                return false;
            }
            Class type3 = item.b;
            Class type4 = this.b;
            boolean flag3 = type3.equals((Object) type4);
            if (!flag3) {
                return false;
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        Class type = this.a;
        Class type2 = this.b;
        Object[] array = new Object[] {type, type2};
        return java.util.Objects.hash(array);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = this.a;
        String text = type.getSimpleName();
        stringBuilder.append(text);
        stringBuilder.append(" with serialization type: ");
        Class type2 = this.b;
        String text2 = type2.getSimpleName();
        stringBuilder.append(text2);
        return stringBuilder.toString();
    }
}
