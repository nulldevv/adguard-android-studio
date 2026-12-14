package lowered.com.adguard.mobile.multikit.common.ui.view.construct.support;

/** com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize$Companion */
public final class Ellipsize$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize$Companion$a.e;
        ((api.t4.e$a) self).$init(o0);
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize$Companion) self).$init();
        return;
    }

    /** toTruncateAt(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)Landroid/text/TextUtils$TruncateAt; */
    public static Object toTruncateAt(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize$Companion$b.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 10; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 9; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 8; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 == i0) { block = 7; continue; }
                case 4:
                    i0 = 5;
                    if (iA1 != i0) { block = 6; continue; }
                case 5:
                    arg1 = api.android.text.TextUtils$TruncateAt.MARQUEE;
                    block = 11; continue;
                case 6:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
                case 7:
                    arg1 = api.android.text.TextUtils$TruncateAt.END;
                    block = 11; continue;
                case 8:
                    arg1 = api.android.text.TextUtils$TruncateAt.MIDDLE;
                    block = 11; continue;
                case 9:
                    arg1 = api.android.text.TextUtils$TruncateAt.START;
                    block = 11; continue;
                case 10:
                    iA1 = 0;
                    arg1 = null;
                case 11:
                    return arg1;
            }
        }
    }
}
