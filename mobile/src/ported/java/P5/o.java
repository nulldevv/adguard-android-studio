package P5;

/** TextKeyframeAnimation.java */
public class o extends P5.g {
    public o(java.util.List list) {
        super(list);
    }

    public Object i(Z5.a item, float value) {
        R5.b item2 = this.p(item, value);
        return item2;
    }

    public R5.b p(Z5.a item, float value) {
        Z5.c item2 = this.e;
        if (item2 == null) {
            int value2 = (value == 1.0f ? 0 : value > 1.0f ? 1 : -1);
            if (value2 != 0) {
                Object object = item.b;
                return (R5.b) object;
            }
            Object object2 = item.c;
            if (object2 != null) {
                return (R5.b) object2;
            }
            Object object3 = item.b;
            return (R5.b) object3;
        }
        float value3 = item.g;
        Float item3 = item.h;
        if (item3 != null) {
            float value4 = item3.floatValue();
            Object object4 = item.b;
            R5.b item4 = (R5.b) object4;
            Object object5 = item.c;
            if (object5 != null) {
                R5.b item5 = (R5.b) object5;
                float value5 = this.d();
                float value6 = this.f();
                Object object6 = item2.b(value3, value4, (Object) item4, (Object) item5, value, value5, value6);
                return (R5.b) object6;
            }
            R5.b item6 = (R5.b) object4;
            float value7 = this.d();
            float value8 = this.f();
            Object object7 = item2.b(value3, value4, (Object) item4, (Object) item6, value, value7, value8);
            return (R5.b) object7;
        }
        Object object8 = item.b;
        R5.b item7 = (R5.b) object8;
        Object object9 = item.c;
        if (object9 != null) {
            R5.b item8 = (R5.b) object9;
            float value9 = this.d();
            float value10 = this.f();
            Object object10 = item2.b(value3, 3.4028234663852886e+38f, (Object) item7, (Object) item8, value, value9, value10);
            return (R5.b) object10;
        }
        R5.b item9 = (R5.b) object8;
        float value11 = this.d();
        float value12 = this.f();
        Object object11 = item2.b(value3, 3.4028234663852886e+38f, (Object) item7, (Object) item9, value, value11, value12);
        return (R5.b) object11;
    }

    public void q(Z5.c item) {
        Z5.b item2 = new Z5.b();
        R5.b item3 = new R5.b();
        P5.o$a item4 = new P5.o$a(this, item2, item, item3);
        super.n((Z5.c) item4);
    }
}
