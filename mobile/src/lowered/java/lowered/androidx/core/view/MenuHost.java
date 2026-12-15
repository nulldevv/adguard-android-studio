package lowered.androidx.core.view;

/** MenuHost.java (androidx.core.view.MenuHost) */
public abstract class MenuHost {

    /** addMenuProvider(Landroidx/core/view/MenuProvider;)V */
    public abstract void addMenuProvider(Object arg1);

    /** addMenuProvider(Landroidx/core/view/MenuProvider;Landroidx/lifecycle/LifecycleOwner;)V */
    public abstract void addMenuProvider$(Object arg1, Object arg2);

    /** addMenuProvider(Landroidx/core/view/MenuProvider;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$State;)V */
    public abstract void addMenuProvider$$(Object arg1, Object arg2, Object arg3);

    /** invalidateMenu()V */
    public abstract void invalidateMenu();

    /** removeMenuProvider(Landroidx/core/view/MenuProvider;)V */
    public abstract void removeMenuProvider(Object arg1);
}
