package kotlinx.datetime.internal.format.formatter;

import java.io.IOException;
import java.util.List;
import kotlinx.datetime.internal.math;
import kotlinx.datetime.internal.math3;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure, reason: use source file name */
/* JADX INFO: compiled from: FormatterOperation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B9\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00028\u00002\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0018¨\u0006\u0019"}, m19802d2 = {"Lkotlinx/datetime/internal/format/formatter/DecimalFractionFormatterStructure;", "T", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "Lkotlin/Function1;", "Lkotlinx/datetime/internal/DecimalFraction;", "number", "", "minDigits", "maxDigits", "", "zerosToAdd", "<init>", "(Lkotlin/jvm/functions/Function1;IILjava/util/List;)V", "obj", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "builder", "", "minusNotRequired", "Lm6/E;", "format", "(Ljava/lang/Object;Ljava/lang/Appendable;Z)V", "Lkotlin/jvm/functions/Function1;", "I", "Ljava/util/List;", "kotlinx-datetime"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FormatterOperation2<T> implements Formatter3<T> {
    private final int maxDigits;
    private final int minDigits;
    private final Function1<T, math> number;
    private final List<Integer> zerosToAdd;

    /* JADX WARN: Multi-variable type inference failed */
    public FormatterOperation2(Function1<? super T, math> number, int i9, int i10, List<Integer> zerosToAdd) {
        Intrinsics.m19859f(number, "number");
        Intrinsics.m19859f(zerosToAdd, "zerosToAdd");
        this.number = number;
        this.minDigits = i9;
        this.maxDigits = i10;
        this.zerosToAdd = zerosToAdd;
        if (1 > i9 || i9 >= 10) {
            throw new IllegalArgumentException(("The minimum number of digits (" + i9 + ") is not in range 1..9").toString());
        }
        if (i9 > i10 || i10 >= 10) {
            throw new IllegalArgumentException(("The maximum number of digits (" + i10 + ") is not in range " + i9 + "..9").toString());
        }
    }

    @Override // kotlinx.datetime.internal.format.formatter.Formatter3
    public void format(T obj, Appendable builder, boolean minusNotRequired) throws IOException {
        Intrinsics.m19859f(builder, "builder");
        int iFractionalPartWithNDigits = this.number.invoke(obj).fractionalPartWithNDigits(this.maxDigits);
        int i9 = 0;
        while (this.maxDigits > this.minDigits + i9) {
            int i10 = i9 + 1;
            if (iFractionalPartWithNDigits % math3.getPOWERS_OF_TEN()[i10] != 0) {
                break;
            } else {
                i9 = i10;
            }
        }
        int iIntValue = this.zerosToAdd.get((this.maxDigits - i9) - 1).intValue();
        if (i9 >= iIntValue) {
            i9 -= iIntValue;
        }
        String strSubstring = String.valueOf((iFractionalPartWithNDigits / math3.getPOWERS_OF_TEN()[i9]) + math3.getPOWERS_OF_TEN()[this.maxDigits - i9]).substring(1);
        Intrinsics.m19858e(strSubstring, "substring(...)");
        builder.append(strSubstring);
    }
}
