package t7;

/** DescriptorRenderer.kt */
public final class c$k {
    public c$k() {}

    public c$k(kotlin.jvm.internal.h item) {
        this();
    }

    public final String a(R6.i classifier) {
        kotlin.jvm.internal.p.f((Object) classifier, "classifier");
        boolean flag = classifier instanceof R6.f0;
        if (!flag) {
            boolean flag2 = classifier instanceof R6.e;
            if (!flag2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unexpected classifier: ");
                stringBuilder.append((Object) classifier);
                String text = stringBuilder.toString();
                AssertionError assertionError = new AssertionError((Object) text);
                throw assertionError;
            }
            R6.e item = (R6.e) classifier;
            boolean flag3 = item.v();
            if (!flag3) {
                R6.f item2 = item.j();
                int[] array = t7.c$k$a.a;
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
                m6.l item3 = new m6.l();
                throw item3;
            }
            return "companion object";
        }
        return "typealias";
    }

    public final t7.c b(kotlin.jvm.functions.Function1 changeOptions) {
        kotlin.jvm.internal.p.f((Object) changeOptions, "changeOptions");
        t7.g item = new t7.g();
        changeOptions.invoke((Object) item);
        item.m0();
        t7.d item2 = new t7.d(item);
        return item2;
    }
}
