package kotlinx.datetime.internal.format;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlinx.datetime.internal.format.formatter.Formatter3;
import kotlinx.datetime.internal.format.formatter.FormatterOperation;
import kotlinx.datetime.internal.format.parser.NumberConsumer2;
import kotlinx.datetime.internal.format.parser.NumberSpanParserOperation;
import kotlinx.datetime.internal.format.parser.Parser7;
import kotlinx.datetime.internal.format.parser.PlainStringParserOperation;
import kotlinx.datetime.internal.util4;
import p197V7.Strings2;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FormatStructure.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, m19802d2 = {"Lkotlinx/datetime/internal/format/ConstantFormatStructure;", "T", "Lkotlinx/datetime/internal/format/NonConcatenatedFormatStructure;", TypedValues.Custom.S_STRING, "", "(Ljava/lang/String;)V", "getString", "()Ljava/lang/String;", "equals", "", "other", "", "formatter", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "hashCode", "", "parser", "Lkotlinx/datetime/internal/format/parser/ParserStructure;", "toString", "kotlinx-datetime"}, m19803k = 1, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class ConstantFormatStructure<T> implements NonConcatenatedFormatStructure<T> {
    private final String string;

    public ConstantFormatStructure(String string) {
        Intrinsics.m19859f(string, "string");
        this.string = string;
    }

    public boolean equals(Object other) {
        return (other instanceof ConstantFormatStructure) && Intrinsics.m19854a(this.string, ((ConstantFormatStructure) other).string);
    }

    @Override // kotlinx.datetime.internal.format.FormatStructure
    public Formatter3<T> formatter() {
        return new FormatterOperation(this.string);
    }

    public final String getString() {
        return this.string;
    }

    public int hashCode() {
        return this.string.hashCode();
    }

    @Override // kotlinx.datetime.internal.format.FormatStructure
    public Parser7<T> parser() {
        String strSubstring;
        List listM22313a;
        if (this.string.length() == 0) {
            listM22313a = Collections5.m22325m();
        } else {
            List listM22315c = CollectionsJVM.m22315c();
            String strSubstring2 = "";
            if (util4.isAsciiDigit(this.string.charAt(0))) {
                String strSubstring3 = this.string;
                int length = strSubstring3.length();
                for (int i9 = 0; i9 < length; i9++) {
                    if (!util4.isAsciiDigit(strSubstring3.charAt(i9))) {
                        strSubstring3 = strSubstring3.substring(0, i9);
                        Intrinsics.m19858e(strSubstring3, "substring(...)");
                        break;
                    }
                }
                listM22315c.add(new NumberSpanParserOperation(CollectionsJVM.m22317e(new NumberConsumer2(strSubstring3))));
                String str = this.string;
                int length2 = str.length();
                int i10 = 0;
                while (true) {
                    if (i10 >= length2) {
                        strSubstring = "";
                        break;
                    }
                    if (!util4.isAsciiDigit(str.charAt(i10))) {
                        strSubstring = str.substring(i10);
                        Intrinsics.m19858e(strSubstring, "substring(...)");
                        break;
                    }
                    i10++;
                }
            } else {
                strSubstring = this.string;
            }
            if (strSubstring.length() > 0) {
                if (util4.isAsciiDigit(strSubstring.charAt(strSubstring.length() - 1))) {
                    for (int iM7178W = Strings2.m7178W(strSubstring); -1 < iM7178W; iM7178W--) {
                        if (!util4.isAsciiDigit(strSubstring.charAt(iM7178W))) {
                            strSubstring2 = strSubstring.substring(0, iM7178W + 1);
                            Intrinsics.m19858e(strSubstring2, "substring(...)");
                            break;
                        }
                    }
                    listM22315c.add(new PlainStringParserOperation(strSubstring2));
                    for (int iM7178W2 = Strings2.m7178W(strSubstring); -1 < iM7178W2; iM7178W2--) {
                        if (!util4.isAsciiDigit(strSubstring.charAt(iM7178W2))) {
                            strSubstring = strSubstring.substring(iM7178W2 + 1);
                            Intrinsics.m19858e(strSubstring, "substring(...)");
                            break;
                        }
                    }
                    listM22315c.add(new NumberSpanParserOperation(CollectionsJVM.m22317e(new NumberConsumer2(strSubstring))));
                } else {
                    listM22315c.add(new PlainStringParserOperation(strSubstring));
                }
            }
            listM22313a = CollectionsJVM.m22313a(listM22315c);
        }
        return new Parser7<>(listM22313a, Collections5.m22325m());
    }

    public String toString() {
        return "ConstantFormatStructure(" + this.string + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
