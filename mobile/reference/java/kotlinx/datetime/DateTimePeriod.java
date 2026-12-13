package kotlinx.datetime;

import ch.qos.logback.core.CoreConstants;
import kotlinx.datetime.descriptors.DateTimePeriodSerializers6;
import kotlinx.datetime.internal.dateCalculations;
import kotlinx.datetime.internal.mathJvm;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import p139N8.CharJVM;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p323e7.ExceptionsH;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: DateTimePeriod.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000  2\u00020\u0001:\u0001 B\u0007\b\u0004¢\u0006\u0002\u0010\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0013\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001d\u001a\u00020\u0004H\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0006R\u0012\u0010\u0011\u001a\u00020\u0004X \u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0006R\u0012\u0010\u0013\u001a\u00020\u0014X \u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0006\u0082\u0001\u0002!\"¨\u0006#"}, m34209d2 = {"Lkotlinx/datetime/DateTimePeriod;", "", "()V", "days", "", "getDays", "()I", "hours", "getHours", "minutes", "getMinutes", "months", "getMonths", "nanoseconds", "getNanoseconds", "seconds", "getSeconds", "totalMonths", "getTotalMonths$kotlinx_datetime", "totalNanoseconds", "", "getTotalNanoseconds$kotlinx_datetime", "()J", "years", "getYears", "allNonpositive", "", "equals", "other", "hashCode", "toString", "", "Companion", "Lkotlinx/datetime/DatePeriod;", "Lkotlinx/datetime/DateTimePeriodImpl;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
@Serializable(with = DateTimePeriodSerializers6.class)
public abstract class DateTimePeriod {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: DateTimePeriod.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\bHÆ\u0001¨\u0006\t"}, m34209d2 = {"Lkotlinx/datetime/DateTimePeriod$Companion;", "", "()V", "parse", "Lkotlinx/datetime/DateTimePeriod;", "text", "", "serializer", "Lkotlinx/serialization/KSerializer;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private static final Void parse$parseException(String str, int i10) {
            throw new DateTimeFormatException("Parse error at char " + i10 + ": " + str);
        }

        private static final int parse$toIntThrowing(long j10, int i10, char c10) {
            if (j10 >= -2147483648L && j10 <= 2147483647L) {
                return (int) j10;
            }
            parse$parseException("Value " + j10 + " does not fit into an Int, which is required for component '" + c10 + CoreConstants.SINGLE_QUOTE_CHAR, i10);
            throw new ExceptionsH();
        }

        /* JADX WARN: Code duplicated, block: B:100:0x01c7  */
        /* JADX WARN: Code duplicated, block: B:102:0x01ca  */
        /* JADX WARN: Code duplicated, block: B:107:0x01e0  */
        /* JADX WARN: Code duplicated, block: B:109:0x01e4  */
        /* JADX WARN: Code duplicated, block: B:111:0x01e7  */
        /* JADX WARN: Code duplicated, block: B:113:0x01eb  */
        /* JADX WARN: Code duplicated, block: B:119:0x0201  */
        /* JADX WARN: Code duplicated, block: B:121:0x0206  */
        /* JADX WARN: Code duplicated, block: B:124:0x021a  */
        /* JADX WARN: Code duplicated, block: B:126:0x021e  */
        /* JADX WARN: Code duplicated, block: B:128:0x0221  */
        /* JADX WARN: Code duplicated, block: B:131:0x0232  */
        /* JADX WARN: Code duplicated, block: B:133:0x0236  */
        /* JADX WARN: Code duplicated, block: B:135:0x0239  */
        /* JADX WARN: Code duplicated, block: B:138:0x0249  */
        /* JADX WARN: Code duplicated, block: B:140:0x024d  */
        /* JADX WARN: Code duplicated, block: B:147:0x0264  */
        /* JADX WARN: Code duplicated, block: B:149:0x026a  */
        /* JADX WARN: Code duplicated, block: B:155:0x0287  */
        /* JADX WARN: Code duplicated, block: B:162:0x0298  */
        /* JADX WARN: Code duplicated, block: B:172:0x02b2  */
        /* JADX WARN: Code duplicated, block: B:174:0x02e3  */
        /* JADX WARN: Code duplicated, block: B:205:0x033f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:206:0x01d7 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:207:0x01f8 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:208:0x0211 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:209:0x0229 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:210:0x0240 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:216:0x0318 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:217:0x030d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:218:0x0302 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:230:0x01a9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:86:0x0179  */
        /* JADX WARN: Code duplicated, block: B:98:0x01b5  */
        public final DateTimePeriod parse(String text) {
            char c10;
            char c11;
            int i10;
            int i11;
            char cCharAt;
            int i12;
            int i13;
            int i14;
            int i15;
            long j10;
            char upperCase;
            int i16;
            int i17;
            int i18;
            char cCharAt2;
            char cCharAt3;
            Intrinsics3.m34267g(text, "text");
            int i19 = 0;
            char c12 = 0;
            int i20 = 1;
            int i21 = 0;
            int i22 = 0;
            boolean z9 = false;
            int i23 = 0;
            int i24 = 0;
            int i25 = 0;
            int i26 = 0;
            int i27 = 0;
            int i28 = 0;
            while (i19 < text.length()) {
                if (c12 == 0) {
                    int i29 = i19 + 1;
                    if (i29 >= text.length() && (text.charAt(i19) == '+' || text.charAt(i19) == '-')) {
                        parse$parseException("Unexpected end of string; 'P' designator is required", i19);
                        throw new ExceptionsH();
                    }
                    char cCharAt4 = text.charAt(i19);
                    if (cCharAt4 == '+') {
                        c10 = CoreConstants.DASH_CHAR;
                    } else {
                        c10 = CoreConstants.DASH_CHAR;
                        if (cCharAt4 != '-') {
                            if (cCharAt4 != 'P') {
                                parse$parseException("Expected '+', '-', 'P', got '" + text.charAt(i19) + CoreConstants.SINGLE_QUOTE_CHAR, i19);
                                throw new ExceptionsH();
                            }
                            i19 = i29;
                        }
                        c12 = 1;
                    }
                    if (text.charAt(i19) == c10) {
                        i20 = -1;
                    }
                    if (text.charAt(i29) != 'P') {
                        parse$parseException("Expected 'P', got '" + text.charAt(i29) + CoreConstants.SINGLE_QUOTE_CHAR, i29);
                        throw new ExceptionsH();
                    }
                    i19 += 2;
                    c12 = 1;
                } else {
                    char cCharAt5 = text.charAt(i19);
                    if (cCharAt5 == '+') {
                        c11 = CoreConstants.DASH_CHAR;
                    } else {
                        c11 = CoreConstants.DASH_CHAR;
                        if (cCharAt5 != '-') {
                            if (('0' <= cCharAt5 && cCharAt5 < ':') || cCharAt5 != 'T') {
                                i11 = i19;
                                i10 = i20;
                                i12 = i20;
                                i13 = i21;
                                i14 = i22;
                                long jSafeAdd = 0;
                                while (true) {
                                    if (i11 < text.length()) {
                                        i15 = i12;
                                        break;
                                    }
                                    cCharAt3 = text.charAt(i11);
                                    i15 = i12;
                                    if ('0' > cCharAt3 || cCharAt3 >= ':') {
                                        break;
                                    }
                                    try {
                                        jSafeAdd = mathJvm.safeAdd(mathJvm.safeMultiply(jSafeAdd, 10L), text.charAt(i11) - '0');
                                        i11++;
                                        i12 = i15;
                                    } catch (ArithmeticException unused) {
                                        parse$parseException("The number is too large", i19);
                                        throw new ExceptionsH();
                                    }
                                }
                                j10 = jSafeAdd * ((long) i10);
                                if (i11 != text.length()) {
                                    parse$parseException("Expected a designator after the numerical value", i11);
                                    throw new ExceptionsH();
                                }
                                upperCase = Character.toUpperCase(text.charAt(i11));
                                i16 = i23;
                                int i30 = i24;
                                if (upperCase == 'Y') {
                                    if (upperCase == 'M') {
                                        if (c12 >= 6) {
                                            if (c12 < '\b') {
                                                parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i11);
                                                throw new ExceptionsH();
                                            }
                                            i27 = parse$toIntThrowing(j10, i19, 'M');
                                            c12 = '\b';
                                            i21 = i13;
                                            i22 = i14;
                                            i23 = i16;
                                        } else {
                                            if (c12 < 3) {
                                                parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i11);
                                                throw new ExceptionsH();
                                            }
                                            i24 = parse$toIntThrowing(j10, i19, 'M');
                                            c12 = 3;
                                            i21 = i13;
                                            i22 = i14;
                                            i23 = i16;
                                        }
                                    } else if (upperCase == 'W') {
                                        if (c12 < 4) {
                                            parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i11);
                                            throw new ExceptionsH();
                                        }
                                        c12 = 4;
                                        i22 = parse$toIntThrowing(j10, i19, 'W');
                                        i21 = i13;
                                        i23 = i16;
                                    } else if (upperCase == 'D') {
                                        if (upperCase == 'H') {
                                            if (c12 < 7 || c12 < 6) {
                                                parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i11);
                                                throw new ExceptionsH();
                                            }
                                            i26 = parse$toIntThrowing(j10, i19, 'H');
                                            c12 = 7;
                                        } else if (upperCase == 'S') {
                                            if (c12 < '\t' || c12 < 6) {
                                                parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i11);
                                                throw new ExceptionsH();
                                            }
                                            c12 = '\t';
                                            i21 = i13;
                                            i22 = i14;
                                            i23 = i16;
                                            i24 = i30;
                                            i28 = parse$toIntThrowing(j10, i19, 'S');
                                        } else {
                                            if (upperCase != '.' && upperCase != ',') {
                                                parse$parseException("Expected a designator after the numerical value", i11);
                                                throw new ExceptionsH();
                                            }
                                            i17 = i11 + 1;
                                            if (i17 < text.length()) {
                                                parse$parseException("Expected designator 'S' after " + text.charAt(i11), i17);
                                                throw new ExceptionsH();
                                            }
                                            i11 = i17;
                                            while (i11 < text.length() && '0' <= (cCharAt2 = text.charAt(i11)) && cCharAt2 < ':') {
                                                i11++;
                                            }
                                            i18 = i11 - i17;
                                            if (i18 <= 9) {
                                                parse$parseException("Only the nanosecond fractions of a second are supported", i17);
                                                throw new ExceptionsH();
                                            }
                                            StringBuilder sb = new StringBuilder();
                                            String strSubstring = text.substring(i17, i11);
                                            Intrinsics3.m34266f(strSubstring, "substring(...)");
                                            sb.append(strSubstring);
                                            sb.append(StringsJVM.m8978A("0", 9 - i18));
                                            int i31 = Integer.parseInt(sb.toString(), CharJVM.m8842a(10)) * i10;
                                            if (text.charAt(i11) == 'S') {
                                                parse$parseException("Expected the 'S' designator after a fraction", i11);
                                                throw new ExceptionsH();
                                            }
                                            if (c12 < '\t' || c12 < 6) {
                                                parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i11);
                                                throw new ExceptionsH();
                                            }
                                            i28 = parse$toIntThrowing(j10, i19, 'S');
                                            c12 = '\t';
                                            i25 = i31;
                                        }
                                        i21 = i13;
                                        i22 = i14;
                                        i23 = i16;
                                    } else {
                                        if (c12 < 5) {
                                            parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i11);
                                            throw new ExceptionsH();
                                        }
                                        c12 = 5;
                                        i21 = parse$toIntThrowing(j10, i19, 'D');
                                        i22 = i14;
                                        i23 = i16;
                                    }
                                    i19 = i11 + 1;
                                    z9 = true;
                                    i20 = i15;
                                } else {
                                    if (c12 < 2) {
                                        parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i11);
                                        throw new ExceptionsH();
                                    }
                                    i23 = parse$toIntThrowing(j10, i19, 'Y');
                                    c12 = 2;
                                    i21 = i13;
                                    i22 = i14;
                                }
                                i24 = i30;
                                i19 = i11 + 1;
                                z9 = true;
                                i20 = i15;
                            } else {
                                if (c12 >= 6) {
                                    parse$parseException("Only one 'T' designator is allowed", i19);
                                    throw new ExceptionsH();
                                }
                                i19++;
                                c12 = 6;
                            }
                        }
                    }
                    i10 = text.charAt(i19) == c11 ? i20 * (-1) : i20;
                    i11 = i19 + 1;
                    if (i11 >= text.length() || '0' > (cCharAt = text.charAt(i11)) || cCharAt >= ':') {
                        parse$parseException("A number expected after '" + text.charAt(i11) + CoreConstants.SINGLE_QUOTE_CHAR, i11);
                        throw new ExceptionsH();
                    }
                    i12 = i20;
                    i13 = i21;
                    i14 = i22;
                    long jSafeAdd2 = 0;
                    while (true) {
                        if (i11 < text.length()) {
                            i15 = i12;
                            break;
                        }
                        cCharAt3 = text.charAt(i11);
                        i15 = i12;
                        if ('0' > cCharAt3) {
                            break;
                        }
                        break;
                        break;
                        i11++;
                        i12 = i15;
                    }
                    j10 = jSafeAdd2 * ((long) i10);
                    if (i11 != text.length()) {
                        parse$parseException("Expected a designator after the numerical value", i11);
                        throw new ExceptionsH();
                    }
                    upperCase = Character.toUpperCase(text.charAt(i11));
                    i16 = i23;
                    int i32 = i24;
                    if (upperCase == 'Y') {
                        if (upperCase == 'M') {
                            if (c12 >= 6) {
                                if (c12 < '\b') {
                                    parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i11);
                                    throw new ExceptionsH();
                                }
                                i27 = parse$toIntThrowing(j10, i19, 'M');
                                c12 = '\b';
                                i21 = i13;
                                i22 = i14;
                                i23 = i16;
                            } else {
                                if (c12 < 3) {
                                    parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i11);
                                    throw new ExceptionsH();
                                }
                                i24 = parse$toIntThrowing(j10, i19, 'M');
                                c12 = 3;
                                i21 = i13;
                                i22 = i14;
                                i23 = i16;
                            }
                        } else if (upperCase == 'W') {
                            if (c12 < 4) {
                                parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i11);
                                throw new ExceptionsH();
                            }
                            c12 = 4;
                            i22 = parse$toIntThrowing(j10, i19, 'W');
                            i21 = i13;
                            i23 = i16;
                        } else if (upperCase == 'D') {
                            if (upperCase == 'H') {
                                if (c12 < 7) {
                                }
                                parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i11);
                                throw new ExceptionsH();
                            }
                            if (upperCase == 'S') {
                                if (c12 < '\t') {
                                }
                                parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i11);
                                throw new ExceptionsH();
                            }
                            if (upperCase != '.') {
                                parse$parseException("Expected a designator after the numerical value", i11);
                                throw new ExceptionsH();
                            }
                            i17 = i11 + 1;
                            if (i17 < text.length()) {
                                parse$parseException("Expected designator 'S' after " + text.charAt(i11), i17);
                                throw new ExceptionsH();
                            }
                            i11 = i17;
                            while (i11 < text.length()) {
                                i11++;
                            }
                            i18 = i11 - i17;
                            if (i18 <= 9) {
                                parse$parseException("Only the nanosecond fractions of a second are supported", i17);
                                throw new ExceptionsH();
                            }
                            StringBuilder sb2 = new StringBuilder();
                            String strSubstring2 = text.substring(i17, i11);
                            Intrinsics3.m34266f(strSubstring2, "substring(...)");
                            sb2.append(strSubstring2);
                            sb2.append(StringsJVM.m8978A("0", 9 - i18));
                            int i33 = Integer.parseInt(sb2.toString(), CharJVM.m8842a(10)) * i10;
                            if (text.charAt(i11) == 'S') {
                                parse$parseException("Expected the 'S' designator after a fraction", i11);
                                throw new ExceptionsH();
                            }
                            if (c12 < '\t') {
                            }
                            parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i11);
                            throw new ExceptionsH();
                            i21 = i13;
                            i22 = i14;
                            i23 = i16;
                        } else {
                            if (c12 < 5) {
                                parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i11);
                                throw new ExceptionsH();
                            }
                            c12 = 5;
                            i21 = parse$toIntThrowing(j10, i19, 'D');
                            i22 = i14;
                            i23 = i16;
                        }
                        i19 = i11 + 1;
                        z9 = true;
                        i20 = i15;
                    } else {
                        if (c12 < 2) {
                            parse$parseException("Wrong component order: should be 'Y', 'M', 'W', 'D', then designator 'T', then 'H', 'M', 'S'", i11);
                            throw new ExceptionsH();
                        }
                        i23 = parse$toIntThrowing(j10, i19, 'Y');
                        c12 = 2;
                        i21 = i13;
                        i22 = i14;
                    }
                    i24 = i32;
                    i19 = i11 + 1;
                    z9 = true;
                    i20 = i15;
                }
            }
            if (c12 == 0) {
                parse$parseException("Unexpected end of input; 'P' designator is required", i19);
                throw new ExceptionsH();
            }
            if (c12 == 6) {
                parse$parseException("Unexpected end of input; at least one time component is required after 'T'", i19);
                throw new ExceptionsH();
            }
            long j11 = ((long) i21) + ((long) (i22 * 7));
            if (-2147483648L > j11 || j11 > 2147483647L) {
                parse$parseException("The total number of days under 'D' and 'W' designators should fit into an Int", 0);
                throw new ExceptionsH();
            }
            int i34 = (int) j11;
            if (z9) {
                return DateTimePeriod4.DateTimePeriod(i23, i24, i34, i26, i27, i28, i25);
            }
            parse$parseException("At least one component is required, but none were found", 0);
            throw new ExceptionsH();
        }

        public final KSerializer<DateTimePeriod> serializer() {
            return DateTimePeriodSerializers6.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ DateTimePeriod(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final boolean allNonpositive() {
        return getTotalMonths$kotlinx_datetime() <= 0 && getDays() <= 0 && getTotalNanoseconds$kotlinx_datetime() <= 0 && !((getTotalMonths$kotlinx_datetime() | getDays()) == 0 && getTotalNanoseconds$kotlinx_datetime() == 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateTimePeriod)) {
            return false;
        }
        DateTimePeriod dateTimePeriod = (DateTimePeriod) other;
        return getTotalMonths$kotlinx_datetime() == dateTimePeriod.getTotalMonths$kotlinx_datetime() && getDays() == dateTimePeriod.getDays() && getTotalNanoseconds$kotlinx_datetime() == dateTimePeriod.getTotalNanoseconds$kotlinx_datetime();
    }

    public abstract int getDays();

    public int getHours() {
        return (int) (getTotalNanoseconds$kotlinx_datetime() / dateCalculations.NANOS_PER_HOUR);
    }

    public int getMinutes() {
        return (int) ((getTotalNanoseconds$kotlinx_datetime() % dateCalculations.NANOS_PER_HOUR) / dateCalculations.NANOS_PER_MINUTE);
    }

    public final int getMonths() {
        return getTotalMonths$kotlinx_datetime() % 12;
    }

    public int getNanoseconds() {
        return (int) (getTotalNanoseconds$kotlinx_datetime() % ((long) dateCalculations.NANOS_PER_ONE));
    }

    public int getSeconds() {
        return (int) ((getTotalNanoseconds$kotlinx_datetime() % dateCalculations.NANOS_PER_MINUTE) / ((long) dateCalculations.NANOS_PER_ONE));
    }

    public abstract int getTotalMonths$kotlinx_datetime();

    public abstract long getTotalNanoseconds$kotlinx_datetime();

    public final int getYears() {
        return getTotalMonths$kotlinx_datetime() / 12;
    }

    public int hashCode() {
        return (((getTotalMonths$kotlinx_datetime() * 31) + getDays()) * 31) + Long.hashCode(getTotalNanoseconds$kotlinx_datetime());
    }

    public String toString() {
        int i10;
        Object objValueOf;
        StringBuilder sb = new StringBuilder();
        if (allNonpositive()) {
            sb.append(CoreConstants.DASH_CHAR);
            i10 = -1;
        } else {
            i10 = 1;
        }
        sb.append('P');
        if (getYears() != 0) {
            sb.append(getYears() * i10);
            sb.append('Y');
        }
        if (getMonths() != 0) {
            sb.append(getMonths() * i10);
            sb.append('M');
        }
        if (getDays() != 0) {
            sb.append(getDays() * i10);
            sb.append('D');
        }
        String str = "";
        String str2 = "T";
        if (getHours() != 0) {
            sb.append("T");
            sb.append(getHours() * i10);
            sb.append('H');
            str2 = "";
        }
        if (getMinutes() != 0) {
            sb.append(str2);
            sb.append(getMinutes() * i10);
            sb.append('M');
        } else {
            str = str2;
        }
        if ((getSeconds() | getNanoseconds()) != 0) {
            sb.append(str);
            if (getSeconds() != 0) {
                objValueOf = Integer.valueOf(getSeconds() * i10);
            } else {
                objValueOf = getNanoseconds() * i10 < 0 ? "-0" : "0";
            }
            sb.append(objValueOf);
            if (getNanoseconds() != 0) {
                sb.append(CoreConstants.DOT);
                sb.append(Strings2.m9059m0(String.valueOf(Math.abs(getNanoseconds())), 9, '0'));
            }
            sb.append('S');
        }
        if (sb.length() == 1) {
            sb.append("0D");
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    private DateTimePeriod() {
    }
}
