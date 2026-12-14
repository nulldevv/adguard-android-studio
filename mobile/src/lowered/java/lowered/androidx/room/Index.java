package lowered.androidx.room;

/** androidx.room.Index */
public abstract class Index {

    /** name()Ljava/lang/String; */
    public abstract String name();

    /** orders()[Landroidx/room/Index$Order; */
    public abstract Object[] orders();

    /** unique()Z */
    public abstract boolean unique();

    /** value()[Ljava/lang/String; */
    public abstract String[] value();
}
