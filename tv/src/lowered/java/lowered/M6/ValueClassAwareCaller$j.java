package lowered.M6;

/** ValueClassAwareCaller.kt (M6.j) */
public final class ValueClassAwareCaller$j {
    public boolean isDefault;
    /** LM6/e; */
    public Object caller;
    /** Ljava/lang/reflect/Member; */
    public Object member;
    /** LM6/j$a; */
    public Object data;
    /** [LH6/h; */
    public Object[] slices;
    public boolean hasMfvcParameters;

    /** <init>(LR6/b;LM6/e;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "descriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "oldCaller";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.M6.ValueClassAwareCaller$j) self).isDefault = arg3;
                    arg3 = (arg2 instanceof api.M6.CallerImpl$h$c ? 1 : 0);
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    if (arg3 == 0) { block = 12; continue; }
                case 1:
                    oA3 = ((api.R6.CallableDescriptor) arg1).h0();
                    if (oA3 != null) { block = 3; continue; }
                case 2:
                    oA3 = ((api.R6.CallableDescriptor) arg1).b0();
                case 3:
                    if (oA3 == null) { block = 5; continue; }
                case 4:
                    oA3 = ((api.R6.ValueDescriptor) oA3).getType();
                    block = 6; continue;
                case 5:
                    oA3 = o0;
                case 6:
                    if (oA3 == null) { block = 12; continue; }
                case 7:
                    i2 = api.u7.h.i(oA3);
                    if (i2 == 0) { block = 12; continue; }
                case 8:
                    oA3 = api.I7.TypeSubstitution$p0.a(oA3);
                    oA3 = api.M6.ValueClassAwareCaller$k.m(oA3);
                    api.kotlin.jvm.internal.Intrinsics.c(oA3);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.n6.q.x(oA3, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    oA3 = ((api.java.lang.Iterable) oA3).iterator();
                case 9:
                    i3 = ((api.java.util.Iterator) oA3).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) oA3).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.reflect.Method.class);
                    o4 = arg2;
                    o4 = bridge.Runtime.cast(o4, api.M6.CallerImpl$h$c.class);
                    o4 = ((api.M6.CallerImpl$h$c) o4).getBoundReceiver();
                    o3 = ((api.java.lang.reflect.Method) o3).invoke(o4, o0);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 9; continue;
                case 11:
                    oA3 = new api.java.lang.Object[i1];
                    oA3 = ((api.java.util.Collection) o2).toArray(oA3);
                    o2 = api.M6.CallerImpl$h$d.$allocate();
                    arg2 = bridge.Runtime.cast(arg2, api.M6.CallerImpl$h$c.class);
                    arg2 = ((api.M6.CallerImpl) arg2).getMember();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.reflect.Method.class);
                    ((api.M6.CallerImpl$h$d) o2).$init(arg2, oA3);
                    arg2 = o2;
                case 12:
                    ((api.M6.ValueClassAwareCaller$j) self).caller = arg2;
                    oA3 = ((api.M6.Caller$e) arg2).getMember();
                    ((api.M6.ValueClassAwareCaller$j) self).member = oA3;
                    oA3 = ((api.R6.CallableDescriptor) arg1).getReturnType();
                    api.kotlin.jvm.internal.Intrinsics.c(oA3);
                    i2 = (arg1 instanceof api.R6.FunctionDescriptor ? 1 : 0);
                    i3 = 1;
                    if (i2 == 0) { block = 17; continue; }
                case 13:
                    o4 = arg1;
                    o4 = bridge.Runtime.cast(o4, api.R6.FunctionDescriptor.class);
                    i4 = ((api.R6.FunctionDescriptor) o4).isSuspend();
                    if (i4 == 0) { block = 17; continue; }
                case 14:
                    o4 = api.u7.h.j(oA3);
                    if (o4 == null) { block = 17; continue; }
                case 15:
                    i4 = api.O6.KotlinBuiltIns.s0(o4);
                    if (i4 != i3) { block = 17; continue; }
                case 16:
                    oA3 = o0;
                    block = 19; continue;
                case 17:
                    oA3 = api.M6.ValueClassAwareCaller$k.e(oA3);
                    if (oA3 == null) { block = 16; continue; }
                case 18:
                    oA3 = api.M6.ValueClassAwareCaller$k.b(oA3, arg1);
                case 19:
                    i4 = api.u7.h.a(arg1);
                    if (i4 == 0) { block = 21; continue; }
                case 20:
                    arg1 = api.M6.ValueClassAwareCaller$a.$allocate();
                    arg2 = api.H6.PrimitiveRanges$h.l;
                    arg2 = ((api.H6.PrimitiveRanges$a$h$a) arg2).a();
                    o0 = new api.java.util.List[i1];
                    ((api.M6.ValueClassAwareCaller$a) arg1).$init(arg2, o0, oA3);
                    block = 57; continue;
                case 21:
                    i4 = (arg2 instanceof api.M6.CallerImpl$h$c ? 1 : 0);
                    i5 = -1;
                    if (i4 != 0) { block = 33; continue; }
                case 22:
                    i4 = (arg2 instanceof api.M6.CallerImpl$h$d ? 1 : 0);
                    if (i4 == 0) { block = 24; continue; }
                case 23:
                    block = 33; continue;
                case 24:
                    i4 = (arg1 instanceof api.R6.ConstructorDescriptor ? 1 : 0);
                    if (i4 == 0) { block = 28; continue; }
                case 25:
                    i4 = (arg2 instanceof api.M6.Caller$d ? 1 : 0);
                    if (i4 == 0) { block = 27; continue; }
                case 26:
                    block = 33; continue;
                case 27:
                    i5 = i1;
                    block = 33; continue;
                case 28:
                    o4 = ((api.R6.CallableDescriptor) arg1).b0();
                    if (o4 == null) { block = 27; continue; }
                case 29:
                    i4 = (arg2 instanceof api.M6.Caller$d ? 1 : 0);
                    if (i4 != 0) { block = 27; continue; }
                case 30:
                    o4 = ((api.R6.DeclarationDescriptorNonRoot) arg1).b();
                    o5 = "getContainingDeclaration(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
                    i4 = api.u7.h.g(o4);
                    if (i4 == 0) { block = 32; continue; }
                case 31:
                    block = 27; continue;
                case 32:
                    i5 = i3;
                case 33:
                    i4 = (arg2 instanceof api.M6.CallerImpl$h$d ? 1 : 0);
                    if (i4 == 0) { block = 35; continue; }
                case 34:
                    arg2 = bridge.Runtime.cast(arg2, api.M6.CallerImpl$h$d.class);
                    iA2 = ((api.M6.CallerImpl$h$d) arg2).getReceiverComponentsCount();
                    iA2 = -iA2;
                    block = 36; continue;
                case 35:
                    iA2 = i5;
                case 36:
                    o4 = api.M6.ValueClassAwareCaller$c.e;
                    o4 = api.M6.ValueClassAwareCaller$k.d(arg1, o4);
                    i6 = ((api.M6.ValueClassAwareCaller$j) self).isDefault;
                    if (i6 == 0) { block = 41; continue; }
                case 37:
                    o6 = ((api.java.lang.Iterable) o4).iterator();
                    i7 = i1;
                case 38:
                    i8 = ((api.java.util.Iterator) o6).hasNext();
                    if (i8 == 0) { block = 40; continue; }
                case 39:
                    o8 = ((api.java.util.Iterator) o6).next();
                    o8 = bridge.Runtime.cast(o8, api.I7.KotlinType$G.class);
                    i8 = api.M6.ValueClassAwareCaller$j.b(o8);
                    i7 = i7 + i8;
                    block = 38; continue;
                case 40:
                    i7 = i7 + 31;
                    i7 = i7 / 32;
                    i7 = i7 + i3;
                    block = 42; continue;
                case 41:
                    i7 = i1;
                case 42:
                    if (i2 == 0) { block = 45; continue; }
                case 43:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.R6.FunctionDescriptor.class);
                    i2 = ((api.R6.FunctionDescriptor) o2).isSuspend();
                    if (i2 == 0) { block = 45; continue; }
                case 44:
                    i2 = i3;
                    block = 46; continue;
                case 45:
                    i2 = i1;
                case 46:
                    i7 = i7 + i2;
                    o2 = ((api.java.lang.Iterable) o4).iterator();
                    i6 = i1;
                case 47:
                    i8 = ((api.java.util.Iterator) o2).hasNext();
                    if (i8 == 0) { block = 49; continue; }
                case 48:
                    o8 = ((api.java.util.Iterator) o2).next();
                    o8 = bridge.Runtime.cast(o8, api.I7.KotlinType$G.class);
                    i8 = api.M6.ValueClassAwareCaller$j.b(o8);
                    i6 = i6 + i8;
                    block = 47; continue;
                case 49:
                    i6 = i6 + iA2;
                    i6 = i6 + i7;
                    iA2 = ((api.M6.ValueClassAwareCaller$j) self).isDefault;
                    api.M6.ValueClassAwareCaller$k.a(self, i6, arg1, iA2);
                    iA2 = api.java.lang.Math.max(i5, i1);
                    i2 = ((api.java.util.List) o4).size();
                    i2 = i2 + i5;
                    arg2 = api.H6.l.o(iA2, i2);
                    o2 = new api.java.util.List[i6];
                    i7 = i1;
                case 50:
                    if (i7 >= i6) { block = 56; continue; }
                case 51:
                    i8 = ((api.H6.Progressions$f) arg2).getFirst();
                    i9 = ((api.H6.Progressions$f) arg2).getLast();
                    if (i7 > i9) { block = 54; continue; }
                case 52:
                    if (i8 > i7) { block = 54; continue; }
                case 53:
                    i8 = i7 - i5;
                    o8 = ((api.java.util.List) o4).get(i8);
                    o8 = bridge.Runtime.cast(o8, api.I7.KotlinType$G.class);
                    o8 = api.I7.TypeSubstitution$p0.a(o8);
                    o8 = api.M6.ValueClassAwareCaller$k.c(o8, arg1);
                    block = 55; continue;
                case 54:
                    o8 = o0;
                case 55:
                    ((Object[]) o2)[i7] = o8;
                    i7 = i7 + 1;
                    block = 50; continue;
                case 56:
                    arg1 = api.M6.ValueClassAwareCaller$a.$allocate();
                    ((api.M6.ValueClassAwareCaller$a) arg1).$init(arg2, o2, oA3);
                case 57:
                    ((api.M6.ValueClassAwareCaller$j) self).data = arg1;
                    arg2 = api.n6.q.c();
                    oA3 = ((api.M6.ValueClassAwareCaller$j) self).caller;
                    i0 = (oA3 instanceof api.M6.CallerImpl$h$d ? 1 : 0);
                    if (i0 == 0) { block = 59; continue; }
                case 58:
                    oA3 = bridge.Runtime.cast(oA3, api.M6.CallerImpl$h$d.class);
                    oA3 = ((api.M6.CallerImpl$h$d) oA3).getBoundReceiverComponents();
                    arg3 = java.lang.reflect.Array.getLength(oA3);
                    block = 62; continue;
                case 59:
                    arg3 = (oA3 instanceof api.M6.CallerImpl$h$c ? 1 : 0);
                    if (arg3 == 0) { block = 61; continue; }
                case 60:
                    arg3 = i3;
                    block = 62; continue;
                case 61:
                    arg3 = i1;
                case 62:
                    if (arg3 <= 0) { block = 64; continue; }
                case 63:
                    o0 = api.H6.l.o(i1, arg3);
                    ((api.java.util.List) arg2).add(o0);
                case 64:
                    arg1 = ((api.M6.ValueClassAwareCaller$a) arg1).c();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i2 = i1;
                case 65:
                    if (i2 >= i0) { block = 70; continue; }
                case 66:
                    o4 = ((Object[]) arg1)[i2];
                    if (o4 == null) { block = 68; continue; }
                case 67:
                    i4 = ((api.java.util.List) o4).size();
                    block = 69; continue;
                case 68:
                    i4 = i3;
                case 69:
                    i4 = i4 + arg3;
                    oA3 = api.H6.l.o(arg3, i4);
                    ((api.java.util.List) arg2).add(oA3);
                    i2 = i2 + 1;
                    arg3 = i4;
                    block = 65; continue;
                case 70:
                    arg1 = api.n6.q.a(arg2);
                    arg2 = new api.H6.PrimitiveRanges$h[i1];
                    arg1 = ((api.java.util.Collection) arg1).toArray(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.H6.PrimitiveRanges$h[].class);
                    ((api.M6.ValueClassAwareCaller$j) self).slices = arg1;
                    arg1 = ((api.M6.ValueClassAwareCaller$j) self).data;
                    arg1 = ((api.M6.ValueClassAwareCaller$a) arg1).a();
                    iA2 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (iA2 == 0) { block = 73; continue; }
                case 71:
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.Collection.class);
                    iA2 = ((api.java.util.Collection) arg2).isEmpty();
                    if (iA2 == 0) { block = 73; continue; }
                case 72:
                    block = 79; continue;
                case 73:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 74:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 79; continue; }
                case 75:
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.n6.PrimitiveIterators$I.class);
                    iA2 = ((api.n6.PrimitiveIterators$I) arg2).nextInt();
                    oA3 = ((api.M6.ValueClassAwareCaller$j) self).data;
                    oA3 = ((api.M6.ValueClassAwareCaller$a) oA3).c();
                    arg2 = ((Object[]) oA3)[iA2];
                    if (arg2 != null) { block = 77; continue; }
                case 76:
                    block = 74; continue;
                case 77:
                    iA2 = ((api.java.util.List) arg2).size();
                    if (iA2 <= i3) { block = 74; continue; }
                case 78:
                    i1 = i3;
                case 79:
                    ((api.M6.ValueClassAwareCaller$j) self).hasMfvcParameters = i1;
                    return;
            }
        }
    }

    /** b(LI7/G;)I */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.I7.TypeSubstitution$p0.a(arg1);
                    arg1 = api.M6.ValueClassAwareCaller$k.m(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA0 = ((api.java.util.List) arg1).size();
                    block = 3; continue;
                case 2:
                    iA0 = 1;
                case 3:
                    return iA0;
            }
        }
    }

    /** a()Ljava/util/List; */
    public static Object getParameterTypes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.ValueClassAwareCaller$j) self).caller;
        o0 = ((api.M6.Caller$e) o0).a();
        return o0;
    }

    /** c(I)LH6/h; */
    public static Object c(Object self, int index) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (index < 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.M6.ValueClassAwareCaller$j) self).slices;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (index >= i1) { block = 3; continue; }
                case 2:
                    oA1 = ((Object[]) o0)[index];
                    block = 7; continue;
                case 3:
                    o0 = ((api.M6.ValueClassAwareCaller$j) self).slices;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 != 0) { block = 6; continue; }
                case 4:
                    o0 = api.H6.PrimitiveRanges$h.$allocate();
                    ((api.H6.PrimitiveRanges$h) o0).$init(index, index);
                case 5:
                    oA1 = o0;
                    block = 7; continue;
                case 6:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    index = index - i1;
                    o0 = api.n6.i.c0(o0);
                    o0 = bridge.Runtime.cast(o0, api.H6.PrimitiveRanges$h.class);
                    i0 = ((api.H6.Progressions$f) o0).getLast();
                    i0 = i0 + 1;
                    index = index + i0;
                    o0 = api.H6.PrimitiveRanges$h.$allocate();
                    ((api.H6.PrimitiveRanges$h) o0).$init(index, index);
                    block = 5; continue;
                case 7:
                    return oA1;
            }
        }
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object args) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "args";
                    api.kotlin.jvm.internal.Intrinsics.f(args, o0);
                    o0 = ((api.M6.ValueClassAwareCaller$j) self).data;
                    o0 = ((api.M6.ValueClassAwareCaller$a) o0).a();
                    o1 = ((api.M6.ValueClassAwareCaller$j) self).data;
                    o1 = ((api.M6.ValueClassAwareCaller$a) o1).c();
                    o2 = ((api.M6.ValueClassAwareCaller$j) self).data;
                    o2 = ((api.M6.ValueClassAwareCaller$a) o2).b();
                    i3 = ((api.H6.PrimitiveRanges$h) o0).isEmpty();
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    block = 36; continue;
                case 2:
                    i3 = ((api.M6.ValueClassAwareCaller$j) self).hasMfvcParameters;
                    o5 = "getReturnType(...)";
                    i6 = 0;
                    o6 = null;
                    if (i3 == 0) { block = 21; continue; }
                case 3:
                    i3 = java.lang.reflect.Array.getLength(args);
                    o3 = api.n6.q.d(i3);
                    i7 = ((api.H6.Progressions$f) o0).getFirst();
                    i8 = i6;
                case 4:
                    if (i8 >= i7) { block = 6; continue; }
                case 5:
                    o9 = ((Object[]) args)[i8];
                    ((api.java.util.List) o3).add(o9);
                    i8 = i8 + 1;
                    block = 4; continue;
                case 6:
                    i7 = ((api.H6.Progressions$f) o0).getFirst();
                    i8 = ((api.H6.Progressions$f) o0).getLast();
                    if (i7 > i8) { block = 17; continue; }
                case 7:
                    o9 = ((Object[]) o1)[i7];
                    o10 = ((Object[]) args)[i7];
                    if (o9 == null) { block = 14; continue; }
                case 8:
                    o9 = ((api.java.lang.Iterable) o9).iterator();
                case 9:
                    i11 = ((api.java.util.Iterator) o9).hasNext();
                    if (i11 == 0) { block = 15; continue; }
                case 10:
                    o11 = ((api.java.util.Iterator) o9).next();
                    o11 = bridge.Runtime.cast(o11, api.java.lang.reflect.Method.class);
                    if (o10 == null) { block = 12; continue; }
                case 11:
                    o11 = ((api.java.lang.reflect.Method) o11).invoke(o10, o4);
                    block = 13; continue;
                case 12:
                    o11 = ((api.java.lang.reflect.Method) o11).getReturnType();
                    api.kotlin.jvm.internal.Intrinsics.e(o11, o5);
                    o11 = api.L6.N.g(o11);
                case 13:
                    ((api.java.util.Collection) o3).add(o11);
                    block = 9; continue;
                case 14:
                    ((api.java.util.List) o3).add(o10);
                case 15:
                    if (i7 == i8) { block = 17; continue; }
                case 16:
                    i7 = i7 + 1;
                    block = 7; continue;
                case 17:
                    i0 = ((api.H6.Progressions$f) o0).getLast();
                    i0 = i0 + 1;
                    i1 = api.n6.i.M(args);
                    if (i0 > i1) { block = 20; continue; }
                case 18:
                    o5 = ((Object[]) args)[i0];
                    ((api.java.util.List) o3).add(o5);
                    if (i0 == i1) { block = 20; continue; }
                case 19:
                    i0 = i0 + 1;
                    block = 18; continue;
                case 20:
                    args = api.n6.q.a(o3);
                    o0 = new api.java.lang.Object[i6];
                    args = ((api.java.util.Collection) args).toArray(o0);
                    block = 36; continue;
                case 21:
                    i3 = java.lang.reflect.Array.getLength(args);
                    o7 = new api.java.lang.Object[i3];
                case 22:
                    if (i6 >= i3) { block = 35; continue; }
                case 23:
                    i8 = ((api.H6.Progressions$f) o0).getFirst();
                    i9 = ((api.H6.Progressions$f) o0).getLast();
                    if (i6 > i9) { block = 33; continue; }
                case 24:
                    if (i8 > i6) { block = 33; continue; }
                case 25:
                    o8 = ((Object[]) o1)[i6];
                    if (o8 == null) { block = 27; continue; }
                case 26:
                    o8 = api.n6.q.M0(o8);
                    o8 = bridge.Runtime.cast(o8, api.java.lang.reflect.Method.class);
                    block = 28; continue;
                case 27:
                    o8 = o4;
                case 28:
                    o9 = ((Object[]) args)[i6];
                    if (o8 != null) { block = 30; continue; }
                case 29:
                    block = 34; continue;
                case 30:
                    if (o9 == null) { block = 32; continue; }
                case 31:
                    o9 = ((api.java.lang.reflect.Method) o8).invoke(o9, o4);
                    block = 34; continue;
                case 32:
                    o8 = ((api.java.lang.reflect.Method) o8).getReturnType();
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o5);
                    o9 = api.L6.N.g(o8);
                    block = 34; continue;
                case 33:
                    o9 = ((Object[]) args)[i6];
                case 34:
                    ((Object[]) o7)[i6] = o9;
                    i6 = i6 + 1;
                    block = 22; continue;
                case 35:
                    args = o7;
                case 36:
                    o0 = ((api.M6.ValueClassAwareCaller$j) self).caller;
                    args = ((api.M6.Caller$e) o0).call(args);
                    o0 = api.s6.b.d();
                    if (args != o0) { block = 38; continue; }
                case 37:
                    return args;
                case 38:
                    if (o2 == null) { block = 42; continue; }
                case 39:
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) args};
                    o0 = ((api.java.lang.reflect.Method) o2).invoke(o4, o0);
                    if (o0 != null) { block = 41; continue; }
                case 40:
                    block = 42; continue;
                case 41:
                    args = o0;
                case 42:
                    return args;
            }
        }
    }

    /** getMember()Ljava/lang/reflect/Member; */
    public static Object getMember(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.ValueClassAwareCaller$j) self).member;
        return o0;
    }

    /** getReturnType()Ljava/lang/reflect/Type; */
    public static Object getReturnType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.ValueClassAwareCaller$j) self).caller;
        o0 = ((api.M6.Caller$e) o0).getReturnType();
        return o0;
    }
}
