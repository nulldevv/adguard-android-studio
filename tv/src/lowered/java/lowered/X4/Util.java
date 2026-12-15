package lowered.X4;

/** Util.java (X4.A) */
public final class Util {
    /** Ljava/nio/charset/Charset; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.X4.Util.a = o0;
        return;
    }

    /** a(Lk5/I$c;)Lk5/J$c; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        o0 = api.k5.KeysetInfo$c.b0();
        o1 = ((api.k5.Keyset$c) arg1).a0();
        o1 = ((api.k5.KeyData) o1).b0();
        o0 = ((api.k5.KeysetInfo$c$a) o0).B(o1);
        o1 = ((api.k5.Keyset$c) arg1).d0();
        o0 = ((api.k5.KeysetInfo$c$a) o0).A(o1);
        o1 = ((api.k5.Keyset$c) arg1).c0();
        o0 = ((api.k5.KeysetInfo$c$a) o0).z(o1);
        iA0 = ((api.k5.Keyset$c) arg1).b0();
        arg1 = ((api.k5.KeysetInfo$c$a) o0).y(iA0);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) arg1).n();
        arg1 = bridge.Runtime.cast(arg1, api.k5.KeysetInfo$c.class);
        return arg1;
    }

    /** b(Lk5/I;)Lk5/J; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k5.KeysetInfo.b0();
                    i1 = ((api.k5.Keyset) arg1).d0();
                    o0 = ((api.k5.KeysetInfo$b) o0).z(i1);
                    arg1 = ((api.k5.Keyset) arg1).c0();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.k5.Keyset$c.class);
                    o1 = api.X4.Util.a(o1);
                    ((api.k5.KeysetInfo$b) o0).y(o1);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$a) o0).n();
                    arg1 = bridge.Runtime.cast(arg1, api.k5.KeysetInfo.class);
                    return arg1;
            }
        }
    }

    /** c(Lk5/I$c;)V */
    public static void c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k5.Keyset$c) arg1).e0();
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.k5.Keyset$c) arg1).c0();
                    o1 = api.k5.OutputPrefixType.UNKNOWN_PREFIX;
                    if (o0 == o1) { block = 5; continue; }
                case 2:
                    o0 = ((api.k5.Keyset$c) arg1).d0();
                    o1 = api.k5.KeyStatusType.UNKNOWN_STATUS;
                    if (o0 == o1) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    iA0 = ((api.k5.Keyset$c) arg1).b0();
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o1 = "key %d has unknown status";
                    arg1 = api.java.lang.String.format(o1, arg1);
                    ((api.java.security.GeneralSecurityException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 5:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    iA0 = ((api.k5.Keyset$c) arg1).b0();
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o1 = "key %d has unknown prefix";
                    arg1 = api.java.lang.String.format(o1, arg1);
                    ((api.java.security.GeneralSecurityException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 6:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    iA0 = ((api.k5.Keyset$c) arg1).b0();
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o1 = "key %d has no key data";
                    arg1 = api.java.lang.String.format(o1, arg1);
                    ((api.java.security.GeneralSecurityException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** d(Lk5/I;)V */
    public static void d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k5.Keyset) arg1).d0();
                    arg1 = ((api.k5.Keyset) arg1).c0();
                    arg1 = ((api.java.util.List) arg1).iterator();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i3 = i1;
                    i4 = i3;
                    i5 = i2;
                case 1:
                    i6 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i6 == 0) { block = 11; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) arg1).next();
                    o6 = bridge.Runtime.cast(o6, api.k5.Keyset$c.class);
                    o7 = ((api.k5.Keyset$c) o6).d0();
                    o8 = api.k5.KeyStatusType.ENABLED;
                    if (o7 == o8) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    api.X4.Util.c(o6);
                    i7 = ((api.k5.Keyset$c) o6).b0();
                    if (i7 != i0) { block = 8; continue; }
                case 5:
                    if (i4 != 0) { block = 7; continue; }
                case 6:
                    i4 = i2;
                    block = 8; continue;
                case 7:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "keyset contains multiple primary keys";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 8:
                    o6 = ((api.k5.Keyset$c) o6).a0();
                    o6 = ((api.k5.KeyData) o6).a0();
                    o7 = api.k5.KeyData$c.ASYMMETRIC_PUBLIC;
                    if (o6 == o7) { block = 10; continue; }
                case 9:
                    i5 = i1;
                case 10:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 11:
                    if (i3 == 0) { block = 17; continue; }
                case 12:
                    if (i4 != 0) { block = 16; continue; }
                case 13:
                    if (i5 == 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "keyset doesn\'t contain a valid primary key";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 16:
                    return;
                case 17:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "keyset must contain at least one ENABLED key";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
