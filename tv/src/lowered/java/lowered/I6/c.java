package lowered.I6;

/** I6.c */
public abstract class c {

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object call(Object[] arg1);

    /** callBy(Ljava/util/Map;)Ljava/lang/Object; */
    public abstract Object callBy(Object arg1);

    /** getName()Ljava/lang/String; */
    public abstract String getName();

    /** getParameters()Ljava/util/List; */
    public abstract Object getParameters();

    /** getReturnType()LI6/n; */
    public abstract Object getReturnType();

    /** getTypeParameters()Ljava/util/List; */
    public abstract Object getTypeParameters();

    /** getVisibility()LI6/r; */
    public abstract Object getVisibility();

    /** isAbstract()Z */
    public abstract boolean isAbstract();

    /** isFinal()Z */
    public abstract boolean isFinal();

    /** isOpen()Z */
    public abstract boolean isOpen();

    /** isSuspend()Z */
    public abstract boolean isSuspend();
}
