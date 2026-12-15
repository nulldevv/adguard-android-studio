package lowered.m3;

/** Threading.kt (m3.N) */
public abstract class Threading {

    /** a()Lm3/L; */
    public abstract Object getMain();

    /** b(Ljava/lang/String;)Lm3/L; */
    public abstract Object b(String name);

    /** c(Ljava/lang/String;I)Lm3/P; */
    public abstract Object c(String name, int threads);

    /** getBackground()Lm3/P; */
    public abstract Object getBackground();
}
