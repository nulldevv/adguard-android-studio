package lowered.U6;

/** ClassDescriptorBase.java (U6.g) */
public final class ClassDescriptorBase {
    /** LR6/m; */
    public Object m;
    /** LR6/b0; */
    public Object n;
    public boolean o;

    /** <init>(LH7/n;LR6/m;Lq7/f;LR6/b0;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.U6.ClassDescriptorBase.y0(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.U6.ClassDescriptorBase.y0(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.U6.ClassDescriptorBase.y0(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.U6.ClassDescriptorBase.y0(i0);
                case 8:
                    ((api.U6.AbstractClassDescriptor) self).$init(arg1, arg3);
                    ((api.U6.ClassDescriptorBase) self).m = arg2;
                    ((api.U6.ClassDescriptorBase) self).n = arg4;
                    ((api.U6.ClassDescriptorBase) self).o = arg5;
                    return;
            }
        }
    }

    /** y0(I)V */
    public static void y0(int arg1) throws Throwable {
        Object o2 = null, o3 = null, o5 = null, o6 = null, o8 = null, oA0 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 5;
                    i1 = 4;
                    if (arg1 == i1) { block = 3; continue; }
                case 1:
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    o2 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 4; continue;
                case 3:
                    o2 = "@NotNull method %s.%s must not return null";
                case 4:
                    i3 = 3;
                    i4 = 2;
                    if (arg1 == i1) { block = 7; continue; }
                case 5:
                    if (arg1 == i0) { block = 7; continue; }
                case 6:
                    i5 = i3;
                    block = 8; continue;
                case 7:
                    i5 = i4;
                case 8:
                    o5 = new api.java.lang.Object[i5];
                    o6 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
                    i7 = 1;
                    i8 = 0;
                    o8 = null;
                    if (arg1 == i7) { block = 17; continue; }
                case 9:
                    if (arg1 == i4) { block = 16; continue; }
                case 10:
                    if (arg1 == i3) { block = 15; continue; }
                case 11:
                    if (arg1 == i1) { block = 14; continue; }
                case 12:
                    if (arg1 == i0) { block = 14; continue; }
                case 13:
                    o3 = "storageManager";
                    ((Object[]) o5)[i8] = o3;
                    block = 18; continue;
                case 14:
                    ((Object[]) o5)[i8] = o6;
                    block = 18; continue;
                case 15:
                    o3 = "source";
                    ((Object[]) o5)[i8] = o3;
                    block = 18; continue;
                case 16:
                    o3 = "name";
                    ((Object[]) o5)[i8] = o3;
                    block = 18; continue;
                case 17:
                    o3 = "containingDeclaration";
                    ((Object[]) o5)[i8] = o3;
                case 18:
                    if (arg1 == i1) { block = 22; continue; }
                case 19:
                    if (arg1 == i0) { block = 21; continue; }
                case 20:
                    ((Object[]) o5)[i7] = o6;
                    block = 23; continue;
                case 21:
                    o3 = "getSource";
                    ((Object[]) o5)[i7] = o3;
                    block = 23; continue;
                case 22:
                    o3 = "getContainingDeclaration";
                    ((Object[]) o5)[i7] = o3;
                case 23:
                    if (arg1 == i1) { block = 26; continue; }
                case 24:
                    if (arg1 == i0) { block = 26; continue; }
                case 25:
                    o3 = "<init>";
                    ((Object[]) o5)[i4] = o3;
                case 26:
                    o2 = api.java.lang.String.format(o2, o5);
                    if (arg1 == i1) { block = 29; continue; }
                case 27:
                    if (arg1 == i0) { block = 29; continue; }
                case 28:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o2);
                    block = 30; continue;
                case 29:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o2);
                case 30:
                    throw (Throwable) oA0;
            }
        }
    }

    /** b()LR6/m; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.ClassDescriptorBase) self).m;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 4;
                    api.U6.ClassDescriptorBase.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** getSource()LR6/b0; */
    public static Object getSource(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.ClassDescriptorBase) self).n;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 5;
                    api.U6.ClassDescriptorBase.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** isExternal()Z */
    public static int isExternal(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U6.ClassDescriptorBase) self).o;
        return i0;
    }
}
