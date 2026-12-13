package kotlinx.datetime.internal.format.formatter;

import ch.qos.logback.core.CoreConstants;
import java.io.IOException;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.formatter.SignedFormatter, reason: use source file name */
/* JADX INFO: compiled from: Formatter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B1\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00028\u00002\n\u0010\r\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lkotlinx/datetime/internal/format/formatter/SignedFormatter;", "T", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "formatter", "Lkotlin/Function1;", "", "allSubFormatsNegative", "alwaysOutputSign", "<init>", "(Lkotlinx/datetime/internal/format/formatter/FormatterStructure;Lkotlin/jvm/functions/Function1;Z)V", "obj", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "builder", "minusNotRequired", "Le7/E;", "format", "(Ljava/lang/Object;Ljava/lang/Appendable;Z)V", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "Lkotlin/jvm/functions/Function1;", "Z", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Formatter4<T> implements Formatter3<T> {
    private final Function1<T, Boolean> allSubFormatsNegative;
    private final boolean alwaysOutputSign;
    private final Formatter3<T> formatter;

    /* JADX WARN: Multi-variable type inference failed */
    public Formatter4(Formatter3<? super T> formatter, Function1<? super T, Boolean> allSubFormatsNegative, boolean z9) {
        Intrinsics3.m34267g(formatter, "formatter");
        Intrinsics3.m34267g(allSubFormatsNegative, "allSubFormatsNegative");
        this.formatter = formatter;
        this.allSubFormatsNegative = allSubFormatsNegative;
        this.alwaysOutputSign = z9;
    }

    @Override // kotlinx.datetime.internal.format.formatter.Formatter3
    public void format(T obj, Appendable builder, boolean minusNotRequired) throws IOException {
        Character chValueOf;
        Intrinsics3.m34267g(builder, "builder");
        if (minusNotRequired || !this.allSubFormatsNegative.invoke(obj).booleanValue()) {
            chValueOf = this.alwaysOutputSign ? '+' : null;
        } else {
            chValueOf = Character.valueOf(CoreConstants.DASH_CHAR);
        }
        if (chValueOf != null) {
            builder.append(chValueOf.charValue());
        }
        this.formatter.format(obj, builder, minusNotRequired || (chValueOf != null && chValueOf.charValue() == '-'));
    }
}
