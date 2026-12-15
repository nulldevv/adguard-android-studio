package lowered.t7;

/** DescriptorRenderer.kt (t7.e) */
public final class DescriptorRenderer$e {
    /** Lu6/a; */
    public static Object $ENTRIES;
    /** [Lt7/e; */
    public static Object[] $VALUES;
    /** Lt7/e; */
    public static Object ACTUAL;
    /** Ljava/util/Set; */
    public static Object ALL;
    /** Ljava/util/Set; */
    public static Object ALL_EXCEPT_ANNOTATIONS;
    /** Lt7/e; */
    public static Object ANNOTATIONS;
    /** Lt7/e; */
    public static Object CONST;
    /** Lt7/e$a; */
    public static Object Companion;
    /** Lt7/e; */
    public static Object DATA;
    /** Lt7/e; */
    public static Object EXPECT;
    /** Lt7/e; */
    public static Object FUN;
    /** Lt7/e; */
    public static Object INLINE;
    /** Lt7/e; */
    public static Object INNER;
    /** Lt7/e; */
    public static Object LATEINIT;
    /** Lt7/e; */
    public static Object MEMBER_KIND;
    /** Lt7/e; */
    public static Object MODALITY;
    /** Lt7/e; */
    public static Object OVERRIDE;
    /** Lt7/e; */
    public static Object VALUE;
    /** Lt7/e; */
    public static Object VISIBILITY;
    public boolean includeByDefault;

