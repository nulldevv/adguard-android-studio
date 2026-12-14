package N5;

/** Prop.java */
public class o {
    public final String a;

    public o(String text) {
        this.a = text;
    }

    public static N5.o b(String text) {
        return new N5.o(text);
    }

    public Object a(N5.q item) {
        return item.a(this);
    }

    public Object c(N5.q item) {
        Object object = this.a(item);
        if (object == null) {
            String text = this.a;
            NullPointerException nullPointerException = new NullPointerException(text);
            throw nullPointerException;
        }
        return object;
    }

    public void d(N5.q item, Object object) {
        item.b(this, object);
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object == null) {
                return false;
            }
            Class type = this.getClass();
            Class type2 = object.getClass();
            if (type == type2) {
                N5.o item = (N5.o) object;
                String text = this.a;
                String text2 = item.a;
                return text.equals((Object) text2);
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String text = this.a;
        return text.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Prop{name=\'");
        String text = this.a;
        stringBuilder.append(text);
        stringBuilder.append((char) 39);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
