package kotlinx.datetime.internal.format;

import e7.E;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;

/** FormatStructure.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0006\b\u0000\u0010\u0000 \u00002\u0006\u0010\u0001\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"},
    d2 = {"T", "value", "", "isNegative", "Le7/E;", "invoke", "(Ljava/lang/Object;Z)V", "<anonymous>"},
    k = 3,
    mv = {1, 9, 0}
)
final class SignedFormatStructure$parser$1 extends r implements Function2 {
    final SignedFormatStructure this$0;

    public SignedFormatStructure$parser$1(SignedFormatStructure this$0) {
        super(2);
        this.this$0 = this$0;
    }

    public Object invoke(Object value, Object value2) {
        this.invoke(value, ((Boolean)value2).booleanValue());
        return E.a;
    }

    public final void invoke(Object value, boolean flag) {
        for (Object elementOfvar5 : SignedFormatStructure.access$getFieldSigns$p(this.this$0)) {
            FieldSign fieldSign = (FieldSign) elementOfvar5;
            boolean flag2 = p.b(fieldSign.isNegative().getter(value), Boolean.TRUE);
            Accessor accessor = fieldSign.isNegative();
            flag2 = flag != flag2;

            accessor.trySetWithoutReassigning(value, flag2);
        }
    }
}
