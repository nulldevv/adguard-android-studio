package lowered.U6;

/** MutableClassDescriptor.java (U6.y) */
public final class MutableClassDescriptor {
    /** LR6/f; */
    public Object p;
    public boolean q;
    /** LR6/E; */
    public Object r;
    /** LR6/u; */
    public Object s;
    /** LI7/h0; */
    public Object t;
    /** Ljava/util/List; */
    public Object u;
    /** Ljava/util/Collection; */
    public Object v;
    /** LH7/n; */
    public Object w;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(LR6/m;LR6/f;ZZLq7/f;LR6/b0;LH7/n;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.U6.MutableClassDescriptor.y0(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.U6.MutableClassDescriptor.y0(i0);
                case 4:
                    if (arg5 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.U6.MutableClassDescriptor.y0(i0);
                case 6:
                    if (arg6 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.U6.MutableClassDescriptor.y0(i0);
                case 8:
                    if (arg7 != null) { block = 10; continue; }
                case 9:
                    i0 = 4;
                    api.U6.MutableClassDescriptor.y0(i0);
                case 10:
                    o0 = self;
                    o1 = arg7;
                    o2 = arg1;
                    o3 = arg5;
                    o4 = arg6;
                    i5 = arg4;
                    ((api.U6.ClassDescriptorBase) o0).$init(o1, o2, o3, o4, i5);
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    ((api.U6.MutableClassDescriptor) self).v = arg1;
                    ((api.U6.MutableClassDescriptor) self).w = arg7;
                    ((api.U6.MutableClassDescriptor) self).p = arg2;
                    ((api.U6.MutableClassDescriptor) self).q = arg3;
                    return;
            }
        }
    }

    /** y0(I)V */
    public static void y0(int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA0 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 5: block = 2; continue;
                        case 6: block = 1; continue;
                        case 7: block = 2; continue;
                        case 8: block = 2; continue;
                        case 9: block = 1; continue;
                        case 10: block = 2; continue;
                        case 11: block = 2; continue;
                        case 12: block = 1; continue;
                        case 13: block = 2; continue;
                        case 14: block = 1; continue;
                        case 15: block = 2; continue;
                        case 16: block = 1; continue;
                        case 17: block = 2; continue;
                        case 18: block = 2; continue;
                        case 19: block = 2; continue;
                    }
                case 1:
                    o0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 3; continue;
                case 2:
                    o0 = "@NotNull method %s.%s must not return null";
                case 3:
                    i1 = 2;
                    switch (arg1) {
                        case 5: block = 5; continue;
                        case 6: block = 4; continue;
                        case 7: block = 5; continue;
                        case 8: block = 5; continue;
                        case 9: block = 4; continue;
                        case 10: block = 5; continue;
                        case 11: block = 5; continue;
                        case 12: block = 4; continue;
                        case 13: block = 5; continue;
                        case 14: block = 4; continue;
                        case 15: block = 5; continue;
                        case 16: block = 4; continue;
                        case 17: block = 5; continue;
                        case 18: block = 5; continue;
                        case 19: block = 5; continue;
                    }
                case 4:
                    i2 = 3;
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    o2 = new api.java.lang.Object[i2];
                    o3 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                    i4 = 0;
                    o4 = null;
                    switch (arg1) {
                        case 1: block = 17; continue;
                        case 2: block = 16; continue;
                        case 3: block = 15; continue;
                        case 4: block = 14; continue;
                        case 5: block = 13; continue;
                        case 6: block = 12; continue;
                        case 7: block = 13; continue;
                        case 8: block = 13; continue;
                        case 9: block = 11; continue;
                        case 10: block = 13; continue;
                        case 11: block = 13; continue;
                        case 12: block = 10; continue;
                        case 13: block = 13; continue;
                        case 14: block = 9; continue;
                        case 15: block = 13; continue;
                        case 16: block = 8; continue;
                        case 17: block = 13; continue;
                        case 18: block = 13; continue;
                        case 19: block = 13; continue;
                    }
                case 7:
                    o5 = "containingDeclaration";
                    ((Object[]) o2)[i4] = o5;
                    block = 18; continue;
                case 8:
                    o5 = "kotlinTypeRefiner";
                    ((Object[]) o2)[i4] = o5;
                    block = 18; continue;
                case 9:
                    o5 = "typeParameters";
                    ((Object[]) o2)[i4] = o5;
                    block = 18; continue;
                case 10:
                    o5 = "supertype";
                    ((Object[]) o2)[i4] = o5;
                    block = 18; continue;
                case 11:
                    o5 = "visibility";
                    ((Object[]) o2)[i4] = o5;
                    block = 18; continue;
                case 12:
                    o5 = "modality";
                    ((Object[]) o2)[i4] = o5;
                    block = 18; continue;
                case 13:
                    ((Object[]) o2)[i4] = o3;
                    block = 18; continue;
                case 14:
                    o5 = "storageManager";
                    ((Object[]) o2)[i4] = o5;
                    block = 18; continue;
                case 15:
                    o5 = "source";
                    ((Object[]) o2)[i4] = o5;
                    block = 18; continue;
                case 16:
                    o5 = "name";
                    ((Object[]) o2)[i4] = o5;
                    block = 18; continue;
                case 17:
                    o5 = "kind";
                    ((Object[]) o2)[i4] = o5;
                case 18:
                    o4 = "getUnsubstitutedMemberScope";
                    i5 = 1;
                    switch (arg1) {
                        case 5: block = 29; continue;
                        case 6: block = 19; continue;
                        case 7: block = 28; continue;
                        case 8: block = 27; continue;
                        case 9: block = 19; continue;
                        case 10: block = 26; continue;
                        case 11: block = 25; continue;
                        case 12: block = 19; continue;
                        case 13: block = 24; continue;
                        case 14: block = 19; continue;
                        case 15: block = 23; continue;
                        case 16: block = 19; continue;
                        case 17: block = 22; continue;
                        case 18: block = 21; continue;
                        case 19: block = 20; continue;
                    }
                case 19:
                    ((Object[]) o2)[i5] = o3;
                    block = 30; continue;
                case 20:
                    o3 = "getSealedSubclasses";
                    ((Object[]) o2)[i5] = o3;
                    block = 30; continue;
                case 21:
                    o3 = "getStaticScope";
                    ((Object[]) o2)[i5] = o3;
                    block = 30; continue;
                case 22:
                    ((Object[]) o2)[i5] = o4;
                    block = 30; continue;
                case 23:
                    o3 = "getDeclaredTypeParameters";
                    ((Object[]) o2)[i5] = o3;
                    block = 30; continue;
                case 24:
                    o3 = "getConstructors";
                    ((Object[]) o2)[i5] = o3;
                    block = 30; continue;
                case 25:
                    o3 = "getTypeConstructor";
                    ((Object[]) o2)[i5] = o3;
                    block = 30; continue;
                case 26:
                    o3 = "getVisibility";
                    ((Object[]) o2)[i5] = o3;
                    block = 30; continue;
                case 27:
                    o3 = "getKind";
                    ((Object[]) o2)[i5] = o3;
                    block = 30; continue;
                case 28:
                    o3 = "getModality";
                    ((Object[]) o2)[i5] = o3;
                    block = 30; continue;
                case 29:
                    o3 = "getAnnotations";
                    ((Object[]) o2)[i5] = o3;
                case 30:
                    switch (arg1) {
                        case 5: block = 37; continue;
                        case 6: block = 36; continue;
                        case 7: block = 37; continue;
                        case 8: block = 37; continue;
                        case 9: block = 35; continue;
                        case 10: block = 37; continue;
                        case 11: block = 37; continue;
                        case 12: block = 34; continue;
                        case 13: block = 37; continue;
                        case 14: block = 33; continue;
                        case 15: block = 37; continue;
                        case 16: block = 32; continue;
                        case 17: block = 37; continue;
                        case 18: block = 37; continue;
                        case 19: block = 37; continue;
                    }
                case 31:
                    o3 = "<init>";
                    ((Object[]) o2)[i1] = o3;
                    block = 37; continue;
                case 32:
                    ((Object[]) o2)[i1] = o4;
                    block = 37; continue;
                case 33:
                    o3 = "setTypeParameterDescriptors";
                    ((Object[]) o2)[i1] = o3;
                    block = 37; continue;
                case 34:
                    o3 = "addSupertype";
                    ((Object[]) o2)[i1] = o3;
                    block = 37; continue;
                case 35:
                    o3 = "setVisibility";
                    ((Object[]) o2)[i1] = o3;
                    block = 37; continue;
                case 36:
                    o3 = "setModality";
                    ((Object[]) o2)[i1] = o3;
                case 37:
                    o0 = api.java.lang.String.format(o0, o2);
                    switch (arg1) {
                        case 5: block = 39; continue;
                        case 6: block = 38; continue;
                        case 7: block = 39; continue;
                        case 8: block = 39; continue;
                        case 9: block = 38; continue;
                        case 10: block = 39; continue;
                        case 11: block = 39; continue;
                        case 12: block = 38; continue;
                        case 13: block = 39; continue;
                        case 14: block = 38; continue;
                        case 15: block = 39; continue;
                        case 16: block = 38; continue;
                        case 17: block = 39; continue;
                        case 18: block = 39; continue;
                        case 19: block = 39; continue;
                    }
                case 38:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o0);
                    block = 40; continue;
                case 39:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o0);
                case 40:
                    throw (Throwable) oA0;
            }
        }
    }

    /** C0()Z */
    public static int C0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** E0()Z */
    public static int E0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** G()Z */
    public static int G(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** H0()V */
    public static void H0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I7.ClassTypeConstructorImpl.$allocate();
                    o1 = ((api.U6.MutableClassDescriptor) self).u;
                    o2 = ((api.U6.MutableClassDescriptor) self).v;
                    o3 = ((api.U6.MutableClassDescriptor) self).w;
                    ((api.I7.ClassTypeConstructorImpl) o0).$init(self, o1, o2, o3);
                    ((api.U6.MutableClassDescriptor) self).t = o0;
                    o0 = ((api.U6.MutableClassDescriptor) self).I0();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.R6.FunctionDescriptor.class);
                    o1 = bridge.Runtime.cast(o1, api.U6.ClassConstructorDescriptorImpl.class);
                    o2 = ((api.U6.AbstractClassDescriptor) self).r();
                    ((api.U6.FunctionDescriptorImpl) o1).d1(o2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** I()Z */
    public static int I(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** I0()Ljava/util/Set; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Collections.emptySet();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 13;
                    api.U6.MutableClassDescriptor.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** J()Z */
    public static int J(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U6.MutableClassDescriptor) self).q;
        return i0;
    }

    /** J0(LR6/E;)V */
    public static void J0(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 6;
                    api.U6.MutableClassDescriptor.y0(i0);
                case 2:
                    ((api.U6.MutableClassDescriptor) self).r = arg1;
                    return;
            }
        }
    }

    /** K0(Ljava/util/List;)V */
    public static void K0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 14;
                    api.U6.MutableClassDescriptor.y0(i0);
                case 2:
                    o0 = ((api.U6.MutableClassDescriptor) self).u;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init(arg1);
                    ((api.U6.MutableClassDescriptor) self).u = o0;
                    return;
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Type parameters are already set for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.U6.AbstractClassDescriptor) self).getName();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** L0(LR6/u;)V */
    public static void L0(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 9;
                    api.U6.MutableClassDescriptor.y0(i0);
                case 2:
                    ((api.U6.MutableClassDescriptor) self).s = arg1;
                    return;
            }
        }
    }

    /** O()LR6/d; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** P()LB7/h; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.B7.MemberScope$b$h$b.b;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 18;
                    api.U6.MutableClassDescriptor.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** R()LR6/e; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** g()Ljava/util/Collection; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.MutableClassDescriptor) self).I0();
        return o0;
    }

    /** getAnnotations()LS6/g; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.S6.Annotations$g.b;
                    o0 = ((api.S6.Annotations$a$g$a) o0).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 5;
                    api.U6.MutableClassDescriptor.y0(i1);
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
                    o0 = ((api.U6.MutableClassDescriptor) self).s;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 10;
                    api.U6.MutableClassDescriptor.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** h()LI7/h0; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.MutableClassDescriptor) self).t;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 11;
                    api.U6.MutableClassDescriptor.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** isInline()Z */
    public static int isInline(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** j()LR6/f; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.MutableClassDescriptor) self).p;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 8;
                    api.U6.MutableClassDescriptor.y0(i1);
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
                    o0 = ((api.U6.MutableClassDescriptor) self).r;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 7;
                    api.U6.MutableClassDescriptor.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** l()Ljava/util/Collection; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Collections.emptyList();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 19;
                    api.U6.MutableClassDescriptor.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** n0(LJ7/g;)LB7/h; */
    public static Object n0(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 16;
                    api.U6.MutableClassDescriptor.y0(iA1);
                case 2:
                    arg1 = api.B7.MemberScope$b$h$b.b;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    i0 = 17;
                    api.U6.MutableClassDescriptor.y0(i0);
                case 4:
                    return arg1;
            }
        }
    }

    /** t()Ljava/util/List; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.MutableClassDescriptor) self).u;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 15;
                    api.U6.MutableClassDescriptor.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.U6.DeclarationDescriptorImpl.n0(self);
        return o0;
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** x0()LR6/i0; */
    public static Object x0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** z()Z */
    public static int z(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
