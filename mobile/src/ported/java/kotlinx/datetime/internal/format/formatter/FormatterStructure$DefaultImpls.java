package kotlinx.datetime.internal.format.formatter;

/** Formatter.kt */
public final class FormatterStructure$DefaultImpls {
    private FormatterStructure$DefaultImpls() {}

    public static void format$default(kotlinx.datetime.internal.format.formatter.FormatterStructure formatterStructure, Object object, Appendable appendable, boolean flag, int value, Object object2) {
        if (object2 != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: format");
            throw unsupportedOperationException;
        }
        int value2 = (value & 4);
        if (value2 == 0) {
            formatterStructure.format(object, appendable, flag);
            return;
        }
        formatterStructure.format(object, appendable, false);
    }
}
