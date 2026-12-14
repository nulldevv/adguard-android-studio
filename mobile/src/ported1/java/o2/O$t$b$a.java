package o2;

/** LowLevelSettingActions.kt */
public final class O$t$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;
    public final o2.O$b i;

    public O$t$b$a(int value, o2.O$b item) {
        super(1);
        this.e = value;
        this.i = item;
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        int value = this.e;
        String text = context.getString(value);
        o2.O$b item = this.i;
        Integer integer = item.a();
        if (integer == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(text);
            stringBuilder.append("");
            String text2 = stringBuilder.toString();
            return text2;
        }
        int value2 = ((Number) integer).intValue();
        String text3 = context.getString(value2);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("\n");
        stringBuilder2.append(text3);
        String text4 = stringBuilder2.toString();
        if (text4 != null) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(text);
            stringBuilder3.append(text4);
            String text5 = stringBuilder3.toString();
            return text5;
        }
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(text);
        stringBuilder4.append("");
        String text6 = stringBuilder4.toString();
        return text6;
    }

    public Object invoke(Object object) {
        android.content.Context context = (android.content.Context) object;
        CharSequence charSequence = this.a(context);
        return charSequence;
    }
}
