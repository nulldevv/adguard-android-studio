package x8;

/** Section.java */
public final class I0 {
    public static x8.Y a;
    public static String[] b;
    public static String[] c;

    private I0() {}

    static {
        x8.Y item = new x8.Y("Message Section", 3);
        a = item;
        String[] array = new String[4];
        b = array;
        String[] array2 = new String[4];
        c = array2;
        item.g(3);
        x8.Y item2 = x8.I0.a;
        item2.h(true);
        x8.Y item3 = x8.I0.a;
        item3.a(0, "qd");
        x8.Y item4 = x8.I0.a;
        item4.a(1, "an");
        x8.Y item5 = x8.I0.a;
        item5.a(2, "au");
        x8.Y item6 = x8.I0.a;
        item6.a(3, "ad");
        String[] array3 = x8.I0.b;
        array3[0] = "QUESTIONS";
        array3[1] = "ANSWERS";
        array3[2] = "AUTHORITY RECORDS";
        array3[3] = "ADDITIONAL RECORDS";
        String[] array4 = x8.I0.c;
        array4[0] = "ZONE";
        array4[1] = "PREREQUISITES";
        array4[2] = "UPDATE RECORDS";
        array4[3] = "ADDITIONAL RECORDS";
    }

    public static String a(int value) {
        x8.Y item = x8.I0.a;
        item.d(value);
        String[] array = x8.I0.b;
        return array[value];
    }

    public static String b(int value) {
        x8.Y item = x8.I0.a;
        return item.e(value);
    }

    public static String c(int value) {
        x8.Y item = x8.I0.a;
        item.d(value);
        String[] array = x8.I0.c;
        return array[value];
    }
}
