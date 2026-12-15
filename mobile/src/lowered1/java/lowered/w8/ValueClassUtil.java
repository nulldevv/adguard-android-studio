package lowered.w8;

/** ValueClassUtil.kt (w8.G) */
public final class ValueClassUtil {

    /** a(Ld8/c;Lf8/c;Lf8/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LJ7/i0; */
    public static Object a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0, iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "nameResolver";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "typeTable";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "typeDeserializer";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "typeOfPublicProperty";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    i0 = ((api.d8.ProtoBuf$c) arg1).M0();
                    if (i0 <= 0) { block = 15; continue; }
                case 1:
                    arg5 = ((api.d8.ProtoBuf$c) arg1).N0();
                    o0 = "getMultiFieldValueClassUnderlyingNameList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i2 = api.f7.q.x(arg5, i1);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    arg5 = ((api.java.lang.Iterable) arg5).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) arg5).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) arg5).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    o2 = api.w8.NameResolverUtil.b(arg2, i2);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 2; continue;
                case 4:
                    iA4 = ((api.d8.ProtoBuf$c) arg1).Q0();
                    i2 = ((api.d8.ProtoBuf$c) arg1).P0();
                    arg5 = api.java.lang.Integer.valueOf(iA4);
                    o2 = api.java.lang.Integer.valueOf(i2);
                    arg5 = api.e7.Tuples$t.a(arg5, o2);
                    i2 = ((api.java.util.List) o0).size();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = 0;
                    o3 = null;
                    o4 = api.java.lang.Integer.valueOf(i3);
                    o2 = api.e7.Tuples$t.a(o2, o4);
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(arg5, o2);
                    if (i2 == 0) { block = 8; continue; }
                case 5:
                    arg1 = ((api.d8.ProtoBuf$c) arg1).R0();
                    arg2 = "getMultiFieldValueClassUnderlyingTypeIdList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    arg2 = api.java.util.ArrayList.$allocate();
                    iA4 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) arg2).$init(iA4);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 6:
                    iA4 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA4 == 0) { block = 10; continue; }
                case 7:
                    arg5 = ((api.java.util.Iterator) arg1).next();
                    arg5 = bridge.Runtime.cast(arg5, api.java.lang.Integer.class);
                    api.kotlin.jvm.internal.Intrinsics.d(arg5);
                    iA4 = ((api.java.lang.Integer) arg5).intValue();
                    arg5 = ((api.f8.TypeTable) arg3).a(iA4);
                    ((api.java.util.Collection) arg2).add(arg5);
                    block = 6; continue;
                case 8:
                    arg3 = api.java.lang.Integer.valueOf(i3);
                    i2 = ((api.java.util.List) o0).size();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    arg3 = api.e7.Tuples$t.a(arg3, o2);
                    iA2 = api.kotlin.jvm.internal.Intrinsics.b(arg5, arg3);
                    if (iA2 == 0) { block = 14; continue; }
                case 9:
                    arg2 = ((api.d8.ProtoBuf$c) arg1).S0();
                case 10:
                    api.kotlin.jvm.internal.Intrinsics.d(arg2);
                    arg1 = api.java.util.ArrayList.$allocate();
                    iA2 = api.f7.q.x(arg2, i1);
                    ((api.java.util.ArrayList) arg1).$init(iA2);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 11:
                    iA2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (iA2 == 0) { block = 13; continue; }
                case 12:
                    arg3 = ((api.java.util.Iterator) arg2).next();
                    arg3 = ((api.kotlin.jvm.functions.Function1) arg4).invoke(arg3);
                    ((api.java.util.Collection) arg1).add(arg3);
                    block = 11; continue;
                case 13:
                    arg2 = api.J7.MultiFieldValueClassRepresentation.$allocate();
                    arg1 = api.f7.q.h1(o0, arg1);
                    ((api.J7.MultiFieldValueClassRepresentation) arg2).$init(arg1);
                    return arg2;
                case 14:
                    arg3 = api.java.lang.IllegalStateException.$allocate();
                    arg4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg4).$init();
                    arg5 = "class ";
                    ((api.java.lang.StringBuilder) arg4).append(arg5);
                    iA0 = ((api.d8.ProtoBuf$c) arg1).F0();
                    arg1 = api.w8.NameResolverUtil.b(arg2, iA0);
                    ((api.java.lang.StringBuilder) arg4).append$2(arg1);
                    arg1 = " has illegal multi-field value class representation";
                    ((api.java.lang.StringBuilder) arg4).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg4).$toString();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) arg3).$init(arg1);
                    throw (Throwable) arg3;
                case 15:
                    i0 = ((api.d8.ProtoBuf$c) arg1).o1();
                    if (i0 == 0) { block = 21; continue; }
                case 16:
                    i0 = ((api.d8.ProtoBuf$c) arg1).J0();
                    o0 = api.w8.NameResolverUtil.b(arg2, i0);
                    arg3 = api.f8.f.i(arg1, arg3);
                    if (arg3 == null) { block = 18; continue; }
                case 17:
                    arg3 = ((api.kotlin.jvm.functions.Function1) arg4).invoke(arg3);
                    arg3 = bridge.Runtime.cast(arg3, api.E8.TypeSystemContext$j.class);
                    if (arg3 != null) { block = 19; continue; }
                case 18:
                    arg3 = ((api.kotlin.jvm.functions.Function1) arg5).invoke(o0);
                    arg3 = bridge.Runtime.cast(arg3, api.E8.TypeSystemContext$j.class);
                    if (arg3 == null) { block = 20; continue; }
                case 19:
                    arg1 = api.J7.InlineClassRepresentation.$allocate();
                    ((api.J7.InlineClassRepresentation) arg1).$init(o0, arg3);
                    return arg1;
                case 20:
                    arg3 = api.java.lang.IllegalStateException.$allocate();
                    arg4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg4).$init();
                    arg5 = "cannot determine underlying type for value class ";
                    ((api.java.lang.StringBuilder) arg4).append(arg5);
                    iA0 = ((api.d8.ProtoBuf$c) arg1).F0();
                    arg1 = api.w8.NameResolverUtil.b(arg2, iA0);
                    ((api.java.lang.StringBuilder) arg4).append$2(arg1);
                    arg1 = " with property ";
                    ((api.java.lang.StringBuilder) arg4).append(arg1);
                    ((api.java.lang.StringBuilder) arg4).append$2(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg4).$toString();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) arg3).$init(arg1);
                    throw (Throwable) arg3;
                case 21:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
