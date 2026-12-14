package androidx.core.content.pm;

/** ShortcutInfoCompatSaver.java */
public class ShortcutInfoCompatSaver$NoopImpl extends androidx.core.content.pm.ShortcutInfoCompatSaver {
    public ShortcutInfoCompatSaver$NoopImpl() {
        super();
    }

    public Object addShortcuts(java.util.List list) {
        Void item = this.addShortcutsTyped(list);
        return item;
    }

    public Void addShortcutsTyped(java.util.List list) {
        return null;
    }

    public Object removeAllShortcuts() {
        Void item = this.removeAllShortcutsTyped();
        return item;
    }

    public Void removeAllShortcutsTyped() {
        return null;
    }

    public Object removeShortcuts(java.util.List list) {
        Void item = this.removeShortcutsTyped(list);
        return item;
    }

    public Void removeShortcutsTyped(java.util.List list) {
        return null;
    }
}
