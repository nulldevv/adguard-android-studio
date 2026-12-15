package kotlinx.datetime.internal.format.formatter;

import e7.n;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;

/** Formatter.kt */
@kotlin.Metadata(
    d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012*\u0010\u0007\u001a&\u0012\"\u0012 \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00040\u0003\u00a2\u0006\u0004\b\b\u0010\tJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00028\u00002\n\u0010\r\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\b\u0010\u0010\u0011R8\u0010\u0007\u001a&\u0012\"\u0012 \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00040\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0007\u0010\u0012\u00a8\u0006\u0013"},
    d2 = {"Lkotlinx/datetime/internal/format/formatter/ConditionalFormatter;", "T", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "", "Le7/n;", "Lkotlin/Function1;", "", "formatters", "<init>", "(Ljava/util/List;)V", "obj", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "builder", "minusNotRequired", "Le7/E;", "format", "(Ljava/lang/Object;Ljava/lang/Appendable;Z)V", "Ljava/util/List;", "kotlinx-datetime"},
    k = 1,
    mv = {1, 9, 0}
)
public final class ConditionalFormatter implements FormatterStructure {
    private final List formatters;

    public ConditionalFormatter(List formatters2) {
        p.g(formatters2, "formatters");
        this.formatters = formatters2;
    }

    public void format(Object obj, Appendable builder, boolean minusNotRequired) {
        p.g(builder, "builder");

        for (Object elementOfvar6 : this.formatters) {
            n value = (n) elementOfvar6;
            Function1 action = (Function1)value.a();
            FormatterStructure formatterStructure = (FormatterStructure)value.b();
            if ((Boolean)action.invoke(obj)) {
                formatterStructure.format(obj, builder, minusNotRequired);
                break;
            }
        }
    }
}
