package kotlinx.datetime.internal.format.formatter;

import java.util.Iterator;
import java.util.List;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.formatter.ConcatenatedFormatter, reason: use source file name */
/* JADX INFO: compiled from: Formatter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00028\u00002\n\u0010\n\u001a\u00060\bj\u0002`\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lkotlinx/datetime/internal/format/formatter/ConcatenatedFormatter;", "T", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "", "formatters", "<init>", "(Ljava/util/List;)V", "obj", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "builder", "", "minusNotRequired", "Le7/E;", "format", "(Ljava/lang/Object;Ljava/lang/Appendable;Z)V", "Ljava/util/List;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Formatter<T> implements Formatter3<T> {
    private final List<Formatter3<T>> formatters;

    /* JADX WARN: Multi-variable type inference failed */
    public Formatter(List<? extends Formatter3<? super T>> formatters) {
        Intrinsics3.m34267g(formatters, "formatters");
        this.formatters = formatters;
    }

    @Override // kotlinx.datetime.internal.format.formatter.Formatter3
    public void format(T obj, Appendable builder, boolean minusNotRequired) {
        Intrinsics3.m34267g(builder, "builder");
        Iterator<Formatter3<T>> it = this.formatters.iterator();
        while (it.hasNext()) {
            it.next().format(obj, builder, minusNotRequired);
        }
    }
}
