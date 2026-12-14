package e7;

/** Lazy.kt */
public final class F implements e7.g, java.io.Serializable {
    public t7.a e;
    public Object i;

    public F(t7.a initializer) {
        kotlin.jvm.internal.p.g((Object) initializer, "initializer");
        this.e = initializer;
        e7.A item = e7.A.a;
        this.i = item;
    }

    public Object getValue() {
        Object object = this.i;
        e7.A item = e7.A.a;
        if (object != item) {
            return this.i;
        }
        t7.a item2 = this.e;
        kotlin.jvm.internal.p.d((Object) item2);
        Object object2 = item2.invoke();
        this.i = object2;
        this.e = null;
        return this.i;
    }

    public boolean isInitialized() {
        Object object = this.i;
        e7.A item = e7.A.a;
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
