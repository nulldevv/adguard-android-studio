package i2;

/** FirewallIconsState.kt */
public final class j$a {
    public j$a() {}

    public j$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final i2.j a(boolean flag, boolean flag2) {
        if (!flag) {
            if (!flag2) {
                return i2.j.OffNeutral;
            }
            i2.j item = i2.j.OnNeutral;
            return item;
        }
        if (!flag2) {
            i2.j item2 = i2.j.Off;
            return item2;
        }
        i2.j item3 = i2.j.On;
        return item3;
    }
}
