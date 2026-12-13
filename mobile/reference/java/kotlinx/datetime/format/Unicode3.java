package kotlinx.datetime.format;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import java.util.Iterator;
import java.util.List;
import p334f7.Collections4;
import p334f7._Collections;
import p552z7.PrimitiveRanges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeKt, reason: use source file name */
/* JADX INFO: compiled from: Unicode.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0013\u001a\u00020\u000f*\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0015\u001a\u00020\u000f*\u00020\u00122\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0018\u001a\u00020\u000f*\u00020\u00122\u0006\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\"\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder;", "", "pattern", "Le7/E;", "byUnicodePattern", "(Lkotlinx/datetime/format/DateTimeFormatBuilder;Ljava/lang/String;)V", "", "char", "", "formatLength", "Lkotlinx/datetime/format/UnicodeFormat;", "unicodeDirective", "(CI)Lkotlinx/datetime/format/UnicodeFormat;", "fieldName", NotificationCompat.CATEGORY_RECOMMENDATION, "", "unsupportedDirective", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;", "Lkotlinx/datetime/format/UnicodeFormat$Directive;", "unknownLength", "(Lkotlinx/datetime/format/UnicodeFormat$Directive;)Ljava/lang/Void;", "localizedDirective", "(Lkotlinx/datetime/format/UnicodeFormat$Directive;Ljava/lang/String;)Ljava/lang/Void;", "digits", "unsupportedPadding", "(Lkotlinx/datetime/format/UnicodeFormat$Directive;I)Ljava/lang/Void;", "", "nonPlainCharacters", "Ljava/util/List;", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class Unicode3 {
    private static final List<Character> nonPlainCharacters = _Collections.m28174H0(_Collections.m28172F0(new PrimitiveRanges('a', 'z'), new PrimitiveRanges('A', 'Z')), Collections4.m28627p('[', ']', Character.valueOf(CoreConstants.SINGLE_QUOTE_CHAR)));

    @Unicode
    public static final void byUnicodePattern(DateTimeFormatBuilder dateTimeFormatBuilder, String pattern) {
        Intrinsics3.m34267g(dateTimeFormatBuilder, "<this>");
        Intrinsics3.m34267g(pattern, "pattern");
        byUnicodePattern$rec(dateTimeFormatBuilder, Unicode2.INSTANCE.parse(pattern));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void byUnicodePattern$rec(DateTimeFormatBuilder dateTimeFormatBuilder, Unicode2 unicode2) {
        if (unicode2 instanceof Unicode2.StringLiteral) {
            dateTimeFormatBuilder.chars(((Unicode2.StringLiteral) unicode2).getLiteral());
            return;
        }
        if (unicode2 instanceof Unicode2.Sequence) {
            Iterator<T> it = ((Unicode2.Sequence) unicode2).getFormats().iterator();
            while (it.hasNext()) {
                byUnicodePattern$rec(dateTimeFormatBuilder, (Unicode2) it.next());
            }
            return;
        }
        if (unicode2 instanceof Unicode2.OptionalGroup) {
            DateTimeFormatBuilder3.alternativeParsing(dateTimeFormatBuilder, new Function1[]{Unicode4.INSTANCE}, new Unicode5(unicode2));
            return;
        }
        if (unicode2 instanceof Unicode2.Directive) {
            Unicode2.Directive directive = (Unicode2.Directive) unicode2;
            if (directive instanceof Unicode2.Directive.TimeBased) {
                if (dateTimeFormatBuilder instanceof DateTimeFormatBuilder.WithTime) {
                    ((Unicode2.Directive.TimeBased) unicode2).mo41033addToFormat((DateTimeFormatBuilder.WithTime) dateTimeFormatBuilder);
                    return;
                }
                throw new IllegalArgumentException(("A time-based directive " + unicode2 + " was used in a format builder that doesn't support time components").toString());
            }
            if (directive instanceof Unicode2.Directive.DateBased) {
                if (dateTimeFormatBuilder instanceof DateTimeFormatBuilder.WithDate) {
                    ((Unicode2.Directive.DateBased) unicode2).mo41031addToFormat((DateTimeFormatBuilder.WithDate) dateTimeFormatBuilder);
                    return;
                }
                throw new IllegalArgumentException(("A date-based directive " + unicode2 + " was used in a format builder that doesn't support date components").toString());
            }
            if (directive instanceof Unicode2.Directive.ZoneBased) {
                if (dateTimeFormatBuilder instanceof DateTimeFormatBuilder.WithDateTimeComponents) {
                    ((Unicode2.Directive.ZoneBased) unicode2).mo41034addToFormat((DateTimeFormatBuilder.WithDateTimeComponents) dateTimeFormatBuilder);
                    return;
                }
                throw new IllegalArgumentException(("A time-zone-based directive " + unicode2 + " was used in a format builder that doesn't support time-zone components").toString());
            }
            if (!(directive instanceof Unicode2.Directive.OffsetBased)) {
                if (directive instanceof Unicode6) {
                    throw new IllegalArgumentException("The meaning of the directive '" + unicode2 + "' is unknown");
                }
                return;
            }
            if (dateTimeFormatBuilder instanceof DateTimeFormatBuilder.WithUtcOffset) {
                ((Unicode2.Directive.OffsetBased) unicode2).mo41032addToFormat((DateTimeFormatBuilder.WithUtcOffset) dateTimeFormatBuilder);
                return;
            }
            throw new IllegalArgumentException(("A UTC-offset-based directive " + unicode2 + " was used in a format builder that doesn't support UTC offset components").toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void localizedDirective(Unicode2.Directive directive, String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append("The directive '");
        sb.append(directive);
        sb.append("' is locale-dependent, but locales are not supported in Kotlin");
        if (str != null) {
            str2 = ". " + str;
        } else {
            str2 = "";
        }
        sb.append(str2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ Void localizedDirective$default(Unicode2.Directive directive, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return localizedDirective(directive, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unicode2 unicodeDirective(char c10, int i10) {
        if (c10 == 'G') {
            return new Unicode2.Directive.DateBased.Era(i10);
        }
        if (c10 == 'y') {
            return new Unicode2.Directive.DateBased.YearOfEra(i10);
        }
        if (c10 == 'Y') {
            return new Unicode2.Directive.DateBased.WeekBasedYear(i10);
        }
        if (c10 == 'u') {
            return new Unicode2.Directive.DateBased.Year(i10);
        }
        if (c10 == 'U') {
            return new Unicode2.Directive.DateBased.CyclicYearName(i10);
        }
        if (c10 == 'r') {
            return new Unicode2.Directive.DateBased.RelatedGregorianYear(i10);
        }
        if (c10 == 'Q') {
            return new Unicode2.Directive.DateBased.QuarterOfYear(i10);
        }
        if (c10 == 'q') {
            return new Unicode2.Directive.DateBased.StandaloneQuarterOfYear(i10);
        }
        if (c10 == 'M') {
            return new Unicode2.Directive.DateBased.MonthOfYear(i10);
        }
        if (c10 == 'L') {
            return new Unicode2.Directive.DateBased.StandaloneMonthOfYear(i10);
        }
        if (c10 == 'w') {
            return new Unicode2.Directive.DateBased.WeekOfWeekBasedYear(i10);
        }
        if (c10 == 'W') {
            return new Unicode2.Directive.DateBased.WeekOfMonth(i10);
        }
        if (c10 == 'd') {
            return new Unicode2.Directive.DateBased.DayOfMonth(i10);
        }
        if (c10 == 'D') {
            return new Unicode2.Directive.DateBased.DayOfYear(i10);
        }
        if (c10 == 'F') {
            return new Unicode2.Directive.DateBased.DayOfWeekInMonth(i10);
        }
        if (c10 == 'g') {
            return new Unicode2.Directive.DateBased.ModifiedJulianDay(i10);
        }
        if (c10 == 'E') {
            return new Unicode2.Directive.DateBased.DayOfWeek(i10);
        }
        if (c10 == 'e') {
            return new Unicode2.Directive.DateBased.LocalizedDayOfWeek(i10);
        }
        if (c10 == 'c') {
            return new Unicode2.Directive.DateBased.StandaloneLocalizedDayOfWeek(i10);
        }
        if (c10 == 'a') {
            return new Unicode2.Directive.TimeBased.AmPmMarker(i10);
        }
        if (c10 == 'h') {
            return new Unicode2.Directive.TimeBased.AmPmHourOfDay(i10);
        }
        if (c10 == 'H') {
            return new Unicode2.Directive.TimeBased.HourOfDay(i10);
        }
        if (c10 == 'm') {
            return new Unicode2.Directive.TimeBased.MinuteOfHour(i10);
        }
        if (c10 == 's') {
            return new Unicode2.Directive.TimeBased.WithSecondPrecision.SecondOfMinute(i10);
        }
        if (c10 == 'S') {
            return new Unicode2.Directive.TimeBased.WithSubsecondPrecision.FractionOfSecond(i10);
        }
        if (c10 == 'A') {
            return new Unicode2.Directive.TimeBased.WithSubsecondPrecision.MilliOfDay(i10);
        }
        if (c10 == 'n') {
            return new Unicode2.Directive.TimeBased.WithSubsecondPrecision.NanoOfSecond(i10);
        }
        if (c10 == 'N') {
            return new Unicode2.Directive.TimeBased.WithSubsecondPrecision.NanoOfDay(i10);
        }
        if (c10 == 'V') {
            return new Unicode2.Directive.ZoneBased.TimeZoneId(i10);
        }
        if (c10 == 'v') {
            return new Unicode2.Directive.ZoneBased.GenericTimeZoneName(i10);
        }
        if (c10 == 'z') {
            return new Unicode2.Directive.ZoneBased.TimeZoneName(i10);
        }
        if (c10 == 'O') {
            return new Unicode2.Directive.OffsetBased.LocalizedZoneOffset(i10);
        }
        if (c10 == 'X') {
            return new Unicode2.Directive.OffsetBased.ZoneOffset1(i10);
        }
        if (c10 == 'x') {
            return new Unicode2.Directive.OffsetBased.ZoneOffset2(i10);
        }
        return c10 == 'Z' ? new Unicode2.Directive.OffsetBased.ZoneOffset3(i10) : new Unicode6(c10, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void unknownLength(Unicode2.Directive directive) {
        throw new IllegalArgumentException("Unknown length " + directive.getFormatLength() + " for the " + directive.getFormatLetter() + " directive");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void unsupportedDirective(String str, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append("kotlinx.datetime formatting does not support the ");
        sb.append(str);
        sb.append(" field. ");
        if (str2 != null) {
            str3 = str2 + ' ';
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append("Please report your use case to https://github.com/Kotlin/kotlinx-datetime/issues");
        throw new UnsupportedOperationException(sb.toString());
    }

    public static /* synthetic */ Void unsupportedDirective$default(String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return unsupportedDirective(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void unsupportedPadding(Unicode2.Directive directive, int i10) {
        throw new UnsupportedOperationException("Padding do " + i10 + " digits is not supported for the " + directive.getFormatLetter() + " directive");
    }
}
