package com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text;

public enum TextBlockGravity implements x5.e {
    Top(0),
    Center(1),
    TopOrSingleTitleCenter(2),
    Bottom(3);

    private final int code;

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final Companion Companion = new Companion(null);

    // Preserve the compiled Kotlin companion contract for callers in the runtime.
    public static final class Companion extends x5.e$a {
        public static final class a extends kotlin.jvm.internal.n implements t7.a {
            public static final a e = new a();

            public a() {
                super(0, TextBlockGravity.class, "values", "values()[Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/TextBlockGravity;", 0);
            }

            public final TextBlockGravity[] b() { return TextBlockGravity.values(); }

            @Override
            public Object invoke() { return b(); }
        }

        public Companion(kotlin.jvm.internal.h marker) { this(); }
        private Companion() { super(a.e); }
    }

    TextBlockGravity(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return $ENTRIES;
    }

    @Override
    public int getCode() {
        return this.code;
    }
}
