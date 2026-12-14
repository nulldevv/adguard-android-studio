package v2;

/** DefaultSuggestionFetcher.kt */
public final class h implements v2.z {
    public final Q3.a a;
    public final X3.c b;

    public h(Q3.a httpClient, X3.c jsonSerializer) {
        kotlin.jvm.internal.p.g((Object) httpClient, "httpClient");
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        this.a = httpClient;
        this.b = jsonSerializer;
    }

    public v2.B a(com.adguard.android.model.private_browser.SearchEngine searchEngine, String url) {
        kotlin.jvm.internal.p.g((Object) searchEngine, "searchEngine");
        kotlin.jvm.internal.p.g((Object) url, "url");
        Q3.a item = this.a;
        Q3.l item2 = Q3.a$a.f(item, url, (kotlin.jvm.functions.Function1) null, 2, (Object) null);
        int[] array = v2.h$a.a;
        int value = ((Enum) searchEngine).ordinal();
        int value2 = array[value];
        switch (value2) {
            case 1:
            {
                v2.a$a item3 = v2.a.i;
                X3.c item4 = this.b;
                Object object = Q3.m.a(item2, (X3.a) item3, item4);
                return (v2.B) object;
            }
            case 2:
            {
                v2.b$a item5 = v2.b.i;
                X3.c item6 = this.b;
                Object object2 = Q3.m.a(item2, (X3.a) item5, item6);
                v2.B item7 = (v2.B) object2;
                return item7;
            }
            case 3:
            {
                v2.j$a item8 = v2.j.i;
                X3.c item9 = this.b;
                Object object3 = Q3.m.a(item2, (X3.a) item8, item9);
                v2.B item10 = (v2.B) object3;
                return item10;
            }
            case 4:
            case 5:
            case 6:
            {
                v2.m$a item11 = v2.m.i;
                X3.c item12 = this.b;
                Object object4 = Q3.m.a(item2, (X3.a) item11, item12);
                v2.B item13 = (v2.B) object4;
                return item13;
            }
        }
        e7.l item14 = new e7.l();
        throw item14;
    }
}
