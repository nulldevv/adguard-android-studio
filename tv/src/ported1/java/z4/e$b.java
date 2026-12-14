package z4;

/** Comparisons.kt */
public final class e$b implements java.util.Comparator {
    public e$b() {}

    public final int compare(Object object, Object object2) {
        o3.c item = (o3.c) object;
        String text = item.a();
        java.io.File file = new java.io.File(text);
        long value = file.lastModified();
        Long item2 = Long.valueOf(value);
        o3.c item3 = (o3.c) object2;
        String text2 = item3.a();
        java.io.File file2 = new java.io.File(text2);
        long value2 = file2.lastModified();
        Long item4 = Long.valueOf(value2);
        return q6.a.d((Comparable) item2, (Comparable) item4);
    }
}
