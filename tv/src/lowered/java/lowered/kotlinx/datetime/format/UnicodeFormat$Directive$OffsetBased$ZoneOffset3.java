package lowered.kotlinx.datetime.format;

/** Unicode.kt (kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$ZoneOffset3) */
public final class UnicodeFormat$Directive$OffsetBased$ZoneOffset3 {
    public int formatLength;
    public char formatLetter;

    /** <init>(I)V */
    public static void initialize(Object self, int formatLength) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased) self).$init(o0);
        ((api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$ZoneOffset3) self).formatLength = formatLength;
        formatLength = 90;
        ((api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$ZoneOffset3) self).formatLetter = formatLength;
        return;
    }

    /** addToFormat(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;)V */
    public static void addToFormat(Object self, Object builder) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "builder";
                    api.kotlin.jvm.internal.Intrinsics.f(builder, o0);
                    i0 = ((api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$ZoneOffset3) self).getFormatLength();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 8; continue; }
                case 1:
                    i3 = 2;
                    if (i0 == i3) { block = 8; continue; }
                case 2:
                    i3 = 3;
                    if (i0 == i3) { block = 8; continue; }
                case 3:
                    i3 = 4;
                    if (i0 == i3) { block = 7; continue; }
                case 4:
                    i3 = 5;
                    if (i0 != i3) { block = 6; continue; }
                case 5:
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased) self).offset(builder, i2, i1);
                    block = 9; continue;
                case 6:
                    api.kotlinx.datetime.format.UnicodeKt.access$unknownLength(self);
                    builder = api.m6.ExceptionsH.$allocate();
                    ((api.m6.ExceptionsH) builder).$init();
                    throw (Throwable) builder;
                case 7:
                    o0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$LocalizedZoneOffset.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$LocalizedZoneOffset) o0).$init(i3);
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$LocalizedZoneOffset) o0).addToFormat(builder);
                    builder = api.m6.ExceptionsH.$allocate();
                    ((api.m6.ExceptionsH) builder).$init();
                    throw (Throwable) builder;
                case 8:
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased) self).offset(builder, i2, i2);
                case 9:
                    return;
            }
        }
    }

    /** getFormatLength()I */
    public static int getFormatLength(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$ZoneOffset3) self).formatLength;
        return i0;
    }

    /** getFormatLetter()C */
    public static int getFormatLetter(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$ZoneOffset3) self).formatLetter;
        return i0;
    }

    /** outputMinutes()Lkotlinx/datetime/format/WhenToOutput; */
    public static Object outputMinutes(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.format.WhenToOutput.ALWAYS;
        return o0;
    }

    /** outputSeconds()Lkotlinx/datetime/format/WhenToOutput; */
    public static Object outputSeconds(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$ZoneOffset3) self).getFormatLength();
                    i1 = 3;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    o0 = api.kotlinx.datetime.format.WhenToOutput.NEVER;
                    block = 3; continue;
                case 2:
                    o0 = api.kotlinx.datetime.format.WhenToOutput.IF_NONZERO;
                case 3:
                    return o0;
            }
        }
    }
}
