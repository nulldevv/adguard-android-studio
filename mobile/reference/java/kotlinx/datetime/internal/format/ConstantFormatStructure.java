package kotlinx.datetime.internal.format;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlinx.datetime.internal.format.formatter.Formatter3;
import kotlinx.datetime.internal.format.formatter.FormatterOperation;
import kotlinx.datetime.internal.format.parser.NumberConsumer2;
import kotlinx.datetime.internal.format.parser.NumberSpanParserOperation;
import kotlinx.datetime.internal.format.parser.ParserStructure;
import kotlinx.datetime.internal.format.parser.PlainStringParserOperation;
import kotlinx.datetime.internal.util4;
import p139N8.Strings2;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: FormatStructure.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/internal/format/ConstantFormatStructure;", "T", "Lkotlinx/datetime/internal/format/NonConcatenatedFormatStructure;", TypedValues.Custom.S_STRING, "", "(Ljava/lang/String;)V", "getString", "()Ljava/lang/String;", "equals", "", "other", "", "formatter", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "hashCode", "", "parser", "Lkotlinx/datetime/internal/format/parser/ParserStructure;", "toString", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class ConstantFormatStructure<T> implements NonConcatenatedFormatStructure<T> {
    private final String string;

    public ConstantFormatStructure(String string) {
        Intrinsics3.m34267g(string, "string");
        this.string = string;
    }

    public boolean equals(Object other) {
        return (other instanceof ConstantFormatStructure) && Intrinsics3.m34262b(this.string, ((ConstantFormatStructure) other).string);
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
    public ParserStructure<T> parser() {
        String strSubstring;
        List listM28612a;
        if (this.string.length() == 0) {
            listM28612a = Collections4.m28624m();
        } else {
            List listM28614c = CollectionsJVM.m28614c();
            String strSubstring2 = "";
            if (util4.isAsciiDigit(this.string.charAt(0))) {
                String strSubstring3 = this.string;
                int length = strSubstring3.length();
                for (int i10 = 0; i10 < length; i10++) {
                    if (!util4.isAsciiDigit(strSubstring3.charAt(i10))) {
                        strSubstring3 = strSubstring3.substring(0, i10);
                        Intrinsics3.m34266f(strSubstring3, "substring(...)");
                        break;
                    }
                }
                listM28614c.add(new NumberSpanParserOperation(CollectionsJVM.m28616e(new NumberConsumer2(strSubstring3))));
                String str = this.string;
                int length2 = str.length();
                int i11 = 0;
                while (true) {
                    if (i11 >= length2) {
                        strSubstring = "";
                        break;
                    }
                    if (!util4.isAsciiDigit(str.charAt(i11))) {
                        strSubstring = str.substring(i11);
                        Intrinsics3.m34266f(strSubstring, "substring(...)");
                        break;
                    }
                    i11++;
                }
            } else {
                strSubstring = this.string;
            }
            if (strSubstring.length() > 0) {
                if (util4.isAsciiDigit(strSubstring.charAt(strSubstring.length() - 1))) {
                    for (int iM9032W = Strings2.m9032W(strSubstring); -1 < iM9032W; iM9032W--) {
                        if (!util4.isAsciiDigit(strSubstring.charAt(iM9032W))) {
                            strSubstring2 = strSubstring.substring(0, iM9032W + 1);
                            Intrinsics3.m34266f(strSubstring2, "substring(...)");
                            break;
                        }
                    }
                    listM28614c.add(new PlainStringParserOperation(strSubstring2));
                    for (int iM9032W2 = Strings2.m9032W(strSubstring); -1 < iM9032W2; iM9032W2--) {
                        if (!util4.isAsciiDigit(strSubstring.charAt(iM9032W2))) {
                            strSubstring = strSubstring.substring(iM9032W2 + 1);
                            Intrinsics3.m34266f(strSubstring, "substring(...)");
                            break;
                        }
                    }
                    listM28614c.add(new NumberSpanParserOperation(CollectionsJVM.m28616e(new NumberConsumer2(strSubstring))));
                } else {
                    listM28614c.add(new PlainStringParserOperation(strSubstring));
                }
            }
            listM28612a = CollectionsJVM.m28612a(listM28614c);
        }
        return new ParserStructure<>(listM28612a, Collections4.m28624m());
    }

    public String toString() {
        return "ConstantFormatStructure(" + this.string + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
