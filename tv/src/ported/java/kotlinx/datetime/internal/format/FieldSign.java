package kotlinx.datetime.internal.format;

/** FieldSpec.kt */
public interface FieldSign {
    kotlinx.datetime.internal.format.Accessor isNegative();

    boolean isZero(Object object);
}
