package lowered.com.fasterxml.jackson.core.sym;

/** com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket */
public final class CharsToNameCanonicalizer$Bucket {
    public int length;
    /** Lcom/fasterxml/jackson/core/sym/CharsToNameCanonicalizer$Bucket; */
    public Object next;
    public String symbol;

    /** <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/sym/CharsToNameCanonicalizer$Bucket;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) self).symbol = arg1;
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) self).next = arg2;
                    iA1 = 1;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA2 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) arg2).length;
                    iA1 = iA1 + iA2;
                case 3:
                    ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) self).length = iA1;
                    return;
            }
        }
    }

    /** has([CII)Ljava/lang/String; */
    public static Object has(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) self).symbol;
                    i0 = ((api.java.lang.String) o0).length();
                    i1 = 0;
                    o1 = null;
                    if (i0 == arg3) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) self).symbol;
                    i2 = ((api.java.lang.String) o2).charAt(i0);
                    i3 = arg2 + i0;
                    i3 = ((char[]) arg1)[i3];
                    if (i2 == i3) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    i0 = i0 + 1;
                    if (i0 < arg3) { block = 3; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket) self).symbol;
                    return arg1;
            }
        }
    }
}
