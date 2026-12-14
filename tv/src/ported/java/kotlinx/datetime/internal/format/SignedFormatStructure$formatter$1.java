package kotlinx.datetime.internal.format;

/** FormatStructure.kt */
final class SignedFormatStructure$formatter$1 extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    final kotlinx.datetime.internal.format.SignedFormatStructure this$0;

    public SignedFormatStructure$formatter$1(kotlinx.datetime.internal.format.SignedFormatStructure signedFormatStructure) {
        super(1, kotlin.jvm.internal.p$a.class, "checkIfAllNegative", "formatter$checkIfAllNegative(Lkotlinx/datetime/internal/format/SignedFormatStructure;Ljava/lang/Object;)Z", 0);
        this.this$0 = signedFormatStructure;
    }

    public final Boolean invokeTyped(Object object) {
        kotlinx.datetime.internal.format.SignedFormatStructure signedFormatStructure = this.this$0;
        boolean flag = kotlinx.datetime.internal.format.SignedFormatStructure.access$formatter$checkIfAllNegative(signedFormatStructure, object);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        Boolean item = this.invokeTyped(object);
        return item;
    }
}
