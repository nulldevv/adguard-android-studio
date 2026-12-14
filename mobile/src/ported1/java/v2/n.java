package v2;

/** InternalScrollDetector.kt */
public final class n {
    public static final v2.n$a g;
    public boolean a;
    public boolean b;
    public Float c;
    public Float d;
    public int e;
    public boolean f;

    static {
        v2.n$a item = new v2.n$a((kotlin.jvm.internal.h) null);
        g = item;
    }

    public n() {
        this.e = -1;
        this.f = true;
    }

    public final boolean a() {
        boolean flag = this.a;
        if (!flag) {
            return false;
        }
        boolean flag2 = this.b;
        if (flag2) {
            return false;
        }
        return true;
    }

    public final void b() {
        boolean flag = this.f;
        if (!flag) {
            return;
        }
        boolean flag2 = this.a;
        if (!flag2) {
            return;
        }
        this.b = true;
    }

    public final boolean c(android.view.MotionEvent event) {
        kotlin.jvm.internal.p.g((Object) event, "event");
        boolean flag = this.f;
        if (flag) {
            int value = event.getAction();
            if (value == 0) {
                this.d();
                float value2 = event.getX();
                Float item = Float.valueOf(value2);
                this.c = item;
                float value3 = event.getY();
                Float item2 = Float.valueOf(value3);
                this.d = item2;
                int value4 = event.getPointerId(0);
                this.e = value4;
                return false;
            }
            if (value == 1) {
                boolean flag2 = this.a();
                this.d();
                return flag2;
            }
            if (value == 2) {
                int value5 = this.e;
                int value6 = event.findPointerIndex(value5);
                Float item3 = this.d;
                Float item4 = this.c;
                if (value6 == -1) {
                    return false;
                }
                if (item3 == null) {
                    return false;
                }
                if (item4 != null) {
                    float value7 = event.getY(value6);
                    float value8 = event.getX(value6);
                    float value9 = item3.floatValue();
                    float value10 = (value9 - value7);
                    float value11 = item4.floatValue();
                    float value12 = (value11 - value8);
                    int value13 = (value12 == 0.0f ? 0 : value12 < 0.0f ? -1 : 1);
                    if (value13 != 0) {
                        boolean flag3 = this.a;
                        if (flag3) {
                            boolean flag4 = this.a();
                            return flag4;
                        }
                        if (1 == 0) {
                            boolean flag5 = this.a();
                            return flag5;
                        }
                        this.a = true;
                        boolean flag6 = this.a();
                        return flag6;
                    }
                    int value14 = (value10 == 0.0f ? 0 : value10 < 0.0f ? -1 : 1);
                    if (value14 != 0) {
                        boolean flag7 = this.a;
                        if (flag7) {
                            boolean flag8 = this.a();
                            return flag8;
                        }
                        if (1 == 0) {
                            boolean flag9 = this.a();
                            return flag9;
                        }
                        this.a = true;
                        boolean flag10 = this.a();
                        return flag10;
                    }
                    boolean flag11 = this.a;
                    if (flag11) {
                        boolean flag12 = this.a();
                        return flag12;
                    }
                    if (0 == 0) {
                        boolean flag13 = this.a();
                        return flag13;
                    }
                    this.a = true;
                    boolean flag14 = this.a();
                    return flag14;
                }
                return false;
            }
            if (value == 3) {
                boolean flag15 = this.a();
                this.d();
                return flag15;
            }
            return false;
        }
        return false;
    }

    public final void d() {
        this.c = null;
        this.d = null;
        this.e = -1;
        this.a = false;
        this.b = false;
    }

    public final void e(boolean flag) {
        boolean flag2 = this.f;
        if (flag2 == flag) {
            this.f = flag;
            return;
        }
        this.d();
        this.f = flag;
    }
}
