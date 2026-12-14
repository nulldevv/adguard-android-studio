package Z5;

/** Keyframe.java */
public class a {
    public final com.airbnb.lottie.h a;
    public final Object b;
    public Object c;
    public final android.view.animation.Interpolator d;
    public final android.view.animation.Interpolator e;
    public final android.view.animation.Interpolator f;
    public final float g;
    public Float h;
    public float i;
    public float j;
    public int k;
    public int l;
    public float m;
    public float n;
    public android.graphics.PointF o;
    public android.graphics.PointF p;

    public a(com.airbnb.lottie.h item, Object object, Object object2, android.view.animation.Interpolator interpolator, float value, Float item2) {
        this.i = -3987645.75f;
        this.j = -3987645.75f;
        this.k = 0x2ec8fb09;
        this.l = 0x2ec8fb09;
        this.m = 1.401298464324817e-45f;
        this.n = 1.401298464324817e-45f;
        this.o = null;
        this.p = null;
        this.a = item;
        this.b = object;
        this.c = object2;
        this.d = interpolator;
        this.e = null;
        this.f = null;
        this.g = value;
        this.h = item2;
    }

    public a(com.airbnb.lottie.h item, Object object, Object object2, android.view.animation.Interpolator interpolator, android.view.animation.Interpolator interpolator2, float value, Float item2) {
        this.i = -3987645.75f;
        this.j = -3987645.75f;
        this.k = 0x2ec8fb09;
        this.l = 0x2ec8fb09;
        this.m = 1.401298464324817e-45f;
        this.n = 1.401298464324817e-45f;
        this.o = null;
        this.p = null;
        this.a = item;
        this.b = object;
        this.c = object2;
        this.d = null;
        this.e = interpolator;
        this.f = interpolator2;
        this.g = value;
        this.h = item2;
    }

    public a(com.airbnb.lottie.h item, Object object, Object object2, android.view.animation.Interpolator interpolator, android.view.animation.Interpolator interpolator2, android.view.animation.Interpolator interpolator3, float value, Float item2) {
        this.i = -3987645.75f;
        this.j = -3987645.75f;
        this.k = 0x2ec8fb09;
        this.l = 0x2ec8fb09;
        this.m = 1.401298464324817e-45f;
        this.n = 1.401298464324817e-45f;
        this.o = null;
        this.p = null;
        this.a = item;
        this.b = object;
        this.c = object2;
        this.d = interpolator;
        this.e = interpolator2;
        this.f = interpolator3;
        this.g = value;
        this.h = item2;
    }

    public a(Object object) {
        this.i = -3987645.75f;
        this.j = -3987645.75f;
        this.k = 0x2ec8fb09;
        this.l = 0x2ec8fb09;
        this.m = 1.401298464324817e-45f;
        this.n = 1.401298464324817e-45f;
        this.o = null;
        this.p = null;
        this.a = null;
        this.b = object;
        this.c = object;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = 1.401298464324817e-45f;
        Float item = Float.valueOf(3.4028234663852886e+38f);
        this.h = item;
    }

    public boolean a(float value) {
        float value2 = this.e();
        int value3 = (value == value2 ? 0 : value > value2 ? 1 : -1);
        if (value3 < 0) {
            return false;
        }
        float value4 = this.b();
        int value5 = (value == value4 ? 0 : value < value4 ? -1 : 1);
        if (value5 >= 0) {
            return false;
        }
        return true;
    }

    public float b() {
        com.airbnb.lottie.h item = this.a;
        if (item != null) {
            float value = this.n;
            int value2 = (value == 1.401298464324817e-45f ? 0 : value > 1.401298464324817e-45f ? 1 : -1);
            if (value2 != 0) {
                return this.n;
            }
            Float item2 = this.h;
            if (item2 != null) {
                float value3 = this.e();
                Float item3 = this.h;
                float value4 = item3.floatValue();
                float value5 = this.g;
                float value6 = (value4 - value5);
                com.airbnb.lottie.h item4 = this.a;
                float value7 = item4.e();
                float value8 = (value6 / value7);
                float value9 = (value3 + value8);
                this.n = value9;
                return this.n;
            }
            this.n = 1.0f;
            return this.n;
        }
        return 1.0f;
    }

    public float c() {
        float value = this.j;
        int value2 = (value == -3987645.75f ? 0 : value > -3987645.75f ? 1 : -1);
        if (value2 != 0) {
            return this.j;
        }
        Object object = this.c;
        Float item = (Float) object;
        float value3 = item.floatValue();
        this.j = value3;
        return this.j;
    }

    public int d() {
        int value = this.l;
        if (value != 0x2ec8fb09) {
            return this.l;
        }
        Object object = this.c;
        Integer integer = (Integer) object;
        int value2 = integer.intValue();
        this.l = value2;
        return this.l;
    }

    public float e() {
        com.airbnb.lottie.h item = this.a;
        if (item != null) {
            float value = this.m;
            int value2 = (value == 1.401298464324817e-45f ? 0 : value > 1.401298464324817e-45f ? 1 : -1);
            if (value2 != 0) {
                return this.m;
            }
            float value3 = this.g;
            float value4 = item.p();
            float value5 = (value3 - value4);
            com.airbnb.lottie.h item2 = this.a;
            float value6 = item2.e();
            float value7 = (value5 / value6);
            this.m = value7;
            return this.m;
        }
        return 0.0f;
    }

    public float f() {
        float value = this.i;
        int value2 = (value == -3987645.75f ? 0 : value > -3987645.75f ? 1 : -1);
        if (value2 != 0) {
            return this.i;
        }
        Object object = this.b;
        Float item = (Float) object;
        float value3 = item.floatValue();
        this.i = value3;
        return this.i;
    }

    public int g() {
        int value = this.k;
        if (value != 0x2ec8fb09) {
            return this.k;
        }
        Object object = this.b;
        Integer integer = (Integer) object;
        int value2 = integer.intValue();
        this.k = value2;
        return this.k;
    }

    public boolean h() {
        android.view.animation.Interpolator interpolator = this.d;
        if (interpolator != null) {
            return false;
        }
        android.view.animation.Interpolator interpolator2 = this.e;
        if (interpolator2 != null) {
            return false;
        }
        android.view.animation.Interpolator interpolator3 = this.f;
        if (interpolator3 != null) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Keyframe{startValue=");
        Object object = this.b;
        stringBuilder.append(object);
        stringBuilder.append(", endValue=");
        Object object2 = this.c;
        stringBuilder.append(object2);
        stringBuilder.append(", startFrame=");
        float value = this.g;
        stringBuilder.append(value);
        stringBuilder.append(", endFrame=");
        Float item = this.h;
        stringBuilder.append((Object) item);
        stringBuilder.append(", interpolator=");
        android.view.animation.Interpolator interpolator = this.d;
        stringBuilder.append((Object) interpolator);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
