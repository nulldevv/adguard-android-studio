package L4;

/** PathKeyframeAnimation.java */
public class j extends L4.g {
    public final android.graphics.PointF i;
    public final float[] j;
    public final android.graphics.PathMeasure k;
    public L4.i l;

    public j(java.util.List list) {
        super(list);
        android.graphics.PointF pointF = new android.graphics.PointF();
        this.i = pointF;
        float[] array = new float[2];
        this.j = array;
        android.graphics.PathMeasure pathMeasure = new android.graphics.PathMeasure();
        this.k = pathMeasure;
    }

    public Object i(V4.a item, float value) {
        android.graphics.PointF pointF = this.p(item, value);
        return pointF;
    }

    public android.graphics.PointF p(V4.a item, float value) {
        L4.i item2 = (L4.i) item;
        android.graphics.Path path = item2.j();
        if (path != null) {
            V4.c item3 = this.e;
            if (item3 == null) {
                L4.i item4 = this.l;
                if (item4 == item2) {
                    android.graphics.PathMeasure pathMeasure = this.k;
                    float value2 = pathMeasure.getLength();
                    float value3 = (value * value2);
                    float[] array = this.j;
                    pathMeasure.getPosTan(value3, array, (float[]) null);
                    android.graphics.PointF pointF = this.i;
                    float[] array2 = this.j;
                    float value4 = array2[0];
                    float value5 = array2[1];
                    pointF.set(value4, value5);
                    return this.i;
                }
                android.graphics.PathMeasure pathMeasure2 = this.k;
                pathMeasure2.setPath(path, false);
                this.l = item2;
                android.graphics.PathMeasure pathMeasure3 = this.k;
                float value6 = pathMeasure3.getLength();
                float value7 = (value * value6);
                float[] array3 = this.j;
                pathMeasure3.getPosTan(value7, array3, (float[]) null);
                android.graphics.PointF pointF2 = this.i;
                float[] array4 = this.j;
                float value8 = array4[0];
                float value9 = array4[1];
                pointF2.set(value8, value9);
                return this.i;
            }
            float value10 = ((V4.a) item2).g;
            Float item5 = ((V4.a) item2).h;
            float value11 = item5.floatValue();
            Object object = ((V4.a) item2).b;
            android.graphics.PointF pointF3 = (android.graphics.PointF) object;
            Object object2 = ((V4.a) item2).c;
            android.graphics.PointF pointF4 = (android.graphics.PointF) object2;
            float value12 = this.e();
            float value13 = this.f();
            Object object3 = item3.b(value10, value11, (Object) pointF3, (Object) pointF4, value12, value, value13);
            android.graphics.PointF pointF5 = (android.graphics.PointF) object3;
            if (pointF5 == null) {
                L4.i item6 = this.l;
                if (item6 == item2) {
                    android.graphics.PathMeasure pathMeasure4 = this.k;
                    float value14 = pathMeasure4.getLength();
                    float value15 = (value * value14);
                    float[] array5 = this.j;
                    pathMeasure4.getPosTan(value15, array5, (float[]) null);
                    android.graphics.PointF pointF6 = this.i;
                    float[] array6 = this.j;
                    float value16 = array6[0];
                    float value17 = array6[1];
                    pointF6.set(value16, value17);
                    return this.i;
                }
                android.graphics.PathMeasure pathMeasure5 = this.k;
                pathMeasure5.setPath(path, false);
                this.l = item2;
                android.graphics.PathMeasure pathMeasure6 = this.k;
                float value18 = pathMeasure6.getLength();
                float value19 = (value * value18);
                float[] array7 = this.j;
                pathMeasure6.getPosTan(value19, array7, (float[]) null);
                android.graphics.PointF pointF7 = this.i;
                float[] array8 = this.j;
                float value20 = array8[0];
                float value21 = array8[1];
                pointF7.set(value20, value21);
                return this.i;
            }
            return pointF5;
        }
        Object object4 = item.b;
        return (android.graphics.PointF) object4;
    }
}
