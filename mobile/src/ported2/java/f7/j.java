package f7;

/** ArraysJVM.kt */
public class j {
    public j() {}

    public static final Object[] a(Object[] reference, int value) {
        kotlin.jvm.internal.p.g((Object) reference, "reference");
        Class type = reference.getClass();
        Class type2 = type.getComponentType();
        Object object = java.lang.reflect.Array.newInstance(type2, value);
        kotlin.jvm.internal.p.e(object, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
        return (Object[]) object;
    }

    public static int b(Object[] array) {
        return java.util.Arrays.deepHashCode(array);
    }

    public static final void c(int value, int value2) {
        if (value > value2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("toIndex (");
            stringBuilder.append(value);
            stringBuilder.append(") is greater than size (");
            stringBuilder.append(value2);
            stringBuilder.append(").");
            String text = stringBuilder.toString();
            IndexOutOfBoundsException indexOutOfBoundsException = new IndexOutOfBoundsException(text);
            throw indexOutOfBoundsException;
        }
    }
}
