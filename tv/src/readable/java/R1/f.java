package R1;

import kotlin.jvm.internal.h;

/** SymbioticConfiguration.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00060\u0001j\u0002`\u0002B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00038\u0006\u00a2\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\t\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00038\u0006\u00a2\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\r\u0010\f\u00a8\u0006\u000e"},
    d2 = {"LR1/f;", "LQ3/f;", "Lcom/adguard/android/ui/symbiote/DefaultConfiguration;", "", "useThemeSymbiote", "useLocaleSymbiote", "useNotificationSupportSymbiote", "<init>", "(ZZZ)V", "a", "Z", "c", "()Z", "b", "base_tvRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class f implements Q3.f {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public f() {
        this(false, false, false, 7, null);
    }

    public f(boolean useThemeSymbiote, boolean useLocaleSymbiote, boolean useNotificationSupportSymbiote) {
        this.a = useThemeSymbiote;
        this.b = useLocaleSymbiote;
        this.c = useNotificationSupportSymbiote;
    }

    public f(boolean flag, boolean flag2, boolean flag3, int number, h value) {
        this(((number & 1) != 0 ? true : flag), ((number & 2) != 0 ? true : flag2), ((number & 4) != 0 ? true : flag3));
    }

    public final boolean a() {
        return this.b;
    }

    public final boolean b() {
        return this.c;
    }

    public final boolean c() {
        return this.a;
    }
}
