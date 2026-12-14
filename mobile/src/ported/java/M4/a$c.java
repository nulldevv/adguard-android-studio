package M4;

/** PopupRecyclerEntity.kt */
public final class a$c extends kotlin.jvm.internal.r implements t7.o {
    public final kotlin.jvm.functions.Function1 e;

    public a$c(kotlin.jvm.functions.Function1 function1) {
        super(3);
        this.e = function1;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        kotlin.jvm.functions.Function1 function1 = this.e;
        function1.invoke((Object) view);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI constructITI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.a(item, constructITI, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
