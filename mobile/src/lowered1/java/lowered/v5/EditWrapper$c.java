package lowered.v5;

/** EditWrapper.kt (v5.d$c) */
public final class EditWrapper$c {
    /** Lkotlin/jvm/functions/Function1; */
    public Object e;
    /** Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText; */
    public Object i;

    /** <init>(Lkotlin/jvm/functions/Function1;Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.v5.EditWrapper$c) self).e = arg1;
        ((api.v5.EditWrapper$c) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.v5.EditWrapper$c) self).e;
                    o0 = ((api.v5.EditWrapper$c) self).i;
                    o0 = ((api.androidx.appcompat.widget.AppCompatEditText) o0).getText();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText.class);
        ((api.v5.EditWrapper$c) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
