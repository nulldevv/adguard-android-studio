package lowered.M4;

/** PopupRecyclerEntity.kt (M4.a) */
public final class PopupRecyclerEntity$a {

    /** <init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object areItemsTheSame, Object areContentsTheSame) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "areItemsTheSame";
        api.kotlin.jvm.internal.Intrinsics.g(areItemsTheSame, o0);
        o0 = "areContentsTheSame";
        api.kotlin.jvm.internal.Intrinsics.g(areContentsTheSame, o0);
        o2 = api.M4.PopupRecyclerEntity$c$a$c.$allocate();
        ((api.M4.PopupRecyclerEntity$c$a$c) o2).$init(arg1);
        i7 = 18;
        i8 = 0;
        o8 = null;
        i3 = 0;
        o3 = null;
        i6 = 0;
        o6 = null;
        o1 = self;
        o4 = areItemsTheSame;
        o5 = areContentsTheSame;
        ((api.N4.RecyclerEntities$v) o1).$init(o2, o3, o4, o5, i6, i7, o8);
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 2;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.M4.PopupRecyclerEntity$a$a$a.e;
                case 2:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.M4.PopupRecyclerEntity$b$a$b.e;
                case 4:
                    ((api.M4.PopupRecyclerEntity$a) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }
}
