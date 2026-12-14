package kotlinx.datetime.internal.format;

/** FieldSpec.kt */
public interface FieldSpec {
    kotlinx.datetime.internal.format.Accessor getAccessor();

    Object getDefaultValue();

    String getName();

    kotlinx.datetime.internal.format.FieldSign getSign();
}
