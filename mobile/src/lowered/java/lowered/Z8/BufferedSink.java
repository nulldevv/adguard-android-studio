package lowered.Z8;

/** BufferedSink.kt (Z8.c) */
public abstract class BufferedSink {

    /** A0(LZ8/s;)J */
    public abstract long A0(Object source);

    /** C(J)LZ8/c; */
    public abstract Object C(long arg1);

    /** H(I)LZ8/c; */
    public abstract Object H(int arg1);

    /** J(I)LZ8/c; */
    public abstract Object J(int arg1);

    /** K0(LZ8/e;)LZ8/c; */
    public abstract Object K0(Object byteString);

    /** b0(Ljava/lang/String;)LZ8/c; */
    public abstract Object b0(String string);

    /** i0(Ljava/lang/String;II)LZ8/c; */
    public abstract Object i0(String string, int beginIndex, int endIndex);

    /** w()LZ8/c; */
    public abstract Object w();
}
