package androidx.browser.trusted;

/** R8$$SyntheticClass */
public final class b implements java.util.Comparator {
    public b() {}

    public final int compare(Object object, Object object2) {
        byte[] array = (byte[]) object;
        byte[] array2 = (byte[]) object2;
        return androidx.browser.trusted.TokenContents.a(array, array2);
    }
}
