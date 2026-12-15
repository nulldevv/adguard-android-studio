package lowered.androidx.emoji2.text.flatbuffer;

/** Utf8Safe.java (androidx.emoji2.text.flatbuffer.Utf8Safe$UnpairedSurrogateException) */
public final class Utf8Safe$UnpairedSurrogateException {

    /** <init>(II)V */
    public static void initialize(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Unpaired surrogate at index ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        oA1 = " of ";
        ((api.java.lang.StringBuilder) o0).append(oA1);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        oA1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.lang.IllegalArgumentException) self).$init(oA1);
        return;
    }
}
