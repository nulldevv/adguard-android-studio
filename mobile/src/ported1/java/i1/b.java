package i1;

/** IPv6RoutingDisableSupporter.kt */
public final class b {
    public final i1.i a;
    public final C3.n b;
    public final kotlin.jvm.functions.Function1 c;

    public b(i1.i kit, C3.n log, kotlin.jvm.functions.Function1 runCommand) {
        kotlin.jvm.internal.p.g((Object) kit, "kit");
        kotlin.jvm.internal.p.g((Object) log, "log");
        kotlin.jvm.internal.p.g((Object) runCommand, "runCommand");
        this.a = kit;
        this.b = log;
        this.c = runCommand;
    }

    public final boolean a() {
        C3.n item = this.b;
        item.info("Request \'disable IPv6 routing\' received");
        i1.i item2 = this.a;
        j3.a item3 = item2.d();
        Object object = item3.b();
        String text = (String) object;
        if (text != null) {
            kotlin.jvm.functions.Function1 function1 = this.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(text);
            stringBuilder.append(" -N ADGUARD_OUTPUT");
            String text2 = stringBuilder.toString();
            function1.invoke((Object) text2);
            kotlin.jvm.functions.Function1 function12 = this.c;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(text);
            stringBuilder2.append(" -I OUTPUT -j ADGUARD_OUTPUT");
            String text3 = stringBuilder2.toString();
            function12.invoke((Object) text3);
            kotlin.jvm.functions.Function1 function13 = this.c;
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(text);
            stringBuilder3.append(" -A ADGUARD_OUTPUT -j REJECT");
            String text4 = stringBuilder3.toString();
            function13.invoke((Object) text4);
            return true;
        }
        C3.n item4 = this.b;
        item4.error("The \'ip6tables\' file is not found, can\'t disable the IPv6 routing");
        return false;
    }
}
