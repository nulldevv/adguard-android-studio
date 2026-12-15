package lowered.U6;

/** PropertyDescriptorImpl.java (U6.C$a) */
public final class PropertyDescriptorImpl$a {
    /** LR6/m; */
    public Object a;
    /** LR6/E; */
    public Object b;
    /** LR6/u; */
    public Object c;
    /** LR6/V; */
    public Object d;
    public boolean e;
    /** LR6/b$a; */
    public Object f;
    /** LI7/o0; */
    public Object g;
    public boolean h;
    /** LR6/Y; */
    public Object i;
    /** Ljava/util/List; */
    public Object j;
    /** Lq7/f; */
    public Object k;
    /** LI7/G; */
    public Object l;
    /** LU6/C; */
    public Object m;

    /** <init>(LU6/C;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.U6.PropertyDescriptorImpl$a) self).m = arg1;
        ((api.java.lang.Object) self).$init();
        o0 = ((api.U6.DeclarationDescriptorNonRootImpl) arg1).b();
        ((api.U6.PropertyDescriptorImpl$a) self).a = o0;
        o0 = ((api.U6.PropertyDescriptorImpl) arg1).k();
        ((api.U6.PropertyDescriptorImpl$a) self).b = o0;
        o0 = ((api.U6.PropertyDescriptorImpl) arg1).getVisibility();
        ((api.U6.PropertyDescriptorImpl$a) self).c = o0;
        i0 = 0;
        o0 = null;
        ((api.U6.PropertyDescriptorImpl$a) self).d = o0;
        i1 = 0;
        o1 = null;
        ((api.U6.PropertyDescriptorImpl$a) self).e = i1;
        o1 = ((api.U6.PropertyDescriptorImpl) arg1).j();
        ((api.U6.PropertyDescriptorImpl$a) self).f = o1;
        o1 = api.I7.TypeSubstitution$o0.b;
        ((api.U6.PropertyDescriptorImpl$a) self).g = o1;
        i1 = 1;
        ((api.U6.PropertyDescriptorImpl$a) self).h = i1;
        o1 = api.U6.PropertyDescriptorImpl.J0(arg1);
        ((api.U6.PropertyDescriptorImpl$a) self).i = o1;
        ((api.U6.PropertyDescriptorImpl$a) self).j = o0;
        o0 = ((api.U6.DeclarationDescriptorImpl) arg1).getName();
        ((api.U6.PropertyDescriptorImpl$a) self).k = o0;
        arg1 = ((api.U6.VariableDescriptorImpl) arg1).getType();
        ((api.U6.PropertyDescriptorImpl$a) self).l = arg1;
        return;
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o0 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i14 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1;
                    i1 = 17;
                    i2 = 16;
                    i3 = 14;
                    i4 = 13;
                    i5 = 19;
                    i6 = 11;
                    i7 = 9;
                    i8 = 7;
                    i9 = 5;
                    i10 = 3;
                    i11 = 2;
                    i12 = 1;
                    if (i0 == i12) { block = 13; continue; }
                case 1:
                    if (i0 == i11) { block = 13; continue; }
                case 2:
                    if (i0 == i10) { block = 13; continue; }
                case 3:
                    if (i0 == i9) { block = 13; continue; }
                case 4:
                    if (i0 == i8) { block = 13; continue; }
                case 5:
                    if (i0 == i7) { block = 13; continue; }
                case 6:
                    if (i0 == i6) { block = 13; continue; }
                case 7:
                    if (i0 == i5) { block = 13; continue; }
                case 8:
                    if (i0 == i4) { block = 13; continue; }
                case 9:
                    if (i0 == i3) { block = 13; continue; }
                case 10:
                    if (i0 == i2) { block = 13; continue; }
                case 11:
                    if (i0 == i1) { block = 13; continue; }
                case 12:
                    o13 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 14; continue;
                case 13:
                    o13 = "@NotNull method %s.%s must not return null";
                case 14:
                    if (i0 == i12) { block = 27; continue; }
                case 15:
                    if (i0 == i11) { block = 27; continue; }
                case 16:
                    if (i0 == i10) { block = 27; continue; }
                case 17:
                    if (i0 == i9) { block = 27; continue; }
                case 18:
                    if (i0 == i8) { block = 27; continue; }
                case 19:
                    if (i0 == i7) { block = 27; continue; }
                case 20:
                    if (i0 == i6) { block = 27; continue; }
                case 21:
                    if (i0 == i5) { block = 27; continue; }
                case 22:
                    if (i0 == i4) { block = 27; continue; }
                case 23:
                    if (i0 == i3) { block = 27; continue; }
                case 24:
                    if (i0 == i2) { block = 27; continue; }
                case 25:
                    if (i0 == i1) { block = 27; continue; }
                case 26:
                    i14 = i10;
                    block = 28; continue;
                case 27:
                    i14 = i11;
                case 28:
                    o14 = new api.java.lang.Object[i14];
                    o15 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                    i16 = 0;
                    o16 = null;
                    switch (i0) {
                        case 1: block = 37; continue;
                        case 2: block = 37; continue;
                        case 3: block = 37; continue;
                        case 4: block = 36; continue;
                        case 5: block = 37; continue;
                        case 6: block = 35; continue;
                        case 7: block = 37; continue;
                        case 8: block = 34; continue;
                        case 9: block = 37; continue;
                        case 10: block = 33; continue;
                        case 11: block = 37; continue;
                        case 12: block = 32; continue;
                        case 13: block = 37; continue;
                        case 14: block = 37; continue;
                        case 15: block = 31; continue;
                        case 16: block = 37; continue;
                        case 17: block = 37; continue;
                        case 18: block = 30; continue;
                        case 19: block = 37; continue;
                    }
                case 29:
                    o17 = "owner";
                    ((Object[]) o14)[i16] = o17;
                    block = 38; continue;
                case 30:
                    o17 = "name";
                    ((Object[]) o14)[i16] = o17;
                    block = 38; continue;
                case 31:
                    o17 = "substitution";
                    ((Object[]) o14)[i16] = o17;
                    block = 38; continue;
                case 32:
                    o17 = "typeParameters";
                    ((Object[]) o14)[i16] = o17;
                    block = 38; continue;
                case 33:
                    o17 = "kind";
                    ((Object[]) o14)[i16] = o17;
                    block = 38; continue;
                case 34:
                    o17 = "visibility";
                    ((Object[]) o14)[i16] = o17;
                    block = 38; continue;
                case 35:
                    o17 = "modality";
                    ((Object[]) o14)[i16] = o17;
                    block = 38; continue;
                case 36:
                    o17 = "type";
                    ((Object[]) o14)[i16] = o17;
                    block = 38; continue;
                case 37:
                    ((Object[]) o14)[i16] = o15;
                case 38:
                    o16 = "setOwner";
                    o17 = "setReturnType";
                    o18 = "setModality";
                    o19 = "setVisibility";
                    o20 = "setKind";
                    o21 = "setTypeParameters";
                    o22 = "setSubstitution";
                    o23 = "setName";
                    if (i0 == i12) { block = 62; continue; }
                case 39:
                    if (i0 == i11) { block = 61; continue; }
                case 40:
                    if (i0 == i10) { block = 60; continue; }
                case 41:
                    if (i0 == i9) { block = 59; continue; }
                case 42:
                    if (i0 == i8) { block = 58; continue; }
                case 43:
                    if (i0 == i7) { block = 57; continue; }
                case 44:
                    if (i0 == i6) { block = 56; continue; }
                case 45:
                    if (i0 == i5) { block = 55; continue; }
                case 46:
                    if (i0 == i4) { block = 54; continue; }
                case 47:
                    if (i0 == i3) { block = 53; continue; }
                case 48:
                    if (i0 == i2) { block = 52; continue; }
                case 49:
                    if (i0 == i1) { block = 51; continue; }
                case 50:
                    ((Object[]) o14)[i12] = o15;
                    block = 63; continue;
                case 51:
                    o15 = "setCopyOverrides";
                    ((Object[]) o14)[i12] = o15;
                    block = 63; continue;
                case 52:
                    ((Object[]) o14)[i12] = o22;
                    block = 63; continue;
                case 53:
                    o15 = "setDispatchReceiverParameter";
                    ((Object[]) o14)[i12] = o15;
                    block = 63; continue;
                case 54:
                    ((Object[]) o14)[i12] = o21;
                    block = 63; continue;
                case 55:
                    ((Object[]) o14)[i12] = o23;
                    block = 63; continue;
                case 56:
                    ((Object[]) o14)[i12] = o20;
                    block = 63; continue;
                case 57:
                    ((Object[]) o14)[i12] = o19;
                    block = 63; continue;
                case 58:
                    ((Object[]) o14)[i12] = o18;
                    block = 63; continue;
                case 59:
                    ((Object[]) o14)[i12] = o17;
                    block = 63; continue;
                case 60:
                    o15 = "setPreserveSourceElement";
                    ((Object[]) o14)[i12] = o15;
                    block = 63; continue;
                case 61:
                    o15 = "setOriginal";
                    ((Object[]) o14)[i12] = o15;
                    block = 63; continue;
                case 62:
                    ((Object[]) o14)[i12] = o16;
                case 63:
                    switch (i0) {
                        case 1: block = 72; continue;
                        case 2: block = 72; continue;
                        case 3: block = 72; continue;
                        case 4: block = 71; continue;
                        case 5: block = 72; continue;
                        case 6: block = 70; continue;
                        case 7: block = 72; continue;
                        case 8: block = 69; continue;
                        case 9: block = 72; continue;
                        case 10: block = 68; continue;
                        case 11: block = 72; continue;
                        case 12: block = 67; continue;
                        case 13: block = 72; continue;
                        case 14: block = 72; continue;
                        case 15: block = 66; continue;
                        case 16: block = 72; continue;
                        case 17: block = 72; continue;
                        case 18: block = 65; continue;
                        case 19: block = 72; continue;
                    }
                case 64:
                    ((Object[]) o14)[i11] = o16;
                    block = 72; continue;
                case 65:
                    ((Object[]) o14)[i11] = o23;
                    block = 72; continue;
                case 66:
                    ((Object[]) o14)[i11] = o22;
                    block = 72; continue;
                case 67:
                    ((Object[]) o14)[i11] = o21;
                    block = 72; continue;
                case 68:
                    ((Object[]) o14)[i11] = o20;
                    block = 72; continue;
                case 69:
                    ((Object[]) o14)[i11] = o19;
                    block = 72; continue;
                case 70:
                    ((Object[]) o14)[i11] = o18;
                    block = 72; continue;
                case 71:
                    ((Object[]) o14)[i11] = o17;
                case 72:
                    o13 = api.java.lang.String.format(o13, o14);
                    if (i0 == i12) { block = 85; continue; }
                case 73:
                    if (i0 == i11) { block = 85; continue; }
                case 74:
                    if (i0 == i10) { block = 85; continue; }
                case 75:
                    if (i0 == i9) { block = 85; continue; }
                case 76:
                    if (i0 == i8) { block = 85; continue; }
                case 77:
                    if (i0 == i7) { block = 85; continue; }
                case 78:
                    if (i0 == i6) { block = 85; continue; }
                case 79:
                    if (i0 == i5) { block = 85; continue; }
                case 80:
                    if (i0 == i4) { block = 85; continue; }
                case 81:
                    if (i0 == i3) { block = 85; continue; }
                case 82:
                    if (i0 == i2) { block = 85; continue; }
                case 83:
                    if (i0 == i1) { block = 85; continue; }
                case 84:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o13);
                    block = 86; continue;
                case 85:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o0).$init(o13);
                case 86:
                    throw (Throwable) o0;
            }
        }
    }

    /** b(LU6/C$a;)LR6/m; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.U6.PropertyDescriptorImpl$a) arg1).a;
        return arg1;
    }

    /** c(LU6/C$a;)LI7/G; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.U6.PropertyDescriptorImpl$a) arg1).l;
        return arg1;
    }

    /** d(LU6/C$a;)LR6/Y; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.U6.PropertyDescriptorImpl$a) arg1).i;
        return arg1;
    }

    /** e(LU6/C$a;)Z */
    public static int e(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.U6.PropertyDescriptorImpl$a) arg1).h;
        return iA0;
    }

    /** f(LU6/C$a;)LR6/E; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.U6.PropertyDescriptorImpl$a) arg1).b;
        return arg1;
    }

    /** g(LU6/C$a;)LR6/u; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.U6.PropertyDescriptorImpl$a) arg1).c;
        return arg1;
    }

    /** h(LU6/C$a;)LR6/V; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.U6.PropertyDescriptorImpl$a) arg1).d;
        return arg1;
    }

    /** i(LU6/C$a;)LR6/b$a; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.U6.PropertyDescriptorImpl$a) arg1).f;
        return arg1;
    }

    /** j(LU6/C$a;)Lq7/f; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.U6.PropertyDescriptorImpl$a) arg1).k;
        return arg1;
    }

    /** k(LU6/C$a;)Z */
    public static int k(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.U6.PropertyDescriptorImpl$a) arg1).e;
        return iA0;
    }

    /** l(LU6/C$a;)Ljava/util/List; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.U6.PropertyDescriptorImpl$a) arg1).j;
        return arg1;
    }

    /** m(LU6/C$a;)LI7/o0; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.U6.PropertyDescriptorImpl$a) arg1).g;
        return arg1;
    }

    /** n()LR6/V; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.PropertyDescriptorImpl$a) self).m;
        o0 = ((api.U6.PropertyDescriptorImpl) o0).N0(self);
        return o0;
    }

    /** o()LR6/W; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.PropertyDescriptorImpl$a) self).d;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.R6.PropertyDescriptor) o0).getGetter();
                    return o0;
            }
        }
    }

    /** p()LR6/X; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.PropertyDescriptorImpl$a) self).d;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.R6.PropertyDescriptor) o0).getSetter();
                    return o0;
            }
        }
    }

    /** q(Z)LU6/C$a; */
    public static Object q(Object self, int arg1) throws Throwable {
        ((api.U6.PropertyDescriptorImpl$a) self).h = arg1;
        return self;
    }

    /** r(LR6/b$a;)LU6/C$a; */
    public static Object r(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 10;
                    api.U6.PropertyDescriptorImpl$a.a(i0);
                case 2:
                    ((api.U6.PropertyDescriptorImpl$a) self).f = arg1;
                    return self;
            }
        }
    }

    /** s(LR6/E;)LU6/C$a; */
    public static Object s(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 6;
                    api.U6.PropertyDescriptorImpl$a.a(i0);
                case 2:
                    ((api.U6.PropertyDescriptorImpl$a) self).b = arg1;
                    return self;
            }
        }
    }

    /** t(LR6/b;)LU6/C$a; */
    public static Object t(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.R6.PropertyDescriptor.class);
        ((api.U6.PropertyDescriptorImpl$a) self).d = arg1;
        return self;
    }

    /** u(LR6/m;)LU6/C$a; */
    public static Object u(Object self, Object arg1) throws Throwable {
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
                    api.U6.PropertyDescriptorImpl$a.a(i0);
                case 2:
                    ((api.U6.PropertyDescriptorImpl$a) self).a = arg1;
                    return self;
            }
        }
    }

    /** v(LI7/o0;)LU6/C$a; */
    public static Object v(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 15;
                    api.U6.PropertyDescriptorImpl$a.a(i0);
                case 2:
                    ((api.U6.PropertyDescriptorImpl$a) self).g = arg1;
                    return self;
            }
        }
    }

    /** w(LR6/u;)LU6/C$a; */
    public static Object w(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 8;
                    api.U6.PropertyDescriptorImpl$a.a(i0);
                case 2:
                    ((api.U6.PropertyDescriptorImpl$a) self).c = arg1;
                    return self;
            }
        }
    }
}
