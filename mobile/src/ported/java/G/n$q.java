package G;

/** FilteringLogManager.kt */
public final class n$q extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.util.SparseArray e;

    public n$q(android.util.SparseArray sparseArray) {
        super(1);
        this.e = sparseArray;
    }

    public final String a(int value) {
        android.util.SparseArray sparseArray = this.e;
        Object object = sparseArray.get(value);
        return (String) object;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        String text = this.a(value);
        return text;
    }
}
