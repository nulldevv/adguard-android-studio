package lowered.p2;

/** Threading.kt (p2.M) */
public abstract class Threading {

    /** a()Lp2/K; */
    public abstract Object getMain();

    /** b(Ljava/lang/String;)Lp2/K; */
    public abstract Object b(String name);

    /** c(Ljava/lang/String;I)Lp2/O; */
    public abstract Object c(String name, int threads);

    /** getBackground()Lp2/O; */
    public abstract Object getBackground();
}
