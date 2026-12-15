package lowered.androidx.profileinstaller;

/** FileSectionType.java (androidx.profileinstaller.FileSectionType) */
public final class FileSectionType {
    /** [Landroidx/profileinstaller/FileSectionType; */
    public static Object[] $VALUES;
    /** Landroidx/profileinstaller/FileSectionType; */
    public static Object AGGREGATION_COUNT;
    /** Landroidx/profileinstaller/FileSectionType; */
    public static Object CLASSES;
    /** Landroidx/profileinstaller/FileSectionType; */
    public static Object DEX_FILES;
    /** Landroidx/profileinstaller/FileSectionType; */
    public static Object EXTRA_DESCRIPTORS;
    /** Landroidx/profileinstaller/FileSectionType; */
    public static Object METHODS;
    public long mValue;

    /** $values()[Landroidx/profileinstaller/FileSectionType; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = api.androidx.profileinstaller.FileSectionType.DEX_FILES;
        o1 = api.androidx.profileinstaller.FileSectionType.EXTRA_DESCRIPTORS;
        o2 = api.androidx.profileinstaller.FileSectionType.CLASSES;
        o3 = api.androidx.profileinstaller.FileSectionType.METHODS;
        o4 = api.androidx.profileinstaller.FileSectionType.AGGREGATION_COUNT;
        o0 = new api.androidx.profileinstaller.FileSectionType[] {(api.androidx.profileinstaller.FileSectionType) o0, (api.androidx.profileinstaller.FileSectionType) o1, (api.androidx.profileinstaller.FileSectionType) o2, (api.androidx.profileinstaller.FileSectionType) o3, (api.androidx.profileinstaller.FileSectionType) o4};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i1 = 0;
        long l2 = 0L;
        o0 = api.androidx.profileinstaller.FileSectionType.$allocate();
        i1 = 0;
        o1 = null;
        l2 = 0L;
        o4 = "DEX_FILES";
        ((api.androidx.profileinstaller.FileSectionType) o0).$init(o4, i1, l2);
        api.androidx.profileinstaller.FileSectionType.DEX_FILES = o0;
        o0 = api.androidx.profileinstaller.FileSectionType.$allocate();
        i1 = 1;
        l2 = 1L;
        o4 = "EXTRA_DESCRIPTORS";
        ((api.androidx.profileinstaller.FileSectionType) o0).$init(o4, i1, l2);
        api.androidx.profileinstaller.FileSectionType.EXTRA_DESCRIPTORS = o0;
        o0 = api.androidx.profileinstaller.FileSectionType.$allocate();
        i1 = 2;
        l2 = 2L;
        o4 = "CLASSES";
        ((api.androidx.profileinstaller.FileSectionType) o0).$init(o4, i1, l2);
        api.androidx.profileinstaller.FileSectionType.CLASSES = o0;
        o0 = api.androidx.profileinstaller.FileSectionType.$allocate();
        i1 = 3;
        l2 = 3L;
        o4 = "METHODS";
        ((api.androidx.profileinstaller.FileSectionType) o0).$init(o4, i1, l2);
        api.androidx.profileinstaller.FileSectionType.METHODS = o0;
        o0 = api.androidx.profileinstaller.FileSectionType.$allocate();
        i1 = 4;
        l2 = 4L;
        o4 = "AGGREGATION_COUNT";
        ((api.androidx.profileinstaller.FileSectionType) o0).$init(o4, i1, l2);
        api.androidx.profileinstaller.FileSectionType.AGGREGATION_COUNT = o0;
        o0 = api.androidx.profileinstaller.FileSectionType.$values();
        api.androidx.profileinstaller.FileSectionType.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;IJ)V */
    public static void initialize(Object self, Object arg1, int arg2, long arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.androidx.profileinstaller.FileSectionType) self).mValue = arg3;
        return;
    }

    /** fromValue(J)Landroidx/profileinstaller/FileSectionType; */
    public static Object fromValue(long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i1 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.profileinstaller.FileSectionType.values();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) o0)[i1];
                    l2 = ((api.androidx.profileinstaller.FileSectionType) o2).getValue();
                    i2 = Long.compare(l2, arg1);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    oA0 = ((Object[]) o0)[i1];
                    return oA0;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unsupported FileSection Type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Landroidx/profileinstaller/FileSectionType; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.profileinstaller.FileSectionType.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.profileinstaller.FileSectionType.class);
        return arg1;
    }

    /** values()[Landroidx/profileinstaller/FileSectionType; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.profileinstaller.FileSectionType.$VALUES;
        o0 = ((api.arrays.api_androidx_profileinstaller_FileSectionType$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.androidx.profileinstaller.FileSectionType[].class);
        return o0;
    }

    /** getValue()J */
    public static long getValue(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.profileinstaller.FileSectionType) self).mValue;
        return l0;
    }
}
