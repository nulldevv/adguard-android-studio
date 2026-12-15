package lowered.h8;

/** BufferedSource.kt (h8.d) */
public abstract class BufferedSource {

    /** E0(J)V */
    public abstract void E0(long byteCount);

    /** F()Lh8/b; */
    public abstract Object getBuffer();

    /** G()Z */
    public abstract boolean G();

    /** H(Lh8/e;)J */
    public abstract long H(Object targetBytes);

    /** I0()Ljava/io/InputStream; */
    public abstract Object I0();

    /** k(J)Z */
    public abstract boolean k(long byteCount);

    /** n(Lh8/e;)J */
    public abstract long n(Object bytes);

    /** p(J)Ljava/lang/String; */
    public abstract String p(long byteCount);

    /** peek()Lh8/d; */
    public abstract Object peek();

    /** q0()I */
    public abstract int q0();

    /** r()Lh8/b; */
    public abstract Object r();

    /** readByte()B */
    public abstract byte readByte();

    /** s(J)Lh8/e; */
    public abstract Object s(long byteCount);

    /** skip(J)V */
    public abstract void skip(long byteCount);

    /** x(Lh8/j;)I */
    public abstract int x(Object options);

    /** z0()J */
    public abstract long z0();
}
