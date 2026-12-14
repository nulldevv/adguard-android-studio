package lowered.androidx.annotation;

/** androidx.annotation.InspectableProperty */
public abstract class InspectableProperty {

    /** attributeId()I */
    public abstract int attributeId();

    /** enumMapping()[Landroidx/annotation/InspectableProperty$EnumEntry; */
    public abstract Object[] enumMapping();

    /** flagMapping()[Landroidx/annotation/InspectableProperty$FlagEntry; */
    public abstract Object[] flagMapping();

    /** hasAttributeId()Z */
    public abstract boolean hasAttributeId();

    /** name()Ljava/lang/String; */
    public abstract String name();

    /** valueType()Landroidx/annotation/InspectableProperty$ValueType; */
    public abstract Object valueType();
}
