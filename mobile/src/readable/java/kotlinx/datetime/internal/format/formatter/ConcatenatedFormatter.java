package kotlinx.datetime.internal.format.formatter;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.p;

/** Formatter.kt */
@kotlin.Metadata(
    d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00028\u00002\n\u0010\n\u001a\u00060\bj\u0002`\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0004\u0010\u0010\u00a8\u0006\u0011"},
    d2 = {"Lkotlinx/datetime/internal/format/formatter/ConcatenatedFormatter;", "T", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "", "formatters", "<init>", "(Ljava/util/List;)V", "obj", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "builder", "", "minusNotRequired", "Le7/E;", "format", "(Ljava/lang/Object;Ljava/lang/Appendable;Z)V", "Ljava/util/List;", "kotlinx-datetime"},
    k = 1,
    mv = {1, 9, 0}
)
public final class ConcatenatedFormatter implements FormatterStructure {
    private final List formatters;

    public ConcatenatedFormatter(List formatters2) {
        p.g(formatters2, "formatters");
        this.formatters = formatters2;
    }

    public void format(Object obj, Appendable builder, boolean minusNotRequired) {
        p.g(builder, "builder");
        Iterator iterator = this.formatters.iterator();

        while (iterator.hasNext()) {
            ((FormatterStructure)iterator.next()).format(obj, builder, minusNotRequired);
        }
    }
}
