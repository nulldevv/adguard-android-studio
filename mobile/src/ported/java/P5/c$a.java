package P5;

/** DropShadowKeyframeAnimation.java */
public class c$a extends Z5.c {
    public final Z5.c d;
    public final P5.c e;

    public c$a(P5.c item, Z5.c item2) {
        super();
        this.e = item;
        this.d = item2;
    }

    public Object a(Z5.b item) {
        Float item2 = this.d(item);
        return item2;
    }

    public Float d(Z5.b item) {
        Z5.c item2 = this.d;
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
