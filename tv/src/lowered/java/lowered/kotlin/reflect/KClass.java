package lowered.kotlin.reflect;

/** KClass.kt (kotlin.reflect.KClass) */
public abstract class KClass {

    /** a()Ljava/util/Collection; */
    public abstract Object getMembers();

    /** b()Ljava/lang/String; */
    public abstract String getQualifiedName();

    /** c()Z */
    public abstract boolean isSealed();

    /** d()Ljava/util/Collection; */
    public abstract Object getNestedClasses();

    /** g()Ljava/util/Collection; */
    public abstract Object getConstructors();

    /** l()Ljava/util/List; */
    public abstract Object getSealedSubclasses();

    /** o()Ljava/lang/String; */
    public abstract String getSimpleName();

    /** p()Ljava/lang/Object; */
    public abstract Object getObjectInstance();

    /** r()Z */
    public abstract boolean isCompanion();
}
