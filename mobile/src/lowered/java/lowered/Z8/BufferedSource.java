package lowered.Z8;

/** BufferedSource.kt (Z8.d) */
public abstract class BufferedSource {

    /** D0()J */
    public abstract long D0();

    /** G()LZ8/b; */
    public abstract Object getBuffer();

    /** G0(LZ8/e;)J */
    public abstract long G0(Object bytes);

    /** I()Z */
    public abstract boolean I();

    /** L0(J)V */
    public abstract void L0(long byteCount);

    /** W(LZ8/e;)J */
    public abstract long W(Object targetBytes);

    /** l(J)Z */
    public abstract boolean l(long byteCount);

    /** o()Ljava/io/InputStream; */
    public abstract Object o();

    /** peek()LZ8/d; */
    public abstract Object peek();

    /** r(J)Ljava/lang/String; */
    public abstract String r(long byteCount);

    /** r0()I */
    public abstract int r0();

    /** readByte()B */
    public abstract byte readByte();

    /** skip(J)V */
    public abstract void skip(long byteCount);

    /** t()LZ8/b; */
    public abstract Object t();

    /** u(J)LZ8/e; */
    public abstract Object u(long byteCount);

    /** y(LZ8/j;)I */
    public abstract int y(Object options);
}
