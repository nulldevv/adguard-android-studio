package lowered.androidx.room.util;

/** TableInfo.kt (androidx.room.util.TableInfo$Column$Companion) */
public final class TableInfo$Column$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.room.util.TableInfo$Column$Companion) self).$init();
        return;
    }

    /** containsSurroundingParenthesis(Ljava/lang/String;)Z */
    public static int containsSurroundingParenthesis(Object self, Object current) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) current).length();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = i1;
                    i2 = i0;
                    i3 = i2;
                case 3:
                    i4 = ((api.java.lang.CharSequence) current).length();
                    i5 = 1;
                    if (i0 >= i4) { block = 14; continue; }
                case 4:
                    i4 = ((api.java.lang.CharSequence) current).charAt(i0);
                    i6 = i3 + 1;
                    i7 = 40;
                    if (i3 != 0) { block = 7; continue; }
                case 5:
                    if (i4 == i7) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    if (i4 != i7) { block = 9; continue; }
                case 8:
                    i2 = i2 + 1;
                    block = 13; continue;
                case 9:
                    i7 = 41;
                    if (i4 != i7) { block = 13; continue; }
                case 10:
                    i2 = i2 + -1;
                    if (i2 != 0) { block = 13; continue; }
                case 11:
                    i4 = ((api.java.lang.String) current).length();
                    i4 = i4 - i5;
                    if (i3 == i4) { block = 13; continue; }
                case 12:
                    return i1;
                case 13:
                    i0 = i0 + 1;
                    i3 = i6;
                    block = 3; continue;
                case 14:
                    if (i2 != 0) { block = 16; continue; }
                case 15:
                    i1 = i5;
                case 16:
                    return i1;
            }
        }
    }

    /** defaultValueEquals(Ljava/lang/String;Ljava/lang/String;)Z */
    public static int defaultValueEquals(Object self, Object current, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "current";
                    api.kotlin.jvm.internal.Intrinsics.g(current, o0);
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(current, other);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.room.util.TableInfo$Column$Companion) self).containsSurroundingParenthesis(current);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.java.lang.String) current).length();
                    i0 = i0 - i1;
                    current = ((api.java.lang.String) current).substring(i1, i0);
                    o0 = "this as java.lang.String\u2026ing(startIndex, endIndex)";
                    api.kotlin.jvm.internal.Intrinsics.f(current, o0);
                    current = api.N8.o.c1(current);
                    current = ((api.java.lang.Object) current).$toString();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(current, other);
                    return iA1;
                case 4:
                    iA1 = 0;
                    current = null;
                    return iA1;
            }
        }
    }
}
