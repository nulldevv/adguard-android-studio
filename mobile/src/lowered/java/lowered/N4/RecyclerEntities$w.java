package lowered.N4;

/** RecyclerEntities.kt (N4.w) */
public final class RecyclerEntities$w {

    /** <init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)V */
    public static void initialize(Object self, Object bindViewHolder, Object copy, Object areItemsTheSame, Object areContentsTheSame, int isVisibleForTalkBack) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i7 = 0;
        o0 = "bindViewHolder";
        api.kotlin.jvm.internal.Intrinsics.g(bindViewHolder, o0);
        i2 = api.i3.g.m;
        o3 = api.N4.RecyclerEntities$a$w$a.$allocate();
        ((api.N4.RecyclerEntities$a$w$a) o3).$init(bindViewHolder);
        o1 = self;
        o4 = copy;
        o5 = areItemsTheSame;
        o6 = areContentsTheSame;
        i7 = isVisibleForTalkBack;
        ((api.N4.RecyclerEntities$S) o1).$init(i2, o3, o4, o5, o6, i7);
        return;
    }

    /** <init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i6 = 0, iA2 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg6 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    o3 = o0;
                    block = 3; continue;
                case 2:
                    o3 = arg2;
                case 3:
                    iA2 = arg6 & 4;
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    o4 = o0;
                    block = 6; continue;
                case 5:
                    o4 = arg3;
                case 6:
                    iA2 = arg6 & 8;
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    o5 = o0;
                    block = 9; continue;
                case 8:
                    o5 = arg4;
                case 9:
                    iA2 = arg6 & 16;
                    if (iA2 == 0) { block = 11; continue; }
                case 10:
                    arg5 = 1;
                case 11:
                    i6 = arg5;
                    o1 = self;
                    o2 = arg1;
                    ((api.N4.RecyclerEntities$w) o1).$init(o2, o3, o4, o5, i6);
                    return;
            }
        }
    }
}
