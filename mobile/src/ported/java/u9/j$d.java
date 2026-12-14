package u9;

/** Cache.java */
public class j$d implements u9.j$c {
    public int e;
    public u9.j0 i;
    public int j;
    public int k;

    public j$d(u9.j0 item, int value, u9.E0 item2, int value2, long value3) {
        this.i = item;
        this.e = value;
        if (item2 == null) {
            this.j = value2;
            int value4 = u9.j.a(0L, value3);
            this.k = value4;
            return;
        }
        long value5 = item2.I();
        this.j = value2;
        int value6 = u9.j.a(value5, value3);
        this.k = value6;
    }

    public final int a(int value) {
        int value2 = this.j;
        return (value2 - value);
    }

    public final boolean b() {
        long value = System.currentTimeMillis();
        long value2 = (value / 1000L);
        int value3 = (int) value2;
        int value4 = this.k;
        if (value3 < value4) {
            return false;
        }
        return true;
    }

    public int getType() {
        return this.e;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        int value = this.e;
        if (value != 0) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("NXRRSET ");
            u9.j0 item = this.i;
            stringBuffer2.append((Object) item);
            stringBuffer2.append(" ");
            int value2 = this.e;
            String text = u9.X0.d(value2);
            stringBuffer2.append(text);
            String text2 = stringBuffer2.toString();
            stringBuffer.append(text2);
            stringBuffer.append(" cl = ");
            int value3 = this.j;
            stringBuffer.append(value3);
            return stringBuffer.toString();
        }
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append("NXDOMAIN ");
        u9.j0 item2 = this.i;
        stringBuffer3.append((Object) item2);
        String text3 = stringBuffer3.toString();
        stringBuffer.append(text3);
        stringBuffer.append(" cl = ");
        int value4 = this.j;
        stringBuffer.append(value4);
        return stringBuffer.toString();
    }
}
