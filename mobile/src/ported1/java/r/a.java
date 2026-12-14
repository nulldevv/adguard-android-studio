package r;

/** BrowsersManager.kt */
public final class a {
    public final java.util.List a;

    public a() {
        x5.b item = x5.b.a;
        java.util.List list = item.e("/preset/browsers.txt", true);
        if (list == null) {
            this.a = null;
            return;
        }
        java.util.List list2 = f7.q.Q0((Iterable) list);
        this.a = list2;
    }

    public final boolean a(String text) {
        if (text == null) {
            return false;
        }
        java.util.List list = this.a;
        if (list == null) {
            return false;
        }
        int value = f7.q.l(list, (Comparable) text, 0, 0, 6, (Object) null);
        if (value < 0) {
            return false;
        }
        return true;
    }
}
