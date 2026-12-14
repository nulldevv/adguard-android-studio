package N1;

/** TvRecyclerEntities.kt */
public final class b$a extends kotlin.jvm.internal.r implements B6.o {
    public final B6.o e;

    public b$a(B6.o item) {
        super(3);
        this.e = item;
    }

    public final void a(L3.v$a item, android.view.View view, L3.n$b assistant) {
        kotlin.jvm.internal.p.f((Object) item, "$this$null");
        kotlin.jvm.internal.p.f((Object) view, "view");
        kotlin.jvm.internal.p.f((Object) assistant, "assistant");
        boolean flag = view instanceof com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC;
        if (!flag) {
            if (0 == 0) {
                return;
            }
            B6.o item2 = this.e;
            item2.invoke((Object) item, (Object) null, (Object) assistant);
            return;
        }
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC tvConstructITC = (com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITC) view;
        if (tvConstructITC == null) {
            return;
        }
        B6.o item3 = this.e;
        item3.invoke((Object) item, (Object) tvConstructITC, (Object) assistant);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        L3.v$a item = (L3.v$a) object;
        android.view.View view = (android.view.View) object2;
        L3.n$b item2 = (L3.n$b) object3;
        this.a(item, view, item2);
        m6.E item3 = m6.E.a;
        return item3;
    }
}
