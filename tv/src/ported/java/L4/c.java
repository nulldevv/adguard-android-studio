package L4;

/** DropShadowKeyframeAnimation.java */
public class c implements L4.a$b {
    public final L4.a$b a;
    public final L4.a b;
    public final L4.a c;
    public final L4.a d;
    public final L4.a e;
    public final L4.a f;
    public boolean g;

    public c(L4.a$b item, Q4.b item2, S4.j item3) {
        this.g = true;
        this.a = item;
        O4.a item4 = item3.a();
        L4.a item5 = item4.m();
        this.b = item5;
        item5.a((L4.a$b) this);
        item2.i(item5);
        O4.b item6 = item3.d();
        L4.a item7 = item6.m();
        this.c = item7;
        item7.a((L4.a$b) this);
        item2.i(item7);
        O4.b item8 = item3.b();
        L4.a item9 = item8.m();
        this.d = item9;
        item9.a((L4.a$b) this);
        item2.i(item9);
        O4.b item10 = item3.c();
        L4.a item11 = item10.m();
        this.e = item11;
        item11.a((L4.a$b) this);
        item2.i(item11);
        O4.b item12 = item3.e();
        L4.a item13 = item12.m();
        this.f = item13;
        item13.a((L4.a$b) this);
        item2.i(item13);
    }

    public void a() {
        this.g = true;
        L4.a$b item = this.a;
        item.a();
    }

    public void b(android.graphics.Paint paint) {
        boolean flag = this.g;
        if (flag) {
            this.g = false;
            L4.a item = this.d;
            Object object = item.h();
            Float item2 = (Float) object;
            float value = item2.floatValue();
            double value2 = (double) value;
            double value3 = (value2 * 0.017453292519943295d);
            L4.a item3 = this.e;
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
            L4.a item5 = this.b;
            Object object3 = item5.h();
            Integer integer = (Integer) object3;
            int value12 = integer.intValue();
            L4.a item6 = this.c;
            Object object4 = item6.h();
            Float item7 = (Float) object4;
            float value13 = item7.floatValue();
            int value14 = Math.round(value13);
            int value15 = android.graphics.Color.red(value12);
            int value16 = android.graphics.Color.green(value12);
            int value17 = android.graphics.Color.blue(value12);
            int value18 = android.graphics.Color.argb(value14, value15, value16, value17);
            L4.a item8 = this.f;
            Object object5 = item8.h();
            Float item9 = (Float) object5;
            float value19 = item9.floatValue();
            paint.setShadowLayer(value19, value7, value11, value18);
            return;
        }
    }

    public void c(V4.c item) {
        L4.a item2 = this.b;
        item2.n(item);
    }

    public void d(V4.c item) {
        L4.a item2 = this.d;
        item2.n(item);
    }

    public void e(V4.c item) {
        L4.a item2 = this.e;
        item2.n(item);
    }

    public void f(V4.c item) {
        if (item != null) {
            L4.a item2 = this.c;
            L4.c$a item3 = new L4.c$a(this, item);
            item2.n((V4.c) item3);
            return;
        }
        L4.a item4 = this.c;
        item4.n((V4.c) null);
    }

    public void g(V4.c item) {
        L4.a item2 = this.f;
        item2.n(item);
    }
}
