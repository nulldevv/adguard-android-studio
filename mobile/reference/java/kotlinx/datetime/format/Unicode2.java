package kotlinx.datetime.format;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.List;
import p139N8.StringsJVM;
import p323e7.ExceptionsH;
import p334f7.Collections4;
import p334f7.MutableCollections;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat, reason: use source file name */
/* JADX INFO: compiled from: Unicode.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u0000 \u00022\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat;", "", "Companion", "Directive", "OptionalGroup", "Sequence", "StringLiteral", "Lkotlinx/datetime/format/UnicodeFormat$Directive;", "Lkotlinx/datetime/format/UnicodeFormat$OptionalGroup;", "Lkotlinx/datetime/format/UnicodeFormat$Sequence;", "Lkotlinx/datetime/format/UnicodeFormat$StringLiteral;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
public interface Unicode2 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Companion, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Unicode.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Companion;", "", "()V", "parse", "Lkotlinx/datetime/format/UnicodeFormat;", "pattern", "", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final Unicode2 parse(String pattern) {
            List list;
            List list2;
            Intrinsics3.m34267g(pattern, "pattern");
            List listM28630s = Collections4.m28630s(new ArrayList());
            int length = pattern.length();
            int i10 = 0;
            boolean z9 = false;
            String str = "";
            Character chValueOf = null;
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = pattern.charAt(i11);
                if (chValueOf != null && cCharAt == chValueOf.charValue()) {
                    i10++;
                } else if (!z9) {
                    if (i10 > 0) {
                        List list3 = (List) _Collections.m28225w0(listM28630s);
                        if (list3 != null) {
                            Intrinsics3.m34264d(chValueOf);
                            list3.add(Unicode3.unicodeDirective(chValueOf.charValue(), i10));
                        }
                        i10 = 0;
                        chValueOf = null;
                    }
                    if (Unicode3.nonPlainCharacters.contains(Character.valueOf(cCharAt))) {
                        if (!Intrinsics3.m34262b(str, "")) {
                            List list4 = (List) _Collections.m28225w0(listM28630s);
                            if (list4 != null) {
                                list4.add(new StringLiteral(str));
                            }
                            str = "";
                        }
                        if (cCharAt == '\'') {
                            z9 = true;
                            str = "";
                        } else if (cCharAt == '[') {
                            listM28630s.add(new ArrayList());
                        } else if (cCharAt == ']') {
                            List list5 = (List) MutableCollections.m28649L(listM28630s);
                            if (list5 == null) {
                                throw new IllegalArgumentException("Unmatched closing bracket");
                            }
                            List list6 = (List) _Collections.m28225w0(listM28630s);
                            if (list6 != null) {
                                list6.add(new OptionalGroup(new Sequence(list5)));
                            }
                        } else {
                            chValueOf = Character.valueOf(cCharAt);
                            i10 = 1;
                        }
                    } else {
                        str = str + cCharAt;
                    }
                } else if (cCharAt == '\'') {
                    List list7 = (List) _Collections.m28225w0(listM28630s);
                    if (list7 != null) {
                        if (str.length() == 0) {
                            str = "'";
                        }
                        list7.add(new StringLiteral(str));
                    }
                    z9 = false;
                    str = "";
                } else {
                    str = str + cCharAt;
                }
            }
            if (i10 > 0 && (list2 = (List) _Collections.m28225w0(listM28630s)) != null) {
                Intrinsics3.m34264d(chValueOf);
                list2.add(Unicode3.unicodeDirective(chValueOf.charValue(), i10));
            }
            if (!Intrinsics3.m34262b(str, "") && (list = (List) _Collections.m28225w0(listM28630s)) != null) {
                list.add(new StringLiteral(str));
            }
            List list8 = (List) MutableCollections.m28649L(listM28630s);
            if (list8 != null) {
                return new Sequence(list8);
            }
            throw new IllegalArgumentException("Unmatched opening bracket");
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive */
    /* JADX INFO: compiled from: Unicode.kt */
    @Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0012\u0013\u0014\u0015B\u0007\b\u0004¢\u0006\u0002\u0010\u0002J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\u0082\u0001\u0005\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive;", "Lkotlinx/datetime/format/UnicodeFormat;", "()V", "formatLength", "", "getFormatLength", "()I", "formatLetter", "", "getFormatLetter", "()C", "equals", "", "other", "", "hashCode", "toString", "", "DateBased", "OffsetBased", "TimeBased", "ZoneBased", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$OffsetBased;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$ZoneBased;", "Lkotlinx/datetime/format/UnknownUnicodeDirective;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static abstract class Directive implements Unicode2 {

        /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$DateBased */
        /* JADX INFO: compiled from: Unicode.kt */
        @Metadata(m34208d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0013\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0013\u001c\u001d\u001e\u001f !\"#$%&'()*+,-.¨\u0006/"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "Lkotlinx/datetime/format/UnicodeFormat$Directive;", "<init>", "()V", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "builder", "Le7/E;", "addToFormat", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;)V", "CyclicYearName", "DayOfMonth", "DayOfWeek", "DayOfWeekInMonth", "DayOfYear", "Era", "LocalizedDayOfWeek", "ModifiedJulianDay", "MonthOfYear", "QuarterOfYear", "RelatedGregorianYear", "StandaloneLocalizedDayOfWeek", "StandaloneMonthOfYear", "StandaloneQuarterOfYear", "WeekBasedYear", "WeekOfMonth", "WeekOfWeekBasedYear", "Year", "YearOfEra", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$CyclicYearName;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$DayOfMonth;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$DayOfWeek;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$DayOfWeekInMonth;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$DayOfYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$Era;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$LocalizedDayOfWeek;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$ModifiedJulianDay;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$MonthOfYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$QuarterOfYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$RelatedGregorianYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$StandaloneLocalizedDayOfWeek;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$StandaloneMonthOfYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$StandaloneQuarterOfYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$WeekBasedYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$WeekOfMonth;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$WeekOfWeekBasedYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$Year;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$YearOfEra;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static abstract class DateBased extends Directive {

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$CyclicYearName */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$CyclicYearName;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "formatLength", "", "(I)V", "getFormatLength", "()I", "formatLetter", "", "getFormatLetter", "()C", "addToFormat", "", "builder", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
            public static final class CyclicYearName extends DateBased {
                private final int formatLength;
                private final char formatLetter;

                public CyclicYearName(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'U';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.DateBased
                /* JADX INFO: renamed from: addToFormat, reason: merged with bridge method [inline-methods] */
                public Void mo41031addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    Unicode3.unsupportedDirective$default("cyclic-year", null, 2, null);
                    throw new ExceptionsH();
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$DayOfMonth */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$DayOfMonth;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "", "formatLength", "<init>", "(I)V", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "builder", "Le7/E;", "addToFormat", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;)V", "I", "getFormatLength", "()I", "", "formatLetter", "C", "getFormatLetter", "()C", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class DayOfMonth extends DateBased {
                private final int formatLength;
                private final char formatLetter;

                public DayOfMonth(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'd';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.DateBased
                /* JADX INFO: renamed from: addToFormat */
                public void mo41031addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    int formatLength = getFormatLength();
                    if (formatLength == 1) {
                        builder.dayOfMonth(DateTimeFormat5.NONE);
                    } else if (formatLength == 2) {
                        builder.dayOfMonth(DateTimeFormat5.ZERO);
                    } else {
                        Unicode3.unknownLength(this);
                        throw new ExceptionsH();
                    }
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$DayOfWeek */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$DayOfWeek;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "formatLength", "", "(I)V", "getFormatLength", "()I", "formatLetter", "", "getFormatLetter", "()C", "addToFormat", "", "builder", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
            public static final class DayOfWeek extends DateBased {
                private final int formatLength;
                private final char formatLetter;

                public DayOfWeek(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'E';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.DateBased
                /* JADX INFO: renamed from: addToFormat, reason: merged with bridge method [inline-methods] */
                public Void mo41031addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    Unicode3.localizedDirective$default(this, null, 1, null);
                    throw new ExceptionsH();
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$DayOfWeekInMonth */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$DayOfWeekInMonth;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "formatLength", "", "(I)V", "getFormatLength", "()I", "formatLetter", "", "getFormatLetter", "()C", "addToFormat", "", "builder", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
            public static final class DayOfWeekInMonth extends DateBased {
                private final int formatLength;
                private final char formatLetter;

                public DayOfWeekInMonth(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'F';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.DateBased
                /* JADX INFO: renamed from: addToFormat, reason: merged with bridge method [inline-methods] */
                public Void mo41031addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    Unicode3.unsupportedDirective$default("day-of-week-in-month", null, 2, null);
                    throw new ExceptionsH();
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$DayOfYear */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$DayOfYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "", "formatLength", "<init>", "(I)V", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "builder", "Le7/E;", "addToFormat", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;)V", "I", "getFormatLength", "()I", "", "formatLetter", "C", "getFormatLetter", "()C", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class DayOfYear extends DateBased {
                private final int formatLength;
                private final char formatLetter;

                public DayOfYear(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'D';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.DateBased
                /* JADX INFO: renamed from: addToFormat */
                public void mo41031addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    int formatLength = getFormatLength();
                    if (formatLength == 1) {
                        builder.dayOfYear(DateTimeFormat5.NONE);
                    } else if (formatLength == 3) {
                        builder.dayOfYear(DateTimeFormat5.ZERO);
                    } else {
                        Unicode3.unknownLength(this);
                        throw new ExceptionsH();
                    }
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$Era */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$Era;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "formatLength", "", "(I)V", "getFormatLength", "()I", "formatLetter", "", "getFormatLetter", "()C", "addToFormat", "", "builder", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
            public static final class Era extends DateBased {
                private final int formatLength;
                private final char formatLetter;

                public Era(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'G';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.DateBased
                /* JADX INFO: renamed from: addToFormat, reason: merged with bridge method [inline-methods] */
                public Void mo41031addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    Unicode3.localizedDirective$default(this, null, 1, null);
                    throw new ExceptionsH();
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$LocalizedDayOfWeek */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$LocalizedDayOfWeek;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "formatLength", "", "(I)V", "getFormatLength", "()I", "formatLetter", "", "getFormatLetter", "()C", "addToFormat", "", "builder", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
            public static final class LocalizedDayOfWeek extends DateBased {
                private final int formatLength;
                private final char formatLetter;

                public LocalizedDayOfWeek(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'e';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.DateBased
                /* JADX INFO: renamed from: addToFormat, reason: merged with bridge method [inline-methods] */
                public Void mo41031addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    Unicode3.localizedDirective$default(this, null, 1, null);
                    throw new ExceptionsH();
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$ModifiedJulianDay */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$ModifiedJulianDay;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "formatLength", "", "(I)V", "getFormatLength", "()I", "formatLetter", "", "getFormatLetter", "()C", "addToFormat", "", "builder", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
            public static final class ModifiedJulianDay extends DateBased {
                private final int formatLength;
                private final char formatLetter;

                public ModifiedJulianDay(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'g';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.DateBased
                /* JADX INFO: renamed from: addToFormat, reason: merged with bridge method [inline-methods] */
                public Void mo41031addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    Unicode3.unsupportedDirective$default("modified-julian-day", null, 2, null);
                    throw new ExceptionsH();
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$MonthOfYear */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$MonthOfYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "", "formatLength", "<init>", "(I)V", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "builder", "Le7/E;", "addToFormat", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;)V", "I", "getFormatLength", "()I", "", "formatLetter", "C", "getFormatLetter", "()C", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class MonthOfYear extends DateBased {
                private final int formatLength;
                private final char formatLetter;

                public MonthOfYear(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'M';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.DateBased
                /* JADX INFO: renamed from: addToFormat */
                public void mo41031addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    int formatLength = getFormatLength();
                    if (formatLength == 1) {
                        builder.monthNumber(DateTimeFormat5.NONE);
                        return;
                    }
                    if (formatLength == 2) {
                        builder.monthNumber(DateTimeFormat5.ZERO);
                    } else {
                        if (formatLength == 3 || formatLength == 4 || formatLength == 5) {
                            Unicode3.localizedDirective$default(this, null, 1, null);
                            throw new ExceptionsH();
                        }
                        Unicode3.unknownLength(this);
                        throw new ExceptionsH();
                    }
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$QuarterOfYear */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$QuarterOfYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "", "formatLength", "<init>", "(I)V", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "builder", "Le7/E;", "addToFormat", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;)V", "I", "getFormatLength", "()I", "", "formatLetter", "C", "getFormatLetter", "()C", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class QuarterOfYear extends DateBased {
                private final int formatLength;
                private final char formatLetter;

                public QuarterOfYear(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'Q';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.DateBased
                /* JADX INFO: renamed from: addToFormat */
                public void mo41031addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    int formatLength = getFormatLength();
                    if (formatLength == 1 || formatLength == 2) {
                        Unicode3.unsupportedDirective$default("quarter-of-year", null, 2, null);
                        throw new ExceptionsH();
                    }
                    if (formatLength == 3 || formatLength == 4 || formatLength == 5) {
                        Unicode3.localizedDirective$default(this, null, 1, null);
                        throw new ExceptionsH();
                    }
                    Unicode3.unknownLength(this);
                    throw new ExceptionsH();
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$RelatedGregorianYear */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$RelatedGregorianYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "formatLength", "", "(I)V", "getFormatLength", "()I", "formatLetter", "", "getFormatLetter", "()C", "addToFormat", "", "builder", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
            public static final class RelatedGregorianYear extends DateBased {
                private final int formatLength;
                private final char formatLetter;

                public RelatedGregorianYear(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'r';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.DateBased
                /* JADX INFO: renamed from: addToFormat, reason: merged with bridge method [inline-methods] */
                public Void mo41031addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    Unicode3.unsupportedDirective$default("related-gregorian-year", null, 2, null);
                    throw new ExceptionsH();
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$StandaloneLocalizedDayOfWeek */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$StandaloneLocalizedDayOfWeek;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "formatLength", "", "(I)V", "getFormatLength", "()I", "formatLetter", "", "getFormatLetter", "()C", "addToFormat", "", "builder", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
            public static final class StandaloneLocalizedDayOfWeek extends DateBased {
                private final int formatLength;
                private final char formatLetter;

                public StandaloneLocalizedDayOfWeek(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'c';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.DateBased
                /* JADX INFO: renamed from: addToFormat, reason: merged with bridge method [inline-methods] */
                public Void mo41031addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    Unicode3.localizedDirective$default(this, null, 1, null);
                    throw new ExceptionsH();
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$StandaloneMonthOfYear */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$StandaloneMonthOfYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "", "formatLength", "<init>", "(I)V", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "builder", "Le7/E;", "addToFormat", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;)V", "I", "getFormatLength", "()I", "", "formatLetter", "C", "getFormatLetter", "()C", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class StandaloneMonthOfYear extends DateBased {
                private final int formatLength;
                private final char formatLetter;

                public StandaloneMonthOfYear(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'L';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.DateBased
                /* JADX INFO: renamed from: addToFormat */
                public void mo41031addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    int formatLength = getFormatLength();
                    if (formatLength == 1) {
                        builder.monthNumber(DateTimeFormat5.NONE);
                        return;
                    }
                    if (formatLength == 2) {
                        builder.monthNumber(DateTimeFormat5.ZERO);
                    } else {
                        if (formatLength == 3 || formatLength == 4 || formatLength == 5) {
                            Unicode3.localizedDirective$default(this, null, 1, null);
                            throw new ExceptionsH();
                        }
                        Unicode3.unknownLength(this);
                        throw new ExceptionsH();
                    }
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$StandaloneQuarterOfYear */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$StandaloneQuarterOfYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "", "formatLength", "<init>", "(I)V", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "builder", "Le7/E;", "addToFormat", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;)V", "I", "getFormatLength", "()I", "", "formatLetter", "C", "getFormatLetter", "()C", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class StandaloneQuarterOfYear extends DateBased {
                private final int formatLength;
                private final char formatLetter;

                public StandaloneQuarterOfYear(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'q';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.DateBased
                /* JADX INFO: renamed from: addToFormat */
                public void mo41031addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    int formatLength = getFormatLength();
                    if (formatLength == 1 || formatLength == 2) {
                        Unicode3.unsupportedDirective$default("standalone-quarter-of-year", null, 2, null);
                        throw new ExceptionsH();
                    }
                    if (formatLength == 3 || formatLength == 4 || formatLength == 5) {
                        Unicode3.localizedDirective$default(this, null, 1, null);
                        throw new ExceptionsH();
                    }
                    Unicode3.unknownLength(this);
                    throw new ExceptionsH();
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$WeekBasedYear */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$WeekBasedYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "formatLength", "", "(I)V", "getFormatLength", "()I", "formatLetter", "", "getFormatLetter", "()C", "addToFormat", "", "builder", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
            public static final class WeekBasedYear extends DateBased {
                private final int formatLength;
                private final char formatLetter;

                public WeekBasedYear(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'Y';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.DateBased
                /* JADX INFO: renamed from: addToFormat, reason: merged with bridge method [inline-methods] */
                public Void mo41031addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    Unicode3.unsupportedDirective$default("week-based-year", null, 2, null);
                    throw new ExceptionsH();
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$WeekOfMonth */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$WeekOfMonth;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "formatLength", "", "(I)V", "getFormatLength", "()I", "formatLetter", "", "getFormatLetter", "()C", "addToFormat", "", "builder", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
            public static final class WeekOfMonth extends DateBased {
                private final int formatLength;
                private final char formatLetter;

                public WeekOfMonth(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'W';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.DateBased
                /* JADX INFO: renamed from: addToFormat, reason: merged with bridge method [inline-methods] */
                public Void mo41031addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    Unicode3.unsupportedDirective$default("week-of-month", null, 2, null);
                    throw new ExceptionsH();
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$WeekOfWeekBasedYear */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$WeekOfWeekBasedYear;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "formatLength", "", "(I)V", "getFormatLength", "()I", "formatLetter", "", "getFormatLetter", "()C", "addToFormat", "", "builder", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
            public static final class WeekOfWeekBasedYear extends DateBased {
                private final int formatLength;
                private final char formatLetter;

                public WeekOfWeekBasedYear(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'w';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.DateBased
                /* JADX INFO: renamed from: addToFormat, reason: merged with bridge method [inline-methods] */
                public Void mo41031addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    Unicode3.unsupportedDirective$default("week-of-week-based-year", null, 2, null);
                    throw new ExceptionsH();
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$Year */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$Year;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "", "formatLength", "<init>", "(I)V", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "builder", "Le7/E;", "addToFormat", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;)V", "I", "getFormatLength", "()I", "", "formatLetter", "C", "getFormatLetter", "()C", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class Year extends DateBased {
                private final int formatLength;
                private final char formatLetter;

                public Year(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'u';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.DateBased
                /* JADX INFO: renamed from: addToFormat */
                public void mo41031addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    int formatLength = getFormatLength();
                    if (formatLength == 1) {
                        builder.year(DateTimeFormat5.NONE);
                        return;
                    }
                    if (formatLength == 2) {
                        builder.yearTwoDigits(2000);
                        return;
                    }
                    if (formatLength == 3) {
                        Unicode3.unsupportedPadding(this, getFormatLength());
                        throw new ExceptionsH();
                    }
                    if (formatLength == 4) {
                        builder.year(DateTimeFormat5.ZERO);
                    } else {
                        Unicode3.unsupportedPadding(this, getFormatLength());
                        throw new ExceptionsH();
                    }
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$YearOfEra */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased$YearOfEra;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$DateBased;", "", "formatLength", "<init>", "(I)V", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "builder", "Le7/E;", "addToFormat", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;)V", "I", "getFormatLength", "()I", "", "formatLetter", "C", "getFormatLetter", "()C", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class YearOfEra extends DateBased {
                private final int formatLength;
                private final char formatLetter;

                public YearOfEra(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'y';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.DateBased
                /* JADX INFO: renamed from: addToFormat */
                public void mo41031addToFormat(DateTimeFormatBuilder.WithDate builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    int formatLength = getFormatLength();
                    if (formatLength == 1) {
                        LocalDateFormatKt.yearOfEra(builder, DateTimeFormat5.NONE);
                        return;
                    }
                    if (formatLength == 2) {
                        LocalDateFormatKt.yearOfEraTwoDigits(builder, 2000);
                        return;
                    }
                    if (formatLength == 3) {
                        Unicode3.unsupportedPadding(this, getFormatLength());
                        throw new ExceptionsH();
                    }
                    if (formatLength == 4) {
                        LocalDateFormatKt.yearOfEra(builder, DateTimeFormat5.ZERO);
                    } else {
                        Unicode3.unsupportedPadding(this, getFormatLength());
                        throw new ExceptionsH();
                    }
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            public /* synthetic */ DateBased(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: addToFormat */
            public abstract void mo41031addToFormat(DateTimeFormatBuilder.WithDate builder);

            private DateBased() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased */
        /* JADX INFO: compiled from: Unicode.kt */
        @Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0012\u0013\u0014\u0015B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\u000bJ!\u0010\u0010\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0001\u0004\u0016\u0017\u0018\u0019¨\u0006\u001a"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$OffsetBased;", "Lkotlinx/datetime/format/UnicodeFormat$Directive;", "<init>", "()V", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;", "builder", "Le7/E;", "addToFormat", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;)V", "Lkotlinx/datetime/format/WhenToOutput;", "outputMinutes", "()Lkotlinx/datetime/format/WhenToOutput;", "outputSeconds", "", "zOnZero", "useSeparator", TypedValues.Cycle.S_WAVE_OFFSET, "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;ZZ)V", "LocalizedZoneOffset", "ZoneOffset1", "ZoneOffset2", "ZoneOffset3", "Lkotlinx/datetime/format/UnicodeFormat$Directive$OffsetBased$LocalizedZoneOffset;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$OffsetBased$ZoneOffset1;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$OffsetBased$ZoneOffset2;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$OffsetBased$ZoneOffset3;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static abstract class OffsetBased extends Directive {

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$LocalizedZoneOffset */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$OffsetBased$LocalizedZoneOffset;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$OffsetBased;", "formatLength", "", "(I)V", "getFormatLength", "()I", "formatLetter", "", "getFormatLetter", "()C", "addToFormat", "", "builder", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;", "outputMinutes", "Lkotlinx/datetime/format/WhenToOutput;", "outputSeconds", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
            public static final class LocalizedZoneOffset extends OffsetBased {
                private final int formatLength;
                private final char formatLetter;

                public LocalizedZoneOffset(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'O';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.OffsetBased
                public WhenToOutput outputMinutes() {
                    Unicode3.localizedDirective$default(this, null, 1, null);
                    throw new ExceptionsH();
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.OffsetBased
                public WhenToOutput outputSeconds() {
                    Unicode3.localizedDirective$default(this, null, 1, null);
                    throw new ExceptionsH();
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.OffsetBased
                /* JADX INFO: renamed from: addToFormat, reason: merged with bridge method [inline-methods] */
                public Void mo41032addToFormat(DateTimeFormatBuilder.WithUtcOffset builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    Unicode3.localizedDirective$default(this, null, 1, null);
                    throw new ExceptionsH();
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$ZoneOffset1 */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128\u0016X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$OffsetBased$ZoneOffset1;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$OffsetBased;", "", "formatLength", "<init>", "(I)V", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;", "builder", "Le7/E;", "addToFormat", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;)V", "Lkotlinx/datetime/format/WhenToOutput;", "outputMinutes", "()Lkotlinx/datetime/format/WhenToOutput;", "outputSeconds", "I", "getFormatLength", "()I", "", "formatLetter", "C", "getFormatLetter", "()C", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class ZoneOffset1 extends OffsetBased {
                private final int formatLength;
                private final char formatLetter;

                public ZoneOffset1(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'X';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.OffsetBased
                /* JADX INFO: renamed from: addToFormat */
                public void mo41032addToFormat(DateTimeFormatBuilder.WithUtcOffset builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    int formatLength = getFormatLength();
                    if (formatLength == 1) {
                        offset(builder, true, false);
                        return;
                    }
                    if (formatLength == 2) {
                        offset(builder, true, false);
                        return;
                    }
                    if (formatLength == 3) {
                        offset(builder, true, true);
                        return;
                    }
                    if (formatLength == 4) {
                        offset(builder, true, false);
                    } else if (formatLength == 5) {
                        offset(builder, true, true);
                    } else {
                        Unicode3.unknownLength(this);
                        throw new ExceptionsH();
                    }
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.OffsetBased
                public WhenToOutput outputMinutes() {
                    return getFormatLength() == 1 ? WhenToOutput.IF_NONZERO : WhenToOutput.ALWAYS;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.OffsetBased
                public WhenToOutput outputSeconds() {
                    return getFormatLength() <= 3 ? WhenToOutput.NEVER : WhenToOutput.IF_NONZERO;
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$ZoneOffset2 */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128\u0016X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$OffsetBased$ZoneOffset2;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$OffsetBased;", "", "formatLength", "<init>", "(I)V", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;", "builder", "Le7/E;", "addToFormat", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;)V", "Lkotlinx/datetime/format/WhenToOutput;", "outputMinutes", "()Lkotlinx/datetime/format/WhenToOutput;", "outputSeconds", "I", "getFormatLength", "()I", "", "formatLetter", "C", "getFormatLetter", "()C", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class ZoneOffset2 extends OffsetBased {
                private final int formatLength;
                private final char formatLetter;

                public ZoneOffset2(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'x';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.OffsetBased
                /* JADX INFO: renamed from: addToFormat */
                public void mo41032addToFormat(DateTimeFormatBuilder.WithUtcOffset builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    int formatLength = getFormatLength();
                    if (formatLength == 1) {
                        offset(builder, false, false);
                        return;
                    }
                    if (formatLength == 2) {
                        offset(builder, false, false);
                        return;
                    }
                    if (formatLength == 3) {
                        offset(builder, false, true);
                        return;
                    }
                    if (formatLength == 4) {
                        offset(builder, false, false);
                    } else if (formatLength == 5) {
                        offset(builder, false, true);
                    } else {
                        Unicode3.unknownLength(this);
                        throw new ExceptionsH();
                    }
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.OffsetBased
                public WhenToOutput outputMinutes() {
                    return getFormatLength() == 1 ? WhenToOutput.IF_NONZERO : WhenToOutput.ALWAYS;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.OffsetBased
                public WhenToOutput outputSeconds() {
                    return getFormatLength() <= 3 ? WhenToOutput.NEVER : WhenToOutput.IF_NONZERO;
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$ZoneOffset3 */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128\u0016X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$OffsetBased$ZoneOffset3;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$OffsetBased;", "", "formatLength", "<init>", "(I)V", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;", "builder", "Le7/E;", "addToFormat", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;)V", "Lkotlinx/datetime/format/WhenToOutput;", "outputMinutes", "()Lkotlinx/datetime/format/WhenToOutput;", "outputSeconds", "I", "getFormatLength", "()I", "", "formatLetter", "C", "getFormatLetter", "()C", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class ZoneOffset3 extends OffsetBased {
                private final int formatLength;
                private final char formatLetter;

                public ZoneOffset3(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'Z';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.OffsetBased
                /* JADX INFO: renamed from: addToFormat */
                public void mo41032addToFormat(DateTimeFormatBuilder.WithUtcOffset builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    int formatLength = getFormatLength();
                    if (formatLength == 1 || formatLength == 2 || formatLength == 3) {
                        offset(builder, false, false);
                        return;
                    }
                    if (formatLength == 4) {
                        new LocalizedZoneOffset(4).mo41032addToFormat(builder);
                        throw new ExceptionsH();
                    }
                    if (formatLength == 5) {
                        offset(builder, false, true);
                    } else {
                        Unicode3.unknownLength(this);
                        throw new ExceptionsH();
                    }
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.OffsetBased
                public WhenToOutput outputMinutes() {
                    return WhenToOutput.ALWAYS;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.OffsetBased
                public WhenToOutput outputSeconds() {
                    return getFormatLength() <= 3 ? WhenToOutput.NEVER : WhenToOutput.IF_NONZERO;
                }
            }

            public /* synthetic */ OffsetBased(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: addToFormat */
            public abstract void mo41032addToFormat(DateTimeFormatBuilder.WithUtcOffset builder);

            public final void offset(DateTimeFormatBuilder.WithUtcOffset withUtcOffset, boolean z9, boolean z10) {
                Intrinsics3.m34267g(withUtcOffset, "<this>");
                UtcOffsetFormatKt.isoOffset(withUtcOffset, z9, z10, outputMinutes(), outputSeconds());
            }

            public abstract WhenToOutput outputMinutes();

            public abstract WhenToOutput outputSeconds();

            private OffsetBased() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased */
        /* JADX INFO: compiled from: Unicode.kt */
        @Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\t\n\u000b\f\r\u000eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0005\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased;", "Lkotlinx/datetime/format/UnicodeFormat$Directive;", "<init>", "()V", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "builder", "Le7/E;", "addToFormat", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;)V", "AmPmHourOfDay", "AmPmMarker", "HourOfDay", "MinuteOfHour", "WithSecondPrecision", "WithSubsecondPrecision", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$AmPmHourOfDay;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$AmPmMarker;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$HourOfDay;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$MinuteOfHour;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSecondPrecision;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static abstract class TimeBased extends Directive {

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$AmPmHourOfDay */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$AmPmHourOfDay;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased;", "formatLength", "", "(I)V", "getFormatLength", "()I", "formatLetter", "", "getFormatLetter", "()C", "addToFormat", "", "builder", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
            public static final class AmPmHourOfDay extends TimeBased {
                private final int formatLength;
                private final char formatLetter;

                public AmPmHourOfDay(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'h';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.TimeBased
                /* JADX INFO: renamed from: addToFormat, reason: merged with bridge method [inline-methods] */
                public Void mo41033addToFormat(DateTimeFormatBuilder.WithTime builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    Unicode3.localizedDirective$default(this, null, 1, null);
                    throw new ExceptionsH();
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$AmPmMarker */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$AmPmMarker;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased;", "formatLength", "", "(I)V", "getFormatLength", "()I", "formatLetter", "", "getFormatLetter", "()C", "addToFormat", "", "builder", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
            public static final class AmPmMarker extends TimeBased {
                private final int formatLength;
                private final char formatLetter;

                public AmPmMarker(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'a';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.TimeBased
                /* JADX INFO: renamed from: addToFormat, reason: merged with bridge method [inline-methods] */
                public Void mo41033addToFormat(DateTimeFormatBuilder.WithTime builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    Unicode3.localizedDirective$default(this, null, 1, null);
                    throw new ExceptionsH();
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$HourOfDay */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$HourOfDay;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased;", "", "formatLength", "<init>", "(I)V", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "builder", "Le7/E;", "addToFormat", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;)V", "I", "getFormatLength", "()I", "", "formatLetter", "C", "getFormatLetter", "()C", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class HourOfDay extends TimeBased {
                private final int formatLength;
                private final char formatLetter;

                public HourOfDay(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'H';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.TimeBased
                /* JADX INFO: renamed from: addToFormat */
                public void mo41033addToFormat(DateTimeFormatBuilder.WithTime builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    int formatLength = getFormatLength();
                    if (formatLength == 1) {
                        builder.hour(DateTimeFormat5.NONE);
                    } else if (formatLength == 2) {
                        builder.hour(DateTimeFormat5.ZERO);
                    } else {
                        Unicode3.unknownLength(this);
                        throw new ExceptionsH();
                    }
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$MinuteOfHour */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$MinuteOfHour;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased;", "", "formatLength", "<init>", "(I)V", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "builder", "Le7/E;", "addToFormat", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;)V", "I", "getFormatLength", "()I", "", "formatLetter", "C", "getFormatLetter", "()C", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class MinuteOfHour extends TimeBased {
                private final int formatLength;
                private final char formatLetter;

                public MinuteOfHour(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'm';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.TimeBased
                /* JADX INFO: renamed from: addToFormat */
                public void mo41033addToFormat(DateTimeFormatBuilder.WithTime builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    int formatLength = getFormatLength();
                    if (formatLength == 1) {
                        builder.minute(DateTimeFormat5.NONE);
                    } else if (formatLength == 2) {
                        builder.minute(DateTimeFormat5.ZERO);
                    } else {
                        Unicode3.unknownLength(this);
                        throw new ExceptionsH();
                    }
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$WithSecondPrecision */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSecondPrecision;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased;", "()V", "SecondOfMinute", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSecondPrecision$SecondOfMinute;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
            public static abstract class WithSecondPrecision extends TimeBased {

                /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$WithSecondPrecision$SecondOfMinute */
                /* JADX INFO: compiled from: Unicode.kt */
                @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSecondPrecision$SecondOfMinute;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSecondPrecision;", "", "formatLength", "<init>", "(I)V", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "builder", "Le7/E;", "addToFormat", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;)V", "I", "getFormatLength", "()I", "", "formatLetter", "C", "getFormatLetter", "()C", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
                public static final class SecondOfMinute extends WithSecondPrecision {
                    private final int formatLength;
                    private final char formatLetter;

                    public SecondOfMinute(int i10) {
                        super(null);
                        this.formatLength = i10;
                        this.formatLetter = 's';
                    }

                    @Override // kotlinx.datetime.format.Unicode2.Directive.TimeBased
                    /* JADX INFO: renamed from: addToFormat */
                    public void mo41033addToFormat(DateTimeFormatBuilder.WithTime builder) {
                        Intrinsics3.m34267g(builder, "builder");
                        int formatLength = getFormatLength();
                        if (formatLength == 1) {
                            builder.second(DateTimeFormat5.NONE);
                        } else if (formatLength == 2) {
                            builder.second(DateTimeFormat5.ZERO);
                        } else {
                            Unicode3.unknownLength(this);
                            throw new ExceptionsH();
                        }
                    }

                    @Override // kotlinx.datetime.format.Unicode2.Directive
                    public int getFormatLength() {
                        return this.formatLength;
                    }

                    @Override // kotlinx.datetime.format.Unicode2.Directive
                    public char getFormatLetter() {
                        return this.formatLetter;
                    }
                }

                public /* synthetic */ WithSecondPrecision(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private WithSecondPrecision() {
                    super(null);
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSecondPrecision;", "()V", "FractionOfSecond", "MilliOfDay", "NanoOfDay", "NanoOfSecond", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$FractionOfSecond;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$MilliOfDay;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$NanoOfDay;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$NanoOfSecond;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
            public static abstract class WithSubsecondPrecision extends WithSecondPrecision {

                /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$FractionOfSecond */
                /* JADX INFO: compiled from: Unicode.kt */
                @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$FractionOfSecond;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision;", "", "formatLength", "<init>", "(I)V", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "builder", "Le7/E;", "addToFormat", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;)V", "I", "getFormatLength", "()I", "", "formatLetter", "C", "getFormatLetter", "()C", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
                public static final class FractionOfSecond extends WithSubsecondPrecision {
                    private final int formatLength;
                    private final char formatLetter;

                    public FractionOfSecond(int i10) {
                        super(null);
                        this.formatLength = i10;
                        this.formatLetter = 'S';
                    }

                    @Override // kotlinx.datetime.format.Unicode2.Directive.TimeBased
                    /* JADX INFO: renamed from: addToFormat */
                    public void mo41033addToFormat(DateTimeFormatBuilder.WithTime builder) {
                        Intrinsics3.m34267g(builder, "builder");
                        builder.secondFraction(getFormatLength());
                    }

                    @Override // kotlinx.datetime.format.Unicode2.Directive
                    public int getFormatLength() {
                        return this.formatLength;
                    }

                    @Override // kotlinx.datetime.format.Unicode2.Directive
                    public char getFormatLetter() {
                        return this.formatLetter;
                    }
                }

                /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$MilliOfDay */
                /* JADX INFO: compiled from: Unicode.kt */
                @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$MilliOfDay;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision;", "formatLength", "", "(I)V", "getFormatLength", "()I", "formatLetter", "", "getFormatLetter", "()C", "addToFormat", "", "builder", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
                public static final class MilliOfDay extends WithSubsecondPrecision {
                    private final int formatLength;
                    private final char formatLetter;

                    public MilliOfDay(int i10) {
                        super(null);
                        this.formatLength = i10;
                        this.formatLetter = 'A';
                    }

                    @Override // kotlinx.datetime.format.Unicode2.Directive
                    public int getFormatLength() {
                        return this.formatLength;
                    }

                    @Override // kotlinx.datetime.format.Unicode2.Directive
                    public char getFormatLetter() {
                        return this.formatLetter;
                    }

                    @Override // kotlinx.datetime.format.Unicode2.Directive.TimeBased
                    /* JADX INFO: renamed from: addToFormat, reason: merged with bridge method [inline-methods] */
                    public Void mo41033addToFormat(DateTimeFormatBuilder.WithTime builder) {
                        Intrinsics3.m34267g(builder, "builder");
                        Unicode3.unsupportedDirective$default("millisecond-of-day", null, 2, null);
                        throw new ExceptionsH();
                    }
                }

                /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$NanoOfDay */
                /* JADX INFO: compiled from: Unicode.kt */
                @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$NanoOfDay;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision;", "formatLength", "", "(I)V", "getFormatLength", "()I", "formatLetter", "", "getFormatLetter", "()C", "addToFormat", "", "builder", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
                public static final class NanoOfDay extends WithSubsecondPrecision {
                    private final int formatLength;
                    private final char formatLetter;

                    public NanoOfDay(int i10) {
                        super(null);
                        this.formatLength = i10;
                        this.formatLetter = 'N';
                    }

                    @Override // kotlinx.datetime.format.Unicode2.Directive
                    public int getFormatLength() {
                        return this.formatLength;
                    }

                    @Override // kotlinx.datetime.format.Unicode2.Directive
                    public char getFormatLetter() {
                        return this.formatLetter;
                    }

                    @Override // kotlinx.datetime.format.Unicode2.Directive.TimeBased
                    /* JADX INFO: renamed from: addToFormat, reason: merged with bridge method [inline-methods] */
                    public Void mo41033addToFormat(DateTimeFormatBuilder.WithTime builder) {
                        Intrinsics3.m34267g(builder, "builder");
                        Unicode3.unsupportedDirective$default("nanosecond-of-day", null, 2, null);
                        throw new ExceptionsH();
                    }
                }

                /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$NanoOfSecond */
                /* JADX INFO: compiled from: Unicode.kt */
                @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$NanoOfSecond;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision;", "formatLength", "", "(I)V", "getFormatLength", "()I", "formatLetter", "", "getFormatLetter", "()C", "addToFormat", "", "builder", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
                public static final class NanoOfSecond extends WithSubsecondPrecision {
                    private final int formatLength;
                    private final char formatLetter;

                    public NanoOfSecond(int i10) {
                        super(null);
                        this.formatLength = i10;
                        this.formatLetter = 'n';
                    }

                    @Override // kotlinx.datetime.format.Unicode2.Directive
                    public int getFormatLength() {
                        return this.formatLength;
                    }

                    @Override // kotlinx.datetime.format.Unicode2.Directive
                    public char getFormatLetter() {
                        return this.formatLetter;
                    }

                    @Override // kotlinx.datetime.format.Unicode2.Directive.TimeBased
                    /* JADX INFO: renamed from: addToFormat, reason: merged with bridge method [inline-methods] */
                    public Void mo41033addToFormat(DateTimeFormatBuilder.WithTime builder) {
                        Intrinsics3.m34267g(builder, "builder");
                        Unicode3.unsupportedDirective("nano-of-second", "Maybe you meant 'S' instead of 'n'?");
                        throw new ExceptionsH();
                    }
                }

                public /* synthetic */ WithSubsecondPrecision(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private WithSubsecondPrecision() {
                    super(null);
                }
            }

            public /* synthetic */ TimeBased(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: addToFormat */
            public abstract void mo41033addToFormat(DateTimeFormatBuilder.WithTime builder);

            private TimeBased() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$ZoneBased */
        /* JADX INFO: compiled from: Unicode.kt */
        @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0003\f\r\u000e¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$ZoneBased;", "Lkotlinx/datetime/format/UnicodeFormat$Directive;", "<init>", "()V", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "builder", "Le7/E;", "addToFormat", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V", "GenericTimeZoneName", "TimeZoneId", "TimeZoneName", "Lkotlinx/datetime/format/UnicodeFormat$Directive$ZoneBased$GenericTimeZoneName;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$ZoneBased$TimeZoneId;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$ZoneBased$TimeZoneName;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static abstract class ZoneBased extends Directive {

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$ZoneBased$GenericTimeZoneName */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$ZoneBased$GenericTimeZoneName;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$ZoneBased;", "formatLength", "", "(I)V", "getFormatLength", "()I", "formatLetter", "", "getFormatLetter", "()C", "addToFormat", "", "builder", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
            public static final class GenericTimeZoneName extends ZoneBased {
                private final int formatLength;
                private final char formatLetter;

                public GenericTimeZoneName(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'v';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.ZoneBased
                /* JADX INFO: renamed from: addToFormat, reason: merged with bridge method [inline-methods] */
                public Void mo41034addToFormat(DateTimeFormatBuilder.WithDateTimeComponents builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    Unicode3.localizedDirective$default(this, null, 1, null);
                    throw new ExceptionsH();
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$ZoneBased$TimeZoneId */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$ZoneBased$TimeZoneId;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$ZoneBased;", "", "formatLength", "<init>", "(I)V", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "builder", "Le7/E;", "addToFormat", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V", "I", "getFormatLength", "()I", "", "formatLetter", "C", "getFormatLetter", "()C", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class TimeZoneId extends ZoneBased {
                private final int formatLength;
                private final char formatLetter;

                public TimeZoneId(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'V';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.ZoneBased
                /* JADX INFO: renamed from: addToFormat */
                public void mo41034addToFormat(DateTimeFormatBuilder.WithDateTimeComponents builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    if (getFormatLength() == 2) {
                        builder.timeZoneId();
                    } else {
                        Unicode3.unknownLength(this);
                        throw new ExceptionsH();
                    }
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }
            }

            /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Directive$ZoneBased$TimeZoneName */
            /* JADX INFO: compiled from: Unicode.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Directive$ZoneBased$TimeZoneName;", "Lkotlinx/datetime/format/UnicodeFormat$Directive$ZoneBased;", "formatLength", "", "(I)V", "getFormatLength", "()I", "formatLetter", "", "getFormatLetter", "()C", "addToFormat", "", "builder", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
            public static final class TimeZoneName extends ZoneBased {
                private final int formatLength;
                private final char formatLetter;

                public TimeZoneName(int i10) {
                    super(null);
                    this.formatLength = i10;
                    this.formatLetter = 'z';
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public int getFormatLength() {
                    return this.formatLength;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive
                public char getFormatLetter() {
                    return this.formatLetter;
                }

                @Override // kotlinx.datetime.format.Unicode2.Directive.ZoneBased
                /* JADX INFO: renamed from: addToFormat, reason: merged with bridge method [inline-methods] */
                public Void mo41034addToFormat(DateTimeFormatBuilder.WithDateTimeComponents builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    Unicode3.localizedDirective(this, "Format 'V' can be used to format time zone IDs in a locale-invariant manner.");
                    throw new ExceptionsH();
                }
            }

            public /* synthetic */ ZoneBased(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: addToFormat */
            public abstract void mo41034addToFormat(DateTimeFormatBuilder.WithDateTimeComponents builder);

            private ZoneBased() {
                super(null);
            }
        }

        private Directive() {
        }

        public boolean equals(Object other) {
            if (other instanceof Directive) {
                Directive directive = (Directive) other;
                if (getFormatLetter() == directive.getFormatLetter() && getFormatLength() == directive.getFormatLength()) {
                    return true;
                }
            }
            return false;
        }

        public abstract int getFormatLength();

        public abstract char getFormatLetter();

        public int hashCode() {
            return (Character.hashCode(getFormatLetter()) * 31) + getFormatLength();
        }

        public String toString() {
            return StringsJVM.m8978A(String.valueOf(getFormatLetter()), getFormatLength());
        }

        public /* synthetic */ Directive(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$OptionalGroup */
    /* JADX INFO: compiled from: Unicode.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\t\u0010\u0006\u001a\u00020\u0001HÆ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0010"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$OptionalGroup;", "Lkotlinx/datetime/format/UnicodeFormat;", "format", "(Lkotlinx/datetime/format/UnicodeFormat;)V", "getFormat", "()Lkotlinx/datetime/format/UnicodeFormat;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final /* data */ class OptionalGroup implements Unicode2 {
        private final Unicode2 format;

        public OptionalGroup(Unicode2 format) {
            Intrinsics3.m34267g(format, "format");
            this.format = format;
        }

        public static /* synthetic */ OptionalGroup copy$default(OptionalGroup optionalGroup, Unicode2 unicode2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                unicode2 = optionalGroup.format;
            }
            return optionalGroup.copy(unicode2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Unicode2 getFormat() {
            return this.format;
        }

        public final OptionalGroup copy(Unicode2 format) {
            Intrinsics3.m34267g(format, "format");
            return new OptionalGroup(format);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OptionalGroup) && Intrinsics3.m34262b(this.format, ((OptionalGroup) other).format);
        }

        public final Unicode2 getFormat() {
            return this.format;
        }

        public int hashCode() {
            return this.format.hashCode();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            sb.append(this.format);
            sb.append(']');
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$Sequence */
    /* JADX INFO: compiled from: Unicode.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\u0019\u0010\b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$Sequence;", "Lkotlinx/datetime/format/UnicodeFormat;", "formats", "", "(Ljava/util/List;)V", "getFormats", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final /* data */ class Sequence implements Unicode2 {
        private final List<Unicode2> formats;

        /* JADX WARN: Multi-variable type inference failed */
        public Sequence(List<? extends Unicode2> formats) {
            Intrinsics3.m34267g(formats, "formats");
            this.formats = formats;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Sequence copy$default(Sequence sequence, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = sequence.formats;
            }
            return sequence.copy(list);
        }

        public final List<Unicode2> component1() {
            return this.formats;
        }

        public final Sequence copy(List<? extends Unicode2> formats) {
            Intrinsics3.m34267g(formats, "formats");
            return new Sequence(formats);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Sequence) && Intrinsics3.m34262b(this.formats, ((Sequence) other).formats);
        }

        public final List<Unicode2> getFormats() {
            return this.formats;
        }

        public int hashCode() {
            return this.formats.hashCode();
        }

        public String toString() {
            return _Collections.m28223u0(this.formats, "", null, null, 0, null, null, 62, null);
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeFormat$StringLiteral */
    /* JADX INFO: compiled from: Unicode.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\b\u0010\u000f\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m34209d2 = {"Lkotlinx/datetime/format/UnicodeFormat$StringLiteral;", "Lkotlinx/datetime/format/UnicodeFormat;", "literal", "", "(Ljava/lang/String;)V", "getLiteral", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final /* data */ class StringLiteral implements Unicode2 {
        private final String literal;

        public StringLiteral(String literal) {
            Intrinsics3.m34267g(literal, "literal");
            this.literal = literal;
        }

        public static /* synthetic */ StringLiteral copy$default(StringLiteral stringLiteral, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = stringLiteral.literal;
            }
            return stringLiteral.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLiteral() {
            return this.literal;
        }

        public final StringLiteral copy(String literal) {
            Intrinsics3.m34267g(literal, "literal");
            return new StringLiteral(literal);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StringLiteral) && Intrinsics3.m34262b(this.literal, ((StringLiteral) other).literal);
        }

        public final String getLiteral() {
            return this.literal;
        }

        public int hashCode() {
            return this.literal.hashCode();
        }

        public String toString() {
            if (Intrinsics3.m34262b(this.literal, "'")) {
                return "''";
            }
            String str = this.literal;
            for (int i10 = 0; i10 < str.length(); i10++) {
                if (Character.isLetter(str.charAt(i10))) {
                    return CoreConstants.SINGLE_QUOTE_CHAR + this.literal + CoreConstants.SINGLE_QUOTE_CHAR;
                }
            }
            return this.literal.length() == 0 ? "" : this.literal;
        }
    }
}
