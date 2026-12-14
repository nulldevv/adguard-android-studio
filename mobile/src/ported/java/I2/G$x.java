package I2;

/** HomeViewModel.kt */
public final class G$x extends kotlin.jvm.internal.r implements t7.a {
    public final T0.i e;
    public final I2.G i;

    public G$x(T0.i item, I2.G item2) {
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
        C3.a item = I2.G.m();
        T0.i item2 = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The protection state info received: ");
        stringBuilder.append((Object) item2);
        String text = stringBuilder.toString();
        item.info(text);
        I2.G item3 = this.i;
        C5.a item4 = I2.G.s(item3);
        T0.i item5 = this.e;
        T0.i$d item6 = item5.f();
        int[] array = I2.G$x$b.a;
        int value = ((Enum) item6).ordinal();
        int value2 = array[value];
        if (value2 != 1) {
            I2.G$f$a item7 = I2.G$f$a.a;
            I2.G item8 = this.i;
            C5.a item9 = I2.G.s(item8);
            Object object = item9.a();
            I2.G$m item10 = (I2.G$m) object;
            I2.G$o item11 = item10.d();
            I2.G item12 = this.i;
            C5.a item13 = I2.G.s(item12);
            Object object2 = item13.a();
            I2.G$m item14 = (I2.G$m) object2;
            boolean flag = item14.b();
            I2.G$m item15 = new I2.G$m(item5, (I2.G$f) item7, item11, flag);
            item4.b((Object) item15);
            I2.G item16 = this.i;
            I2.G$j item17 = item16.a0();
            I2.G item18 = this.i;
            I2.G$x$a item19 = new I2.G$x$a(item18);
            I2.G$i$c item20 = new I2.G$i$c((t7.a) item19);
            item17.k((I2.G$i) item20);
            I2.G item21 = this.i;
            g5.l item22 = item21.X();
            I2.G item23 = this.i;
            C5.a item24 = I2.G.s(item23);
            ((androidx.lifecycle.MutableLiveData) item22).postValue((Object) item24);
            return;
        }
        I2.G$f$c item25 = I2.G$f$c.a;
        I2.G item26 = this.i;
        C5.a item27 = I2.G.s(item26);
        Object object3 = item27.a();
        I2.G$m item28 = (I2.G$m) object3;
        I2.G$o item29 = item28.d();
        I2.G item30 = this.i;
        C5.a item31 = I2.G.s(item30);
        Object object4 = item31.a();
        I2.G$m item32 = (I2.G$m) object4;
        boolean flag2 = item32.b();
        I2.G$m item33 = new I2.G$m(item5, (I2.G$f) item25, item29, flag2);
        item4.b((Object) item33);
        I2.G item34 = this.i;
        I2.G$j item35 = item34.a0();
        I2.G item36 = this.i;
        I2.G$x$a item37 = new I2.G$x$a(item36);
        I2.G$i$c item38 = new I2.G$i$c((t7.a) item37);
        item35.k((I2.G$i) item38);
        I2.G item39 = this.i;
        g5.l item40 = item39.X();
        I2.G item41 = this.i;
        C5.a item42 = I2.G.s(item41);
        ((androidx.lifecycle.MutableLiveData) item40).postValue((Object) item42);
    }
}
