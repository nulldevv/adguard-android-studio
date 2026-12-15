package lowered.kotlinx.datetime.format;

/** Unicode.kt (kotlinx.datetime.format.UnicodeFormat$Companion) */
public final class UnicodeFormat$Companion {
    /** Lkotlinx/datetime/format/UnicodeFormat$Companion; */
    public static Object $$INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.format.UnicodeFormat$Companion.$allocate();
        ((api.kotlinx.datetime.format.UnicodeFormat$Companion) o0).$init();
        api.kotlinx.datetime.format.UnicodeFormat$Companion.$$INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** parse(Ljava/lang/String;)Lkotlinx/datetime/format/UnicodeFormat; */
    public static Object parse(Object self, Object pattern) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = pattern;
                    o1 = "pattern";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i2 = 1;
                    o3 = new api.java.util.List[i2];
                    i4 = 0;
                    o4 = null;
                    ((Object[]) o3)[i4] = o1;
                    o1 = api.f7.q.s(o3);
                    i3 = ((api.java.lang.String) pattern).length();
                    o5 = "";
                    i6 = 0;
                    o6 = null;
                    i7 = i4;
                    i8 = i7;
                    i11 = i8;
                    o10 = o5;
                    o9 = o6;
                case 1:
                    if (i7 >= i3) { block = 36; continue; }
                case 2:
                    i12 = ((api.java.lang.String) o0).charAt(i7);
                    if (o9 != null) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i13 = ((api.java.lang.Character) o9).charValue();
                    if (i12 != i13) { block = 6; continue; }
                case 5:
                    i8 = i8 + i2;
                    block = 35; continue;
                case 6:
                    i13 = 39;
                    if (i11 == 0) { block = 15; continue; }
                case 7:
                    if (i12 != i13) { block = 14; continue; }
                case 8:
                    o11 = api.f7.q.w0(o1);
                    o11 = bridge.Runtime.cast(o11, api.java.util.List.class);
                    if (o11 == null) { block = 12; continue; }
                case 9:
                    i12 = ((api.java.lang.CharSequence) o10).length();
                    if (i12 != 0) { block = 11; continue; }
                case 10:
                    o10 = "\'";
                case 11:
                    o12 = api.kotlinx.datetime.format.UnicodeFormat$StringLiteral.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$StringLiteral) o12).$init(o10);
                    ((api.java.util.List) o11).add(o12);
                case 12:
                    i11 = i4;
                case 13:
                    o10 = o5;
                    block = 35; continue;
                case 14:
                    o13 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o13).$init();
                    ((api.java.lang.StringBuilder) o13).append(o10);
                    ((api.java.lang.StringBuilder) o13).append$3(i12);
                    o10 = ((api.java.lang.StringBuilder) o13).$toString();
                    block = 35; continue;
                case 15:
                    if (i8 <= 0) { block = 19; continue; }
                case 16:
                    o14 = api.f7.q.w0(o1);
                    o14 = bridge.Runtime.cast(o14, api.java.util.List.class);
                    if (o14 == null) { block = 18; continue; }
                case 17:
                    api.kotlin.jvm.internal.Intrinsics.d(o9);
                    i9 = ((api.java.lang.Character) o9).charValue();
                    o8 = api.kotlinx.datetime.format.UnicodeKt.access$unicodeDirective(i9, i8);
                    ((api.java.util.List) o14).add(o8);
                case 18:
                    i8 = i4;
                    o9 = o6;
                case 19:
                    o14 = api.kotlinx.datetime.format.UnicodeKt.access$getNonPlainCharacters$p();
                    o15 = api.java.lang.Character.valueOf(i12);
                    i14 = ((api.java.util.List) o14).contains(o15);
                    if (i14 != 0) { block = 21; continue; }
                case 20:
                    o13 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o13).$init();
                    ((api.java.lang.StringBuilder) o13).append(o10);
                    ((api.java.lang.StringBuilder) o13).append$3(i12);
                    o10 = ((api.java.lang.StringBuilder) o13).$toString();
                    block = 35; continue;
                case 21:
                    i14 = api.kotlin.jvm.internal.Intrinsics.b(o10, o5);
                    if (i14 != 0) { block = 25; continue; }
                case 22:
                    o14 = api.f7.q.w0(o1);
                    o14 = bridge.Runtime.cast(o14, api.java.util.List.class);
                    if (o14 == null) { block = 24; continue; }
                case 23:
                    o15 = api.kotlinx.datetime.format.UnicodeFormat$StringLiteral.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$StringLiteral) o15).$init(o10);
                    ((api.java.util.List) o14).add(o15);
                case 24:
                    o10 = o5;
                case 25:
                    if (i12 != i13) { block = 27; continue; }
                case 26:
                    i11 = i2;
                    block = 13; continue;
                case 27:
                    i13 = 91;
                    if (i12 != i13) { block = 29; continue; }
                case 28:
                    o12 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o12).$init();
                    ((api.java.util.List) o1).add(o12);
                    block = 35; continue;
                case 29:
                    i13 = 93;
                    if (i12 != i13) { block = 34; continue; }
                case 30:
                    o12 = api.f7.q.L(o1);
                    o12 = bridge.Runtime.cast(o12, api.java.util.List.class);
                    if (o12 == null) { block = 33; continue; }
                case 31:
                    o13 = api.f7.q.w0(o1);
                    o13 = bridge.Runtime.cast(o13, api.java.util.List.class);
                    if (o13 == null) { block = 35; continue; }
                case 32:
                    o14 = api.kotlinx.datetime.format.UnicodeFormat$OptionalGroup.$allocate();
                    o15 = api.kotlinx.datetime.format.UnicodeFormat$Sequence.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Sequence) o15).$init(o12);
                    ((api.kotlinx.datetime.format.UnicodeFormat$OptionalGroup) o14).$init(o15);
                    ((api.java.util.List) o13).add(o14);
                    block = 35; continue;
                case 33:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "Unmatched closing bracket";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 34:
                    o9 = api.java.lang.Character.valueOf(i12);
                    i8 = i2;
                case 35:
                    i7 = i7 + i2;
                    block = 1; continue;
                case 36:
                    if (i8 <= 0) { block = 39; continue; }
                case 37:
                    o0 = api.f7.q.w0(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 39; continue; }
                case 38:
                    api.kotlin.jvm.internal.Intrinsics.d(o9);
                    i2 = ((api.java.lang.Character) o9).charValue();
                    o2 = api.kotlinx.datetime.format.UnicodeKt.access$unicodeDirective(i2, i8);
                    ((api.java.util.List) o0).add(o2);
                case 39:
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o10, o5);
                    if (i0 != 0) { block = 42; continue; }
                case 40:
                    o0 = api.f7.q.w0(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 42; continue; }
                case 41:
                    o2 = api.kotlinx.datetime.format.UnicodeFormat$StringLiteral.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$StringLiteral) o2).$init(o10);
                    ((api.java.util.List) o0).add(o2);
                case 42:
                    o0 = api.kotlinx.datetime.format.UnicodeFormat$Sequence.$allocate();
                    o1 = api.f7.q.L(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    if (o1 == null) { block = 44; continue; }
                case 43:
                    ((api.kotlinx.datetime.format.UnicodeFormat$Sequence) o0).$init(o1);
                    return o0;
                case 44:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "Unmatched opening bracket";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
