package androidx.core.content.pm;

/** ShortcutInfoCompatSaver.java */
public abstract class ShortcutInfoCompatSaver {
    public ShortcutInfoCompatSaver() {}

    public abstract Object addShortcuts(java.util.List list);

    public java.util.List getShortcuts() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        return arrayList;
    }

    public abstract Object removeAllShortcuts();

    public abstract Object removeShortcuts(java.util.List list);
}
