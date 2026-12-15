package lowered.g;

/** CategoryExtensions.kt (g.c) */
public final class CategoryExtensions {

    /** a(LL/a;Landroid/content/Context;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.g.CategoryExtensions$a.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    switch (iA0) {
                        case 1: block = 16; continue;
                        case 2: block = 15; continue;
                        case 3: block = 14; continue;
                        case 4: block = 13; continue;
                        case 5: block = 12; continue;
                        case 6: block = 11; continue;
                        case 7: block = 10; continue;
                        case 8: block = 9; continue;
                        case 9: block = 8; continue;
                        case 10: block = 7; continue;
                        case 11: block = 6; continue;
                        case 12: block = 5; continue;
                        case 13: block = 4; continue;
                        case 14: block = 3; continue;
                        case 15: block = 2; continue;
                    }
                case 1:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    iA0 = api.e.l.Jj;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 17; continue;
                case 3:
                    iA0 = api.e.l.Lj;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 17; continue;
                case 4:
                    iA0 = api.e.l.Cj;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 17; continue;
                case 5:
                    iA0 = api.e.l.xj;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 17; continue;
                case 6:
                    iA0 = api.e.l.Gj;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 17; continue;
                case 7:
                    iA0 = api.e.l.Bj;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 17; continue;
                case 8:
                    iA0 = api.e.l.Ij;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 17; continue;
                case 9:
                    iA0 = api.e.l.Fj;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 17; continue;
                case 10:
                    iA0 = api.e.l.Mj;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 17; continue;
                case 11:
                    iA0 = api.e.l.zj;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 17; continue;
                case 12:
                    iA0 = api.e.l.Ej;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 17; continue;
                case 13:
                    iA0 = api.e.l.Aj;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 17; continue;
                case 14:
                    iA0 = api.e.l.yj;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 17; continue;
                case 15:
                    iA0 = api.e.l.Kj;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 17; continue;
                case 16:
                    iA0 = api.e.l.vj;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                case 17:
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    return arg1;
            }
        }
    }

    /** b(LL/a;Landroid/content/Context;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.g.CategoryExtensions$a.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    i0 = 1;
                    if (iA0 == i0) { block = 6; continue; }
                case 1:
                    i0 = 11;
                    if (iA0 == i0) { block = 5; continue; }
                case 2:
                    i0 = 13;
                    if (iA0 == i0) { block = 4; continue; }
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 4:
                    iA0 = api.e.l.Dj;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 7; continue;
                case 5:
                    iA0 = api.e.l.Hj;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 7; continue;
                case 6:
                    iA0 = api.e.l.wj;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                case 7:
                    return arg1;
            }
        }
    }
}
