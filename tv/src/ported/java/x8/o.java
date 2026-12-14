package x8;

/** DClass.java */
public final class o {
    public static x8.Y a;

    private o() {}

    static {
        x8.o$a item = new x8.o$a();
        a = item;
        ((x8.Y) item).a(1, "IN");
        x8.Y item2 = x8.o.a;
        item2.a(3, "CH");
        x8.Y item3 = x8.o.a;
        item3.b(3, "CHAOS");
        x8.Y item4 = x8.o.a;
        item4.a(4, "HS");
        x8.Y item5 = x8.o.a;
        item5.b(4, "HESIOD");
        x8.Y item6 = x8.o.a;
        item6.a(254, "NONE");
        x8.Y item7 = x8.o.a;
        item7.a(255, "ANY");
    }

    public static void a(int value) {
        if (value < 0) {
            x8.H item = new x8.H(value);
            throw item;
        }
        if (value > 65535) {
            x8.H item2 = new x8.H(value);
            throw item2;
        }
    }

    public static String b(int value) {
        x8.Y item = x8.o.a;
        return item.e(value);
    }
}
