package lowered.N4;

/** RecyclerAdapter.kt (N4.P$d) */
public final class RecyclerAdapter$d {
    /** LN4/P; */
    public Object b;

    /** <init>(LN4/P;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.N4.RecyclerAdapter$d) self).b = arg1;
        ((api.N4.RecyclerAdapter$b) self).$init(arg1);
        return;
    }

    /** r(LN4/I;)V */
    public static void r(Object self, Object entityPositionInfo) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "entityPositionInfo";
        api.kotlin.jvm.internal.Intrinsics.g(entityPositionInfo, o0);
        o0 = ((api.N4.RecyclerAdapter$d) self).b;
        o0 = api.N4.RecyclerAdapter.d(o0);
        o1 = ((api.N4.EntityPositionInfo) entityPositionInfo).a();
        iA1 = ((api.N4.EntityPositionInfo) entityPositionInfo).b();
        ((api.O4.RecyclerDataManager) o0).c(o1, iA1);
        entityPositionInfo = ((api.N4.RecyclerAdapter$d) self).b;
        o0 = api.N4.RecyclerAdapter.d(entityPositionInfo);
        o0 = ((api.O4.RecyclerDataManager) o0).h();
        ((api.N4.RecyclerAdapter) entityPositionInfo).q(o0);
        return;
    }

    /** s(LN4/e0$a;)LN4/I; */
    public static Object s(Object self, Object holderAssistant) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "holderAssistant";
        api.kotlin.jvm.internal.Intrinsics.g(holderAssistant, o0);
        iA1 = ((api.N4.UniversalViewHolder$a) holderAssistant).a();
        holderAssistant = ((api.N4.RecyclerAdapter$b) self).g(iA1);
        return holderAssistant;
    }

    /** t(I)LN4/S; */
    public static Object t(Object self, int position) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.N4.RecyclerAdapter$d) self).b;
        o0 = ((api.androidx.recyclerview.widget.ListAdapter) o0).getCurrentList();
        o1 = "getCurrentList(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        oA1 = api.f7.q.o0(o0, position);
        oA1 = bridge.Runtime.cast(oA1, api.N4.RecyclerEntities$S.class);
        return oA1;
    }

    /** u(LN4/e0$a;)LN4/I; */
    public static Object u(Object self, Object holderAssistant) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "holderAssistant";
        api.kotlin.jvm.internal.Intrinsics.g(holderAssistant, o0);
        iA1 = ((api.N4.UniversalViewHolder$a) holderAssistant).a();
        holderAssistant = ((api.N4.RecyclerAdapter$b) self).j(iA1);
        return holderAssistant;
    }

    /** v(I)V */
    public static void v(Object self, int position) throws Throwable {
        Object o0 = null;
        o0 = ((api.N4.RecyclerAdapter$d) self).b;
        ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).notifyItemChanged(position);
        return;
    }
}
