package K2;

/** Comparisons.kt */
public final class d$b implements java.util.Comparator {
    public final String e;

    public d$b(String text) {
        this.e = text;
    }

    public final int compare(Object object, Object object2) {
        String text = (String) object2;
        String text2 = N8.o.W0(text, ".", text);
        String text3 = this.e;
        boolean flag = N8.o.x(text2, text3, true);
        Boolean item = Boolean.valueOf(flag);
        String text4 = (String) object;
        String text5 = N8.o.W0(text4, ".", text4);
        String text6 = this.e;
        boolean flag2 = N8.o.x(text5, text6, true);
        Boolean item2 = Boolean.valueOf(flag2);
        return i7.a.d((Comparable) item, (Comparable) item2);
    }
}
