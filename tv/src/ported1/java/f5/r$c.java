package f5;

/** SerializationRegistry.java */
public class r$c {
    public final Class a;
    public final n5.a b;

    public r$c(Class type, n5.a item) {
        this.a = type;
        this.b = item;
    }

    public r$c(Class type, n5.a item, f5.r$a item2) {
        this(type, item);
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof f5.r$c;
        if (flag) {
            f5.r$c item = (f5.r$c) object;
            Class type = item.a;
            Class type2 = this.a;
            boolean flag2 = type.equals((Object) type2);
            if (!flag2) {
                return false;
            }
            n5.a item2 = item.b;
            n5.a item3 = this.b;
            boolean flag3 = item2.equals((Object) item3);
            if (!flag3) {
                return false;
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        Class type = this.a;
        n5.a item = this.b;
        Object[] array = new Object[] {type, item};
        return java.util.Objects.hash(array);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = this.a;
        String text = type.getSimpleName();
        stringBuilder.append(text);
        stringBuilder.append(", object identifier: ");
        n5.a item = this.b;
        stringBuilder.append((Object) item);
        return stringBuilder.toString();
    }
}
