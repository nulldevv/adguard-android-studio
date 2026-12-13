package kotlinx.datetime.format;

import ch.qos.logback.core.CoreConstants;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.internal.format.CachedFormatStructure;
import kotlinx.datetime.internal.format.formatter.Formatter3;
import kotlinx.datetime.internal.format.parser.Parser;
import kotlinx.datetime.internal.format.parser.Parser3;
import kotlinx.datetime.internal.format.parser.Parser4;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlinx.datetime.format.AbstractDateTimeFormat, reason: use source file name */
/* JADX INFO: compiled from: DateTimeFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0005J\u0015\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0010J+\u0010\u0011\u001a\u0002H\u0012\"\f\b\u0002\u0010\u0012*\u00060\u0013j\u0002`\u00142\u0006\u0010\u0015\u001a\u0002H\u00122\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0016J\u0015\u0010\u0017\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0018J\u0015\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u001bH\u0016¢\u0006\u0002\u0010\u001cJ\u0017\u0010\u001d\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u001a\u001a\u00020\u001bH\u0016¢\u0006\u0002\u0010\u001cJ\u0015\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00028\u0001H&¢\u0006\u0002\u0010 J\u0017\u0010!\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u001f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010 R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00028\u0001X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0001\u0005\"#$%&¨\u0006'"}, m19802d2 = {"Lkotlinx/datetime/format/AbstractDateTimeFormat;", "T", "U", "Lkotlinx/datetime/internal/format/parser/Copyable;", "Lkotlinx/datetime/format/DateTimeFormat;", "()V", "actualFormat", "Lkotlinx/datetime/internal/format/CachedFormatStructure;", "getActualFormat", "()Lkotlinx/datetime/internal/format/CachedFormatStructure;", "emptyIntermediate", "getEmptyIntermediate", "()Lkotlinx/datetime/internal/format/parser/Copyable;", "format", "", "value", "(Ljava/lang/Object;)Ljava/lang/String;", "formatTo", "A", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "appendable", "(Ljava/lang/Appendable;Ljava/lang/Object;)Ljava/lang/Appendable;", "intermediateFromValue", "(Ljava/lang/Object;)Lkotlinx/datetime/internal/format/parser/Copyable;", "parse", "input", "", "(Ljava/lang/CharSequence;)Ljava/lang/Object;", "parseOrNull", "valueFromIntermediate", "intermediate", "(Lkotlinx/datetime/internal/format/parser/Copyable;)Ljava/lang/Object;", "valueFromIntermediateOrNull", "Lkotlinx/datetime/format/DateTimeComponentsFormat;", "Lkotlinx/datetime/format/LocalDateFormat;", "Lkotlinx/datetime/format/LocalDateTimeFormat;", "Lkotlinx/datetime/format/LocalTimeFormat;", "Lkotlinx/datetime/format/UtcOffsetFormat;", "kotlinx-datetime"}, m19803k = 1, m19804mv = {1, 9, 0}, m19806xi = 48)
public abstract class DateTimeFormat2<T, U extends Parser3<U>> implements DateTimeFormat<T> {
    private DateTimeFormat2() {
    }

    @Override // kotlinx.datetime.format.DateTimeFormat
    public String format(T value) {
        StringBuilder sb = new StringBuilder();
        Formatter3.DefaultImpls.format$default(getActualFormat().formatter(), intermediateFromValue(value), sb, false, 4, null);
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    @Override // kotlinx.datetime.format.DateTimeFormat
    public <A extends Appendable> A formatTo(A appendable, T value) {
        Intrinsics.m19859f(appendable, "appendable");
        Formatter3.DefaultImpls.format$default(getActualFormat().formatter(), intermediateFromValue(value), appendable, false, 4, null);
        return appendable;
    }

    public abstract CachedFormatStructure<U> getActualFormat();

    public abstract U getEmptyIntermediate();

    public abstract U intermediateFromValue(T value);

    @Override // kotlinx.datetime.format.DateTimeFormat
    public T parse(CharSequence input) {
        String str;
        Intrinsics.m19859f(input, "input");
        try {
            try {
                return valueFromIntermediate(Parser.m26579matchimpl$default(Parser.m26574constructorimpl(getActualFormat().parser()), input, getEmptyIntermediate(), 0, 4, null));
            } catch (IllegalArgumentException e9) {
                String message = e9.getMessage();
                if (message == null) {
                    str = "The value parsed from '" + ((Object) input) + "' is invalid";
                } else {
                    str = message + " (when parsing '" + ((Object) input) + "')";
                }
                throw new DateTimeFormatException(str, e9);
            }
        } catch (Parser4 e10) {
            throw new DateTimeFormatException("Failed to parse value from '" + ((Object) input) + CoreConstants.SINGLE_QUOTE_CHAR, e10);
        }
    }

    @Override // kotlinx.datetime.format.DateTimeFormat
    public T parseOrNull(CharSequence input) {
        Intrinsics.m19859f(input, "input");
        Parser3 parser3M26581matchOrNullimpl$default = Parser.m26581matchOrNullimpl$default(Parser.m26574constructorimpl(getActualFormat().parser()), input, getEmptyIntermediate(), 0, 4, null);
        if (parser3M26581matchOrNullimpl$default != null) {
            return valueFromIntermediateOrNull(parser3M26581matchOrNullimpl$default);
        }
        return null;
    }

    public abstract T valueFromIntermediate(U intermediate);

    public T valueFromIntermediateOrNull(U intermediate) {
        Intrinsics.m19859f(intermediate, "intermediate");
        try {
            return valueFromIntermediate(intermediate);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public /* synthetic */ DateTimeFormat2(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
