package G7;

/** KotlinBuiltIns.java */
public class h$d implements t7.a {
    public final M7.x e;
    public final G7.h i;

    public h$d(G7.h item, M7.x item2) {
        this.i = item;
        this.e = item2;
    }

    public Void a() {
        G7.h item = this.i;
        M7.x item2 = G7.h.c(item);
        if (item2 != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Built-ins module is already set: ");
            G7.h item3 = this.i;
            M7.x item4 = G7.h.c(item3);
            stringBuilder.append((Object) item4);
            stringBuilder.append(" (attempting to reset to ");
            M7.x item5 = this.e;
            stringBuilder.append((Object) item5);
            stringBuilder.append(")");
            String text = stringBuilder.toString();
            AssertionError assertionError = new AssertionError((Object) text);
            throw assertionError;
        }
        G7.h item6 = this.i;
        M7.x item7 = this.e;
        G7.h.d(item6, item7);
        return null;
    }

    public Object invoke() {
        Void item = this.a();
        return item;
    }
}
