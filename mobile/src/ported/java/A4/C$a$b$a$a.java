package A4;

/** SingleChoiceDialogInflater.kt */
public final class C$a$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final A4.z e;
    public final Object i;
    public final N4.P$b j;
    public final y4.b k;

    public C$a$b$a$a(A4.z item, Object object, N4.P$b item2, y4.b item3) {
        super(1);
        this.e = item;
        this.i = object;
        this.j = item2;
        this.k = item3;
    }

    public final void a(boolean flag) {
        A4.z item = this.e;
        D4.p item2 = item.d();
        Object object = this.i;
        item2.f(object);
        N4.P$b item3 = this.j;
        item3.q();
        A4.z item4 = this.e;
        D4.p item5 = item4.d();
        kotlin.jvm.functions.Function2 function2 = item5.e();
        Object object2 = this.i;
        y4.b item6 = this.k;
        function2.invoke(object2, (Object) item6);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
