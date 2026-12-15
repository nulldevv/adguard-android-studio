package lowered.R6;

/** CallableMemberDescriptor.java (R6.b$a) */
public final class CallableMemberDescriptor$a {
    /** [LR6/b$a; */
    public static Object[] $VALUES;
    /** LR6/b$a; */
    public static Object DECLARATION;
    /** LR6/b$a; */
    public static Object DELEGATION;
    /** LR6/b$a; */
    public static Object FAKE_OVERRIDE;
    /** LR6/b$a; */
    public static Object SYNTHESIZED;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.R6.CallableMemberDescriptor$a.$allocate();
        o1 = "DECLARATION";
        i2 = 0;
        o2 = null;
        ((api.R6.CallableMemberDescriptor$a) o0).$init(o1, i2);
        api.R6.CallableMemberDescriptor$a.DECLARATION = o0;
        o1 = api.R6.CallableMemberDescriptor$a.$allocate();
        o2 = "FAKE_OVERRIDE";
        i3 = 1;
        ((api.R6.CallableMemberDescriptor$a) o1).$init(o2, i3);
        api.R6.CallableMemberDescriptor$a.FAKE_OVERRIDE = o1;
        o2 = api.R6.CallableMemberDescriptor$a.$allocate();
        o3 = "DELEGATION";
        i4 = 2;
        ((api.R6.CallableMemberDescriptor$a) o2).$init(o3, i4);
        api.R6.CallableMemberDescriptor$a.DELEGATION = o2;
        o3 = api.R6.CallableMemberDescriptor$a.$allocate();
        o4 = "SYNTHESIZED";
        i5 = 3;
        ((api.R6.CallableMemberDescriptor$a) o3).$init(o4, i5);
        api.R6.CallableMemberDescriptor$a.SYNTHESIZED = o3;
        o0 = new api.R6.CallableMemberDescriptor$a[] {(api.R6.CallableMemberDescriptor$a) o0, (api.R6.CallableMemberDescriptor$a) o1, (api.R6.CallableMemberDescriptor$a) o2, (api.R6.CallableMemberDescriptor$a) o3};
        api.R6.CallableMemberDescriptor$a.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)LR6/b$a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.R6.CallableMemberDescriptor$a.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.R6.CallableMemberDescriptor$a.class);
        return arg1;
    }

    /** values()[LR6/b$a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.R6.CallableMemberDescriptor$a.$VALUES;
        o0 = ((api.arrays.api_R6_b$a$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.R6.CallableMemberDescriptor$a[].class);
        return o0;
    }

    /** isReal()Z */
    public static int isReal(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.R6.CallableMemberDescriptor$a.FAKE_OVERRIDE;
                    if (self == o0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }
}
