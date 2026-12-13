package kotlinx.datetime.internal.format.parser;

import kotlinx.datetime.internal.util4;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.parser.NumberConsumerKt, reason: use source file name */
/* JADX INFO: compiled from: NumberConsumer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0002\u001a#\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\u0006\u001a;\u0010\u0007\u001a\u0004\u0018\u00010\b\"\u0004\b\u0000\u0010\t\"\u0004\b\u0001\u0010\n*\u000e\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u0002H\n0\u000b2\u0006\u0010\f\u001a\u0002H\t2\u0006\u0010\r\u001a\u0002H\nH\u0002¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"parseAsciiInt", "", "", "start", "end", "parseAsciiIntOrNull", "(Ljava/lang/CharSequence;II)Ljava/lang/Integer;", "setWithoutReassigning", "Lkotlinx/datetime/internal/format/parser/NumberConsumptionError;", "Object", "Type", "Lkotlinx/datetime/internal/format/parser/AssignableField;", "receiver", "value", "(Lkotlinx/datetime/internal/format/parser/AssignableField;Ljava/lang/Object;Ljava/lang/Object;)Lkotlinx/datetime/internal/format/parser/NumberConsumptionError;", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class NumberConsumer4 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int parseAsciiInt(CharSequence charSequence, int i10, int i11) {
        int iAsciiDigitToInt = 0;
        while (i10 < i11) {
            iAsciiDigitToInt = (iAsciiDigitToInt * 10) + util4.asciiDigitToInt(charSequence.charAt(i10));
            i10++;
        }
        return iAsciiDigitToInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer parseAsciiIntOrNull(CharSequence charSequence, int i10, int i11) {
        int iAsciiDigitToInt = 0;
        while (i10 < i11) {
            iAsciiDigitToInt = (iAsciiDigitToInt * 10) + util4.asciiDigitToInt(charSequence.charAt(i10));
            if (iAsciiDigitToInt < 0) {
                return null;
            }
            i10++;
        }
        return Integer.valueOf(iAsciiDigitToInt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <Object, Type> NumberConsumer5 setWithoutReassigning(AssignableField<? super Object, Type> assignableField, Object object, Type type) {
        Type typeTrySetWithoutReassigning = assignableField.trySetWithoutReassigning(object, type);
        if (typeTrySetWithoutReassigning == null) {
            return null;
        }
        return new NumberConsumer5.Conflicting(typeTrySetWithoutReassigning);
    }
}
