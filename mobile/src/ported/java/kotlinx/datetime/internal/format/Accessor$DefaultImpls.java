package kotlinx.datetime.internal.format;

/** FieldSpec.kt */
public final class Accessor$DefaultImpls {
    private Accessor$DefaultImpls() {}

    public static Object getterNotNull(kotlinx.datetime.internal.format.Accessor accessor, Object object) {
        Object object2 = accessor.getter(object);
        if (object2 == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Field ");
            String text = ((kotlinx.datetime.internal.format.parser.AssignableField) accessor).getName();
            stringBuilder.append(text);
            stringBuilder.append(" is not set");
            String text2 = stringBuilder.toString();
            IllegalStateException illegalStateException = new IllegalStateException(text2);
            throw illegalStateException;
        }
        return object2;
    }
}
