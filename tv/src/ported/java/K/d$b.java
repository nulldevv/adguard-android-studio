package K;

/** ExportAssistantImpl.kt */
public final class d$b {
    public final o3.a a;
    public final o3.c b;
    public final a3.c c;

    public d$b(o3.a fsAdapter, o3.c rootDir, a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) fsAdapter, "fsAdapter");
        kotlin.jvm.internal.p.f((Object) rootDir, "rootDir");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.a = fsAdapter;
        this.b = rootDir;
        this.c = jsonSerializer;
    }

    public final void a(String fileName, a3.b item) {
        kotlin.jvm.internal.p.f((Object) fileName, "fileName");
        if (item != null) {
            a3.c item2 = this.c;
            String text = item2.c(item);
            if (text != null) {
                o3.c item3 = this.b;
                o3.c item4 = item3.b("json");
                o3.a item5 = this.a;
                item5.n(item4);
                x4.a item6 = x4.a.Json;
                String text2 = item6.getExtension();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(fileName);
                stringBuilder.append(".");
                stringBuilder.append(text2);
                String text3 = stringBuilder.toString();
                o3.c item7 = item4.b(text3);
                o3.a item8 = this.a;
                item8.l(item7, text);
                return;
            }
            o3.c item9 = this.b;
            o3.c item10 = item9.b("json");
            o3.a item11 = this.a;
            item11.n(item10);
            x4.a item12 = x4.a.Json;
            String text4 = item12.getExtension();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(fileName);
            stringBuilder2.append(".");
            stringBuilder2.append(text4);
            String text5 = stringBuilder2.toString();
            o3.c item13 = item10.b(text5);
            o3.a item14 = this.a;
            item14.l(item13, "");
            return;
        }
    }
}
