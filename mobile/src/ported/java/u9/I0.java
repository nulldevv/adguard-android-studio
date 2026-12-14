package u9;

/** Section.java */
public final class I0 {
    public static u9.Y a;
    public static String[] b;
    public static String[] c;

    private I0() {}

    static {
        u9.Y item = new u9.Y("Message Section", 3);
        a = item;
        String[] array = new String[4];
        b = array;
        String[] array2 = new String[4];
        c = array2;
        item.g(3);
        u9.Y item2 = u9.I0.a;
        item2.h(true);
        u9.Y item3 = u9.I0.a;
        item3.a(0, "qd");
        u9.Y item4 = u9.I0.a;
        item4.a(1, "an");
        u9.Y item5 = u9.I0.a;
        item5.a(2, "au");
        u9.Y item6 = u9.I0.a;
        item6.a(3, "ad");
        String[] array3 = u9.I0.b;
        array3[0] = "QUESTIONS";
        array3[1] = "ANSWERS";
        array3[2] = "AUTHORITY RECORDS";
        array3[3] = "ADDITIONAL RECORDS";
        String[] array4 = u9.I0.c;
        array4[0] = "ZONE";
        array4[1] = "PREREQUISITES";
        array4[2] = "UPDATE RECORDS";
        array4[3] = "ADDITIONAL RECORDS";
    }

    public static String a(int value) {
        u9.Y item = u9.I0.a;
        item.d(value);
        String[] array = u9.I0.b;
        return array[value];
    }

    public static String b(int value) {
        u9.Y item = u9.I0.a;
        return item.e(value);
    }

    public static String c(int value) {
        u9.Y item = u9.I0.a;
        item.d(value);
        String[] array = u9.I0.c;
        return array[value];
    }
}
