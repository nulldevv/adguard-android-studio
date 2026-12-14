package L4;

/** IntegerKeyframeAnimation.java */
public class f extends L4.g {
    public f(java.util.List list) {
        super(list);
    }

    public Object i(V4.a item, float value) {
        Integer integer = this.r(item, value);
        return integer;
    }

    public int p() {
        V4.a item = this.b();
        float value = this.d();
        return this.q(item, value);
    }

    public int q(V4.a item, float value) {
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
        V4.c item2 = this.e;
        if (item2 == null) {
            int value2 = item.g();
            int value3 = item.d();
            return U4.g.j(value2, value3, value);
        }
        float value4 = item.g;
        Float item3 = item.h;
        float value5 = item3.floatValue();
        Object object3 = item.b;
        Integer integer = (Integer) object3;
        Object object4 = item.c;
        Integer integer2 = (Integer) object4;
        float value6 = this.e();
        float value7 = this.f();
        Object object5 = item2.b(value4, value5, (Object) integer, (Object) integer2, value, value6, value7);
        Integer integer3 = (Integer) object5;
        if (integer3 == null) {
            int value8 = item.g();
            int value9 = item.d();
            return U4.g.j(value8, value9, value);
        }
        return integer3.intValue();
    }

    public Integer r(V4.a item, float value) {
        int value2 = this.q(item, value);
        return Integer.valueOf(value2);
    }
}
