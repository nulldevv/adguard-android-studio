package kotlinx.datetime.internal.format.formatter;

import java.util.List;
import p323e7.Tuples;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.formatter.ConditionalFormatter, reason: use source file name */
/* JADX INFO: compiled from: Formatter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012*\u0010\u0007\u001a&\u0012\"\u0012 \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00040\u0003¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00028\u00002\n\u0010\r\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R8\u0010\u0007\u001a&\u0012\"\u0012 \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/internal/format/formatter/ConditionalFormatter;", "T", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "", "Le7/n;", "Lkotlin/Function1;", "", "formatters", "<init>", "(Ljava/util/List;)V", "obj", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "builder", "minusNotRequired", "Le7/E;", "format", "(Ljava/lang/Object;Ljava/lang/Appendable;Z)V", "Ljava/util/List;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Formatter2<T> implements Formatter3<T> {
    private final List<Tuples<Function1<T, Boolean>, Formatter3<T>>> formatters;

    /* JADX WARN: Multi-variable type inference failed */
    public Formatter2(List<? extends Tuples<? extends Function1<? super T, Boolean>, ? extends Formatter3<? super T>>> formatters) {
        Intrinsics3.m34267g(formatters, "formatters");
        this.formatters = formatters;
    }

    @Override // kotlinx.datetime.internal.format.formatter.Formatter3
    public void format(T obj, Appendable builder, boolean minusNotRequired) {
        Intrinsics3.m34267g(builder, "builder");
        for (Tuples<Function1<T, Boolean>, Formatter3<T>> tuples : this.formatters) {
            Function1<T, Boolean> function1M27664a = tuples.m27664a();
            Formatter3<T> formatter3M27665b = tuples.m27665b();
            if (function1M27664a.invoke(obj).booleanValue()) {
                formatter3M27665b.format(obj, builder, minusNotRequired);
                return;
            }
        }
    }
}
