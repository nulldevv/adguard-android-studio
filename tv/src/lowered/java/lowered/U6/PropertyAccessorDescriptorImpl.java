package lowered.U6;

/** PropertyAccessorDescriptorImpl.java (U6.B) */
public abstract class PropertyAccessorDescriptorImpl {
    public boolean l;
    public boolean m;
    /** LR6/E; */
    public Object n;
    /** LR6/V; */
    public Object o;
    public boolean p;
    /** LR6/b$a; */
    public Object q;
    /** LR6/u; */
    public Object r;
    /** LR6/y; */
    public Object s;

    /** H0()LR6/U; */
    public abstract Object H0();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(LR6/E;LR6/u;LR6/V;LS6/g;Lq7/f;ZZZLR6/b$a;LR6/b0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, int arg8, Object arg9, Object arg10) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.U6.PropertyAccessorDescriptorImpl.E(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.U6.PropertyAccessorDescriptorImpl.E(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.U6.PropertyAccessorDescriptorImpl.E(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.U6.PropertyAccessorDescriptorImpl.E(i0);
                case 8:
                    if (arg5 != null) { block = 10; continue; }
                case 9:
                    i0 = 4;
                    api.U6.PropertyAccessorDescriptorImpl.E(i0);
                case 10:
                    if (arg10 != null) { block = 12; continue; }
                case 11:
                    i0 = 5;
                    api.U6.PropertyAccessorDescriptorImpl.E(i0);
                case 12:
                    o0 = ((api.R6.ValueDescriptor) arg3).b();
                    ((api.U6.DeclarationDescriptorNonRootImpl) self).$init(o0, arg4, arg5, arg10);
                    iA4 = 0;
                    arg4 = null;
                    ((api.U6.PropertyAccessorDescriptorImpl) self).s = arg4;
                    ((api.U6.PropertyAccessorDescriptorImpl) self).n = arg1;
                    ((api.U6.PropertyAccessorDescriptorImpl) self).r = arg2;
                    ((api.U6.PropertyAccessorDescriptorImpl) self).o = arg3;
                    ((api.U6.PropertyAccessorDescriptorImpl) self).l = arg6;
                    ((api.U6.PropertyAccessorDescriptorImpl) self).m = arg7;
                    ((api.U6.PropertyAccessorDescriptorImpl) self).p = arg8;
                    ((api.U6.PropertyAccessorDescriptorImpl) self).q = arg9;
                    return;
            }
        }
    }

