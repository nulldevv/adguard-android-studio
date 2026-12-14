package L4;

/** ScaleKeyframeAnimation.java */
public class l extends L4.g {
    public final V4.d i;

    public l(java.util.List list) {
        super(list);
        V4.d item = new V4.d();
        this.i = item;
    }

    public Object i(V4.a item, float value) {
        V4.d item2 = this.p(item, value);
        return item2;
    }

    public V4.d p(V4.a item, float value) {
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
        V4.d item2 = (V4.d) object;
        V4.d item3 = (V4.d) object2;
        V4.c item4 = this.e;
        if (item4 == null) {
            V4.d item5 = this.i;
            float value2 = item2.b();
            float value3 = item3.b();
            float value4 = U4.g.i(value2, value3, value);
            float value5 = item2.c();
            float value6 = item3.c();
            float value7 = U4.g.i(value5, value6, value);
            item5.d(value4, value7);
            return this.i;
        }
        float value8 = item.g;
        Float item6 = item.h;
        float value9 = item6.floatValue();
        float value10 = this.e();
        float value11 = this.f();
        Object object3 = item4.b(value8, value9, (Object) item2, (Object) item3, value, value10, value11);
        V4.d item7 = (V4.d) object3;
        if (item7 == null) {
            V4.d item8 = this.i;
            float value12 = item2.b();
            float value13 = item3.b();
            float value14 = U4.g.i(value12, value13, value);
            float value15 = item2.c();
            float value16 = item3.c();
            float value17 = U4.g.i(value15, value16, value);
            item8.d(value14, value17);
            return this.i;
        }
        return item7;
    }
}
