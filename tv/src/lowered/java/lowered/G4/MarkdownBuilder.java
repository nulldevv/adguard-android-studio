package lowered.G4;

/** MarkdownBuilder.kt (G4.a) */
public final class MarkdownBuilder {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = "";
        ((api.G4.MarkdownBuilder) self).$init(o0);
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object initialString) throws Throwable {
        Object o0 = null;
        o0 = "initialString";
        api.kotlin.jvm.internal.Intrinsics.f(initialString, o0);
        ((api.G4.StringBuilderBase) self).$init(initialString);
        return;
    }

    /** e(Ljava/lang/String;)LG4/a; */
    public static Object e(Object self, Object text) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "text";
        api.kotlin.jvm.internal.Intrinsics.f(text, o0);
        ((api.G4.StringBuilderBase) self).b();
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "# ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(text);
        text = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.G4.StringBuilderBase) self).a(text);
        ((api.G4.StringBuilderBase) self).b();
        return self;
    }

    /** f(Ljava/util/List;)LG4/a; */
    public static Object f(Object self, Object textList) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "textList";
                    api.kotlin.jvm.internal.Intrinsics.f(textList, o0);
                    textList = ((api.java.lang.Iterable) textList).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) textList).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) textList).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "* ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.G4.StringBuilderBase) self).a(o0);
                    ((api.G4.StringBuilderBase) self).b();
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }

    /** g(Ljava/lang/String;)LG4/a; */
    public static Object g(Object self, Object text) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "text";
        api.kotlin.jvm.internal.Intrinsics.f(text, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "* ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(text);
        text = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.G4.StringBuilderBase) self).a(text);
        ((api.G4.StringBuilderBase) self).b();
        return self;
    }
}
