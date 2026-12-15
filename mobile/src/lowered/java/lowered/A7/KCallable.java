package lowered.A7;

/** KCallable.kt (A7.c) */
public abstract class KCallable {

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object call(Object[] args);

    /** callBy(Ljava/util/Map;)Ljava/lang/Object; */
    public abstract Object callBy(Object args);

    /** getName()Ljava/lang/String; */
    public abstract String getName();

    /** getParameters()Ljava/util/List; */
    public abstract Object getParameters();

    /** getReturnType()LA7/n; */
    public abstract Object getReturnType();

    /** getTypeParameters()Ljava/util/List; */
    public abstract Object getTypeParameters();

    /** getVisibility()LA7/r; */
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
