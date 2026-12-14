package com.airbnb.lottie;

/** LottieResult.java */
public final class J {
    public final Object a;
    public final Throwable b;

    public J(Object object) {
        this.a = object;
        this.b = null;
    }

    public J(Throwable throwable) {
        this.b = throwable;
        this.a = null;
    }

    public Throwable a() {
        return this.b;
    }

    public Object b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.airbnb.lottie.J;
            if (flag) {
                com.airbnb.lottie.J item = (com.airbnb.lottie.J) object;
                Object object2 = this.b();
                if (object2 == null) {
                    Throwable throwable = this.a();
                    if (throwable == null) {
                        return false;
                    }
                    Throwable throwable2 = item.a();
                    if (throwable2 == null) {
                        return false;
                    }
                    Throwable throwable3 = this.a();
                    String text = throwable3.toString();
                    Throwable throwable4 = this.a();
                    String text2 = throwable4.toString();
                    return text.equals((Object) text2);
                }
                Object object3 = this.b();
                Object object4 = item.b();
                boolean flag2 = object3.equals(object4);
                if (!flag2) {
                    Throwable throwable5 = this.a();
                    if (throwable5 == null) {
                        return false;
                    }
                    Throwable throwable6 = item.a();
                    if (throwable6 == null) {
                        return false;
                    }
                    Throwable throwable7 = this.a();
                    String text3 = throwable7.toString();
                    Throwable throwable8 = this.a();
                    String text4 = throwable8.toString();
                    return text3.equals((Object) text4);
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Object object = this.b();
        Throwable throwable = this.a();
        Object[] array = new Object[] {object, throwable};
        return java.util.Arrays.hashCode(array);
    }
}
