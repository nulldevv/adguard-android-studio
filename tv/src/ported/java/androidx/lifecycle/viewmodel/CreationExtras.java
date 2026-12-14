package androidx.lifecycle.viewmodel;

/** CreationExtras.kt */
public abstract class CreationExtras {
    private final java.util.Map map;

    public CreationExtras() {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        this.map = linkedHashMap;
    }

    public abstract Object get(androidx.lifecycle.viewmodel.CreationExtras$Key key);

    public final java.util.Map getMap$lifecycle_viewmodel_release() {
        return this.map;
    }
}
