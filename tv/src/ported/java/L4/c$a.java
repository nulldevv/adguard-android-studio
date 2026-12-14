package L4;

/** DropShadowKeyframeAnimation.java */
public class c$a extends V4.c {
    public final V4.c d;
    public final L4.c e;

    public c$a(L4.c item, V4.c item2) {
        super();
        this.e = item;
        this.d = item2;
    }

    public Object a(V4.b item) {
        Float item2 = this.d(item);
        return item2;
    }

    public Float d(V4.b item) {
        V4.c item2 = this.d;
        Object object = item2.a(item);
        Float item3 = (Float) object;
        if (item3 != null) {
            float value = item3.floatValue();
            float value2 = (value * 2.549999952316284f);
            return Float.valueOf(value2);
        }
        return null;
    }
}
