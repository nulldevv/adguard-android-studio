package lowered.com.google.crypto.tink.shaded.protobuf;

/** MessageSetSchema.java (com.google.crypto.tink.shaded.protobuf.W) */
public final class MessageSetSchema {
    /** Lcom/google/crypto/tink/shaded/protobuf/S; */
    public Object a;
    /** Lcom/google/crypto/tink/shaded/protobuf/o0; */
    public Object b;
    public boolean c;
    /** Lcom/google/crypto/tink/shaded/protobuf/q; */
    public Object d;

    /** <init>(Lcom/google/crypto/tink/shaded/protobuf/o0;Lcom/google/crypto/tink/shaded/protobuf/q;Lcom/google/crypto/tink/shaded/protobuf/S;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).b = arg1;
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) arg2).e(arg3);
        ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).c = iA1;
        ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).d = arg2;
        ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).a = arg3;
        return;
    }

    /** k(Lcom/google/crypto/tink/shaded/protobuf/o0;Ljava/lang/Object;)I */
    public static int k(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg2 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg1).g(arg2);
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg1).i(arg2);
        return iA1;
    }

    /** l(Lcom/google/crypto/tink/shaded/protobuf/o0;Lcom/google/crypto/tink/shaded/protobuf/q;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/g0;Lcom/google/crypto/tink/shaded/protobuf/p;)V */
    public static void l(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg1).f(arg3);
                    o8 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) arg2).d(arg3);
                case 1:
                    try {
                        i0 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg4).A();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    i1 = 0x7fffffff;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg1).o(arg3, o7);
                    return;
                case 4:
                    o0 = self;
                    o1 = arg4;
                    o2 = arg5;
                    o3 = arg2;
                    o4 = o8;
                    o5 = arg1;
                    o6 = o7;
                case 5:
                    try {
                        i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) o0).n(o1, o2, o3, o4, o5, o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 1; continue;
                case 8:
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg1).o(arg3, o7);
                    return;
                case 9:
                    arg2 = caughtError;
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg1).o(arg3, o7);
                    throw (Throwable) arg2;
            }
        }
    }

    /** m(Lcom/google/crypto/tink/shaded/protobuf/o0;Lcom/google/crypto/tink/shaded/protobuf/q;Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/W; */
    public static Object m(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema.$allocate();
        ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) o0).$init(arg1, arg2, arg3);
        return o0;
    }

    /** a(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).b;
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.G(o0, arg1, arg2);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).c;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).d;
                    api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.E(o0, arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** b(Ljava/lang/Object;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).b;
        ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o0).j(arg1);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).d;
        ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o0).f(arg1);
        return;
    }

    /** c(Ljava/lang/Object;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).d;
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o0).c(arg1);
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg1).o();
        return iA1;
    }

    /** d(Ljava/lang/Object;[BIILcom/google/crypto/tink/shaded/protobuf/e$b;)V */
    public static void d(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).unknownFields;
                    o2 = api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.c();
                    if (o1 != o2) { block = 2; continue; }
                case 1:
                    o1 = api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.k();
                    ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).unknownFields = o1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$c.class);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$c) arg1).V();
                    i0 = 0;
                    o0 = null;
                    o2 = o0;
                case 3:
                    if (arg3 >= arg4) { block = 28; continue; }
                case 4:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, arg3, arg5);
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg5).a;
                    i3 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.a;
                    i5 = 2;
                    if (arg3 == i3) { block = 11; continue; }
                case 5:
                    i3 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(arg3);
                    if (i3 != i5) { block = 10; continue; }
                case 6:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).d;
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg5).d;
                    o5 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).a;
                    i6 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.a(arg3);
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o2).b(o3, o5, i6);
                    o8 = o2;
                    o8 = bridge.Runtime.cast(o8, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e.class);
                    if (o8 == null) { block = 9; continue; }
                case 7:
                    oA3 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) o8).b();
                    o2 = ((api.java.lang.Object) o2).$getClass();
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) oA3).c(o2);
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.p(oA3, arg2, i4, arg4, arg5);
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) o8).b;
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg5).c;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg1).x(o2, o3);
                case 8:
                    o2 = o8;
                    block = 3; continue;
                case 9:
                    i2 = arg3;
                    o3 = arg2;
                    i5 = arg4;
                    o6 = o1;
                    o7 = arg5;
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.G(i2, o3, i4, i5, o6, o7);
                    block = 8; continue;
                case 10:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.P(arg3, arg2, i4, arg4, arg5);
                    block = 3; continue;
                case 11:
                    arg3 = 0;
                    oA3 = null;
                    o3 = o0;
                case 12:
                    if (i4 >= arg4) { block = 25; continue; }
                case 13:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, i4, arg5);
                    i6 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg5).a;
                    i7 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.a(i6);
                    i8 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i6);
                    if (i7 == i5) { block = 20; continue; }
                case 14:
                    i9 = 3;
                    if (i7 == i9) { block = 16; continue; }
                case 15:
                    block = 22; continue;
                case 16:
                    if (o2 == null) { block = 18; continue; }
                case 17:
                    o6 = api.com.google.crypto.tink.shaded.protobuf.Protobuf.a();
                    o7 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) o2).b();
                    o7 = ((api.java.lang.Object) o7).$getClass();
                    o6 = ((api.com.google.crypto.tink.shaded.protobuf.Protobuf) o6).c(o7);
                    i4 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.p(o6, arg2, i4, arg4, arg5);
                    o6 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e) o2).b;
                    o7 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg5).c;
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg1).x(o6, o7);
                    block = 12; continue;
                case 18:
                    if (i8 != i5) { block = 22; continue; }
                case 19:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.b(arg2, i4, arg5);
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg5).c;
                    o3 = bridge.Runtime.cast(o3, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    block = 12; continue;
                case 20:
                    if (i8 != 0) { block = 22; continue; }
                case 21:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.I(arg2, i4, arg5);
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg5).a;
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).d;
                    o6 = ((api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders$b) arg5).d;
                    o7 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).a;
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o2).b(o6, o7, arg3);
                    o2 = bridge.Runtime.cast(o2, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$e.class);
                    block = 12; continue;
                case 22:
                    i7 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b;
                    if (i6 != i7) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    i4 = api.com.google.crypto.tink.shaded.protobuf.ArrayDecoders.P(i6, arg2, i4, arg4, arg5);
                    block = 12; continue;
                case 25:
                    if (o3 == null) { block = 27; continue; }
                case 26:
                    arg3 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.c(arg3, i5);
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite) o1).n(arg3, o3);
                case 27:
                    arg3 = i4;
                    block = 3; continue;
                case 28:
                    if (arg3 != arg4) { block = 30; continue; }
                case 29:
                    return;
                case 30:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.h();
                    throw (Throwable) arg1;
            }
        }
    }

    /** e(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/v0;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).d;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o0).c(arg1);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) o0).s();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.com.google.crypto.tink.shaded.protobuf.FieldSet$b.class);
                    o3 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) o2).b();
                    o4 = api.com.google.crypto.tink.shaded.protobuf.WireFormat$c.MESSAGE;
                    if (o3 != o4) { block = 8; continue; }
                case 3:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) o2).isRepeated();
                    if (i3 != 0) { block = 8; continue; }
                case 4:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) o2).isPacked();
                    if (i3 != 0) { block = 8; continue; }
                case 5:
                    i3 = (o1 instanceof api.com.google.crypto.tink.shaded.protobuf.LazyField$b ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) o2).getNumber();
                    o1 = bridge.Runtime.cast(o1, api.com.google.crypto.tink.shaded.protobuf.LazyField$b.class);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.LazyField$b) o1).a();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite) o1).e();
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).c(i2, o1);
                    block = 1; continue;
                case 7:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet$b) o2).getNumber();
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg2).c(i2, o1);
                    block = 1; continue;
                case 8:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Found invalid MessageSet item.";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 9:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).b;
                    ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).o(o0, arg1, arg2);
                    return;
            }
        }
    }

    /** f(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/g0;Lcom/google/crypto/tink/shaded/protobuf/p;)V */
    public static void f(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).b;
        o2 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).d;
        o0 = self;
        o3 = arg1;
        o4 = arg2;
        o5 = arg3;
        ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) o0).l(o1, o2, o3, o4, o5);
        return;
    }

    /** g(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).b;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o0).g(arg1);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).b;
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o1).g(arg2);
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).c;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).d;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o0).c(arg1);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).d;
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o0).c(arg2);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg1).$equals(arg2);
                    return iA1;
                case 4:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** h(Ljava/lang/Object;)I */
    public static int h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).b;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).k(o0, arg1);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).c;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).d;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o1).c(arg1);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg1).j();
                    i0 = i0 + iA1;
                case 2:
                    return i0;
            }
        }
    }

    /** i()Ljava/lang/Object; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).a;
                    i1 = (o0 instanceof api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) o0).K();
                    return o0;
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLite) o0).d();
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageLite$a) o0).p0();
                    return o0;
            }
        }
    }

    /** j(Ljava/lang/Object;)I */
    public static int j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).b;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) o0).g(arg1);
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).c;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).d;
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) o1).c(arg1);
                    i0 = i0 * 53;
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg1).$hashCode();
                    i0 = i0 + iA1;
                case 2:
                    return i0;
            }
        }
    }

    /** n(Lcom/google/crypto/tink/shaded/protobuf/g0;Lcom/google/crypto/tink/shaded/protobuf/p;Lcom/google/crypto/tink/shaded/protobuf/q;Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/shaded/protobuf/o0;Ljava/lang/Object;)Z */
    public static int n(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg1).getTag();
                    i1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.a;
                    i2 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i0);
                    i3 = 2;
                    if (i1 != i3) { block = 5; continue; }
                case 2:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).a;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.a(i0);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) arg3).b(arg2, o1, i0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) arg3).h(arg1, o0, arg2, arg4);
                    return i2;
                case 4:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg5).m(arg6, arg1);
                    return iA1;
                case 5:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg1).G();
                    return iA1;
                case 6:
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    i3 = i1;
                    o1 = o0;
                case 7:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg1).A();
                    i5 = 0x7fffffff;
                    if (i4 != i5) { block = 9; continue; }
                case 8:
                    block = 16; continue;
                case 9:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg1).getTag();
                    i5 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.c;
                    if (i4 != i5) { block = 11; continue; }
                case 10:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg1).n();
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.MessageSetSchema) self).a;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) arg3).b(arg2, o0, i3);
                    block = 7; continue;
                case 11:
                    i5 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.d;
                    if (i4 != i5) { block = 15; continue; }
                case 12:
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) arg3).h(arg1, o0, arg2, arg4);
                    block = 7; continue;
                case 14:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg1).D();
                    block = 7; continue;
                case 15:
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg1).G();
                    if (i4 != 0) { block = 7; continue; }
                case 16:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg1).getTag();
                    i4 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b;
                    if (iA1 != i4) { block = 22; continue; }
                case 17:
                    if (o1 == null) { block = 21; continue; }
                case 18:
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) arg3).i(o1, o0, arg2, arg4);
                    block = 21; continue;
                case 20:
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg5).d(arg6, i3, o1);
                case 21:
                    return i2;
                case 22:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.b();
                    throw (Throwable) arg1;
            }
        }
    }

    /** o(Lcom/google/crypto/tink/shaded/protobuf/o0;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/v0;)V */
    public static void o(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg2 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg1).g(arg2);
        ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg1).s(arg2, arg3);
        return;
    }
}
