package kotlinx.datetime.format;

import ch.qos.logback.core.CoreConstants;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlinx.datetime.internal.format.AlternativesParsing;
import kotlinx.datetime.internal.format.BasicFormatStructure;
import kotlinx.datetime.internal.format.CachedFormatStructure;
import kotlinx.datetime.internal.format.ConcatenatedFormatStructure;
import kotlinx.datetime.internal.format.ConstantFormatStructure;
import kotlinx.datetime.internal.format.FormatStructure;
import kotlinx.datetime.internal.format.NonConcatenatedFormatStructure;
import kotlinx.datetime.internal.format.Optional;
import kotlinx.datetime.internal.format.SignedFormatStructure;
import kotlinx.datetime.internal.toKotlinCode;
import p197V7.Indent;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Tuples;
import p376m6.Unit;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeFormatBuilderKt, reason: use source file name */
/* JADX INFO: compiled from: DateTimeFormatBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a1\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a[\u0010\u000f\u001a\u00020\u0006\"\b\b\u0000\u0010\n*\u00020\t*\u00028\u00002*\u0010\r\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\f0\u000b\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\f¢\u0006\u0004\b\u000f\u0010\u0010\u001a9\u0010\u0014\u001a\u00020\u0006\"\b\b\u0000\u0010\n*\u00020\t*\u00028\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\f¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0018\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019\u001a=\u0010\u001e\u001a\u00020\u0011\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\u001a2\u001c\u0010\u001d\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0011\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001c0\u001b0\u0004H\u0000¢\u0006\u0004\b\u001e\u0010\u001f\"\u0014\u0010 \u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "", "minLength", "maxLength", "", "grouping", "Lm6/E;", "secondFractionInternal", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;IILjava/util/List;)V", "Lkotlinx/datetime/format/DateTimeFormatBuilder;", "T", "", "Lkotlin/Function1;", "alternativeFormats", "primaryFormat", "alternativeParsing", "(Lkotlinx/datetime/format/DateTimeFormatBuilder;[Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "ifZero", "format", "optional", "(Lkotlinx/datetime/format/DateTimeFormatBuilder;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "value", "char", "(Lkotlinx/datetime/format/DateTimeFormatBuilder;C)V", "Lkotlinx/datetime/internal/format/FormatStructure;", "Lm6/n;", "Lkotlinx/datetime/internal/format/CachedFormatStructure;", "constants", "builderString", "(Lkotlinx/datetime/internal/format/FormatStructure;Ljava/util/List;)Ljava/lang/String;", "CODE_INDENT", "Ljava/lang/String;", "kotlinx-datetime"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class DateTimeFormatBuilder3 {
    private static final String CODE_INDENT = "    ";

    public static final <T extends DateTimeFormatBuilder> void alternativeParsing(T t9, Function1<? super T, Unit>[] alternativeFormats, Function1<? super T, Unit> primaryFormat) {
        Intrinsics.m19859f(t9, "<this>");
        Intrinsics.m19859f(alternativeFormats, "alternativeFormats");
        Intrinsics.m19859f(primaryFormat, "primaryFormat");
        if (!(t9 instanceof DateTimeFormatBuilder2)) {
            throw new IllegalStateException("impossible");
        }
        ((DateTimeFormatBuilder2) t9).appendAlternativeParsingImpl((Function1[]) Arrays.copyOf(alternativeFormats, alternativeFormats.length), (Function1) TypeIntrinsics.m19827f(primaryFormat, 1));
    }

    public static final <T> String builderString(FormatStructure<? super T> formatStructure, List<? extends Tuples<String, ? extends CachedFormatStructure<?>>> constants) {
        Intrinsics.m19859f(formatStructure, "<this>");
        Intrinsics.m19859f(constants, "constants");
        if (formatStructure instanceof BasicFormatStructure) {
            return ((BasicFormatStructure) formatStructure).getDirective().getBuilderRepresentation();
        }
        if (formatStructure instanceof ConstantFormatStructure) {
            ConstantFormatStructure constantFormatStructure = (ConstantFormatStructure) formatStructure;
            if (constantFormatStructure.getString().length() == 1) {
                return "char(" + toKotlinCode.toKotlinCode(constantFormatStructure.getString().charAt(0)) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
            }
            return "chars(" + toKotlinCode.toKotlinCode(constantFormatStructure.getString()) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
        if (formatStructure instanceof SignedFormatStructure) {
            SignedFormatStructure signedFormatStructure = (SignedFormatStructure) formatStructure;
            if ((signedFormatStructure.getFormat() instanceof BasicFormatStructure) && (((BasicFormatStructure) signedFormatStructure.getFormat()).getDirective() instanceof UtcOffsetWholeHoursDirective)) {
                return ((BasicFormatStructure) signedFormatStructure.getFormat()).getDirective().getBuilderRepresentation();
            }
            StringBuilder sb = new StringBuilder();
            if (signedFormatStructure.getWithPlusSign()) {
                sb.append("withSharedSign(outputPlus = true) {");
                Intrinsics.m19858e(sb, "append(...)");
                sb.append('\n');
                Intrinsics.m19858e(sb, "append(...)");
            } else {
                sb.append("withSharedSign {");
                Intrinsics.m19858e(sb, "append(...)");
                sb.append('\n');
                Intrinsics.m19858e(sb, "append(...)");
            }
            sb.append(Indent.m7109e(builderString(signedFormatStructure.getFormat(), constants), CODE_INDENT));
            Intrinsics.m19858e(sb, "append(...)");
            sb.append('\n');
            Intrinsics.m19858e(sb, "append(...)");
            sb.append("}");
            String string = sb.toString();
            Intrinsics.m19858e(string, "toString(...)");
            return string;
        }
        if (formatStructure instanceof Optional) {
            StringBuilder sb2 = new StringBuilder();
            Optional optionalFormatStructure = (Optional) formatStructure;
            if (Intrinsics.m19854a(optionalFormatStructure.getOnZero(), "")) {
                sb2.append("optional {");
                Intrinsics.m19858e(sb2, "append(...)");
                sb2.append('\n');
                Intrinsics.m19858e(sb2, "append(...)");
            } else {
                sb2.append("optional(" + toKotlinCode.toKotlinCode(optionalFormatStructure.getOnZero()) + ") {");
                Intrinsics.m19858e(sb2, "append(...)");
                sb2.append('\n');
                Intrinsics.m19858e(sb2, "append(...)");
            }
            String strBuilderString = builderString(optionalFormatStructure.getFormat(), constants);
            if (strBuilderString.length() > 0) {
                sb2.append(Indent.m7109e(strBuilderString, CODE_INDENT));
                Intrinsics.m19858e(sb2, "append(...)");
                sb2.append('\n');
                Intrinsics.m19858e(sb2, "append(...)");
            }
            sb2.append("}");
            String string2 = sb2.toString();
            Intrinsics.m19858e(string2, "toString(...)");
            return string2;
        }
        if (formatStructure instanceof AlternativesParsing) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("alternativeParsing(");
            AlternativesParsing alternativesParsingFormatStructure = (AlternativesParsing) formatStructure;
            for (FormatStructure<T> formatStructure2 : alternativesParsingFormatStructure.getFormats()) {
                sb3.append("{");
                Intrinsics.m19858e(sb3, "append(...)");
                sb3.append('\n');
                Intrinsics.m19858e(sb3, "append(...)");
                String strBuilderString2 = builderString(formatStructure2, constants);
                if (strBuilderString2.length() > 0) {
                    sb3.append(Indent.m7109e(strBuilderString2, CODE_INDENT));
                    Intrinsics.m19858e(sb3, "append(...)");
                    sb3.append('\n');
                    Intrinsics.m19858e(sb3, "append(...)");
                }
                sb3.append("}, ");
            }
            if (sb3.charAt(sb3.length() - 2) == ',') {
                for (int i9 = 0; i9 < 2; i9++) {
                    Intrinsics.m19858e(sb3.deleteCharAt(sb3.length() - 1), "deleteCharAt(...)");
                }
            }
            sb3.append(") {");
            Intrinsics.m19858e(sb3, "append(...)");
            sb3.append('\n');
            Intrinsics.m19858e(sb3, "append(...)");
            sb3.append(Indent.m7109e(builderString(alternativesParsingFormatStructure.getMainFormat(), constants), CODE_INDENT));
            Intrinsics.m19858e(sb3, "append(...)");
            sb3.append('\n');
            Intrinsics.m19858e(sb3, "append(...)");
            sb3.append("}");
            String string3 = sb3.toString();
            Intrinsics.m19858e(string3, "toString(...)");
            return string3;
        }
        if (!(formatStructure instanceof ConcatenatedFormatStructure)) {
            throw new NoWhenBranchMatchedException();
        }
        StringBuilder sb4 = new StringBuilder();
        ConcatenatedFormatStructure concatenatedFormatStructure = (ConcatenatedFormatStructure) formatStructure;
        if (!concatenatedFormatStructure.getFormats().isEmpty()) {
            int size = 0;
            while (size < concatenatedFormatStructure.getFormats().size()) {
                Iterator<? extends Tuples<String, ? extends CachedFormatStructure<?>>> it = constants.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        if (size == concatenatedFormatStructure.getFormats().size() - 1) {
                            sb4.append(builderString((FormatStructure) _Collections.m21934x0(concatenatedFormatStructure.getFormats()), constants));
                        } else {
                            sb4.append(builderString(concatenatedFormatStructure.getFormats().get(size), constants));
                            Intrinsics.m19858e(sb4, "append(...)");
                            sb4.append('\n');
                            Intrinsics.m19858e(sb4, "append(...)");
                        }
                        size++;
                        break;
                    }
                    Tuples<String, ? extends CachedFormatStructure<?>> next = it.next();
                    List<NonConcatenatedFormatStructure<?>> formats = next.m21611d().getFormats();
                    if (concatenatedFormatStructure.getFormats().size() - size >= formats.size()) {
                        int size2 = formats.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 >= size2) {
                                sb4.append(next.m21610c());
                                size += formats.size();
                                if (size >= concatenatedFormatStructure.getFormats().size()) {
                                    break;
                                }
                                sb4.append('\n');
                                Intrinsics.m19858e(sb4, "append(...)");
                                break;
                            }
                            if (!Intrinsics.m19854a(concatenatedFormatStructure.getFormats().get(size + i10), formats.get(i10))) {
                                break;
                            }
                            i10++;
                        }
                    }
                }
            }
        }
        String string4 = sb4.toString();
        Intrinsics.m19858e(string4, "toString(...)");
        return string4;
    }

    /* JADX INFO: renamed from: char, reason: not valid java name */
    public static final void m26555char(DateTimeFormatBuilder dateTimeFormatBuilder, char c9) {
        Intrinsics.m19859f(dateTimeFormatBuilder, "<this>");
        dateTimeFormatBuilder.chars(String.valueOf(c9));
    }

    public static final <T extends DateTimeFormatBuilder> void optional(T t9, String ifZero, Function1<? super T, Unit> format) {
        Intrinsics.m19859f(t9, "<this>");
        Intrinsics.m19859f(ifZero, "ifZero");
        Intrinsics.m19859f(format, "format");
        if (!(t9 instanceof DateTimeFormatBuilder2)) {
            throw new IllegalStateException("impossible");
        }
        ((DateTimeFormatBuilder2) t9).appendOptionalImpl(ifZero, (Function1) TypeIntrinsics.m19827f(format, 1));
    }

    public static /* synthetic */ void optional$default(DateTimeFormatBuilder dateTimeFormatBuilder, String str, Function1 function1, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = "";
        }
        optional(dateTimeFormatBuilder, str, function1);
    }

    public static final void secondFractionInternal(DateTimeFormatBuilder.WithTime withTime, int i9, int i10, List<Integer> grouping) {
        Intrinsics.m19859f(withTime, "<this>");
        Intrinsics.m19859f(grouping, "grouping");
        if (withTime instanceof AbstractWithTimeBuilder) {
            ((AbstractWithTimeBuilder) withTime).addFormatStructureForTime(new BasicFormatStructure(new FractionalSecondDirective(i9, i10, grouping)));
        }
    }
}
