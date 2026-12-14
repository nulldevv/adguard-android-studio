package u9;

/** TKEYRecord.java */
public class P0 extends u9.v0 {
    public u9.j0 m;
    public java.util.Date n;
    public java.util.Date o;
    public int p;
    public int q;
    public byte[] r;
    public byte[] s;

    public P0() {
        super();
    }

    public void A(u9.u item, u9.n item2, boolean flag) {
        u9.j0 item3 = this.m;
        item3.A(item, (u9.n) null, flag);
        java.util.Date date = this.n;
        long value = date.getTime();
        long value2 = (value / 1000L);
        item.k(value2);
        java.util.Date date2 = this.o;
        long value3 = date2.getTime();
        long value4 = (value3 / 1000L);
        item.k(value4);
        int value5 = this.p;
        item.i(value5);
        int value6 = this.q;
        item.i(value6);
        byte[] array = this.r;
        if (array == null) {
            item.i(0);
            byte[] array2 = this.s;
            if (array2 == null) {
                item.i(0);
                return;
            }
            int length = array2.length;
            item.i(length);
            byte[] array3 = this.s;
            item.f(array3);
            return;
        }
        int length2 = array.length;
        item.i(length2);
        byte[] array4 = this.r;
        item.f(array4);
        byte[] array5 = this.s;
        if (array5 == null) {
            item.i(0);
            return;
        }
        int length3 = array5.length;
        item.i(length3);
        byte[] array6 = this.s;
        item.f(array6);
    }

    public String I() {
        int value = this.p;
        if (value == 1) {
            return "SERVERASSIGNED";
        }
        if (value == 2) {
            return "DIFFIEHELLMAN";
        }
        if (value == 3) {
            return "GSSAPI";
        }
        if (value == 4) {
            return "RESOLVERASSIGNED";
        }
        if (value == 5) {
            return "DELETE";
        }
        return Integer.toString(value);
    }

    public u9.v0 o() {
        u9.P0 item = new u9.P0();
        return item;
    }

    public void y(u9.s item) {
        u9.j0 item2 = new u9.j0(item);
        this.m = item2;
        long value = item.i();
        long value2 = (value * 1000L);
        java.util.Date date = new java.util.Date(value2);
        this.n = date;
        long value3 = item.i();
        long value4 = (value3 * 1000L);
        java.util.Date date2 = new java.util.Date(value4);
        this.o = date2;
        int value5 = item.h();
        this.p = value5;
        int value6 = item.h();
        this.q = value6;
        int value7 = item.h();
        if (value7 <= 0) {
            this.r = null;
            int value8 = item.h();
            if (value8 <= 0) {
                this.s = null;
                return;
            }
            byte[] array = item.f(value8);
            this.s = array;
            return;
        }
        byte[] array2 = item.f(value7);
        this.r = array2;
        int value9 = item.h();
        if (value9 <= 0) {
            this.s = null;
            return;
        }
        byte[] array3 = item.f(value9);
        this.s = array3;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        u9.j0 item = this.m;
        stringBuffer.append((Object) item);
        stringBuffer.append(" ");
        boolean flag = u9.n0.a("multiline");
        if (!flag) {
            java.util.Date date = this.n;
            String text = u9.A.a(date);
            stringBuffer.append(text);
            stringBuffer.append(" ");
            java.util.Date date2 = this.o;
            String text2 = u9.A.a(date2);
            stringBuffer.append(text2);
            stringBuffer.append(" ");
            String text3 = this.I();
            stringBuffer.append(text3);
            stringBuffer.append(" ");
            int value = this.q;
            String text4 = u9.u0.a(value);
            stringBuffer.append(text4);
            boolean flag2 = u9.n0.a("multiline");
            if (!flag2) {
                stringBuffer.append(" ");
                byte[] array = this.r;
                if (array == null) {
                    byte[] array2 = this.s;
                    if (array2 == null) {
                        return stringBuffer.toString();
                    }
                    String text5 = w9.c.b(array2);
                    stringBuffer.append(text5);
                    return stringBuffer.toString();
                }
                String text6 = w9.c.b(array);
                stringBuffer.append(text6);
                stringBuffer.append(" ");
                byte[] array3 = this.s;
                if (array3 == null) {
                    return stringBuffer.toString();
                }
                String text7 = w9.c.b(array3);
                stringBuffer.append(text7);
                return stringBuffer.toString();
            }
            stringBuffer.append("\n");
            byte[] array4 = this.r;
            if (array4 == null) {
                byte[] array5 = this.s;
                if (array5 == null) {
                    stringBuffer.append(" )");
                    return stringBuffer.toString();
                }
                String text8 = w9.c.a(array5, 64, "\t", false);
                stringBuffer.append(text8);
                stringBuffer.append(" )");
                return stringBuffer.toString();
            }
            String text9 = w9.c.a(array4, 64, "\t", false);
            stringBuffer.append(text9);
            stringBuffer.append("\n");
            byte[] array6 = this.s;
            if (array6 == null) {
                stringBuffer.append(" )");
                return stringBuffer.toString();
            }
            String text10 = w9.c.a(array6, 64, "\t", false);
            stringBuffer.append(text10);
            stringBuffer.append(" )");
            return stringBuffer.toString();
        }
        stringBuffer.append("(\n\t");
        java.util.Date date3 = this.n;
        String text11 = u9.A.a(date3);
        stringBuffer.append(text11);
        stringBuffer.append(" ");
        java.util.Date date4 = this.o;
        String text12 = u9.A.a(date4);
        stringBuffer.append(text12);
        stringBuffer.append(" ");
        String text13 = this.I();
        stringBuffer.append(text13);
        stringBuffer.append(" ");
        int value2 = this.q;
        String text14 = u9.u0.a(value2);
        stringBuffer.append(text14);
        boolean flag3 = u9.n0.a("multiline");
        if (!flag3) {
            stringBuffer.append(" ");
            byte[] array7 = this.r;
            if (array7 == null) {
                byte[] array8 = this.s;
                if (array8 == null) {
                    return stringBuffer.toString();
                }
                String text15 = w9.c.b(array8);
                stringBuffer.append(text15);
                return stringBuffer.toString();
            }
            String text16 = w9.c.b(array7);
            stringBuffer.append(text16);
            stringBuffer.append(" ");
            byte[] array9 = this.s;
            if (array9 == null) {
                return stringBuffer.toString();
            }
            String text17 = w9.c.b(array9);
            stringBuffer.append(text17);
            return stringBuffer.toString();
        }
        stringBuffer.append("\n");
        byte[] array10 = this.r;
        if (array10 == null) {
            byte[] array11 = this.s;
            if (array11 == null) {
                stringBuffer.append(" )");
                return stringBuffer.toString();
            }
            String text18 = w9.c.a(array11, 64, "\t", false);
            stringBuffer.append(text18);
            stringBuffer.append(" )");
            return stringBuffer.toString();
        }
        String text19 = w9.c.a(array10, 64, "\t", false);
        stringBuffer.append(text19);
        stringBuffer.append("\n");
        byte[] array12 = this.s;
        if (array12 == null) {
            stringBuffer.append(" )");
            return stringBuffer.toString();
        }
        String text20 = w9.c.a(array12, 64, "\t", false);
        stringBuffer.append(text20);
        stringBuffer.append(" )");
        return stringBuffer.toString();
    }
}
