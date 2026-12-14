package m0;

/** ImpExSettingsByLinkManagerImpl.kt */
public final class c$c$a extends kotlin.jvm.internal.r implements t7.a {
    public final kotlin.jvm.functions.Function1 e;
    public final String i;

    public c$c$a(kotlin.jvm.functions.Function1 function1, String text) {
        super(0);
        this.e = function1;
        this.i = text;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        kotlin.jvm.functions.Function1 function1 = this.e;
        String text = this.i;
        function1.invoke((Object) text);
    }
}
