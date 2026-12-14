package I2;

/** HomeViewModel.kt */
public final class G$j$a extends kotlin.jvm.internal.r implements t7.a {
    public final I2.G$j e;
    public final I2.G$i i;

    public G$j$a(I2.G$j item, I2.G$i item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I2.G$j item = this.e;
        kotlin.jvm.functions.Function1 function1 = I2.G$j.b(item);
        I2.G$i item2 = this.i;
        function1.invoke((Object) item2);
        I2.G$j item3 = this.e;
        I2.G$j.d(item3, false);
        I2.G$j item4 = this.e;
        java.util.LinkedList linkedList = I2.G$j.a(item4);
        I2.G$i item5 = this.i;
        I2.G$j$a$a item6 = new I2.G$j$a$a(item5);
        f7.q.I((java.util.List) linkedList, (kotlin.jvm.functions.Function1) item6);
        I2.G$j item7 = this.e;
        boolean flag = I2.G$j.c(item7);
        if (!flag) {
            I2.G$j item8 = this.e;
            I2.G$j.f(item8);
            return;
        }
        I2.G$j item9 = this.e;
        I2.G$j.e(item9, false);
    }
}
