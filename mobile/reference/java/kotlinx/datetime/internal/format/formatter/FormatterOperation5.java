package kotlinx.datetime.internal.format.formatter;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.IOException;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.formatter.StringFormatterStructure, reason: use source file name */
/* JADX INFO: compiled from: FormatterOperation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u00002\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"Lkotlinx/datetime/internal/format/formatter/StringFormatterStructure;", "T", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "Lkotlin/Function1;", "", TypedValues.Custom.S_STRING, "<init>", "(Lkotlin/jvm/functions/Function1;)V", "obj", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "builder", "", "minusNotRequired", "Le7/E;", "format", "(Ljava/lang/Object;Ljava/lang/Appendable;Z)V", "Lkotlin/jvm/functions/Function1;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FormatterOperation5<T> implements Formatter3<T> {
    private final Function1<T, String> string;

    /* JADX WARN: Multi-variable type inference failed */
    public FormatterOperation5(Function1<? super T, String> string) {
        Intrinsics3.m34267g(string, "string");
        this.string = string;
    }

    @Override // kotlinx.datetime.internal.format.formatter.Formatter3
    public void format(T obj, Appendable builder, boolean minusNotRequired) throws IOException {
        Intrinsics3.m34267g(builder, "builder");
        builder.append(this.string.invoke(obj));
    }
}
