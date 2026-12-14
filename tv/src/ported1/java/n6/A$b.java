package n6;

/** _Collections.kt */
public final class A$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;

    public A$b(int value) {
        super(1);
        this.e = value;
    }

    public final Object a(int value) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Collection doesn\'t contain element at index ");
        int value2 = this.e;
        stringBuilder.append(value2);
        stringBuilder.append((char) 46);
        String text = stringBuilder.toString();
        IndexOutOfBoundsException indexOutOfBoundsException = new IndexOutOfBoundsException(text);
        throw indexOutOfBoundsException;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        return this.a(value);
    }
}
