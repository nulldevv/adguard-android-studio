package w8;

/** ErrorReporter.java */
public final class r$a implements w8.r {
    public r$a() {}

    public static void c(int value) {
        Object[] array = new Object[3];
        if (value == 1) {
            array[0] = "unresolvedSuperClasses";
            array[1] = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
            if (value == 2) {
                array[2] = "reportCannotInferVisibility";
                String text = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
                throw illegalArgumentException;
            }
            array[2] = "reportIncompleteHierarchy";
            String text2 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
            throw illegalArgumentException2;
        }
        array[0] = "descriptor";
        array[1] = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
        if (value == 2) {
            array[2] = "reportCannotInferVisibility";
            String text3 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
            IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException(text3);
            throw illegalArgumentException3;
        }
        array[2] = "reportIncompleteHierarchy";
        String text4 = String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", array);
        IllegalArgumentException illegalArgumentException4 = new IllegalArgumentException(text4);
        throw illegalArgumentException4;
    }

    public void a(J7.e item, java.util.List list) {
        if (item != null) {
            if (list != null) {
                return;
            }
            w8.r$a.c(1);
            return;
        }
        w8.r$a.c(0);
        if (list != null) {
            return;
        }
        w8.r$a.c(1);
    }

    public void b(J7.b item) {
        if (item != null) {
            return;
        }
        w8.r$a.c(2);
    }
}
