package M7;

/** TypeSystemContext.kt */
public final class a extends java.util.ArrayList implements M7.k {
    public a(int value) {
        super(value);
    }

    public boolean a(M7.l item) {
        return super.contains((Object) item);
    }

    public int b() {
        return super.size();
    }

    public int c(M7.l item) {
        return super.indexOf((Object) item);
    }

    public final boolean contains(Object object) {
        boolean flag = object instanceof M7.l;
        if (flag) {
            M7.l item = (M7.l) object;
            return this.a(item);
        }
        return false;
    }

    public int d(M7.l item) {
        return super.lastIndexOf((Object) item);
    }

    public boolean e(M7.l item) {
        return super.remove((Object) item);
    }

    public final int indexOf(Object object) {
        boolean flag = object instanceof M7.l;
        if (flag) {
            M7.l item = (M7.l) object;
            return this.c(item);
        }
        return -1;
    }

    public final int lastIndexOf(Object object) {
        boolean flag = object instanceof M7.l;
        if (flag) {
            M7.l item = (M7.l) object;
            return this.d(item);
        }
        return -1;
    }

    public final boolean remove(Object object) {
        boolean flag = object instanceof M7.l;
        if (flag) {
            M7.l item = (M7.l) object;
            return this.e(item);
        }
        return false;
    }

    public final int size() {
        return this.b();
    }
}
