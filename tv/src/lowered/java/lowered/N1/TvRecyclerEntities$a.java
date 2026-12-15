package lowered.N1;

/** TvRecyclerEntities.kt (N1.a) */
public final class TvRecyclerEntities$a {

    /** <init>(ILB6/o;LB6/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, int layoutId, Object bindViewHolder, Object copy, Object areItemsTheSame, Object areContentsTheSame) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "bindViewHolder";
        api.kotlin.jvm.internal.Intrinsics.f(bindViewHolder, o0);
        o3 = api.N1.TvRecyclerEntities$a$a$a.$allocate();
        ((api.N1.TvRecyclerEntities$a$a$a) o3).$init(bindViewHolder);
        i8 = 32;
        i9 = 0;
        o9 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        i2 = layoutId;
        o4 = copy;
        o5 = areItemsTheSame;
        o6 = areContentsTheSame;
        ((api.L3.RecyclerEntities$p) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        return;
    }

    /** <init>(ILB6/o;LB6/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, iA3 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg6 & 4;
                    i0 = 0;
                    o0 = null;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    o4 = o0;
                    block = 3; continue;
                case 2:
                    o4 = arg3;
                case 3:
                    iA3 = arg6 & 8;
                    if (iA3 == 0) { block = 5; continue; }
                case 4:
                    o5 = o0;
                    block = 6; continue;
                case 5:
                    o5 = arg4;
                case 6:
                    iA3 = arg6 & 16;
                    if (iA3 == 0) { block = 8; continue; }
                case 7:
                    o6 = o0;
                    block = 9; continue;
                case 8:
                    o6 = arg5;
                case 9:
                    o1 = self;
                    i2 = arg1;
                    o3 = arg2;
                    ((api.N1.TvRecyclerEntities$a) o1).$init(i2, o3, o4, o5, o6);
                    return;
            }
        }
    }
}
