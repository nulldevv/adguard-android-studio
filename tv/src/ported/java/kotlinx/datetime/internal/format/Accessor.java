package kotlinx.datetime.internal.format;

/** FieldSpec.kt */
public interface Accessor extends kotlinx.datetime.internal.format.parser.AssignableField {
    Object getter(Object object);

    Object getterNotNull(Object object);
}
