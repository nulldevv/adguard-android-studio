package u9;

/** DClass.java */
public final class o {
    public static u9.Y a;

    private o() {}

    static {
        u9.o$a item = new u9.o$a();
        a = item;
        ((u9.Y) item).a(1, "IN");
        u9.Y item2 = u9.o.a;
        item2.a(3, "CH");
        u9.Y item3 = u9.o.a;
        item3.b(3, "CHAOS");
        u9.Y item4 = u9.o.a;
        item4.a(4, "HS");
        u9.Y item5 = u9.o.a;
        item5.b(4, "HESIOD");
        u9.Y item6 = u9.o.a;
        item6.a(254, "NONE");
        u9.Y item7 = u9.o.a;
        item7.a(255, "ANY");
    }

    public static void a(int value) {
        if (value < 0) {
            u9.H item = new u9.H(value);
            throw item;
        }
        if (value > 65535) {
            u9.H item2 = new u9.H(value);
            throw item2;
        }
    }

    public static String b(int value) {
        u9.Y item = u9.o.a;
        return item.e(value);
    }
}
