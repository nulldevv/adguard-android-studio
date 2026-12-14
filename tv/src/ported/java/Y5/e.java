package Y5;

/** RunnableDisposable.java */
public final class e extends Y5.d {
    public e(Runnable runnable) {
        super((Object) runnable);
    }

    public void b(Object object) {
        Runnable runnable = (Runnable) object;
        this.c(runnable);
    }

    public void c(Runnable runnable) {
        runnable.run();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RunnableDisposable(disposed=");
        boolean flag = this.a();
        stringBuilder.append(flag);
        stringBuilder.append(", ");
        Object object = this.get();
        stringBuilder.append(object);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
