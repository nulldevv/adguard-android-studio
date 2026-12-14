package M;

/** ExportAssistantImpl.kt */
public final class d$b {
    public final l4.c a;
    public final l4.e b;
    public final X3.c c;

    public d$b(l4.c fsAdapter, l4.e rootDir, X3.c jsonSerializer) {
        kotlin.jvm.internal.p.g((Object) fsAdapter, "fsAdapter");
        kotlin.jvm.internal.p.g((Object) rootDir, "rootDir");
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        this.a = fsAdapter;
        this.b = rootDir;
        this.c = jsonSerializer;
    }

    public final void a(String fileName, X3.b item) {
        kotlin.jvm.internal.p.g((Object) fileName, "fileName");
        if (item != null) {
            X3.c item2 = this.c;
            String text = item2.c(item);
            if (text != null) {
                l4.e item3 = this.b;
                l4.e item4 = item3.b("json");
                l4.c item5 = this.a;
                item5.f(item4);
                B5.a item6 = B5.a.Json;
                String text2 = item6.getExtension();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(fileName);
                stringBuilder.append(".");
                stringBuilder.append(text2);
                String text3 = stringBuilder.toString();
                l4.e item7 = item4.b(text3);
                l4.c item8 = this.a;
                item8.j(item7, text);
                return;
            }
            l4.e item9 = this.b;
            l4.e item10 = item9.b("json");
            l4.c item11 = this.a;
            item11.f(item10);
            B5.a item12 = B5.a.Json;
            String text4 = item12.getExtension();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(fileName);
            stringBuilder2.append(".");
            stringBuilder2.append(text4);
            String text5 = stringBuilder2.toString();
            l4.e item13 = item10.b(text5);
            l4.c item14 = this.a;
            item14.j(item13, "");
            return;
        }
    }
}
