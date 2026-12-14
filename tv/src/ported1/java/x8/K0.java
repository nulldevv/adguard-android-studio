package x8;

/** SetResponse.java */
public class K0 {
    public static final x8.K0 c;
    public static final x8.K0 d;
    public static final x8.K0 e;
    public int a;
    public Object b;

    static {
        x8.K0 item = new x8.K0(0);
        c = item;
        x8.K0 item2 = new x8.K0(1);
        d = item2;
        x8.K0 item3 = new x8.K0(2);
        e = item3;
    }

    public K0() {}

    public K0(int value) {
        if (value < 0) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("invalid type");
            throw illegalArgumentException;
        }
        if (value > 6) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("invalid type");
            throw illegalArgumentException2;
        }
        this.a = value;
        this.b = null;
    }

    public K0(int value, x8.s0 item) {
        if (value < 0) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("invalid type");
            throw illegalArgumentException;
        }
        if (value > 6) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("invalid type");
            throw illegalArgumentException2;
        }
        this.a = value;
        this.b = item;
    }

    public static x8.K0 k(int value) {
        switch (value) {
            case 0:
            {
                return x8.K0.c;
            }
            case 1:
            {
                return x8.K0.d;
            }
            case 2:
            {
                return x8.K0.e;
            }
            case 3:
            case 4:
            case 5:
            case 6:
            {
                x8.K0 item = new x8.K0();
                item.a = value;
                item.b = null;
                return item;
            }
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("invalid type");
        throw illegalArgumentException;
    }

    public void a(x8.s0 item) {
        Object object = this.b;
        if (object != null) {
            Object object2 = this.b;
            java.util.List list = (java.util.List) object2;
            list.add((Object) item);
            return;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.b = arrayList;
        Object object3 = this.b;
        java.util.List list2 = (java.util.List) object3;
        list2.add((Object) item);
    }

    public x8.s0[] b() {
        int value = this.a;
        if (value == 6) {
            Object object = this.b;
            java.util.List list = (java.util.List) object;
            int value2 = list.size();
            x8.s0[] array = new x8.s0[value2];
            Object[] array2 = list.toArray((Object[]) array);
            return (x8.s0[]) array2;
        }
        return null;
    }

    public x8.i c() {
        Object object = this.b;
        x8.s0 item = (x8.s0) object;
        x8.v0 item2 = item.d();
        return (x8.i) item2;
    }

    public x8.r d() {
        Object object = this.b;
        x8.s0 item = (x8.s0) object;
        x8.v0 item2 = item.d();
        return (x8.r) item2;
    }

    public boolean e() {
        int value = this.a;
        if (value != 4) {
            return false;
        }
        return true;
    }

    public boolean f() {
        int value = this.a;
        if (value != 5) {
            return false;
        }
        return true;
    }

    public boolean g() {
        int value = this.a;
        if (value != 3) {
            return false;
        }
        return true;
    }

    public boolean h() {
        int value = this.a;
        if (value != 1) {
            return false;
        }
        return true;
    }

    public boolean i() {
        int value = this.a;
        if (value != 2) {
            return false;
        }
        return true;
    }

    public boolean j() {
        int value = this.a;
        if (value != 6) {
            return false;
        }
        return true;
    }

    public String toString() {
        int value = this.a;
        switch (value) {
            case 0:
            {
                return "unknown";
            }
            case 1:
            {
                return "NXDOMAIN";
            }
            case 2:
            {
                return "NXRRSET";
            }
            case 3:
            {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("delegation: ");
                Object object = this.b;
                stringBuffer.append(object);
                return stringBuffer.toString();
            }
            case 4:
            {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("CNAME: ");
                Object object2 = this.b;
                stringBuffer2.append(object2);
                return stringBuffer2.toString();
            }
            case 5:
            {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("DNAME: ");
                Object object3 = this.b;
                stringBuffer3.append(object3);
                return stringBuffer3.toString();
            }
            case 6:
            {
                return "successful";
            }
        }
        IllegalStateException illegalStateException = new IllegalStateException();
        throw illegalStateException;
    }
}
