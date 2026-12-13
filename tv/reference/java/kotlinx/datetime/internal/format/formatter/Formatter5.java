package kotlinx.datetime.internal.format.formatter;

import java.io.IOException;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.formatter.SpacePaddedFormatter, reason: use source file name */
/* JADX INFO: compiled from: Formatter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u00002\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"Lkotlinx/datetime/internal/format/formatter/SpacePaddedFormatter;", "T", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "formatter", "", "padding", "<init>", "(Lkotlinx/datetime/internal/format/formatter/FormatterStructure;I)V", "obj", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "builder", "", "minusNotRequired", "Lm6/E;", "format", "(Ljava/lang/Object;Ljava/lang/Appendable;Z)V", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "I", "kotlinx-datetime"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Formatter5<T> implements Formatter3<T> {
    private final Formatter3<T> formatter;
    private final int padding;

    /* JADX WARN: Multi-variable type inference failed */
    public Formatter5(Formatter3<? super T> formatter, int i9) {
        Intrinsics.m19859f(formatter, "formatter");
        this.formatter = formatter;
        this.padding = i9;
    }

    @Override // kotlinx.datetime.internal.format.formatter.Formatter3
    public void format(T obj, Appendable builder, boolean minusNotRequired) throws IOException {
        Intrinsics.m19859f(builder, "builder");
        StringBuilder sb = new StringBuilder();
        this.formatter.format(obj, sb, minusNotRequired);
        String string = sb.toString();
        Intrinsics.m19858e(string, "let(...)");
        int length = this.padding - string.length();
        for (int i9 = 0; i9 < length; i9++) {
            builder.append(' ');
        }
        builder.append(string);
    }
}
