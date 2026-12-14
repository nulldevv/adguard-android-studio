package P5;

/** BaseKeyframeAnimation.java */
public final class a$f implements P5.a$d {
    public final Z5.a a;
    public float b;

    public a$f(java.util.List list) {
        this.b = -1.0f;
        Object object = list.get(0);
        Z5.a item = (Z5.a) object;
        this.a = item;
    }

    public boolean a(float value) {
        float value2 = this.b;
        int value3 = (value2 == value ? 0 : value2 > value ? 1 : -1);
        if (value3 != 0) {
            this.b = value;
            return false;
        }
        return true;
    }

    public Z5.a b() {
        return this.a;
    }

    public boolean c(float value) {
        Z5.a item = this.a;
        boolean flag = item.h();
        return (flag ^ true);
    }

    public float d() {
        Z5.a item = this.a;
        return item.b();
    }

    public float e() {
        Z5.a item = this.a;
        return item.e();
    }

    public boolean isEmpty() {
        return false;
    }
}
