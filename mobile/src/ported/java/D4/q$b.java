package D4;

/** Recycler.kt */
public final class q$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final D4.q e;

    public q$b(D4.q item) {
        super(2);
        this.e = item;
    }

    public final void a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI view, Object object) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        D4.q item = this.e;
        kotlin.jvm.functions.Function2 function2 = D4.q.a(item);
        kotlin.jvm.internal.p.d((Object) function2);
        function2.invoke((Object) view, object);
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) object;
        this.a(constructRTI, object2);
        e7.E item = e7.E.a;
        return item;
    }
}
