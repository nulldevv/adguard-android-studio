package m6;

/** Lazy.kt */
public final class F implements m6.g, java.io.Serializable {
    public B6.a e;
    public Object i;

    public F(B6.a initializer) {
        kotlin.jvm.internal.p.f((Object) initializer, "initializer");
        this.e = initializer;
        m6.A item = m6.A.a;
        this.i = item;
    }

    public Object getValue() {
        Object object = this.i;
        m6.A item = m6.A.a;
        if (object != item) {
            return this.i;
        }
        B6.a item2 = this.e;
        kotlin.jvm.internal.p.c((Object) item2);
        Object object2 = item2.invoke();
        this.i = object2;
        this.e = null;
        return this.i;
    }

    public boolean isInitialized() {
        Object object = this.i;
        m6.A item = m6.A.a;
        if (object == item) {
            return false;
        }
        return true;
    }

    public String toString() {
        boolean flag = this.isInitialized();
        if (!flag) {
            return "Lazy value not initialized yet.";
        }
        Object object = this.getValue();
        String text = String.valueOf(object);
        return text;
    }
}
