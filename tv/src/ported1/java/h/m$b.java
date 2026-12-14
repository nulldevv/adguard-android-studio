package h;

/** Comparisons.kt */
public final class m$b implements java.util.Comparator {
    public m$b() {}

    public final int compare(Object object, Object object2) {
        String text = (String) object2;
        java.io.File file = new java.io.File(text);
        long value = file.lastModified();
        Long item = Long.valueOf(value);
        String text2 = (String) object;
        java.io.File file2 = new java.io.File(text2);
        long value2 = file2.lastModified();
        Long item2 = Long.valueOf(value2);
        return q6.a.d((Comparable) item, (Comparable) item2);
    }
}
