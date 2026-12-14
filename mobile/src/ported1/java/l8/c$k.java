package l8;

/** DescriptorRenderer.kt */
public final class c$k {
    public c$k() {}

    public c$k(kotlin.jvm.internal.h item) {
        this();
    }

    public final String a(J7.i classifier) {
        kotlin.jvm.internal.p.g((Object) classifier, "classifier");
        boolean flag = classifier instanceof J7.f0;
        if (!flag) {
            boolean flag2 = classifier instanceof J7.e;
            if (!flag2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unexpected classifier: ");
                stringBuilder.append((Object) classifier);
                String text = stringBuilder.toString();
                AssertionError assertionError = new AssertionError((Object) text);
                throw assertionError;
            }
            J7.e item = (J7.e) classifier;
            boolean flag3 = item.w();
            if (!flag3) {
                J7.f item2 = item.j();
                int[] array = l8.c$k$a.a;
                int value = ((Enum) item2).ordinal();
                int value2 = array[value];
                switch (value2) {
                    case 1:
                    {
                        return "class";
                    }
                    case 2:
                    {
                        return "interface";
                    }
                    case 3:
                    {
                        return "enum class";
                    }
                    case 4:
                    {
                        return "object";
                    }
                    case 5:
                    {
                        return "annotation class";
                    }
                    case 6:
                    {
                        return "enum entry";
                    }
                }
                e7.l item3 = new e7.l();
                throw item3;
            }
            return "companion object";
        }
        return "typealias";
    }

    public final l8.c b(kotlin.jvm.functions.Function1 changeOptions) {
        kotlin.jvm.internal.p.g((Object) changeOptions, "changeOptions");
        l8.g item = new l8.g();
        changeOptions.invoke((Object) item);
        item.m0();
        l8.d item2 = new l8.d(item);
        return item2;
    }
}
