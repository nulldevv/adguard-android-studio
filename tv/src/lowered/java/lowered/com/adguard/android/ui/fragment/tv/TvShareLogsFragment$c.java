package lowered.com.adguard.android.ui.fragment.tv;

/** TvShareLogsFragment.kt (com.adguard.android.ui.fragment.tv.TvShareLogsFragment$c) */
public final class TvShareLogsFragment$c {
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT; */
    public Object e;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment$c) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment$c) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment$c) self).e;
                    ((api.android.view.View) o0).requestFocus();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvShareLogsFragment$c) self).e;
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getEditTextView();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatEditText) o0).getText();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.android.text.Editable) o0).clear();
                case 3:
                    return;
            }
        }
    }
}
