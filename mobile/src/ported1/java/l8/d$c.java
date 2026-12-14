package l8;

/** DescriptorRendererImpl.kt */
public final class d$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final l8.d e;

    public d$c(l8.d item) {
        super(1);
        this.e = item;
    }

    public final CharSequence a(A8.l0 it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it.b();
        if (!flag) {
            l8.d item = this.e;
            A8.G item2 = it.getType();
            kotlin.jvm.internal.p.f((Object) item2, "getType(...)");
            String text = item.w(item2);
            A8.x0 item3 = it.a();
            A8.x0 item4 = A8.x0.INVARIANT;
            if (item3 != item4) {
                StringBuilder stringBuilder = new StringBuilder();
                A8.x0 item5 = it.a();
                stringBuilder.append((Object) item5);
                stringBuilder.append((char) 32);
                stringBuilder.append(text);
                String text2 = stringBuilder.toString();
                return text2;
            }
            return text;
        }
        return "*";
    }

    public Object invoke(Object object) {
        A8.l0 item = (A8.l0) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
