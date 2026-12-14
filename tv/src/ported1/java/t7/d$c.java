package t7;

/** DescriptorRendererImpl.kt */
public final class d$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t7.d e;

    public d$c(t7.d item) {
        super(1);
        this.e = item;
    }

    public final CharSequence a(I7.l0 it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        boolean flag = it.b();
        if (!flag) {
            t7.d item = this.e;
            I7.G item2 = it.getType();
            kotlin.jvm.internal.p.e((Object) item2, "getType(...)");
            String text = item.w(item2);
            I7.x0 item3 = it.a();
            I7.x0 item4 = I7.x0.INVARIANT;
            if (item3 != item4) {
                StringBuilder stringBuilder = new StringBuilder();
                I7.x0 item5 = it.a();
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
        I7.l0 item = (I7.l0) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
