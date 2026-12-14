package Z3;

/** StoryPlaybackState.kt */
public final class k$b implements Z3.k {
    public static final Z3.k$b a;

    static {
        Z3.k$b item = new Z3.k$b();
        a = item;
    }

    public k$b() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof Z3.k$b;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x25cf7fb1;
    }

    public String toString() {
        return "Idle";
    }
}
