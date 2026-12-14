package P5;

/** FloatKeyframeAnimation.java */
public class d extends P5.g {
    public d(java.util.List list) {
        super(list);
    }

    public Object i(Z5.a item, float value) {
        Float item2 = this.r(item, value);
        return item2;
    }

    public float p() {
        Z5.a item = this.b();
        float value = this.d();
        return this.q(item, value);
    }

    public float q(Z5.a item, float value) {
        Object object = item.b;
        if (object == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Missing values for keyframe.");
            throw illegalStateException;
        }
        Object object2 = item.c;
        if (object2 == null) {
            IllegalStateException illegalStateException2 = new IllegalStateException("Missing values for keyframe.");
            throw illegalStateException2;
        }
        Z5.c item2 = this.e;
        if (item2 == null) {
            float value2 = item.f();
            float value3 = item.c();
            return Y5.g.i(value2, value3, value);
        }
        float value4 = item.g;
        Float item3 = item.h;
        float value5 = item3.floatValue();
        Object object3 = item.b;
        Float item4 = (Float) object3;
        Object object4 = item.c;
        Float item5 = (Float) object4;
        float value6 = this.e();
        float value7 = this.f();
        Object object5 = item2.b(value4, value5, (Object) item4, (Object) item5, value, value6, value7);
        Float item6 = (Float) object5;
        if (item6 == null) {
            float value8 = item.f();
            float value9 = item.c();
            return Y5.g.i(value8, value9, value);
        }
        return item6.floatValue();
    }

    public Float r(Z5.a item, float value) {
        float value2 = this.q(item, value);
        return Float.valueOf(value2);
    }
}
