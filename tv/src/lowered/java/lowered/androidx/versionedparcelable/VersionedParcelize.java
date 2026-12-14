package lowered.androidx.versionedparcelable;

/** androidx.versionedparcelable.VersionedParcelize */
public abstract class VersionedParcelize {

    /** allowSerialization()Z */
    public abstract boolean allowSerialization();

    /** deprecatedIds()[I */
    public abstract int[] deprecatedIds();

    /** factory()Ljava/lang/Class; */
    public abstract Object factory();

    /** ignoreParcelables()Z */
    public abstract boolean ignoreParcelables();

    /** isCustom()Z */
    public abstract boolean isCustom();

    /** jetifyAs()Ljava/lang/String; */
    public abstract String jetifyAs();
}
