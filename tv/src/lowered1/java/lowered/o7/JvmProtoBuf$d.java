package lowered.o7;

/** JvmProtoBuf.java (o7.a$d) */
public final class JvmProtoBuf$d {
    /** Lo7/a$d; */
    public static Object r;
    /** Ls7/s; */
    public static Object s;
    /** Ls7/d; */
    public Object i;
    public int j;
    /** Lo7/a$b; */
    public Object k;
    /** Lo7/a$c; */
    public Object l;
    /** Lo7/a$c; */
    public Object m;
    /** Lo7/a$c; */
    public Object n;
    /** Lo7/a$c; */
    public Object o;
    public byte p;
    public int q;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.o7.JvmProtoBuf$d$a.$allocate();
        ((api.o7.JvmProtoBuf$d$a) o0).$init();
        api.o7.JvmProtoBuf$d.s = o0;
        o0 = api.o7.JvmProtoBuf$d.$allocate();
        i1 = 1;
        ((api.o7.JvmProtoBuf$d) o0).$init(i1);
        api.o7.JvmProtoBuf$d.r = o0;
        ((api.o7.JvmProtoBuf$d) o0).J();
        return;
    }

    /** <init>(Ls7/e;Ls7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.s7.GeneratedMessageLite) self).$init();
                    i0 = -1;
                    ((api.o7.JvmProtoBuf$d) self).p = i0;
                    ((api.o7.JvmProtoBuf$d) self).q = i0;
                    ((api.o7.JvmProtoBuf$d) self).J();
                    o0 = api.s7.ByteString.r();
                    i1 = 1;
                    o2 = api.s7.CodedOutputStream.J(o0, i1);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 != 0) { block = 45; continue; }
                case 2:
                    try {
                        i4 = ((api.s7.CodedInputStream) arg1).K();
                        if (i4 == 0) { block = 9; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 3:
                    try {
                        i5 = 10;
                        i6 = 0;
                        o6 = null;
                        if (i4 == i5) { block = 33; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 4:
                    try {
                        i5 = 18;
                        if (i4 == i5) { block = 28; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    try {
                        i5 = 26;
                        if (i4 == i5) { block = 23; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    try {
                        i5 = 34;
                        if (i4 == i5) { block = 18; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        i5 = 42;
                        if (i4 == i5) { block = 13; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        i4 = ((api.s7.GeneratedMessageLite) self).p(arg1, o2, arg2, i4);
                        if (i4 != 0) { block = 1; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        i3 = i1;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        arg1 = caughtError;
                        block = 41; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        arg1 = caughtError;
                        block = 39; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    try {
                        arg1 = caughtError;
                        block = 40; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    try {
                        i4 = ((api.o7.JvmProtoBuf$d) self).j;
                        i5 = 16;
                        i4 = i4 & i5;
                        if (i4 != i5) { block = 15; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 14:
                    try {
                        o4 = ((api.o7.JvmProtoBuf$d) self).o;
                        o6 = ((api.o7.JvmProtoBuf$c) o4).E();
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 15:
                    try {
                        o4 = api.o7.JvmProtoBuf$c.p;
                        o4 = ((api.s7.CodedInputStream) arg1).u(o4, arg2);
                        o4 = bridge.Runtime.cast(o4, api.o7.JvmProtoBuf$c.class);
                        ((api.o7.JvmProtoBuf$d) self).o = o4;
                        if (o6 == null) { block = 17; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 16:
                    try {
                        ((api.o7.JvmProtoBuf$c$b) o6).t(o4);
                        o4 = ((api.o7.JvmProtoBuf$c$b) o6).p();
                        ((api.o7.JvmProtoBuf$d) self).o = o4;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 17:
                    try {
                        i4 = ((api.o7.JvmProtoBuf$d) self).j;
                        i4 = i4 | i5;
                        ((api.o7.JvmProtoBuf$d) self).j = i4;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 18:
                    try {
                        i4 = ((api.o7.JvmProtoBuf$d) self).j;
                        i5 = 8;
                        i4 = i4 & i5;
                        if (i4 != i5) { block = 20; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 19:
                    try {
                        o4 = ((api.o7.JvmProtoBuf$d) self).n;
                        o6 = ((api.o7.JvmProtoBuf$c) o4).E();
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 20:
                    try {
                        o4 = api.o7.JvmProtoBuf$c.p;
                        o4 = ((api.s7.CodedInputStream) arg1).u(o4, arg2);
                        o4 = bridge.Runtime.cast(o4, api.o7.JvmProtoBuf$c.class);
                        ((api.o7.JvmProtoBuf$d) self).n = o4;
                        if (o6 == null) { block = 22; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 21:
                    try {
                        ((api.o7.JvmProtoBuf$c$b) o6).t(o4);
                        o4 = ((api.o7.JvmProtoBuf$c$b) o6).p();
                        ((api.o7.JvmProtoBuf$d) self).n = o4;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 22:
                    try {
                        i4 = ((api.o7.JvmProtoBuf$d) self).j;
                        i4 = i4 | i5;
                        ((api.o7.JvmProtoBuf$d) self).j = i4;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 23:
                    try {
                        i4 = ((api.o7.JvmProtoBuf$d) self).j;
                        i5 = 4;
                        i4 = i4 & i5;
                        if (i4 != i5) { block = 25; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 24:
                    try {
                        o4 = ((api.o7.JvmProtoBuf$d) self).m;
                        o6 = ((api.o7.JvmProtoBuf$c) o4).E();
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 25:
                    try {
                        o4 = api.o7.JvmProtoBuf$c.p;
                        o4 = ((api.s7.CodedInputStream) arg1).u(o4, arg2);
                        o4 = bridge.Runtime.cast(o4, api.o7.JvmProtoBuf$c.class);
                        ((api.o7.JvmProtoBuf$d) self).m = o4;
                        if (o6 == null) { block = 27; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 26:
                    try {
                        ((api.o7.JvmProtoBuf$c$b) o6).t(o4);
                        o4 = ((api.o7.JvmProtoBuf$c$b) o6).p();
                        ((api.o7.JvmProtoBuf$d) self).m = o4;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 27:
                    try {
                        i4 = ((api.o7.JvmProtoBuf$d) self).j;
                        i4 = i4 | i5;
                        ((api.o7.JvmProtoBuf$d) self).j = i4;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 28:
                    try {
                        i4 = ((api.o7.JvmProtoBuf$d) self).j;
                        i5 = 2;
                        i4 = i4 & i5;
                        if (i4 != i5) { block = 30; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 29:
                    try {
                        o4 = ((api.o7.JvmProtoBuf$d) self).l;
                        o6 = ((api.o7.JvmProtoBuf$c) o4).E();
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 30:
                    try {
                        o4 = api.o7.JvmProtoBuf$c.p;
                        o4 = ((api.s7.CodedInputStream) arg1).u(o4, arg2);
                        o4 = bridge.Runtime.cast(o4, api.o7.JvmProtoBuf$c.class);
                        ((api.o7.JvmProtoBuf$d) self).l = o4;
                        if (o6 == null) { block = 32; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 31:
                    try {
                        ((api.o7.JvmProtoBuf$c$b) o6).t(o4);
                        o4 = ((api.o7.JvmProtoBuf$c$b) o6).p();
                        ((api.o7.JvmProtoBuf$d) self).l = o4;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 32:
                    try {
                        i4 = ((api.o7.JvmProtoBuf$d) self).j;
                        i4 = i4 | i5;
                        ((api.o7.JvmProtoBuf$d) self).j = i4;
                        block = 1; continue;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 33:
                    try {
                        i4 = ((api.o7.JvmProtoBuf$d) self).j;
                        i4 = i4 & i1;
                        if (i4 != i1) { block = 35; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 34:
                    try {
                        o4 = ((api.o7.JvmProtoBuf$d) self).k;
                        o6 = ((api.o7.JvmProtoBuf$b) o4).E();
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 35:
                    try {
                        o4 = api.o7.JvmProtoBuf$b.p;
                        o4 = ((api.s7.CodedInputStream) arg1).u(o4, arg2);
                        o4 = bridge.Runtime.cast(o4, api.o7.JvmProtoBuf$b.class);
                        ((api.o7.JvmProtoBuf$d) self).k = o4;
                        if (o6 == null) { block = 37; continue; }
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 36:
                    try {
                        ((api.o7.JvmProtoBuf$b$b) o6).t(o4);
                        o4 = ((api.o7.JvmProtoBuf$b$b) o6).p();
                        ((api.o7.JvmProtoBuf$d) self).k = o4;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 37:
                    try {
                        i4 = ((api.o7.JvmProtoBuf$d) self).j;
                        i4 = i4 | i1;
                        ((api.o7.JvmProtoBuf$d) self).j = i4;
                    } catch (caught.s7.InvalidProtocolBufferException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 38:
                    block = 1; continue;
                case 39:
                    try {
                        arg2 = api.s7.InvalidProtocolBufferException.$allocate();
                        arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                        ((api.s7.InvalidProtocolBufferException) arg2).$init(arg1);
                        arg1 = ((api.s7.InvalidProtocolBufferException) arg2).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 40:
                    try {
                        arg1 = ((api.s7.InvalidProtocolBufferException) arg1).i(self);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 41:
                    try {
                        ((api.s7.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 42; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 43; continue;
                    }
                case 42:
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.o7.JvmProtoBuf$d) self).i = arg2;
                    block = 44; continue;
                case 43:
                    arg1 = caughtError;
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.o7.JvmProtoBuf$d) self).i = arg2;
                    throw (Throwable) arg1;
                case 44:
                    ((api.s7.GeneratedMessageLite) self).l();
                    throw (Throwable) arg1;
                case 45:
                    try {
                        ((api.s7.CodedOutputStream) o2).I();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 47; continue;
                    }
                case 46:
                    arg1 = ((api.s7.ByteString$b) o0).u();
                    ((api.o7.JvmProtoBuf$d) self).i = arg1;
                    block = 48; continue;
                case 47:
                    arg1 = caughtError;
                    arg2 = ((api.s7.ByteString$b) o0).u();
                    ((api.o7.JvmProtoBuf$d) self).i = arg2;
                    throw (Throwable) arg1;
                case 48:
                    ((api.s7.GeneratedMessageLite) self).l();
                    return;
            }
        }
    }

    /** <init>(Ls7/e;Ls7/g;Lo7/a$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.o7.JvmProtoBuf$d) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ls7/i$b;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.s7.GeneratedMessageLite) self).$init(arg1);
        i0 = -1;
        ((api.o7.JvmProtoBuf$d) self).p = i0;
        ((api.o7.JvmProtoBuf$d) self).q = i0;
        arg1 = ((api.s7.GeneratedMessageLite$b) arg1).k();
        ((api.o7.JvmProtoBuf$d) self).i = arg1;
        return;
    }

    /** <init>(Ls7/i$b;Lo7/a$a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.o7.JvmProtoBuf$d) self).$init(arg1);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$5(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.s7.GeneratedMessageLite) self).$init();
        arg1 = -1;
        ((api.o7.JvmProtoBuf$d) self).p = arg1;
        ((api.o7.JvmProtoBuf$d) self).q = arg1;
        oA1 = api.s7.ByteString.e;
        ((api.o7.JvmProtoBuf$d) self).i = oA1;
        return;
    }

    /** J()V */
    public static void J(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o7.JvmProtoBuf$b.v();
        ((api.o7.JvmProtoBuf$d) self).k = o0;
        o0 = api.o7.JvmProtoBuf$c.v();
        ((api.o7.JvmProtoBuf$d) self).l = o0;
        o0 = api.o7.JvmProtoBuf$c.v();
        ((api.o7.JvmProtoBuf$d) self).m = o0;
        o0 = api.o7.JvmProtoBuf$c.v();
        ((api.o7.JvmProtoBuf$d) self).n = o0;
        o0 = api.o7.JvmProtoBuf$c.v();
        ((api.o7.JvmProtoBuf$d) self).o = o0;
        return;
    }

    /** K()Lo7/a$d$b; */
    public static Object K() throws Throwable {
        Object o0 = null;
        o0 = api.o7.JvmProtoBuf$d$b.n();
        return o0;
    }

    /** L(Lo7/a$d;)Lo7/a$d$b; */
    public static Object L(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.o7.JvmProtoBuf$d.K();
        arg1 = ((api.o7.JvmProtoBuf$d$b) o0).v(arg1);
        return arg1;
    }

    /** r(Lo7/a$d;Lo7/a$b;)Lo7/a$b; */
    public static Object r(Object arg1, Object arg2) throws Throwable {
        ((api.o7.JvmProtoBuf$d) arg1).k = arg2;
        return arg2;
    }

    /** s(Lo7/a$d;Lo7/a$c;)Lo7/a$c; */
    public static Object s(Object arg1, Object arg2) throws Throwable {
        ((api.o7.JvmProtoBuf$d) arg1).l = arg2;
        return arg2;
    }

    /** t(Lo7/a$d;Lo7/a$c;)Lo7/a$c; */
    public static Object t(Object arg1, Object arg2) throws Throwable {
        ((api.o7.JvmProtoBuf$d) arg1).m = arg2;
        return arg2;
    }

    /** u(Lo7/a$d;Lo7/a$c;)Lo7/a$c; */
    public static Object u(Object arg1, Object arg2) throws Throwable {
        ((api.o7.JvmProtoBuf$d) arg1).n = arg2;
        return arg2;
    }

    /** v(Lo7/a$d;Lo7/a$c;)Lo7/a$c; */
    public static Object v(Object arg1, Object arg2) throws Throwable {
        ((api.o7.JvmProtoBuf$d) arg1).o = arg2;
        return arg2;
    }

    /** w(Lo7/a$d;I)I */
    public static int w(Object arg1, int arg2) throws Throwable {
        ((api.o7.JvmProtoBuf$d) arg1).j = arg2;
        return arg2;
    }

    /** x(Lo7/a$d;)Ls7/d; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.o7.JvmProtoBuf$d) arg1).i;
        return arg1;
    }

    /** y()Lo7/a$d; */
    public static Object y() throws Throwable {
        Object o0 = null;
        o0 = api.o7.JvmProtoBuf$d.r;
        return o0;
    }

    /** A()Lo7/a$b; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o7.JvmProtoBuf$d) self).k;
        return o0;
    }

    /** B()Lo7/a$c; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o7.JvmProtoBuf$d) self).m;
        return o0;
    }

    /** C()Lo7/a$c; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o7.JvmProtoBuf$d) self).n;
        return o0;
    }

    /** D()Lo7/a$c; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o7.JvmProtoBuf$d) self).l;
        return o0;
    }

    /** E()Z */
    public static int E(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o7.JvmProtoBuf$d) self).j;
                    i1 = 16;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** F()Z */
    public static int F(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o7.JvmProtoBuf$d) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** G()Z */
    public static int G(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o7.JvmProtoBuf$d) self).j;
                    i1 = 4;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** H()Z */
    public static int H(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o7.JvmProtoBuf$d) self).j;
                    i1 = 8;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** I()Z */
    public static int I(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o7.JvmProtoBuf$d) self).j;
                    i1 = 2;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** M()Lo7/a$d$b; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o7.JvmProtoBuf$d.K();
        return o0;
    }

    /** N()Lo7/a$d$b; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o7.JvmProtoBuf$d.L(self);
        return o0;
    }

    /** b()Ls7/q$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o7.JvmProtoBuf$d) self).N();
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o7.JvmProtoBuf$d) self).q;
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.o7.JvmProtoBuf$d) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.o7.JvmProtoBuf$d) self).k;
                    i0 = api.s7.CodedOutputStream.s(i1, o0);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    i1 = ((api.o7.JvmProtoBuf$d) self).j;
                    i2 = 2;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 7; continue; }
                case 6:
                    o1 = ((api.o7.JvmProtoBuf$d) self).l;
                    i1 = api.s7.CodedOutputStream.s(i2, o1);
                    i0 = i0 + i1;
                case 7:
                    i1 = ((api.o7.JvmProtoBuf$d) self).j;
                    i2 = 4;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 9; continue; }
                case 8:
                    i1 = 3;
                    o3 = ((api.o7.JvmProtoBuf$d) self).m;
                    i1 = api.s7.CodedOutputStream.s(i1, o3);
                    i0 = i0 + i1;
                case 9:
                    i1 = ((api.o7.JvmProtoBuf$d) self).j;
                    i3 = 8;
                    i1 = i1 & i3;
                    if (i1 != i3) { block = 11; continue; }
                case 10:
                    o1 = ((api.o7.JvmProtoBuf$d) self).n;
                    i1 = api.s7.CodedOutputStream.s(i2, o1);
                    i0 = i0 + i1;
                case 11:
                    i1 = ((api.o7.JvmProtoBuf$d) self).j;
                    i2 = 16;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 13; continue; }
                case 12:
                    i1 = 5;
                    o2 = ((api.o7.JvmProtoBuf$d) self).o;
                    i1 = api.s7.CodedOutputStream.s(i1, o2);
                    i0 = i0 + i1;
                case 13:
                    o1 = ((api.o7.JvmProtoBuf$d) self).i;
                    i1 = ((api.s7.ByteString) o1).size();
                    i0 = i0 + i1;
                    ((api.o7.JvmProtoBuf$d) self).q = i0;
                    return i0;
            }
        }
    }

    /** d()Ls7/q$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o7.JvmProtoBuf$d) self).M();
        return o0;
    }

    /** e()Ls7/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o7.JvmProtoBuf$d.s;
        return o0;
    }

    /** f(Ls7/f;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.o7.JvmProtoBuf$d) self).c();
                    i0 = ((api.o7.JvmProtoBuf$d) self).j;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.o7.JvmProtoBuf$d) self).k;
                    ((api.s7.CodedOutputStream) arg1).d0(i1, o0);
                case 2:
                    i0 = ((api.o7.JvmProtoBuf$d) self).j;
                    i1 = 2;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.o7.JvmProtoBuf$d) self).l;
                    ((api.s7.CodedOutputStream) arg1).d0(i1, o0);
                case 4:
                    i0 = ((api.o7.JvmProtoBuf$d) self).j;
                    i1 = 4;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    i0 = 3;
                    o2 = ((api.o7.JvmProtoBuf$d) self).m;
                    ((api.s7.CodedOutputStream) arg1).d0(i0, o2);
                case 6:
                    i0 = ((api.o7.JvmProtoBuf$d) self).j;
                    i2 = 8;
                    i0 = i0 & i2;
                    if (i0 != i2) { block = 8; continue; }
                case 7:
                    o0 = ((api.o7.JvmProtoBuf$d) self).n;
                    ((api.s7.CodedOutputStream) arg1).d0(i1, o0);
                case 8:
                    i0 = ((api.o7.JvmProtoBuf$d) self).j;
                    i1 = 16;
                    i0 = i0 & i1;
                    if (i0 != i1) { block = 10; continue; }
                case 9:
                    i0 = 5;
                    o1 = ((api.o7.JvmProtoBuf$d) self).o;
                    ((api.s7.CodedOutputStream) arg1).d0(i0, o1);
                case 10:
                    o0 = ((api.o7.JvmProtoBuf$d) self).i;
                    ((api.s7.CodedOutputStream) arg1).i0(o0);
                    return;
            }
        }
    }

    /** isInitialized()Z */
    public static int isInitialized(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o7.JvmProtoBuf$d) self).p;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    ((api.o7.JvmProtoBuf$d) self).p = i1;
                    return i1;
            }
        }
    }

    /** z()Lo7/a$c; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o7.JvmProtoBuf$d) self).o;
        return o0;
    }
}
