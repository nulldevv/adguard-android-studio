package lowered.com.fasterxml.jackson.core.util;

/** RequestPayload.java (com.fasterxml.jackson.core.util.RequestPayload) */
public final class RequestPayload {
    public static final long serialVersionUID = 1L;
    public String _charset;
    /** [B */
    public byte[] _payloadAsBytes;
    /** Ljava/lang/CharSequence; */
    public Object _payloadAsText;

    /** <init>(Ljava/lang/CharSequence;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.util.RequestPayload) self)._payloadAsText = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** <init>([BLjava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.util.RequestPayload) self)._payloadAsBytes = arg1;
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    iA1 = ((api.java.lang.String) arg2).isEmpty();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg2 = "UTF-8";
                case 4:
                    ((api.com.fasterxml.jackson.core.util.RequestPayload) self)._charset = arg2;
                    return;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** getRawPayload()Ljava/lang/Object; */
    public static Object getRawPayload(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.RequestPayload) self)._payloadAsBytes;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.util.RequestPayload) self)._payloadAsText;
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.RequestPayload) self)._payloadAsBytes;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        o1 = api.java.lang.String.$allocate();
                        o2 = ((api.com.fasterxml.jackson.core.util.RequestPayload) self)._charset;
                        ((api.java.lang.String) o1).$init$2(o0, o2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o1;
                case 3:
                    o0 = caughtError;
                    o1 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o1).$init$2(o0);
                    throw (Throwable) o1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.util.RequestPayload) self)._payloadAsText;
                    o0 = ((api.java.lang.CharSequence) o0).$toString();
                    return o0;
            }
        }
    }
}
