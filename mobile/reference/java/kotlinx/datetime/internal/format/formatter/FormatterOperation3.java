package kotlinx.datetime.internal.format.formatter;

import java.io.IOException;
import kotlinx.datetime.internal.math3;
import p139N8.Appendable;
import p139N8.StringsJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.formatter.ReducedIntFormatterStructure, reason: use source file name */
/* JADX INFO: compiled from: FormatterOperation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B+\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00028\u00002\n\u0010\r\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lkotlinx/datetime/internal/format/formatter/ReducedIntFormatterStructure;", "T", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "Lkotlin/Function1;", "", "number", "digits", "base", "<init>", "(Lkotlin/jvm/functions/Function1;II)V", "obj", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "builder", "", "minusNotRequired", "Le7/E;", "format", "(Ljava/lang/Object;Ljava/lang/Appendable;Z)V", "Lkotlin/jvm/functions/Function1;", "I", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FormatterOperation3<T> implements Formatter3<T> {
    private final int base;
    private final int digits;
    private final Function1<T, Integer> number;

    /* JADX WARN: Multi-variable type inference failed */
    public FormatterOperation3(Function1<? super T, Integer> number, int i10, int i11) {
        Intrinsics3.m34267g(number, "number");
        this.number = number;
        this.digits = i10;
        this.base = i11;
    }

    @Override // kotlinx.datetime.internal.format.formatter.Formatter3
    public void format(T obj, Appendable builder, boolean minusNotRequired) throws IOException {
        Intrinsics3.m34267g(builder, "builder");
        int iIntValue = this.number.invoke(obj).intValue();
        int i10 = math3.getPOWERS_OF_TEN()[this.digits];
        int i11 = iIntValue - this.base;
        if (i11 >= 0 && i11 < i10) {
            String strValueOf = String.valueOf(iIntValue % math3.getPOWERS_OF_TEN()[this.digits]);
            Appendable.m8959a(builder, StringsJVM.m8978A("0", Math.max(0, this.digits - strValueOf.length())), strValueOf);
        } else {
            if (iIntValue >= 0) {
                builder.append("+");
            }
            builder.append(String.valueOf(iIntValue));
        }
    }
}
