package j6;

/** SerializationRegistry.java */
public class r$c {
    public final Class a;
    public final r6.a b;

    public r$c(Class type, r6.a item) {
        this.a = type;
        this.b = item;
    }

    public r$c(Class type, r6.a item, j6.r$a item2) {
        this(type, item);
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof j6.r$c;
        if (flag) {
            j6.r$c item = (j6.r$c) object;
            Class type = item.a;
            Class type2 = this.a;
            boolean flag2 = type.equals((Object) type2);
            if (!flag2) {
                return false;
            }
            r6.a item2 = item.b;
            r6.a item3 = this.b;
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
        r6.a item = this.b;
        Object[] array = new Object[] {type, item};
        return java.util.Objects.hash(array);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = this.a;
        String text = type.getSimpleName();
        stringBuilder.append(text);
        stringBuilder.append(", object identifier: ");
        r6.a item = this.b;
        stringBuilder.append((Object) item);
        return stringBuilder.toString();
    }
}
