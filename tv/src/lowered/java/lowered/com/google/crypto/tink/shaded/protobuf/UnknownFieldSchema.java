package lowered.com.google.crypto.tink.shaded.protobuf;

/** UnknownFieldSchema.java (com.google.crypto.tink.shaded.protobuf.o0) */
public abstract class UnknownFieldSchema {

    /** a(Ljava/lang/Object;II)V */
    public abstract void a(Object arg1, int arg2, int arg3);

    /** b(Ljava/lang/Object;IJ)V */
    public abstract void b(Object arg1, int arg2, long arg3);

    /** c(Ljava/lang/Object;ILjava/lang/Object;)V */
    public abstract void c(Object arg1, int arg2, Object arg3);

    /** d(Ljava/lang/Object;ILcom/google/crypto/tink/shaded/protobuf/h;)V */
    public abstract void d(Object arg1, int arg2, Object arg3);

    /** e(Ljava/lang/Object;IJ)V */
    public abstract void e(Object arg1, int arg2, long arg3);

    /** f(Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object f(Object arg1);

    /** g(Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object g(Object arg1);

    /** h(Ljava/lang/Object;)I */
    public abstract int h(Object arg1);

    /** i(Ljava/lang/Object;)I */
    public abstract int i(Object arg1);

    /** j(Ljava/lang/Object;)V */
    public abstract void j(Object arg1);

    /** k(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object k(Object arg1, Object arg2);

    /** n()Ljava/lang/Object; */
    public abstract Object n();

    /** o(Ljava/lang/Object;Ljava/lang/Object;)V */
    public abstract void o(Object arg1, Object arg2);

    /** p(Ljava/lang/Object;Ljava/lang/Object;)V */
    public abstract void p(Object arg1, Object arg2);

    /** q(Lcom/google/crypto/tink/shaded/protobuf/g0;)Z */
    public abstract boolean q(Object arg1);

    /** r(Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object r(Object arg1);

    /** s(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/v0;)V */
    public abstract void s(Object arg1, Object arg2);

    /** t(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/v0;)V */
    public abstract void t(Object arg1, Object arg2);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** l(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/g0;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).A();
                    i1 = 0x7fffffff;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) self).m(arg1, arg2);
                    if (i0 != 0) { block = 0; continue; }
                case 2:
                    return;
            }
        }
    }

    /** m(Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/g0;)Z */
    public static int m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).getTag();
                    i1 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.a(i0);
                    i0 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.b(i0);
                    i2 = 1;
                    if (i0 == 0) { block = 14; continue; }
                case 1:
                    if (i0 == i2) { block = 13; continue; }
                case 2:
                    i3 = 2;
                    if (i0 == i3) { block = 12; continue; }
                case 3:
                    i3 = 3;
                    i4 = 4;
                    if (i0 == i3) { block = 9; continue; }
                case 4:
                    if (i0 == i4) { block = 8; continue; }
                case 5:
                    i3 = 5;
                    if (i0 != i3) { block = 7; continue; }
                case 6:
                    iA2 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).i();
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) self).a(arg1, i1, iA2);
                    return i2;
                case 7:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.e();
                    throw (Throwable) arg1;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 9:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) self).n();
                    i3 = api.com.google.crypto.tink.shaded.protobuf.WireFormat.c(i1, i4);
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) self).l(o0, arg2);
                    iA2 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).getTag();
                    if (i3 != iA2) { block = 11; continue; }
                case 10:
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) self).r(o0);
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) self).c(arg1, i1, arg2);
                    return i2;
                case 11:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.b();
                    throw (Throwable) arg1;
                case 12:
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).D();
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) self).d(arg1, i1, arg2);
                    return i2;
                case 13:
                    l3 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).d();
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) self).b(arg1, i1, l3);
                    return i2;
                case 14:
                    l3 = ((api.com.google.crypto.tink.shaded.protobuf.Reader) arg2).M();
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) self).e(arg1, i1, l3);
                    return i2;
            }
        }
    }
}