    /** $values()[Lt7/e; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        o0 = api.t7.DescriptorRenderer$e.VISIBILITY;
        o1 = api.t7.DescriptorRenderer$e.MODALITY;
        o2 = api.t7.DescriptorRenderer$e.OVERRIDE;
        o3 = api.t7.DescriptorRenderer$e.ANNOTATIONS;
        o4 = api.t7.DescriptorRenderer$e.INNER;
        o5 = api.t7.DescriptorRenderer$e.MEMBER_KIND;
        o6 = api.t7.DescriptorRenderer$e.DATA;
        o7 = api.t7.DescriptorRenderer$e.INLINE;
        o8 = api.t7.DescriptorRenderer$e.EXPECT;
        o9 = api.t7.DescriptorRenderer$e.ACTUAL;
        o10 = api.t7.DescriptorRenderer$e.CONST;
        o11 = api.t7.DescriptorRenderer$e.LATEINIT;
        o12 = api.t7.DescriptorRenderer$e.FUN;
        o13 = api.t7.DescriptorRenderer$e.VALUE;
        o0 = new api.t7.DescriptorRenderer$e[] {(api.t7.DescriptorRenderer$e) o0, (api.t7.DescriptorRenderer$e) o1, (api.t7.DescriptorRenderer$e) o2, (api.t7.DescriptorRenderer$e) o3, (api.t7.DescriptorRenderer$e) o4, (api.t7.DescriptorRenderer$e) o5, (api.t7.DescriptorRenderer$e) o6, (api.t7.DescriptorRenderer$e) o7, (api.t7.DescriptorRenderer$e) o8, (api.t7.DescriptorRenderer$e) o9, (api.t7.DescriptorRenderer$e) o10, (api.t7.DescriptorRenderer$e) o11, (api.t7.DescriptorRenderer$e) o12, (api.t7.DescriptorRenderer$e) o13};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.t7.DescriptorRenderer$e.$allocate();
                    o1 = "VISIBILITY";
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    ((api.t7.DescriptorRenderer$e) o0).$init(o1, i2, i3);
                    api.t7.DescriptorRenderer$e.VISIBILITY = o0;
                    o0 = api.t7.DescriptorRenderer$e.$allocate();
                    o1 = "MODALITY";
                    ((api.t7.DescriptorRenderer$e) o0).$init(o1, i3, i3);
                    api.t7.DescriptorRenderer$e.MODALITY = o0;
                    o0 = api.t7.DescriptorRenderer$e.$allocate();
                    o1 = "OVERRIDE";
                    i4 = 2;
                    ((api.t7.DescriptorRenderer$e) o0).$init(o1, i4, i3);
                    api.t7.DescriptorRenderer$e.OVERRIDE = o0;
                    o0 = api.t7.DescriptorRenderer$e.$allocate();
                    o1 = "ANNOTATIONS";
                    i4 = 3;
                    ((api.t7.DescriptorRenderer$e) o0).$init(o1, i4, i2);
                    api.t7.DescriptorRenderer$e.ANNOTATIONS = o0;
                    o0 = api.t7.DescriptorRenderer$e.$allocate();
                    o1 = "INNER";
                    i4 = 4;
                    ((api.t7.DescriptorRenderer$e) o0).$init(o1, i4, i3);
                    api.t7.DescriptorRenderer$e.INNER = o0;
                    o0 = api.t7.DescriptorRenderer$e.$allocate();
                    o1 = "MEMBER_KIND";
                    i4 = 5;
                    ((api.t7.DescriptorRenderer$e) o0).$init(o1, i4, i3);
                    api.t7.DescriptorRenderer$e.MEMBER_KIND = o0;
                    o0 = api.t7.DescriptorRenderer$e.$allocate();
                    o1 = "DATA";
                    i4 = 6;
                    ((api.t7.DescriptorRenderer$e) o0).$init(o1, i4, i3);
                    api.t7.DescriptorRenderer$e.DATA = o0;
                    o0 = api.t7.DescriptorRenderer$e.$allocate();
                    o1 = "INLINE";
                    i4 = 7;
                    ((api.t7.DescriptorRenderer$e) o0).$init(o1, i4, i3);
                    api.t7.DescriptorRenderer$e.INLINE = o0;
                    o0 = api.t7.DescriptorRenderer$e.$allocate();
                    o1 = "EXPECT";
                    i4 = 8;
                    ((api.t7.DescriptorRenderer$e) o0).$init(o1, i4, i3);
                    api.t7.DescriptorRenderer$e.EXPECT = o0;
                    o0 = api.t7.DescriptorRenderer$e.$allocate();
                    o1 = "ACTUAL";
                    i4 = 9;
                    ((api.t7.DescriptorRenderer$e) o0).$init(o1, i4, i3);
                    api.t7.DescriptorRenderer$e.ACTUAL = o0;
                    o0 = api.t7.DescriptorRenderer$e.$allocate();
                    o1 = "CONST";
                    i4 = 10;
                    ((api.t7.DescriptorRenderer$e) o0).$init(o1, i4, i3);
                    api.t7.DescriptorRenderer$e.CONST = o0;
                    o0 = api.t7.DescriptorRenderer$e.$allocate();
                    o1 = "LATEINIT";
                    i4 = 11;
                    ((api.t7.DescriptorRenderer$e) o0).$init(o1, i4, i3);
                    api.t7.DescriptorRenderer$e.LATEINIT = o0;
                    o0 = api.t7.DescriptorRenderer$e.$allocate();
                    o1 = "FUN";
                    i4 = 12;
                    ((api.t7.DescriptorRenderer$e) o0).$init(o1, i4, i3);
                    api.t7.DescriptorRenderer$e.FUN = o0;
                    o0 = api.t7.DescriptorRenderer$e.$allocate();
                    o1 = "VALUE";
                    i4 = 13;
                    ((api.t7.DescriptorRenderer$e) o0).$init(o1, i4, i3);
                    api.t7.DescriptorRenderer$e.VALUE = o0;
                    o0 = api.t7.DescriptorRenderer$e.$values();
                    api.t7.DescriptorRenderer$e.$VALUES = o0;
                    o0 = api.u6.EnumEntries$b.a(o0);
                    api.t7.DescriptorRenderer$e.$ENTRIES = o0;
                    o0 = api.t7.DescriptorRenderer$a$e$a.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.t7.DescriptorRenderer$a$e$a) o0).$init(o1);
                    api.t7.DescriptorRenderer$e.Companion = o0;
                    o0 = api.t7.DescriptorRenderer$e.values();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i3 = java.lang.reflect.Array.getLength(o0);
                case 1:
                    if (i2 >= i3) { block = 5; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i2];
                    i5 = ((api.t7.DescriptorRenderer$e) o4).includeByDefault;
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o4);
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    o0 = api.n6.q.d1(o1);
                    api.t7.DescriptorRenderer$e.ALL_EXCEPT_ANNOTATIONS = o0;
                    o0 = api.t7.DescriptorRenderer$e.values();
                    o0 = api.n6.i.G0(o0);
                    api.t7.DescriptorRenderer$e.ALL = o0;
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;IZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.t7.DescriptorRenderer$e) self).includeByDefault = arg3;
        return;
    }

    /** valueOf(Ljava/lang/String;)Lt7/e; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.t7.DescriptorRenderer$e.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.t7.DescriptorRenderer$e.class);
        return arg1;
    }

    /** values()[Lt7/e; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.t7.DescriptorRenderer$e.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.t7.DescriptorRenderer$e[].class);
        return o0;
    }
}