    /** E(I)V */
    public static void E(int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA0 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 6: block = 2; continue;
                        case 7: block = 1; continue;
                        case 8: block = 2; continue;
                        case 9: block = 2; continue;
                        case 10: block = 2; continue;
                        case 11: block = 2; continue;
                        case 12: block = 2; continue;
                        case 13: block = 2; continue;
                        case 14: block = 2; continue;
                        case 15: block = 2; continue;
                    }
                case 1:
                    o0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 3; continue;
                case 2:
                    o0 = "@NotNull method %s.%s must not return null";
                case 3:
                    i1 = 2;
                    switch (arg1) {
                        case 6: block = 5; continue;
                        case 7: block = 4; continue;
                        case 8: block = 5; continue;
                        case 9: block = 5; continue;
                        case 10: block = 5; continue;
                        case 11: block = 5; continue;
                        case 12: block = 5; continue;
                        case 13: block = 5; continue;
                        case 14: block = 5; continue;
                        case 15: block = 5; continue;
                    }
                case 4:
                    i2 = 3;
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    o2 = new api.java.lang.Object[i2];
                    o3 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                    i4 = 0;
                    o4 = null;
                    switch (arg1) {
                        case 1: block = 15; continue;
                        case 2: block = 14; continue;
                        case 3: block = 13; continue;
                        case 4: block = 12; continue;
                        case 5: block = 11; continue;
                        case 6: block = 10; continue;
                        case 7: block = 9; continue;
                        case 8: block = 10; continue;
                        case 9: block = 10; continue;
                        case 10: block = 10; continue;
                        case 11: block = 10; continue;
                        case 12: block = 10; continue;
                        case 13: block = 10; continue;
                        case 14: block = 10; continue;
                        case 15: block = 10; continue;
                        case 16: block = 8; continue;
                    }
                case 7:
                    o5 = "modality";
                    ((Object[]) o2)[i4] = o5;
                    block = 16; continue;
                case 8:
                    o5 = "overriddenDescriptors";
                    ((Object[]) o2)[i4] = o5;
                    block = 16; continue;
                case 9:
                    o5 = "substitutor";
                    ((Object[]) o2)[i4] = o5;
                    block = 16; continue;
                case 10:
                    ((Object[]) o2)[i4] = o3;
                    block = 16; continue;
                case 11:
                    o5 = "source";
                    ((Object[]) o2)[i4] = o5;
                    block = 16; continue;
                case 12:
                    o5 = "name";
                    ((Object[]) o2)[i4] = o5;
                    block = 16; continue;
                case 13:
                    o5 = "annotations";
                    ((Object[]) o2)[i4] = o5;
                    block = 16; continue;
                case 14:
                    o5 = "correspondingProperty";
                    ((Object[]) o2)[i4] = o5;
                    block = 16; continue;
                case 15:
                    o5 = "visibility";
                    ((Object[]) o2)[i4] = o5;
                case 16:
                    o4 = "substitute";
                    i5 = 1;
                    switch (arg1) {
                        case 6: block = 26; continue;
                        case 7: block = 17; continue;
                        case 8: block = 25; continue;
                        case 9: block = 24; continue;
                        case 10: block = 23; continue;
                        case 11: block = 22; continue;
                        case 12: block = 21; continue;
                        case 13: block = 20; continue;
                        case 14: block = 19; continue;
                        case 15: block = 18; continue;
                    }
                case 17:
                    ((Object[]) o2)[i5] = o3;
                    block = 27; continue;
                case 18:
                    o3 = "getOverriddenDescriptors";
                    ((Object[]) o2)[i5] = o3;
                    block = 27; continue;
                case 19:
                    o3 = "getContextReceiverParameters";
                    ((Object[]) o2)[i5] = o3;
                    block = 27; continue;
                case 20:
                    o3 = "getCorrespondingProperty";
                    ((Object[]) o2)[i5] = o3;
                    block = 27; continue;
                case 21:
                    o3 = "getCorrespondingVariable";
                    ((Object[]) o2)[i5] = o3;
                    block = 27; continue;
                case 22:
                    o3 = "getVisibility";
                    ((Object[]) o2)[i5] = o3;
                    block = 27; continue;
                case 23:
                    o3 = "getModality";
                    ((Object[]) o2)[i5] = o3;
                    block = 27; continue;
                case 24:
                    o3 = "getTypeParameters";
                    ((Object[]) o2)[i5] = o3;
                    block = 27; continue;
                case 25:
                    ((Object[]) o2)[i5] = o4;
                    block = 27; continue;
                case 26:
                    o3 = "getKind";
                    ((Object[]) o2)[i5] = o3;
                case 27:
                    switch (arg1) {
                        case 6: block = 31; continue;
                        case 7: block = 30; continue;
                        case 8: block = 31; continue;
                        case 9: block = 31; continue;
                        case 10: block = 31; continue;
                        case 11: block = 31; continue;
                        case 12: block = 31; continue;
                        case 13: block = 31; continue;
                        case 14: block = 31; continue;
                        case 15: block = 31; continue;
                        case 16: block = 29; continue;
                    }
                case 28:
                    o3 = "<init>";
                    ((Object[]) o2)[i1] = o3;
                    block = 31; continue;
                case 29:
                    o3 = "setOverriddenDescriptors";
                    ((Object[]) o2)[i1] = o3;
                    block = 31; continue;
                case 30:
                    ((Object[]) o2)[i1] = o4;
                case 31:
                    o0 = api.java.lang.String.format(o0, o2);
                    switch (arg1) {
                        case 6: block = 33; continue;
                        case 7: block = 32; continue;
                        case 8: block = 33; continue;
                        case 9: block = 33; continue;
                        case 10: block = 33; continue;
                        case 11: block = 33; continue;
                        case 12: block = 33; continue;
                        case 13: block = 33; continue;
                        case 14: block = 33; continue;
                        case 15: block = 33; continue;
                    }
                case 32:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o0);
                    block = 34; continue;
                case 33:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o0);
                case 34:
                    throw (Throwable) oA0;
            }
        }
    }

    /** A0()Z */
    public static int A0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** C()Z */
    public static int C(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** C0()Z */
    public static int C0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** G0(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LR6/U; */
    public static Object G0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        arg2 = "Accessors must be copied by the corresponding property";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
        throw (Throwable) arg1;
    }

    /** I()Z */
    public static int I(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** I0(Z)Ljava/util/Collection; */
    public static Object I0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = ((api.U6.PropertyAccessorDescriptorImpl) self).z0();
                    o1 = ((api.R6.PropertyDescriptor) o1).e();
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.R6.PropertyDescriptor.class);
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.R6.PropertyDescriptor) o2).getGetter();
                    block = 5; continue;
                case 4:
                    o2 = ((api.R6.PropertyDescriptor) o2).getSetter();
                case 5:
                    if (o2 == null) { block = 1; continue; }
                case 6:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 1; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** J0(Z)V */
    public static void J0(Object self, int arg1) throws Throwable {
        ((api.U6.PropertyAccessorDescriptorImpl) self).l = arg1;
        return;
    }

    /** K0(LR6/y;)V */
    public static void K0(Object self, Object arg1) throws Throwable {
        ((api.U6.PropertyAccessorDescriptorImpl) self).s = arg1;
        return;
    }

    /** L0(LR6/u;)V */
    public static void L0(Object self, Object arg1) throws Throwable {
        ((api.U6.PropertyAccessorDescriptorImpl) self).r = arg1;
        return;
    }

    /** M()Z */
    public static int M(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** S()Z */
    public static int S(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U6.PropertyAccessorDescriptorImpl) self).l;
        return i0;
    }

    /** W(LR6/a$a;)Ljava/lang/Object; */
    public static Object W(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** a()LR6/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertyAccessorDescriptorImpl) self).H0();
        return o0;
    }

    /** a()LR6/b; */
    public static Object a$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertyAccessorDescriptorImpl) self).H0();
        return o0;
    }

    /** a()LR6/m; */
    public static Object a$3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertyAccessorDescriptorImpl) self).H0();
        return o0;
    }

    /** a()LR6/y; */
    public static Object a$4(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertyAccessorDescriptorImpl) self).H0();
        return o0;
    }

    /** a0()LR6/y; */
    public static Object a0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertyAccessorDescriptorImpl) self).s;
        return o0;
    }

    /** b0()LR6/Y; */
    public static Object b0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertyAccessorDescriptorImpl) self).z0();
        o0 = ((api.R6.CallableDescriptor) o0).b0();
        return o0;
    }

    /** c(LI7/q0;)LR6/n; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.PropertyAccessorDescriptorImpl) self).c(arg1);
        return arg1;
    }

    /** c(LI7/q0;)LR6/y; */
    public static Object c$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 7;
                    api.U6.PropertyAccessorDescriptorImpl.E(iA1);
                case 2:
                    return self;
            }
        }
    }

    /** getTypeParameters()Ljava/util/List; */
    public static Object getTypeParameters(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Collections.emptyList();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 9;
                    api.U6.PropertyAccessorDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** getVisibility()LR6/u; */
    public static Object getVisibility(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.PropertyAccessorDescriptorImpl) self).r;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 11;
                    api.U6.PropertyAccessorDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** h0()LR6/Y; */
    public static Object h0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertyAccessorDescriptorImpl) self).z0();
        o0 = ((api.R6.CallableDescriptor) o0).h0();
        return o0;
    }

    /** isExternal()Z */
    public static int isExternal(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U6.PropertyAccessorDescriptorImpl) self).m;
        return i0;
    }

    /** isInfix()Z */
    public static int isInfix(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isInline()Z */
    public static int isInline(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U6.PropertyAccessorDescriptorImpl) self).p;
        return i0;
    }

    /** isOperator()Z */
    public static int isOperator(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isSuspend()Z */
    public static int isSuspend(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** j()LR6/b$a; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.PropertyAccessorDescriptorImpl) self).q;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 6;
                    api.U6.PropertyAccessorDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** k()LR6/E; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.PropertyAccessorDescriptorImpl) self).n;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 10;
                    api.U6.PropertyAccessorDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** m0()Ljava/util/List; */
    public static Object m0(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.PropertyAccessorDescriptorImpl) self).z0();
                    o0 = ((api.R6.CallableDescriptor) o0).m0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 14;
                    api.U6.PropertyAccessorDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** t0(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LR6/b; */
    public static Object t0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        arg1 = ((api.U6.PropertyAccessorDescriptorImpl) self).G0(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** u0()Z */
    public static int u0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** v0(Ljava/util/Collection;)V */
    public static void v0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 16;
                    api.U6.PropertyAccessorDescriptorImpl.E(iA1);
                case 2:
                    return;
            }
        }
    }

    /** y0()LR6/p; */
    public static Object y0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertyAccessorDescriptorImpl) self).H0();
        return o0;
    }

    /** z0()LR6/V; */
    public static Object z0(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.PropertyAccessorDescriptorImpl) self).o;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 13;
                    api.U6.PropertyAccessorDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }
}
