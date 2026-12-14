package P5;

/** PointKeyframeAnimation.java */
public class k extends P5.g {
    public final android.graphics.PointF i;

    public k(java.util.List list) {
        super(list);
        android.graphics.PointF pointF = new android.graphics.PointF();
        this.i = pointF;
    }

    public Object i(Z5.a item, float value) {
        android.graphics.PointF pointF = this.p(item, value);
        return pointF;
    }

    public Object j(Z5.a item, float value, float value2, float value3) {
        android.graphics.PointF pointF = this.q(item, value, value2, value3);
        return pointF;
    }

    public android.graphics.PointF p(Z5.a item, float value) {
        return this.q(item, value, value, value);
    }

    public android.graphics.PointF q(Z5.a item, float value, float value2, float value3) {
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
        android.graphics.PointF pointF = (android.graphics.PointF) object;
        android.graphics.PointF pointF2 = (android.graphics.PointF) object2;
        Z5.c item2 = this.e;
        if (item2 == null) {
            android.graphics.PointF pointF3 = this.i;
            float value4 = pointF.x;
            float value5 = pointF2.x;
            float value6 = (value5 - value4);
            float value7 = (value2 * value6);
            float value8 = (value4 + value7);
            float value9 = pointF.y;
            float value10 = pointF2.y;
            float value11 = (value10 - value9);
            float value12 = (value3 * value11);
            float value13 = (value9 + value12);
            pointF3.set(value8, value13);
            return this.i;
        }
        float value14 = item.g;
        Float item3 = item.h;
        float value15 = item3.floatValue();
        float value16 = this.e();
        float value17 = this.f();
        Object object3 = item2.b(value14, value15, (Object) pointF, (Object) pointF2, value, value16, value17);
        android.graphics.PointF pointF4 = (android.graphics.PointF) object3;
        if (pointF4 == null) {
            android.graphics.PointF pointF5 = this.i;
            float value18 = pointF.x;
            float value19 = pointF2.x;
            float value20 = (value19 - value18);
            float value21 = (value2 * value20);
            float value22 = (value18 + value21);
            float value23 = pointF.y;
            float value24 = pointF2.y;
            float value25 = (value24 - value23);
            float value26 = (value3 * value25);
            float value27 = (value23 + value26);
            pointF5.set(value22, value27);
            return this.i;
        }
        return pointF4;
    }
}
