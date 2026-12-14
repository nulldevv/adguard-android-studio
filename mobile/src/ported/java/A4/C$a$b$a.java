package A4;

/** SingleChoiceDialogInflater.kt */
public final class C$a$b$a extends kotlin.jvm.internal.r implements t7.o {
    public final A4.z e;
    public final Object i;
    public final y4.b j;

    public C$a$b$a(A4.z item, Object object, y4.b item2) {
        super(3);
        this.e = item;
        this.i = object;
        this.j = item2;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI view, N4.P$b assistant) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) assistant, "assistant");
        A4.z item2 = this.e;
        D4.p item3 = item2.d();
        kotlin.jvm.functions.Function2 function2 = item3.a();
        Object object = this.i;
        function2.invoke((Object) view, object);
        Object object2 = this.i;
        A4.z item4 = this.e;
        D4.p item5 = item4.d();
        Object object3 = item5.d();
        boolean flag = kotlin.jvm.internal.p.b(object2, object3);
        A4.z item6 = this.e;
        Object object4 = this.i;
        y4.b item7 = this.j;
        A4.C$a$b$a$a item8 = new A4.C$a$b$a$a(item6, object4, assistant, item7);
        view.v(flag, (kotlin.jvm.functions.Function1) item8);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.a(item, constructRTI, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
