package lowered.androidx.activity.contextaware;

/** androidx.activity.contextaware.ContextAware */
public abstract class ContextAware {

    /** addOnContextAvailableListener(Landroidx/activity/contextaware/OnContextAvailableListener;)V */
    public abstract void addOnContextAvailableListener(Object arg1);

    /** peekAvailableContext()Landroid/content/Context; */
    public abstract Object peekAvailableContext();

    /** removeOnContextAvailableListener(Landroidx/activity/contextaware/OnContextAvailableListener;)V */
    public abstract void removeOnContextAvailableListener(Object arg1);
}
