package D5;

/** Comparisons.kt */
public final class e$b implements java.util.Comparator {
    public e$b() {}

    public final int compare(Object object, Object object2) {
        l4.e item = (l4.e) object;
        String text = item.a();
        java.io.File file = new java.io.File(text);
        long value = file.lastModified();
        Long item2 = Long.valueOf(value);
        l4.e item3 = (l4.e) object2;
        String text2 = item3.a();
        java.io.File file2 = new java.io.File(text2);
        long value2 = file2.lastModified();
        Long item4 = Long.valueOf(value2);
        return i7.a.d((Comparable) item2, (Comparable) item4);
    }
}
