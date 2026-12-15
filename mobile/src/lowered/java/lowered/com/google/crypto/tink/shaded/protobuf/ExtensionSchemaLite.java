package lowered.com.google.crypto.tink.shaded.protobuf;

/** ExtensionSchemaLite.java (com.google.crypto.tink.shaded.protobuf.r) */
public final class ExtensionSchemaLite {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) self).$init();
        return;
    }

    /** a(Ljava/util/Map$Entry;)I */
    public static int a(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.java.util.Map$Entry) arg1).getKey();
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d.class);
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) arg1).getNumber();
        return iA1;
    }

    /** b(Lcom/google/crypto/tink/shaded/protobuf/p;Lcom/google/crypto/tink/shaded/protobuf/S;I)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite) arg1).a(arg2, arg3);
        return arg1;
    }

    /** c(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/u; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$c.class);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$c) arg1).extensions;
        return arg1;
    }

    /** d(Ljava/lang/Object;)Lcom/google/crypto/tink/shaded/protobuf/u; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$c.class);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$c) arg1).V();
        return arg1;
    }

    /** e(Lcom/google/crypto/tink/shaded/protobuf/S;)Z */
    public static int e(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$c ? 1 : 0);
        return iA1;
    }

    /** f(Ljava/lang/Object;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchemaLite) self).c(arg1);
        ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg1).t();
        return;
    }

    /** g(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/g0;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/p;Lcom/google/crypto/tink/shaded/protobuf/u;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o0;)Ljava/lang/Object; */
    public static Object g(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0, iA4 = 0, iA7 = 0;
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = bridge.Runtime.cast(arg3, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e.class);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).c();
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).b;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).isRepeated();
                    if (i0 == 0) { block = 19; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).b;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).isPacked();
                    if (i0 == 0) { block = 19; continue; }
                case 2:
                    arg4 = api.com.google.crypto.tink.shaded.protobuf.ExtensionSchemaLite$a.a;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).a();
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    iA4 = ((int[]) arg4)[i0];
                    switch (iA4) {
                        case 1: block = 17; continue;
                        case 2: block = 16; continue;
                        case 3: block = 15; continue;
                        case 4: block = 14; continue;
                        case 5: block = 13; continue;
                        case 6: block = 12; continue;
                        case 7: block = 11; continue;
                        case 8: block = 10; continue;
                        case 9: block = 9; continue;
                        case 10: block = 8; continue;
                        case 11: block = 7; continue;
                        case 12: block = 6; continue;
                        case 13: block = 5; continue;
                        case 14: block = 4; continue;
                    }
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg4 = "Type cannot be packed: ";
                    ((api.java.lang.StringBuilder) arg2).append(arg4);
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).b;
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) arg3).a();
                    ((api.java.lang.StringBuilder) arg2).append$2(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 4:
                    arg4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg4).$init();
                    ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).r(arg4);
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).b;
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) arg2).d();
                    o0 = arg1;
                    o2 = arg4;
                    o4 = arg6;
                    o5 = arg7;
                    arg6 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.z(o0, i1, o2, o3, o4, o5);
                    block = 18; continue;
                case 5:
                    arg4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg4).$init();
                    ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).f(arg4);
                    block = 18; continue;
                case 6:
                    arg4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg4).$init();
                    ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).a(arg4);
                    block = 18; continue;
                case 7:
                    arg4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg4).$init();
                    ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).p(arg4);
                    block = 18; continue;
                case 8:
                    arg4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg4).$init();
                    ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).e(arg4);
                    block = 18; continue;
                case 9:
                    arg4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg4).$init();
                    ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).g(arg4);
                    block = 18; continue;
                case 10:
                    arg4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg4).$init();
                    ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).x(arg4);
                    block = 18; continue;
                case 11:
                    arg4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg4).$init();
                    ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).t(arg4);
                    block = 18; continue;
                case 12:
                    arg4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg4).$init();
                    ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).O(arg4);
                    block = 18; continue;
                case 13:
                    arg4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg4).$init();
                    ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).q(arg4);
                    block = 18; continue;
                case 14:
                    arg4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg4).$init();
                    ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).m(arg4);
                    block = 18; continue;
                case 15:
                    arg4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg4).$init();
                    ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).o(arg4);
                    block = 18; continue;
                case 16:
                    arg4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg4).$init();
                    ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).E(arg4);
                    block = 18; continue;
                case 17:
                    arg4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg4).$init();
                    ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).K(arg4);
                case 18:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg5).x(arg1, arg4);
                    block = 61; continue;
                case 19:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).a();
                    o2 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$b.ENUM;
                    if (o0 != o2) { block = 23; continue; }
                case 20:
                    iA2 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).F();
                    arg4 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).b;
                    arg4 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) arg4).d();
                    arg4 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$d) arg4).a(iA2);
                    if (arg4 != null) { block = 22; continue; }
                case 21:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.L(arg1, i1, iA2, arg6, arg7);
                    return arg1;
                case 22:
                    arg1 = api.java.lang.Integer.valueOf(iA2);
                    block = 53; continue;
                case 23:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.ExtensionSchemaLite$a.a;
                    arg7 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).a();
                    iA7 = ((api.java.lang.Enum) arg7).ordinal();
                    iA1 = ((int[]) arg1)[iA7];
                    switch (iA1) {
                        case 1: block = 52; continue;
                        case 2: block = 51; continue;
                        case 3: block = 50; continue;
                        case 4: block = 49; continue;
                        case 5: block = 48; continue;
                        case 6: block = 47; continue;
                        case 7: block = 46; continue;
                        case 8: block = 45; continue;
                        case 9: block = 44; continue;
                        case 10: block = 43; continue;
                        case 11: block = 42; continue;
                        case 12: block = 41; continue;
                        case 13: block = 40; continue;
                        case 14: block = 39; continue;
                        case 15: block = 38; continue;
                        case 16: block = 37; continue;
                        case 17: block = 31; continue;
                        case 18: block = 25; continue;
                    }
                case 24:
                    iA1 = 0;
                    arg1 = null;
                    block = 53; continue;
                case 25:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).d();
                    if (iA1 != 0) { block = 30; continue; }
                case 26:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).b;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg5).i(arg1);
                    iA7 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite ? 1 : 0);
                    if (iA7 == 0) { block = 30; continue; }
                case 27:
                    arg7 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
                    arg7 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) arg7).d(arg1);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).E();
                    if (i0 != 0) { block = 29; continue; }
                case 28:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg7).i();
                    ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg7).a(o0, arg1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg5).x(arg1, o0);
                    arg1 = o0;
                case 29:
                    ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).b(arg1, arg7, arg4);
                    return arg6;
                case 30:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).b();
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).z(arg1, arg4);
                    block = 53; continue;
                case 31:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).d();
                    if (iA1 != 0) { block = 36; continue; }
                case 32:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).b;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg5).i(arg1);
                    iA7 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite ? 1 : 0);
                    if (iA7 == 0) { block = 36; continue; }
                case 33:
                    arg7 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
                    arg7 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) arg7).d(arg1);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).E();
                    if (i0 != 0) { block = 35; continue; }
                case 34:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg7).i();
                    ((api.com.google.crypto.tink.shaded.protobuf.Schema) arg7).a(o0, arg1);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg5).x(arg1, o0);
                    arg1 = o0;
                case 35:
                    ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).k(arg1, arg7, arg4);
                    return arg6;
                case 36:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).b();
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).w(arg1, arg4);
                    block = 53; continue;
                case 37:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).y();
                    block = 53; continue;
                case 38:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).D();
                    block = 53; continue;
                case 39:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Shouldn\'t reach here.";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 40:
                    lA1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).v();
                    arg1 = api.java.lang.Long.valueOf(lA1);
                    block = 53; continue;
                case 41:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).u();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    block = 53; continue;
                case 42:
                    lA1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).l();
                    arg1 = api.java.lang.Long.valueOf(lA1);
                    block = 53; continue;
                case 43:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).H();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    block = 53; continue;
                case 44:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).n();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    block = 53; continue;
                case 45:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).j();
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    block = 53; continue;
                case 46:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).i();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    block = 53; continue;
                case 47:
                    lA1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).d();
                    arg1 = api.java.lang.Long.valueOf(lA1);
                    block = 53; continue;
                case 48:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).F();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    block = 53; continue;
                case 49:
                    lA1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).c();
                    arg1 = api.java.lang.Long.valueOf(lA1);
                    block = 53; continue;
                case 50:
                    lA1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).M();
                    arg1 = api.java.lang.Long.valueOf(lA1);
                    block = 53; continue;
                case 51:
                    iA1 = Float.floatToRawIntBits(((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).readFloat());
                    arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    block = 53; continue;
                case 52:
                    lA1 = Double.doubleToRawLongBits(((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).readDouble());
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(lA1));
                case 53:
                    iA2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).d();
                    if (iA2 == 0) { block = 55; continue; }
                case 54:
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg5).a(arg2, arg1);
                    block = 61; continue;
                case 55:
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ExtensionSchemaLite$a.a;
                    arg4 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).a();
                    iA4 = ((api.java.lang.Enum) arg4).ordinal();
                    iA2 = ((int[]) arg2)[iA4];
                    iA4 = 17;
                    if (iA2 == iA4) { block = 58; continue; }
                case 56:
                    iA4 = 18;
                    if (iA2 == iA4) { block = 58; continue; }
                case 57:
                    block = 60; continue;
                case 58:
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).b;
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg5).i(arg2);
                    if (arg2 == null) { block = 60; continue; }
                case 59:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.Internal.h(arg2, arg1);
                case 60:
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg3).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg5).x(arg2, arg1);
                case 61:
                    return arg6;
            }
        }
    }

    /** h(Lcom/google/crypto/tink/shaded/protobuf/g0;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/p;Lcom/google/crypto/tink/shaded/protobuf/u;)V */
    public static void h(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e.class);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg2).b();
        o0 = ((api.java.lang.Object) o0).$getClass();
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg1).z(o0, arg3);
        arg2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg2).b;
        ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg4).x(arg2, arg1);
        return;
    }

    /** i(Lcom/google/crypto/tink/shaded/protobuf/h;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/p;Lcom/google/crypto/tink/shaded/protobuf/u;)V */
    public static void i(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e.class);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg2).b();
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLite) o0).d();
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg1).q();
        ((api.com.google.crypto.tink.shaded.protobuf.MessageLite$a) o0).N(arg1, arg3);
        arg2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) arg2).b;
        arg3 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLite$a) o0).p0();
        ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg4).x(arg2, arg3);
        iA2 = 0;
        arg2 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.CodedInputStream) arg1).a(iA2);
        return;
    }

    /** j(Lcom/google/crypto/tink/shaded/protobuf/v0;Ljava/util/Map$Entry;)V */
    public static void j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Map$Entry) arg2).getKey();
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d.class);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).isRepeated();
                    if (i1 == 0) { block = 25; continue; }
                case 1:
                    o1 = api.com.google.crypto.tink.shaded.protobuf.ExtensionSchemaLite$a.a;
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).a();
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i1 = ((int[]) o1)[i2];
                    i2 = 0;
                    o2 = null;
                    switch (i1) {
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
                        case 11: block = 14; continue;
                        case 12: block = 13; continue;
                        case 13: block = 12; continue;
                        case 14: block = 11; continue;
                        case 15: block = 10; continue;
                        case 16: block = 9; continue;
                        case 17: block = 6; continue;
                        case 18: block = 3; continue;
                    }
                case 2:
                    block = 45; continue;
                case 3:
                    o1 = ((api.java.util.Map$Entry) arg2).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    if (o1 == null) { block = 45; continue; }
                case 4:
                    i3 = ((api.java.util.List) o1).isEmpty();
                    if (i3 != 0) { block = 45; continue; }
                case 5:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    o3 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
                    o1 = ((api.java.util.List) o1).get(i2);
                    o1 = ((api.java.lang.Object) o1).$getClass();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) o3).c(o1);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.X(i0, arg2, arg1, o1);
                    block = 45; continue;
                case 6:
                    o1 = ((api.java.util.Map$Entry) arg2).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    if (o1 == null) { block = 45; continue; }
                case 7:
                    i3 = ((api.java.util.List) o1).isEmpty();
                    if (i3 != 0) { block = 45; continue; }
                case 8:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    o3 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
                    o1 = ((api.java.util.List) o1).get(i2);
                    o1 = ((api.java.lang.Object) o1).$getClass();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) o3).c(o1);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.U(i0, arg2, arg1, o1);
                    block = 45; continue;
                case 9:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.c0(i0, arg2, arg1);
                    block = 45; continue;
                case 10:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.O(i0, arg2, arg1);
                    block = 45; continue;
                case 11:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).isPacked();
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.V(i1, arg2, arg1, i0);
                    block = 45; continue;
                case 12:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).isPacked();
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.b0(i1, arg2, arg1, i0);
                    block = 45; continue;
                case 13:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).isPacked();
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.a0(i1, arg2, arg1, i0);
                    block = 45; continue;
                case 14:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).isPacked();
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.Z(i1, arg2, arg1, i0);
                    block = 45; continue;
                case 15:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).isPacked();
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.Y(i1, arg2, arg1, i0);
                    block = 45; continue;
                case 16:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).isPacked();
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.d0(i1, arg2, arg1, i0);
                    block = 45; continue;
                case 17:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).isPacked();
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.N(i1, arg2, arg1, i0);
                    block = 45; continue;
                case 18:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).isPacked();
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.R(i1, arg2, arg1, i0);
                    block = 45; continue;
                case 19:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).isPacked();
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.S(i1, arg2, arg1, i0);
                    block = 45; continue;
                case 20:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).isPacked();
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.V(i1, arg2, arg1, i0);
                    block = 45; continue;
                case 21:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).isPacked();
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.e0(i1, arg2, arg1, i0);
                    block = 45; continue;
                case 22:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).isPacked();
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.W(i1, arg2, arg1, i0);
                    block = 45; continue;
                case 23:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).isPacked();
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.T(i1, arg2, arg1, i0);
                    block = 45; continue;
                case 24:
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).isPacked();
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.P(i1, arg2, arg1, i0);
                    block = 45; continue;
                case 25:
                    o1 = api.com.google.crypto.tink.shaded.protobuf.ExtensionSchemaLite$a.a;
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).a();
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i1 = ((int[]) o1)[i2];
                    switch (i1) {
                        case 1: block = 44; continue;
                        case 2: block = 43; continue;
                        case 3: block = 42; continue;
                        case 4: block = 41; continue;
                        case 5: block = 40; continue;
                        case 6: block = 39; continue;
                        case 7: block = 38; continue;
                        case 8: block = 37; continue;
                        case 9: block = 36; continue;
                        case 10: block = 35; continue;
                        case 11: block = 34; continue;
                        case 12: block = 33; continue;
                        case 13: block = 32; continue;
                        case 14: block = 31; continue;
                        case 15: block = 30; continue;
                        case 16: block = 29; continue;
                        case 17: block = 28; continue;
                        case 18: block = 27; continue;
                    }
                case 26:
                    block = 45; continue;
                case 27:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    o1 = ((api.java.util.Map$Entry) arg2).getValue();
                    o2 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) o2).c(arg2);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg1).g(i0, o1, arg2);
                    block = 45; continue;
                case 28:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    o1 = ((api.java.util.Map$Entry) arg2).getValue();
                    o2 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) o2).c(arg2);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg1).o(i0, o1, arg2);
                    block = 45; continue;
                case 29:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg1).m(i0, arg2);
                    block = 45; continue;
                case 30:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg1).C(i0, arg2);
                    block = 45; continue;
                case 31:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg1).w(i0, iA2);
                    block = 45; continue;
                case 32:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) arg2).longValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg1).F(i0, l1);
                    block = 45; continue;
                case 33:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg1).N(i0, iA2);
                    block = 45; continue;
                case 34:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) arg2).longValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg1).z(i0, l1);
                    block = 45; continue;
                case 35:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg1).u(i0, iA2);
                    block = 45; continue;
                case 36:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg1).b(i0, iA2);
                    block = 45; continue;
                case 37:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Boolean.class);
                    iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg1).s(i0, iA2);
                    block = 45; continue;
                case 38:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg1).d(i0, iA2);
                    block = 45; continue;
                case 39:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) arg2).longValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg1).j(i0, l1);
                    block = 45; continue;
                case 40:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg1).w(i0, iA2);
                    block = 45; continue;
                case 41:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) arg2).longValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg1).n(i0, l1);
                    block = 45; continue;
                case 42:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) arg2).longValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg1).r(i0, l1);
                    block = 45; continue;
                case 43:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Float.class);
                    iA2 = Float.floatToRawIntBits(((api.java.lang.Float) arg2).floatValue());
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg1).G(i0, Float.intBitsToFloat(iA2));
                    block = 45; continue;
                case 44:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$d) o0).getNumber();
                    arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Double.class);
                    l1 = Double.doubleToRawLongBits(((api.java.lang.Double) arg2).doubleValue());
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg1).e(i0, Double.longBitsToDouble(l1));
                case 45:
                    return;
            }
        }
    }
}
