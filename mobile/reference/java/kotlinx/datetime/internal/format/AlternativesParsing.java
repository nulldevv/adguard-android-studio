package kotlinx.datetime.internal.format;

import ch.qos.logback.core.CoreConstants;
import java.util.Iterator;
import java.util.List;
import kotlinx.datetime.internal.format.formatter.Formatter3;
import kotlinx.datetime.internal.format.parser.ParserStructure;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.AlternativesParsingFormatStructure, reason: from toString */
/* JADX INFO: compiled from: FormatStructure.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B'\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, m34209d2 = {"Lkotlinx/datetime/internal/format/AlternativesParsingFormatStructure;", "T", "Lkotlinx/datetime/internal/format/NonConcatenatedFormatStructure;", "mainFormat", "Lkotlinx/datetime/internal/format/FormatStructure;", "formats", "", "(Lkotlinx/datetime/internal/format/FormatStructure;Ljava/util/List;)V", "getFormats", "()Ljava/util/List;", "getMainFormat", "()Lkotlinx/datetime/internal/format/FormatStructure;", "equals", "", "other", "", "formatter", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "hashCode", "", "parser", "Lkotlinx/datetime/internal/format/parser/ParserStructure;", "toString", "", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class AlternativesParsing<T> implements NonConcatenatedFormatStructure<T> {
    private final List<FormatStructure<T>> formats;
    private final FormatStructure<T> mainFormat;

    /* JADX WARN: Multi-variable type inference failed */
    public AlternativesParsing(FormatStructure<? super T> mainFormat, List<? extends FormatStructure<? super T>> formats) {
        Intrinsics3.m34267g(mainFormat, "mainFormat");
        Intrinsics3.m34267g(formats, "formats");
        this.mainFormat = mainFormat;
        this.formats = formats;
    }

    public boolean equals(Object other) {
        if (other instanceof AlternativesParsing) {
            AlternativesParsing alternativesParsing = (AlternativesParsing) other;
            if (Intrinsics3.m34262b(this.mainFormat, alternativesParsing.mainFormat) && Intrinsics3.m34262b(this.formats, alternativesParsing.formats)) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlinx.datetime.internal.format.FormatStructure
    public Formatter3<T> formatter() {
        return this.mainFormat.formatter();
    }

    public final List<FormatStructure<T>> getFormats() {
        return this.formats;
    }

    public final FormatStructure<T> getMainFormat() {
        return this.mainFormat;
    }

    public int hashCode() {
        return (this.mainFormat.hashCode() * 31) + this.formats.hashCode();
    }

    @Override // kotlinx.datetime.internal.format.FormatStructure
    public ParserStructure<T> parser() {
        List listM28624m = Collections4.m28624m();
        List listM28614c = CollectionsJVM.m28614c();
        listM28614c.add(this.mainFormat.parser());
        Iterator<FormatStructure<T>> it = this.formats.iterator();
        while (it.hasNext()) {
            listM28614c.add(it.next().parser());
        }
        return new ParserStructure<>(listM28624m, CollectionsJVM.m28612a(listM28614c));
    }

    public String toString() {
        return "AlternativesParsing(" + this.formats + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
