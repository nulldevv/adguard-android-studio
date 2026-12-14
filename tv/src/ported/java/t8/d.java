package t8;

/** MarkerIgnoringBase.java */
public abstract class d extends t8.i implements r8.c {
    public d() {
        super();
    }

    public String getName() {
        return super.getName();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = this.getClass();
        String text = type.getName();
        stringBuilder.append(text);
        stringBuilder.append("(");
        String text2 = this.getName();
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
