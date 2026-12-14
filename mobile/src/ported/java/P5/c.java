package P5;

/** DropShadowKeyframeAnimation.java */
public class c implements P5.a$b {
    public final P5.a$b a;
    public final P5.a b;
    public final P5.a c;
    public final P5.a d;
    public final P5.a e;
    public final P5.a f;
    public boolean g;

    public c(P5.a$b item, U5.b item2, W5.j item3) {
        this.g = true;
        this.a = item;
        S5.a item4 = item3.a();
        P5.a item5 = item4.m();
        this.b = item5;
        item5.a((P5.a$b) this);
        item2.i(item5);
        S5.b item6 = item3.d();
        P5.a item7 = item6.m();
        this.c = item7;
        item7.a((P5.a$b) this);
        item2.i(item7);
        S5.b item8 = item3.b();
        P5.a item9 = item8.m();
        this.d = item9;
        item9.a((P5.a$b) this);
        item2.i(item9);
        S5.b item10 = item3.c();
        P5.a item11 = item10.m();
        this.e = item11;
        item11.a((P5.a$b) this);
        item2.i(item11);
        S5.b item12 = item3.e();
        P5.a item13 = item12.m();
        this.f = item13;
        item13.a((P5.a$b) this);
        item2.i(item13);
    }

    public void a() {
        this.g = true;
        P5.a$b item = this.a;
        item.a();
    }

    public void b(android.graphics.Paint paint) {
        boolean flag = this.g;
        if (flag) {
            this.g = false;
            P5.a item = this.d;
            Object object = item.h();
            Float item2 = (Float) object;
            float value = item2.floatValue();
            double value2 = (double) value;
            double value3 = (value2 * 0.017453292519943295d);
            P5.a item3 = this.e;
            Object object2 = item3.h();
            Float item4 = (Float) object2;
            float value4 = item4.floatValue();
            double value5 = Math.sin(value3);
            float value6 = (float) value5;
            float value7 = (value6 * value4);
            double value8 = (value3 + 3.141592653589793d);
            double value9 = Math.cos(value8);
            float value10 = (float) value9;
            float value11 = (value10 * value4);
            P5.a item5 = this.b;
            Object object3 = item5.h();
            Integer integer = (Integer) object3;
            int value12 = integer.intValue();
            P5.a item6 = this.c;
            Object object4 = item6.h();
            Float item7 = (Float) object4;
            float value13 = item7.floatValue();
            int value14 = Math.round(value13);
            int value15 = android.graphics.Color.red(value12);
            int value16 = android.graphics.Color.green(value12);
            int value17 = android.graphics.Color.blue(value12);
            int value18 = android.graphics.Color.argb(value14, value15, value16, value17);
            P5.a item8 = this.f;
            Object object5 = item8.h();
            Float item9 = (Float) object5;
            float value19 = item9.floatValue();
            paint.setShadowLayer(value19, value7, value11, value18);
            return;
        }
    }

    public void c(Z5.c item) {
        P5.a item2 = this.b;
        item2.n(item);
    }

    public void d(Z5.c item) {
        P5.a item2 = this.d;
        item2.n(item);
    }

    public void e(Z5.c item) {
        P5.a item2 = this.e;
        item2.n(item);
    }

    public void f(Z5.c item) {
        if (item != null) {
            P5.a item2 = this.c;
            P5.c$a item3 = new P5.c$a(this, item);
            item2.n((Z5.c) item3);
            return;
        }
        P5.a item4 = this.c;
        item4.n((Z5.c) null);
    }

    public void g(Z5.c item) {
        P5.a item2 = this.f;
        item2.n(item);
    }
}
