package lowered.I7;

/** DescriptorSubstitutor.java (I7.t) */
public final class DescriptorSubstitutor {

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA0 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    o1 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 3; continue;
                case 2:
                    o1 = "@NotNull method %s.%s must not return null";
                case 3:
                    i2 = 2;
                    if (arg1 == i0) { block = 5; continue; }
                case 4:
                    i3 = 3;
                    block = 6; continue;
                case 5:
                    i3 = i2;
                case 6:
                    o3 = new api.java.lang.Object[i3];
                    o4 = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                    i5 = 0;
                    o5 = null;
                    switch (arg1) {
                        case 1: block = 11; continue;
                        case 2: block = 10; continue;
                        case 3: block = 9; continue;
                        case 4: block = 8; continue;
                        case 5: block = 7; continue;
                        case 6: block = 11; continue;
                        case 7: block = 10; continue;
                        case 8: block = 9; continue;
                    }
                case 7:
                    o6 = "typeParameters";
                    ((Object[]) o3)[i5] = o6;
                    block = 12; continue;
                case 8:
                    ((Object[]) o3)[i5] = o4;
                    block = 12; continue;
                case 9:
                    o6 = "result";
                    ((Object[]) o3)[i5] = o6;
                    block = 12; continue;
                case 10:
                    o6 = "newContainingDeclaration";
                    ((Object[]) o3)[i5] = o6;
                    block = 12; continue;
                case 11:
                    o6 = "originalSubstitution";
                    ((Object[]) o3)[i5] = o6;
                case 12:
                    o5 = "substituteTypeParameters";
                    i6 = 1;
                    if (arg1 == i0) { block = 14; continue; }
                case 13:
                    ((Object[]) o3)[i6] = o4;
                    block = 15; continue;
                case 14:
                    ((Object[]) o3)[i6] = o5;
                case 15:
                    if (arg1 == i0) { block = 17; continue; }
                case 16:
                    ((Object[]) o3)[i2] = o5;
                case 17:
                    o1 = api.java.lang.String.format(o1, o3);
                    if (arg1 == i0) { block = 19; continue; }
                case 18:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o1);
                    block = 20; continue;
                case 19:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o1);
                case 20:
                    throw (Throwable) oA0;
            }
        }
    }

    /** b(Ljava/util/List;LI7/o0;LR6/m;Ljava/util/List;)LI7/q0; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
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
                    api.I7.DescriptorSubstitutor.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.I7.DescriptorSubstitutor.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.I7.DescriptorSubstitutor.a(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.I7.DescriptorSubstitutor.a(i0);
                case 8:
                    i0 = 0;
                    o0 = null;
                    arg1 = api.I7.DescriptorSubstitutor.c(arg1, arg2, arg3, arg4, o0);
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    return arg1;
                case 10:
                    arg1 = api.java.lang.AssertionError.$allocate();
                    arg2 = "Substitution failed";
                    ((api.java.lang.AssertionError) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Ljava/util/List;LI7/o0;LR6/m;Ljava/util/List;[Z)LI7/q0; */
    public static Object c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i13 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg2;
                    o1 = arg4;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i2 = 5;
                    api.I7.DescriptorSubstitutor.a(i2);
                case 2:
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    i2 = 6;
                    api.I7.DescriptorSubstitutor.a(i2);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i2 = 7;
                    api.I7.DescriptorSubstitutor.a(i2);
                case 6:
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i2 = 8;
                    api.I7.DescriptorSubstitutor.a(i2);
                case 8:
                    o2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o2).$init();
                    o11 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o11).$init();
                    o12 = ((api.java.util.List) arg1).iterator();
                    i13 = 0;
                    o13 = null;
                    i8 = i13;
                case 9:
                    i3 = ((api.java.util.Iterator) o12).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) o12).next();
                    o14 = o3;
                    o14 = bridge.Runtime.cast(o14, api.R6.TypeParameterDescriptor.class);
                    o4 = ((api.S6.Annotations$a) o14).getAnnotations();
                    i5 = ((api.R6.TypeParameterDescriptor) o14).B();
                    o6 = ((api.R6.TypeParameterDescriptor) o14).m();
                    o7 = ((api.R6.Named) o14).getName();
                    i15 = i8 + 1;
                    o9 = api.R6.SourceElement.a;
                    o10 = ((api.R6.TypeParameterDescriptor) o14).e0();
                    o3 = arg3;
                    o3 = api.U6.TypeParameterDescriptorImpl.M0(o3, o4, i5, o6, o7, i8, o9, o10);
                    o4 = ((api.R6.TypeParameterDescriptor) o14).h();
                    o5 = api.I7.TypeProjectionImpl.$allocate();
                    o6 = ((api.U6.AbstractTypeParameterDescriptor) o3).r();
                    ((api.I7.TypeProjectionImpl) o5).$init(o6);
                    ((api.java.util.Map) o2).put(o4, o5);
                    ((api.java.util.Map) o11).put(o14, o3);
                    ((api.java.util.List) o1).add(o3);
                    i8 = i15;
                    block = 9; continue;
                case 11:
                    o1 = api.I7.TypeSubstitution$i0.j(o2);
                    o2 = api.I7.TypeSubstitutor.h(o0, o1);
                    o0 = ((api.I7.TypeSubstitution$o0) arg2).h();
                    o0 = api.I7.TypeSubstitutor.h(o0, o1);
                    o1 = ((api.java.util.List) arg1).iterator();
                case 12:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 26; continue; }
                case 13:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.R6.TypeParameterDescriptor.class);
                    o4 = ((api.java.util.Map) o11).get(o3);
                    o4 = bridge.Runtime.cast(o4, api.U6.TypeParameterDescriptorImpl.class);
                    o3 = ((api.R6.TypeParameterDescriptor) o3).getUpperBounds();
                    o3 = ((api.java.util.List) o3).iterator();
                case 14:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 25; continue; }
                case 15:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.I7.KotlinType$G.class);
                    o6 = ((api.I7.KotlinType$G) o5).J0();
                    o6 = ((api.I7.TypeConstructor) o6).q();
                    i7 = (o6 instanceof api.R6.TypeParameterDescriptor ? 1 : 0);
                    if (i7 == 0) { block = 18; continue; }
                case 16:
                    o6 = bridge.Runtime.cast(o6, api.R6.TypeParameterDescriptor.class);
                    i6 = api.N7.TypeUtils.k(o6);
                    if (i6 == 0) { block = 18; continue; }
                case 17:
                    o6 = o2;
                    block = 19; continue;
                case 18:
                    o6 = o0;
                case 19:
                    o7 = api.I7.Variance.OUT_VARIANCE;
                    o6 = ((api.I7.TypeSubstitutor) o6).p(o5, o7);
                    if (o6 != null) { block = 21; continue; }
                case 20:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 21:
                    if (o6 == o5) { block = 24; continue; }
                case 22:
                    if (arg5 == null) { block = 24; continue; }
                case 23:
                    i5 = 1;
                    ((byte[]) arg5)[i13] = (byte) i5;
                case 24:
                    ((api.U6.TypeParameterDescriptorImpl) o4).J0(o6);
                    block = 14; continue;
                case 25:
                    ((api.U6.TypeParameterDescriptorImpl) o4).S0();
                    block = 12; continue;
                case 26:
                    return o2;
            }
        }
    }
}
