package A7;

/** KTypeProjection.kt */
public final class p {
    public static final A7.p$a c;
    public static final A7.p d;
    public final A7.q a;
    public final A7.n b;

    static {
        A7.p$a item = new A7.p$a((kotlin.jvm.internal.h) null);
        c = item;
        A7.p item2 = new A7.p((A7.q) null, (A7.n) null);
        d = item2;
    }

    public p(A7.q item, A7.n item2) {
        this.a = item;
        this.b = item2;
        if (item != null) {
            if (item2 != null) {
                if (0 != 0) {
                    if (item != null) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("The projection variance ");
                        stringBuilder.append((Object) item);
                        stringBuilder.append(" requires type to be specified.");
                        String text = stringBuilder.toString();
                        String text2 = text.toString();
                        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
                        throw illegalArgumentException;
                    }
                    String text3 = "Star projection must have no type specified.".toString();
                    IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text3);
                    throw illegalArgumentException2;
                }
                return;
            }
            if (0 != 1) {
                if (item != null) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("The projection variance ");
                    stringBuilder2.append((Object) item);
                    stringBuilder2.append(" requires type to be specified.");
                    String text4 = stringBuilder2.toString();
                    String text5 = text4.toString();
                    IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException(text5);
                    throw illegalArgumentException3;
                }
                String text6 = "Star projection must have no type specified.".toString();
                IllegalArgumentException illegalArgumentException4 = new IllegalArgumentException(text6);
                throw illegalArgumentException4;
            }
            return;
        }
        if (item2 != null) {
            if (1 != 0) {
                if (item != null) {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("The projection variance ");
                    stringBuilder3.append((Object) item);
                    stringBuilder3.append(" requires type to be specified.");
                    String text7 = stringBuilder3.toString();
                    String text8 = text7.toString();
                    IllegalArgumentException illegalArgumentException5 = new IllegalArgumentException(text8);
                    throw illegalArgumentException5;
                }
                String text9 = "Star projection must have no type specified.".toString();
                IllegalArgumentException illegalArgumentException6 = new IllegalArgumentException(text9);
                throw illegalArgumentException6;
            }
            return;
        }
        if (1 != 1) {
            if (item != null) {
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("The projection variance ");
                stringBuilder4.append((Object) item);
                stringBuilder4.append(" requires type to be specified.");
                String text10 = stringBuilder4.toString();
                String text11 = text10.toString();
                IllegalArgumentException illegalArgumentException7 = new IllegalArgumentException(text11);
                throw illegalArgumentException7;
            }
            String text12 = "Star projection must have no type specified.".toString();
            IllegalArgumentException illegalArgumentException8 = new IllegalArgumentException(text12);
            throw illegalArgumentException8;
        }
    }

    public final A7.q a() {
        return this.a;
    }

    public final A7.n b() {
        return this.b;
    }

    public final A7.n c() {
        return this.b;
    }

    public final A7.q d() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof A7.p;
            if (flag) {
                A7.p item = (A7.p) object;
                A7.q item2 = this.a;
                A7.q item3 = item.a;
                if (item2 == item3) {
                    A7.n item4 = this.b;
                    A7.n item5 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
                    if (flag2) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        A7.q item = this.a;
        if (item != null) {
            int value = item.hashCode();
            int value2 = (value * 31);
            A7.n item2 = this.b;
            if (item2 != null) {
                int value3 = item2.hashCode();
                return (value2 + value3);
            }
            return (value2 + 0);
        }
        int value4 = (0 * 31);
        A7.n item3 = this.b;
        if (item3 != null) {
            int value5 = item3.hashCode();
            return (value4 + value5);
        }
        return (value4 + 0);
    }

    public String toString() {
        A7.q item = this.a;
        if (item != null) {
            int[] array = A7.p$b.a;
            int value = ((Enum) item).ordinal();
            int value2 = array[value];
            if (value2 == -1) {
                return "*";
            }
            if (value2 == 1) {
                A7.n item2 = this.b;
                String text = String.valueOf((Object) item2);
                return text;
            }
            if (value2 == 2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("in ");
                A7.n item3 = this.b;
                stringBuilder.append((Object) item3);
                String text2 = stringBuilder.toString();
                return text2;
            }
            if (value2 != 3) {
                e7.l item4 = new e7.l();
                throw item4;
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("out ");
            A7.n item5 = this.b;
            stringBuilder2.append((Object) item5);
            String text3 = stringBuilder2.toString();
            return text3;
        }
        if (-1 == -1) {
            return "*";
        }
        if (-1 == 1) {
            A7.n item6 = this.b;
            String text4 = String.valueOf((Object) item6);
            return text4;
        }
        if (-1 == 2) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("in ");
            A7.n item7 = this.b;
            stringBuilder3.append((Object) item7);
            String text5 = stringBuilder3.toString();
            return text5;
        }
        if (-1 != 3) {
            e7.l item8 = new e7.l();
            throw item8;
        }
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("out ");
        A7.n item9 = this.b;
        stringBuilder4.append((Object) item9);
        String text6 = stringBuilder4.toString();
        return text6;
    }
}
