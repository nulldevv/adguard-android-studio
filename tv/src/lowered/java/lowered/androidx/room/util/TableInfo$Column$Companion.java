package lowered.androidx.room.util;

/** androidx.room.util.TableInfo$Column$Companion */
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
    public static int containsSurroundingParenthesis(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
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
                    i4 = ((api.java.lang.CharSequence) arg1).length();
                    i5 = 1;
                    if (i0 >= i4) { block = 14; continue; }
                case 4:
                    i4 = ((api.java.lang.CharSequence) arg1).charAt(i0);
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
                    i4 = ((api.java.lang.String) arg1).length();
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
    public static int defaultValueEquals(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "current";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = api.kotlin.jvm.internal.p.a(arg1, arg2);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.room.util.TableInfo$Column$Companion) self).containsSurroundingParenthesis(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.java.lang.String) arg1).length();
                    i0 = i0 - i1;
                    arg1 = ((api.java.lang.String) arg1).substring(i1, i0);
                    o0 = "this as java.lang.String\u2026ing(startIndex, endIndex)";
                    api.kotlin.jvm.internal.p.e(arg1, o0);
                    arg1 = api.V7.o.c1(arg1);
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    iA1 = api.kotlin.jvm.internal.p.a(arg1, arg2);
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }
}
