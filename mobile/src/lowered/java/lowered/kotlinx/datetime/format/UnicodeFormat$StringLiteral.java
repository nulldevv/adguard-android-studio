package lowered.kotlinx.datetime.format;

/** Unicode.kt (kotlinx.datetime.format.UnicodeFormat$StringLiteral) */
public final class UnicodeFormat$StringLiteral {
    public String literal;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object literal) throws Throwable {
        Object o0 = null;
        o0 = "literal";
        api.kotlin.jvm.internal.Intrinsics.g(literal, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.format.UnicodeFormat$StringLiteral) self).literal = literal;
        return;
    }

    /** copy$default(Lkotlinx/datetime/format/UnicodeFormat$StringLiteral;Ljava/lang/String;ILjava/lang/Object;)Lkotlinx/datetime/format/UnicodeFormat$StringLiteral; */
    public static Object copy$default(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.kotlinx.datetime.format.UnicodeFormat$StringLiteral) arg1).literal;
                case 2:
                    arg1 = ((api.kotlinx.datetime.format.UnicodeFormat$StringLiteral) arg1).copy(arg2);
                    return arg1;
            }
        }
    }

    /** component1()Ljava/lang/String; */
    public static Object component1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.UnicodeFormat$StringLiteral) self).literal;
        return o0;
    }

    /** copy(Ljava/lang/String;)Lkotlinx/datetime/format/UnicodeFormat$StringLiteral; */
    public static Object copy(Object self, Object literal) throws Throwable {
        Object o0 = null;
        o0 = "literal";
        api.kotlin.jvm.internal.Intrinsics.g(literal, o0);
        o0 = api.kotlinx.datetime.format.UnicodeFormat$StringLiteral.$allocate();
        ((api.kotlinx.datetime.format.UnicodeFormat$StringLiteral) o0).$init(literal);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.kotlinx.datetime.format.UnicodeFormat$StringLiteral ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.format.UnicodeFormat$StringLiteral.class);
                    o1 = ((api.kotlinx.datetime.format.UnicodeFormat$StringLiteral) self).literal;
                    other = ((api.kotlinx.datetime.format.UnicodeFormat$StringLiteral) other).literal;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    return i0;
            }
        }
    }

    /** getLiteral()Ljava/lang/String; */
    public static Object getLiteral(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.format.UnicodeFormat$StringLiteral) self).literal;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.format.UnicodeFormat$StringLiteral) self).literal;
        i0 = ((api.java.lang.String) o0).$hashCode();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlinx.datetime.format.UnicodeFormat$StringLiteral) self).literal;
                    o1 = "\'";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "\'\'";
                    block = 10; continue;
                case 2:
                    o0 = ((api.kotlinx.datetime.format.UnicodeFormat$StringLiteral) self).literal;
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = ((api.java.lang.CharSequence) o0).length();
                    if (i1 >= i2) { block = 7; continue; }
                case 4:
                    i2 = ((api.java.lang.CharSequence) o0).charAt(i1);
                    i2 = api.java.lang.Character.isLetter(i2);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 39;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o2 = ((api.kotlinx.datetime.format.UnicodeFormat$StringLiteral) self).literal;
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 10; continue;
                case 6:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 7:
                    o0 = ((api.kotlinx.datetime.format.UnicodeFormat$StringLiteral) self).literal;
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    o0 = "";
                    block = 10; continue;
                case 9:
                    o0 = ((api.kotlinx.datetime.format.UnicodeFormat$StringLiteral) self).literal;
                case 10:
                    return o0;
            }
        }
    }
}
