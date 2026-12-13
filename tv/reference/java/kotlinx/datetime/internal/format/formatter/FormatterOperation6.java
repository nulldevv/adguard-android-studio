package kotlinx.datetime.internal.format.formatter;

import java.io.IOException;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.formatter.UnsignedIntFormatterStructure, reason: use source file name */
/* JADX INFO: compiled from: FormatterOperation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00028\u00002\n\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Lkotlinx/datetime/internal/format/formatter/UnsignedIntFormatterStructure;", "T", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "Lkotlin/Function1;", "", "number", "zeroPadding", "<init>", "(Lkotlin/jvm/functions/Function1;I)V", "obj", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "builder", "", "minusNotRequired", "Lm6/E;", "format", "(Ljava/lang/Object;Ljava/lang/Appendable;Z)V", "Lkotlin/jvm/functions/Function1;", "I", "kotlinx-datetime"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FormatterOperation6<T> implements Formatter3<T> {
    private final Function1<T, Integer> number;
    private final int zeroPadding;

    /* JADX WARN: Multi-variable type inference failed */
    public FormatterOperation6(Function1<? super T, Integer> number, int i9) {
        Intrinsics.m19859f(number, "number");
        this.number = number;
        this.zeroPadding = i9;
        if (i9 < 0) {
            throw new IllegalArgumentException(("The minimum number of digits (" + i9 + ") is negative").toString());
        }
        if (i9 <= 9) {
            return;
        }
        throw new IllegalArgumentException(("The minimum number of digits (" + i9 + ") exceeds the length of an Int").toString());
    }

    @Override // kotlinx.datetime.internal.format.formatter.Formatter3
    public void format(T obj, Appendable builder, boolean minusNotRequired) throws IOException {
        Intrinsics.m19859f(builder, "builder");
        String strValueOf = String.valueOf(this.number.invoke(obj).intValue());
        int length = this.zeroPadding - strValueOf.length();
        for (int i9 = 0; i9 < length; i9++) {
            builder.append('0');
        }
        builder.append(strValueOf);
    }
}
