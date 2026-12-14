package lowered.androidx.annotation;

/** androidx.annotation.RequiresPermission */
public abstract class RequiresPermission {

    /** allOf()[Ljava/lang/String; */
    public abstract String[] allOf();

    /** anyOf()[Ljava/lang/String; */
    public abstract String[] anyOf();

    /** conditional()Z */
    public abstract boolean conditional();

    /** value()Ljava/lang/String; */
    public abstract String value();
}
