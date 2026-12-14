package P5;

/** ColorKeyframeAnimation.java */
public class b extends P5.g {
    public b(java.util.List list) {
        super(list);
    }

    public Object i(Z5.a item, float value) {
        Integer integer = this.r(item, value);
        return integer;
    }

    public int p() {
        Z5.a item = this.b();
        float value = this.d();
        return this.q(item, value);
    }

    public int q(Z5.a item, float value) {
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
            float value2 = Y5.g.b(value, 0.0f, 1.0f);
            Object object3 = item.b;
            Integer integer = (Integer) object3;
            int value3 = integer.intValue();
            Object object4 = item.c;
            Integer integer2 = (Integer) object4;
            int value4 = integer2.intValue();
            return Y5.b.c(value2, value3, value4);
        }
        float value5 = item.g;
        Float item3 = item.h;
        float value6 = item3.floatValue();
        Object object5 = item.b;
        Integer integer3 = (Integer) object5;
        Object object6 = item.c;
        Integer integer4 = (Integer) object6;
        float value7 = this.e();
        float value8 = this.f();
        Object object7 = item2.b(value5, value6, (Object) integer3, (Object) integer4, value, value7, value8);
        Integer integer5 = (Integer) object7;
        if (integer5 == null) {
            float value9 = Y5.g.b(value, 0.0f, 1.0f);
            Object object8 = item.b;
            Integer integer6 = (Integer) object8;
            int value10 = integer6.intValue();
            Object object9 = item.c;
            Integer integer7 = (Integer) object9;
            int value11 = integer7.intValue();
            return Y5.b.c(value9, value10, value11);
        }
        return integer5.intValue();
    }

    public Integer r(Z5.a item, float value) {
        int value2 = this.q(item, value);
        return Integer.valueOf(value2);
    }
}
