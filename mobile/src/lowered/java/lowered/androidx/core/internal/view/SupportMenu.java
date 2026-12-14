package lowered.androidx.core.internal.view;

/** androidx.core.internal.view.SupportMenu */
public abstract class SupportMenu {
    public static final int CATEGORY_MASK = -65536;
    public static final int CATEGORY_SHIFT = 16;
    public static final int FLAG_KEEP_OPEN_ON_SUBMENU_OPENED = 4;
    public static final int SUPPORTED_MODIFIERS_MASK = 69647;
    public static final int USER_MASK = 65535;
    public static int USER_SHIFT;

    /** setGroupDividerEnabled(Z)V */
    public abstract void setGroupDividerEnabled(boolean arg1);
}
