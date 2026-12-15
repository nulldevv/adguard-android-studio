package lowered.u5;

/** MinimalEncoder.java (u5.k$d) */
public final class MinimalEncoder$d {
    /** [Lu5/k$d; */
    public static Object[] $VALUES;
    /** Lu5/k$d; */
    public static Object ASCII;
    /** Lu5/k$d; */
    public static Object B256;
    /** Lu5/k$d; */
    public static Object C40;
    /** Lu5/k$d; */
    public static Object EDF;
    /** Lu5/k$d; */
    public static Object TEXT;
    /** Lu5/k$d; */
    public static Object X12;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.u5.MinimalEncoder$d.$allocate();
        o1 = "ASCII";
        i2 = 0;
        o2 = null;
        ((api.u5.MinimalEncoder$d) o0).$init(o1, i2);
        api.u5.MinimalEncoder$d.ASCII = o0;
        o1 = api.u5.MinimalEncoder$d.$allocate();
        o2 = "C40";
        i3 = 1;
        ((api.u5.MinimalEncoder$d) o1).$init(o2, i3);
        api.u5.MinimalEncoder$d.C40 = o1;
        o2 = api.u5.MinimalEncoder$d.$allocate();
        o3 = "TEXT";
        i4 = 2;
        ((api.u5.MinimalEncoder$d) o2).$init(o3, i4);
        api.u5.MinimalEncoder$d.TEXT = o2;
        o3 = api.u5.MinimalEncoder$d.$allocate();
        o4 = "X12";
        i5 = 3;
        ((api.u5.MinimalEncoder$d) o3).$init(o4, i5);
        api.u5.MinimalEncoder$d.X12 = o3;
        o4 = api.u5.MinimalEncoder$d.$allocate();
        o5 = "EDF";
        i6 = 4;
        ((api.u5.MinimalEncoder$d) o4).$init(o5, i6);
        api.u5.MinimalEncoder$d.EDF = o4;
        o5 = api.u5.MinimalEncoder$d.$allocate();
        o6 = "B256";
        i7 = 5;
        ((api.u5.MinimalEncoder$d) o5).$init(o6, i7);
        api.u5.MinimalEncoder$d.B256 = o5;
        o0 = new api.u5.MinimalEncoder$d[] {(api.u5.MinimalEncoder$d) o0, (api.u5.MinimalEncoder$d) o1, (api.u5.MinimalEncoder$d) o2, (api.u5.MinimalEncoder$d) o3, (api.u5.MinimalEncoder$d) o4, (api.u5.MinimalEncoder$d) o5};
        api.u5.MinimalEncoder$d.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lu5/k$d; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.u5.MinimalEncoder$d.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.u5.MinimalEncoder$d.class);
        return arg1;
    }

    /** values()[Lu5/k$d; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.u5.MinimalEncoder$d.$VALUES;
        o0 = ((api.arrays.api_u5_k$d$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.u5.MinimalEncoder$d[].class);
        return o0;
    }
}
