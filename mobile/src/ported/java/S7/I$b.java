package S7;

/** SpecialGenericSignatures.kt */
public enum I$b {
    ONE_COLLECTION_PARAMETER("Ljava/util/Collection<+Ljava/lang/Object;>;", false),
    OBJECT_PARAMETER_NON_GENERIC(null, true),
    OBJECT_PARAMETER_GENERIC("Ljava/lang/Object;", true);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final boolean isObjectReplacedWithTypeParameter;
    private final String valueParametersSignature;

    I$b(String valueParametersSignature, boolean isObjectReplacedWithTypeParameter) {
        this.valueParametersSignature = valueParametersSignature;
        this.isObjectReplacedWithTypeParameter = isObjectReplacedWithTypeParameter;
    }
}
