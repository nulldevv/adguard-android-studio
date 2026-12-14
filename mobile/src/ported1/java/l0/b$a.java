package l0;

/** ZipperExtensions.kt */
public final class b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final kotlin.jvm.internal.G e;
    public final kotlin.jvm.functions.Function2 i;

    public b$a(kotlin.jvm.internal.G item, kotlin.jvm.functions.Function2 function2) {
        super(2);
        this.e = item;
        this.i = function2;
    }

    public final Boolean a(r4.i entryInfo, t7.a readBytes) {
        kotlin.jvm.internal.p.g((Object) entryInfo, "entryInfo");
        kotlin.jvm.internal.p.g((Object) readBytes, "readBytes");
        boolean flag = entryInfo.b();
        if (flag) {
            return Boolean.valueOf(true);
        }
        kotlin.jvm.internal.G item = this.e;
        kotlin.jvm.functions.Function2 function2 = this.i;
        String text = entryInfo.a();
        Object object = function2.invoke((Object) text, (Object) readBytes);
        item.e = object;
        kotlin.jvm.internal.G item2 = this.e;
        Object object2 = item2.e;
        if (object2 != null) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object, Object object2) {
        r4.i item = (r4.i) object;
        t7.a item2 = (t7.a) object2;
        Boolean item3 = this.a(item, item2);
        return item3;
    }
}
