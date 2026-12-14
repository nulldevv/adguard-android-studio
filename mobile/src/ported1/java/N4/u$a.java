package N4;

/** RecyclerEntities.kt */
public final class u$a extends kotlin.jvm.internal.r implements t7.o {
    public final t7.o e;

    public u$a(t7.o item) {
        super(3);
        this.e = item;
    }

    public final void a(N4.e0$a item, android.view.View view, N4.P$b assistant) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) assistant, "assistant");
        boolean flag = view instanceof com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS;
        if (!flag) {
            if (0 == 0) {
                return;
            }
            t7.o item2 = this.e;
            item2.invoke((Object) item, (Object) null, (Object) assistant);
            return;
        }
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS constructITIDS = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS) view;
        if (constructITIDS == null) {
            return;
        }
        t7.o item3 = this.e;
        item3.invoke((Object) item, (Object) constructITIDS, (Object) assistant);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        android.view.View view = (android.view.View) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.a(item, view, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
