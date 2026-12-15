package lowered.U6;

/** FunctionDescriptorImpl.java (U6.p$c) */
public final class FunctionDescriptorImpl$c {
    /** LI7/o0; */
    public Object a;
    /** LR6/m; */
    public Object b;
    /** LR6/E; */
    public Object c;
    /** LR6/u; */
    public Object d;
    /** LR6/y; */
    public Object e;
    /** LR6/b$a; */
    public Object f;
    /** Ljava/util/List; */
    public Object g;
    /** Ljava/util/List; */
    public Object h;
    /** LR6/Y; */
    public Object i;
    /** LR6/Y; */
    public Object j;
    /** LI7/G; */
    public Object k;
    /** Lq7/f; */
    public Object l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    /** Ljava/util/List; */
    public Object r;
    /** LS6/g; */
    public Object s;
    public boolean t;
    /** Ljava/util/Map; */
    public Object u;
    /** Ljava/lang/Boolean; */
    public Object v;
    public boolean w;
    /** LU6/p; */
    public Object x;

    /** <init>(LU6/p;LI7/o0;LR6/m;LR6/E;LR6/u;LR6/b$a;Ljava/util/List;Ljava/util/List;LR6/Y;LI7/G;Lq7/f;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    api.U6.FunctionDescriptorImpl$c.u(i0);
                case 2:
                    i1 = 1;
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    api.U6.FunctionDescriptorImpl$c.u(i1);
                case 4:
                    if (arg4 != null) { block = 6; continue; }
                case 5:
                    i2 = 2;
                    api.U6.FunctionDescriptorImpl$c.u(i2);
                case 6:
                    if (arg5 != null) { block = 8; continue; }
                case 7:
                    i2 = 3;
                    api.U6.FunctionDescriptorImpl$c.u(i2);
                case 8:
                    if (arg6 != null) { block = 10; continue; }
                case 9:
                    i2 = 4;
                    api.U6.FunctionDescriptorImpl$c.u(i2);
                case 10:
                    if (arg7 != null) { block = 12; continue; }
                case 11:
                    i2 = 5;
                    api.U6.FunctionDescriptorImpl$c.u(i2);
                case 12:
                    if (arg8 != null) { block = 14; continue; }
                case 13:
                    i2 = 6;
                    api.U6.FunctionDescriptorImpl$c.u(i2);
                case 14:
                    if (arg10 != null) { block = 16; continue; }
                case 15:
                    i2 = 7;
                    api.U6.FunctionDescriptorImpl$c.u(i2);
                case 16:
                    ((api.U6.FunctionDescriptorImpl$c) self).x = arg1;
                    ((api.java.lang.Object) self).$init();
                    i2 = 0;
                    o2 = null;
                    ((api.U6.FunctionDescriptorImpl$c) self).e = o2;
                    o3 = api.U6.FunctionDescriptorImpl.G0(arg1);
                    ((api.U6.FunctionDescriptorImpl$c) self).j = o3;
                    ((api.U6.FunctionDescriptorImpl$c) self).m = i1;
                    ((api.U6.FunctionDescriptorImpl$c) self).n = i0;
                    ((api.U6.FunctionDescriptorImpl$c) self).o = i0;
                    ((api.U6.FunctionDescriptorImpl$c) self).p = i0;
                    i1 = ((api.U6.FunctionDescriptorImpl) arg1).u0();
                    ((api.U6.FunctionDescriptorImpl$c) self).q = i1;
                    ((api.U6.FunctionDescriptorImpl$c) self).r = o2;
                    ((api.U6.FunctionDescriptorImpl$c) self).s = o2;
                    iA1 = ((api.U6.FunctionDescriptorImpl) arg1).A0();
                    ((api.U6.FunctionDescriptorImpl$c) self).t = iA1;
                    arg1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) arg1).$init();
                    ((api.U6.FunctionDescriptorImpl$c) self).u = arg1;
                    ((api.U6.FunctionDescriptorImpl$c) self).v = o2;
                    ((api.U6.FunctionDescriptorImpl$c) self).w = i0;
                    ((api.U6.FunctionDescriptorImpl$c) self).a = arg2;
                    ((api.U6.FunctionDescriptorImpl$c) self).b = arg3;
                    ((api.U6.FunctionDescriptorImpl$c) self).c = arg4;
                    ((api.U6.FunctionDescriptorImpl$c) self).d = arg5;
                    ((api.U6.FunctionDescriptorImpl$c) self).f = arg6;
                    ((api.U6.FunctionDescriptorImpl$c) self).g = arg7;
                    ((api.U6.FunctionDescriptorImpl$c) self).h = arg8;
                    ((api.U6.FunctionDescriptorImpl$c) self).i = arg9;
                    ((api.U6.FunctionDescriptorImpl$c) self).k = arg10;
                    ((api.U6.FunctionDescriptorImpl$c) self).l = arg11;
                    return;
            }
        }
    }

    /** A(LU6/p$c;)Ljava/util/Map; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.U6.FunctionDescriptorImpl$c) arg1).u;
        return arg1;
    }

    /** u(I)V */
    public static void u(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i4 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 9: block = 2; continue;
                        case 10: block = 1; continue;
                        case 11: block = 2; continue;
                        case 12: block = 1; continue;
                        case 13: block = 2; continue;
                        case 14: block = 1; continue;
                        case 15: block = 2; continue;
                        case 16: block = 2; continue;
                        case 17: block = 1; continue;
                        case 18: block = 2; continue;
                        case 19: block = 1; continue;
                        case 20: block = 2; continue;
                        case 21: block = 1; continue;
                        case 22: block = 2; continue;
                        case 23: block = 1; continue;
                        case 24: block = 2; continue;
                        case 25: block = 1; continue;
                        case 26: block = 2; continue;
                        case 27: block = 2; continue;
                        case 28: block = 2; continue;
                        case 29: block = 2; continue;
                        case 30: block = 2; continue;
                        case 31: block = 2; continue;
                        case 32: block = 2; continue;
                        case 33: block = 2; continue;
                        case 34: block = 2; continue;
                        case 35: block = 1; continue;
                        case 36: block = 2; continue;
                        case 37: block = 1; continue;
                        case 38: block = 2; continue;
                        case 39: block = 1; continue;
                        case 40: block = 2; continue;
                        case 41: block = 2; continue;
                        case 42: block = 2; continue;
                    }
                case 1:
                    o0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 3; continue;
                case 2:
                    o0 = "@NotNull method %s.%s must not return null";
                case 3:
                    i1 = 2;
                    switch (arg1) {
                        case 9: block = 5; continue;
                        case 10: block = 4; continue;
                        case 11: block = 5; continue;
                        case 12: block = 4; continue;
                        case 13: block = 5; continue;
                        case 14: block = 4; continue;
                        case 15: block = 5; continue;
                        case 16: block = 5; continue;
                        case 17: block = 4; continue;
                        case 18: block = 5; continue;
                        case 19: block = 4; continue;
                        case 20: block = 5; continue;
                        case 21: block = 4; continue;
                        case 22: block = 5; continue;
                        case 23: block = 4; continue;
                        case 24: block = 5; continue;
                        case 25: block = 4; continue;
                        case 26: block = 5; continue;
                        case 27: block = 5; continue;
                        case 28: block = 5; continue;
                        case 29: block = 5; continue;
                        case 30: block = 5; continue;
                        case 31: block = 5; continue;
                        case 32: block = 5; continue;
                        case 33: block = 5; continue;
                        case 34: block = 5; continue;
                        case 35: block = 4; continue;
                        case 36: block = 5; continue;
                        case 37: block = 4; continue;
                        case 38: block = 5; continue;
                        case 39: block = 4; continue;
                        case 40: block = 5; continue;
                        case 41: block = 5; continue;
                        case 42: block = 5; continue;
                    }
                case 4:
                    i2 = 3;
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    o2 = new api.java.lang.Object[i2];
                    o3 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    i4 = 0;
                    o4 = null;
                    switch (arg1) {
                        case 1: block = 24; continue;
                        case 2: block = 23; continue;
                        case 3: block = 22; continue;
                        case 4: block = 21; continue;
                        case 5: block = 20; continue;
                        case 6: block = 19; continue;
                        case 7: block = 18; continue;
                        case 8: block = 17; continue;
                        case 9: block = 16; continue;
                        case 10: block = 15; continue;
                        case 11: block = 16; continue;
                        case 12: block = 14; continue;
                        case 13: block = 16; continue;
                        case 14: block = 21; continue;
                        case 15: block = 16; continue;
                        case 16: block = 16; continue;
                        case 17: block = 13; continue;
                        case 18: block = 16; continue;
                        case 19: block = 12; continue;
                        case 20: block = 16; continue;
                        case 21: block = 12; continue;
                        case 22: block = 16; continue;
                        case 23: block = 11; continue;
                        case 24: block = 16; continue;
                        case 25: block = 10; continue;
                        case 26: block = 16; continue;
                        case 27: block = 16; continue;
                        case 28: block = 16; continue;
                        case 29: block = 16; continue;
                        case 30: block = 16; continue;
                        case 31: block = 16; continue;
                        case 32: block = 16; continue;
                        case 33: block = 16; continue;
                        case 34: block = 16; continue;
                        case 35: block = 9; continue;
                        case 36: block = 16; continue;
                        case 37: block = 7; continue;
                        case 38: block = 16; continue;
                        case 39: block = 8; continue;
                        case 40: block = 16; continue;
                        case 41: block = 16; continue;
                        case 42: block = 16; continue;
                    }
                case 7:
                    o5 = "substitution";
                    ((Object[]) o2)[i4] = o5;
                    block = 25; continue;
                case 8:
                    o5 = "userDataKey";
                    ((Object[]) o2)[i4] = o5;
                    block = 25; continue;
                case 9:
                    o5 = "additionalAnnotations";
                    ((Object[]) o2)[i4] = o5;
                    block = 25; continue;
                case 10:
                    o5 = "contextReceiverParameters";
                    ((Object[]) o2)[i4] = o5;
                    block = 25; continue;
                case 11:
                    o5 = "type";
                    ((Object[]) o2)[i4] = o5;
                    block = 25; continue;
                case 12:
                    o5 = "parameters";
                    ((Object[]) o2)[i4] = o5;
                    block = 25; continue;
                case 13:
                    o5 = "name";
                    ((Object[]) o2)[i4] = o5;
                    block = 25; continue;
                case 14:
                    o5 = "visibility";
                    ((Object[]) o2)[i4] = o5;
                    block = 25; continue;
                case 15:
                    o5 = "modality";
                    ((Object[]) o2)[i4] = o5;
                    block = 25; continue;
                case 16:
                    ((Object[]) o2)[i4] = o3;
                    block = 25; continue;
                case 17:
                    o5 = "owner";
                    ((Object[]) o2)[i4] = o5;
                    block = 25; continue;
                case 18:
                    o5 = "newReturnType";
                    ((Object[]) o2)[i4] = o5;
                    block = 25; continue;
                case 19:
                    o5 = "newContextReceiverParameters";
                    ((Object[]) o2)[i4] = o5;
                    block = 25; continue;
                case 20:
                    o5 = "newValueParameterDescriptors";
                    ((Object[]) o2)[i4] = o5;
                    block = 25; continue;
                case 21:
                    o5 = "kind";
                    ((Object[]) o2)[i4] = o5;
                    block = 25; continue;
                case 22:
                    o5 = "newVisibility";
                    ((Object[]) o2)[i4] = o5;
                    block = 25; continue;
                case 23:
                    o5 = "newModality";
                    ((Object[]) o2)[i4] = o5;
                    block = 25; continue;
                case 24:
                    o5 = "newOwner";
                    ((Object[]) o2)[i4] = o5;
                case 25:
                    o4 = "setOwner";
                    o5 = "setModality";
                    o6 = "setVisibility";
                    o7 = "setKind";
                    o8 = "setName";
                    o9 = "setValueParameters";
                    o10 = "setTypeParameters";
                    o11 = "setReturnType";
                    o12 = "setContextReceiverParameters";
                    o13 = "setAdditionalAnnotations";
                    o14 = "setSubstitution";
                    o15 = "putUserData";
                    i16 = 1;
                    switch (arg1) {
                        case 9: block = 49; continue;
                        case 10: block = 26; continue;
                        case 11: block = 48; continue;
                        case 12: block = 26; continue;
                        case 13: block = 47; continue;
                        case 14: block = 26; continue;
                        case 15: block = 46; continue;
                        case 16: block = 45; continue;
                        case 17: block = 26; continue;
                        case 18: block = 44; continue;
                        case 19: block = 26; continue;
                        case 20: block = 43; continue;
                        case 21: block = 26; continue;
                        case 22: block = 42; continue;
                        case 23: block = 26; continue;
                        case 24: block = 41; continue;
                        case 25: block = 26; continue;
                        case 26: block = 40; continue;
                        case 27: block = 39; continue;
                        case 28: block = 38; continue;
                        case 29: block = 37; continue;
                        case 30: block = 36; continue;
                        case 31: block = 35; continue;
                        case 32: block = 34; continue;
                        case 33: block = 33; continue;
                        case 34: block = 32; continue;
                        case 35: block = 26; continue;
                        case 36: block = 31; continue;
                        case 37: block = 26; continue;
                        case 38: block = 30; continue;
                        case 39: block = 26; continue;
                        case 40: block = 29; continue;
                        case 41: block = 28; continue;
                        case 42: block = 27; continue;
                    }
                case 26:
                    ((Object[]) o2)[i16] = o3;
                    block = 50; continue;
                case 27:
                    o3 = "setJustForTypeSubstitution";
                    ((Object[]) o2)[i16] = o3;
                    block = 50; continue;
                case 28:
                    o3 = "getSubstitution";
                    ((Object[]) o2)[i16] = o3;
                    block = 50; continue;
                case 29:
                    ((Object[]) o2)[i16] = o15;
                    block = 50; continue;
                case 30:
                    ((Object[]) o2)[i16] = o14;
                    block = 50; continue;
                case 31:
                    ((Object[]) o2)[i16] = o13;
                    block = 50; continue;
                case 32:
                    o3 = "setHiddenForResolutionEverywhereBesideSupercalls";
                    ((Object[]) o2)[i16] = o3;
                    block = 50; continue;
                case 33:
                    o3 = "setHiddenToOvercomeSignatureClash";
                    ((Object[]) o2)[i16] = o3;
                    block = 50; continue;
                case 34:
                    o3 = "setDropOriginalInContainingParts";
                    ((Object[]) o2)[i16] = o3;
                    block = 50; continue;
                case 35:
                    o3 = "setPreserveSourceElement";
                    ((Object[]) o2)[i16] = o3;
                    block = 50; continue;
                case 36:
                    o3 = "setSignatureChange";
                    ((Object[]) o2)[i16] = o3;
                    block = 50; continue;
                case 37:
                    o3 = "setOriginal";
                    ((Object[]) o2)[i16] = o3;
                    block = 50; continue;
                case 38:
                    o3 = "setDispatchReceiverParameter";
                    ((Object[]) o2)[i16] = o3;
                    block = 50; continue;
                case 39:
                    o3 = "setExtensionReceiverParameter";
                    ((Object[]) o2)[i16] = o3;
                    block = 50; continue;
                case 40:
                    ((Object[]) o2)[i16] = o12;
                    block = 50; continue;
                case 41:
                    ((Object[]) o2)[i16] = o11;
                    block = 50; continue;
                case 42:
                    ((Object[]) o2)[i16] = o10;
                    block = 50; continue;
                case 43:
                    ((Object[]) o2)[i16] = o9;
                    block = 50; continue;
                case 44:
                    ((Object[]) o2)[i16] = o8;
                    block = 50; continue;
                case 45:
                    o3 = "setCopyOverrides";
                    ((Object[]) o2)[i16] = o3;
                    block = 50; continue;
                case 46:
                    ((Object[]) o2)[i16] = o7;
                    block = 50; continue;
                case 47:
                    ((Object[]) o2)[i16] = o6;
                    block = 50; continue;
                case 48:
                    ((Object[]) o2)[i16] = o5;
                    block = 50; continue;
                case 49:
                    ((Object[]) o2)[i16] = o4;
                case 50:
                    switch (arg1) {
                        case 8: block = 63; continue;
                        case 9: block = 64; continue;
                        case 10: block = 62; continue;
                        case 11: block = 64; continue;
                        case 12: block = 61; continue;
                        case 13: block = 64; continue;
                        case 14: block = 60; continue;
                        case 15: block = 64; continue;
                        case 16: block = 64; continue;
                        case 17: block = 59; continue;
                        case 18: block = 64; continue;
                        case 19: block = 58; continue;
                        case 20: block = 64; continue;
                        case 21: block = 57; continue;
                        case 22: block = 64; continue;
                        case 23: block = 56; continue;
                        case 24: block = 64; continue;
                        case 25: block = 55; continue;
                        case 26: block = 64; continue;
                        case 27: block = 64; continue;
                        case 28: block = 64; continue;
                        case 29: block = 64; continue;
                        case 30: block = 64; continue;
                        case 31: block = 64; continue;
                        case 32: block = 64; continue;
                        case 33: block = 64; continue;
                        case 34: block = 64; continue;
                        case 35: block = 54; continue;
                        case 36: block = 64; continue;
                        case 37: block = 53; continue;
                        case 38: block = 64; continue;
                        case 39: block = 52; continue;
                        case 40: block = 64; continue;
                        case 41: block = 64; continue;
                        case 42: block = 64; continue;
                    }
                case 51:
                    o3 = "<init>";
                    ((Object[]) o2)[i1] = o3;
                    block = 64; continue;
                case 52:
                    ((Object[]) o2)[i1] = o15;
                    block = 64; continue;
                case 53:
                    ((Object[]) o2)[i1] = o14;
                    block = 64; continue;
                case 54:
                    ((Object[]) o2)[i1] = o13;
                    block = 64; continue;
                case 55:
                    ((Object[]) o2)[i1] = o12;
                    block = 64; continue;
                case 56:
                    ((Object[]) o2)[i1] = o11;
                    block = 64; continue;
                case 57:
                    ((Object[]) o2)[i1] = o10;
                    block = 64; continue;
                case 58:
                    ((Object[]) o2)[i1] = o9;
                    block = 64; continue;
                case 59:
                    ((Object[]) o2)[i1] = o8;
                    block = 64; continue;
                case 60:
                    ((Object[]) o2)[i1] = o7;
                    block = 64; continue;
                case 61:
                    ((Object[]) o2)[i1] = o6;
                    block = 64; continue;
                case 62:
                    ((Object[]) o2)[i1] = o5;
                    block = 64; continue;
                case 63:
                    ((Object[]) o2)[i1] = o4;
                case 64:
                    o0 = api.java.lang.String.format(o0, o2);
                    switch (arg1) {
                        case 9: block = 66; continue;
                        case 10: block = 65; continue;
                        case 11: block = 66; continue;
                        case 12: block = 65; continue;
                        case 13: block = 66; continue;
                        case 14: block = 65; continue;
                        case 15: block = 66; continue;
                        case 16: block = 66; continue;
                        case 17: block = 65; continue;
                        case 18: block = 66; continue;
                        case 19: block = 65; continue;
                        case 20: block = 66; continue;
                        case 21: block = 65; continue;
                        case 22: block = 66; continue;
                        case 23: block = 65; continue;
                        case 24: block = 66; continue;
                        case 25: block = 65; continue;
                        case 26: block = 66; continue;
                        case 27: block = 66; continue;
                        case 28: block = 66; continue;
                        case 29: block = 66; continue;
                        case 30: block = 66; continue;
                        case 31: block = 66; continue;
                        case 32: block = 66; continue;
                        case 33: block = 66; continue;
                        case 34: block = 66; continue;
                        case 35: block = 65; continue;
                        case 36: block = 66; continue;
                        case 37: block = 65; continue;
                        case 38: block = 66; continue;
                        case 39: block = 65; continue;
                        case 40: block = 66; continue;
                        case 41: block = 66; continue;
                        case 42: block = 66; continue;
                    }
                case 65:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o0);
                    block = 67; continue;
                case 66:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o1).$init(o0);
                case 67:
                    throw (Throwable) o1;
            }
        }
    }

    /** v(LU6/p$c;)LS6/g; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.U6.FunctionDescriptorImpl$c) arg1).s;
        return arg1;
    }

    /** w(LU6/p$c;)Ljava/util/List; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.U6.FunctionDescriptorImpl$c) arg1).r;
        return arg1;
    }

    /** x(LU6/p$c;)Z */
    public static int x(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.U6.FunctionDescriptorImpl$c) arg1).q;
        return iA0;
    }

    /** y(LU6/p$c;)Z */
    public static int y(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.U6.FunctionDescriptorImpl$c) arg1).t;
        return iA0;
    }

    /** z(LU6/p$c;)Ljava/lang/Boolean; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.U6.FunctionDescriptorImpl$c) arg1).v;
        return arg1;
    }

    /** B(LS6/g;)LU6/p$c; */
    public static Object B(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 35;
                    api.U6.FunctionDescriptorImpl$c.u(i0);
                case 2:
                    ((api.U6.FunctionDescriptorImpl$c) self).s = arg1;
                    return self;
            }
        }
    }

    /** C(Z)LU6/p$c; */
    public static Object C(Object self, int arg1) throws Throwable {
        ((api.U6.FunctionDescriptorImpl$c) self).m = arg1;
        return self;
    }

    /** D(LR6/Y;)LU6/p$c; */
    public static Object D(Object self, Object arg1) throws Throwable {
        ((api.U6.FunctionDescriptorImpl$c) self).j = arg1;
        return self;
    }

    /** E()LU6/p$c; */
    public static Object E(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.U6.FunctionDescriptorImpl$c) self).p = i0;
        return self;
    }

    /** F(LR6/Y;)LU6/p$c; */
    public static Object F(Object self, Object arg1) throws Throwable {
        ((api.U6.FunctionDescriptorImpl$c) self).i = arg1;
        return self;
    }

    /** G(Z)LU6/p$c; */
    public static Object G(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.U6.FunctionDescriptorImpl$c) self).v = oA1;
        return self;
    }

    /** H()LU6/p$c; */
    public static Object H(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.U6.FunctionDescriptorImpl$c) self).t = i0;
        return self;
    }

    /** I()LU6/p$c; */
    public static Object I(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.U6.FunctionDescriptorImpl$c) self).q = i0;
        return self;
    }

    /** J(Z)LU6/p$c; */
    public static Object J(Object self, int arg1) throws Throwable {
        ((api.U6.FunctionDescriptorImpl$c) self).w = arg1;
        return self;
    }

    /** K(LR6/b$a;)LU6/p$c; */
    public static Object K(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 14;
                    api.U6.FunctionDescriptorImpl$c.u(i0);
                case 2:
                    ((api.U6.FunctionDescriptorImpl$c) self).f = arg1;
                    return self;
            }
        }
    }

    /** L(LR6/E;)LU6/p$c; */
    public static Object L(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 10;
                    api.U6.FunctionDescriptorImpl$c.u(i0);
                case 2:
                    ((api.U6.FunctionDescriptorImpl$c) self).c = arg1;
                    return self;
            }
        }
    }

    /** M(Lq7/f;)LU6/p$c; */
    public static Object M(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 17;
                    api.U6.FunctionDescriptorImpl$c.u(i0);
                case 2:
                    ((api.U6.FunctionDescriptorImpl$c) self).l = arg1;
                    return self;
            }
        }
    }

    /** N(LR6/b;)LU6/p$c; */
    public static Object N(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.R6.FunctionDescriptor.class);
        ((api.U6.FunctionDescriptorImpl$c) self).e = arg1;
        return self;
    }

    /** O(LR6/m;)LU6/p$c; */
    public static Object O(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 8;
                    api.U6.FunctionDescriptorImpl$c.u(i0);
                case 2:
                    ((api.U6.FunctionDescriptorImpl$c) self).b = arg1;
                    return self;
            }
        }
    }

    /** P()LU6/p$c; */
    public static Object P(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.U6.FunctionDescriptorImpl$c) self).o = i0;
        return self;
    }

    /** Q(LI7/G;)LU6/p$c; */
    public static Object Q(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 23;
                    api.U6.FunctionDescriptorImpl$c.u(i0);
                case 2:
                    ((api.U6.FunctionDescriptorImpl$c) self).k = arg1;
                    return self;
            }
        }
    }

    /** R()LU6/p$c; */
    public static Object R(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.U6.FunctionDescriptorImpl$c) self).n = i0;
        return self;
    }

    /** S(LI7/o0;)LU6/p$c; */
    public static Object S(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 37;
                    api.U6.FunctionDescriptorImpl$c.u(i0);
                case 2:
                    ((api.U6.FunctionDescriptorImpl$c) self).a = arg1;
                    return self;
            }
        }
    }

    /** T(Ljava/util/List;)LU6/p$c; */
    public static Object T(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 21;
                    api.U6.FunctionDescriptorImpl$c.u(i0);
                case 2:
                    ((api.U6.FunctionDescriptorImpl$c) self).r = arg1;
                    return self;
            }
        }
    }

    /** U(Ljava/util/List;)LU6/p$c; */
    public static Object U(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 19;
                    api.U6.FunctionDescriptorImpl$c.u(i0);
                case 2:
                    ((api.U6.FunctionDescriptorImpl$c) self).g = arg1;
                    return self;
            }
        }
    }

    /** V(LR6/u;)LU6/p$c; */
    public static Object V(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 12;
                    api.U6.FunctionDescriptorImpl$c.u(i0);
                case 2:
                    ((api.U6.FunctionDescriptorImpl$c) self).d = arg1;
                    return self;
            }
        }
    }

    /** a()LR6/y$a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.FunctionDescriptorImpl$c) self).E();
        return o0;
    }

    /** b(LR6/a$a;Ljava/lang/Object;)LR6/y$a; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 39;
                    api.U6.FunctionDescriptorImpl$c.u(i0);
                case 2:
                    o0 = ((api.U6.FunctionDescriptorImpl$c) self).u;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    return self;
            }
        }
    }

    /** build()LR6/y; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.FunctionDescriptorImpl$c) self).x;
        o0 = ((api.U6.FunctionDescriptorImpl) o0).J0(self);
        return o0;
    }

    /** c(LR6/u;)LR6/y$a; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.FunctionDescriptorImpl$c) self).V(arg1);
        return arg1;
    }

    /** d(Ljava/util/List;)LR6/y$a; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.FunctionDescriptorImpl$c) self).U(arg1);
        return arg1;
    }

    /** e(LR6/E;)LR6/y$a; */
    public static Object e(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.FunctionDescriptorImpl$c) self).L(arg1);
        return arg1;
    }

    /** f(LI7/o0;)LR6/y$a; */
    public static Object f(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.FunctionDescriptorImpl$c) self).S(arg1);
        return arg1;
    }

    /** g(LR6/b;)LR6/y$a; */
    public static Object g(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.FunctionDescriptorImpl$c) self).N(arg1);
        return arg1;
    }

    /** h()LR6/y$a; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.FunctionDescriptorImpl$c) self).P();
        return o0;
    }

    /** i(LI7/G;)LR6/y$a; */
    public static Object i(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.FunctionDescriptorImpl$c) self).Q(arg1);
        return arg1;
    }

    /** j(LS6/g;)LR6/y$a; */
    public static Object j(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.FunctionDescriptorImpl$c) self).B(arg1);
        return arg1;
    }

    /** k()LR6/y$a; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.FunctionDescriptorImpl$c) self).H();
        return o0;
    }

    /** l(Z)LR6/y$a; */
    public static Object l(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.U6.FunctionDescriptorImpl$c) self).C(arg1);
        return oA1;
    }

    /** m(LR6/m;)LR6/y$a; */
    public static Object m(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.FunctionDescriptorImpl$c) self).O(arg1);
        return arg1;
    }

    /** n(LR6/Y;)LR6/y$a; */
    public static Object n(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.FunctionDescriptorImpl$c) self).D(arg1);
        return arg1;
    }

    /** o(Ljava/util/List;)LR6/y$a; */
    public static Object o(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.FunctionDescriptorImpl$c) self).T(arg1);
        return arg1;
    }

    /** p()LR6/y$a; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.FunctionDescriptorImpl$c) self).I();
        return o0;
    }

    /** q(Lq7/f;)LR6/y$a; */
    public static Object q(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.FunctionDescriptorImpl$c) self).M(arg1);
        return arg1;
    }

    /** r(LR6/b$a;)LR6/y$a; */
    public static Object r(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.FunctionDescriptorImpl$c) self).K(arg1);
        return arg1;
    }

    /** s(LR6/Y;)LR6/y$a; */
    public static Object s(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.FunctionDescriptorImpl$c) self).F(arg1);
        return arg1;
    }

    /** t()LR6/y$a; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.FunctionDescriptorImpl$c) self).R();
        return o0;
    }
}
