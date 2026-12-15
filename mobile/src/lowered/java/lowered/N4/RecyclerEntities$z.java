package lowered.N4;

/** RecyclerEntities.kt (N4.z) */
public final class RecyclerEntities$z {

    /** <init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)V */
    public static void initialize(Object self, int layoutId, Object bindViewHolder, Object copy, Object areItemsTheSame, Object areContentsTheSame, int isVisibleForTalkBack) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i7 = 0;
        o0 = "bindViewHolder";
        api.kotlin.jvm.internal.Intrinsics.g(bindViewHolder, o0);
        o3 = api.N4.RecyclerEntities$a$z$a.$allocate();
        ((api.N4.RecyclerEntities$a$z$a) o3).$init(bindViewHolder);
        o1 = self;
        i2 = layoutId;
        o4 = copy;
        o5 = areItemsTheSame;
        o6 = areContentsTheSame;
        i7 = isVisibleForTalkBack;
        ((api.N4.RecyclerEntities$S) o1).$init(i2, o3, o4, o5, o6, i7);
        return;
    }

    /** <init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, Object arg8) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg7 & 4;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o5 = o1;
                    block = 3; continue;
                case 2:
                    o5 = arg3;
                case 3:
                    i0 = arg7 & 8;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o6 = o1;
                    block = 6; continue;
                case 5:
                    o6 = arg4;
                case 6:
                    i0 = arg7 & 16;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o7 = o1;
                    block = 9; continue;
                case 8:
                    o7 = arg5;
                case 9:
                    i0 = arg7 & 32;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    i0 = 1;
                    i8 = i0;
                    block = 12; continue;
                case 11:
                    i8 = arg6;
                case 12:
                    o2 = self;
                    i3 = arg1;
                    o4 = arg2;
                    ((api.N4.RecyclerEntities$z) o2).$init(i3, o4, o5, o6, o7, i8);
                    return;
            }
        }
    }
}
