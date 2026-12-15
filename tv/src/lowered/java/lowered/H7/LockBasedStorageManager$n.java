package lowered.H7;

/** LockBasedStorageManager.java (H7.f$n) */
public final class LockBasedStorageManager$n {
    /** [LH7/f$n; */
    public static Object[] $VALUES;
    /** LH7/f$n; */
    public static Object COMPUTING;
    /** LH7/f$n; */
    public static Object NOT_COMPUTED;
    /** LH7/f$n; */
    public static Object RECURSION_WAS_DETECTED;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.H7.LockBasedStorageManager$n.$allocate();
        o1 = "NOT_COMPUTED";
        i2 = 0;
        o2 = null;
        ((api.H7.LockBasedStorageManager$n) o0).$init(o1, i2);
        api.H7.LockBasedStorageManager$n.NOT_COMPUTED = o0;
        o1 = api.H7.LockBasedStorageManager$n.$allocate();
        o2 = "COMPUTING";
        i3 = 1;
        ((api.H7.LockBasedStorageManager$n) o1).$init(o2, i3);
        api.H7.LockBasedStorageManager$n.COMPUTING = o1;
        o2 = api.H7.LockBasedStorageManager$n.$allocate();
        o3 = "RECURSION_WAS_DETECTED";
        i4 = 2;
        ((api.H7.LockBasedStorageManager$n) o2).$init(o3, i4);
        api.H7.LockBasedStorageManager$n.RECURSION_WAS_DETECTED = o2;
        o0 = new api.H7.LockBasedStorageManager$n[] {(api.H7.LockBasedStorageManager$n) o0, (api.H7.LockBasedStorageManager$n) o1, (api.H7.LockBasedStorageManager$n) o2};
        api.H7.LockBasedStorageManager$n.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)LH7/f$n; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.H7.LockBasedStorageManager$n.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.H7.LockBasedStorageManager$n.class);
        return arg1;
    }

    /** values()[LH7/f$n; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.H7.LockBasedStorageManager$n.$VALUES;
        o0 = ((api.arrays.api_H7_f$n$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.H7.LockBasedStorageManager$n[].class);
        return o0;
    }
}
