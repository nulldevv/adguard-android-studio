package lowered.f2;

/** BrowserHomeFragment.kt (f2.f$l) */
public final class BrowserHomeFragment$l {
    /** Lf2/f; */
    public Object e;

    /** <init>(Lf2/f;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.f2.BrowserHomeFragment$l) self).e = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** afterTextChanged(Landroid/text/Editable;)V */
    public static void afterTextChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f2.BrowserHomeFragment$l) self).e;
                    o1 = ((api.f2.BrowserSearchClearableFragment) o0).getSearch();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.adguard.android.ui.view.ConstructIEII) o1).getEditTextView();
                    block = 3; continue;
                case 2:
                    o1 = o2;
                case 3:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.i(o0, o1);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.lang.Object) arg1).$toString();
                    block = 6; continue;
                case 5:
                    o0 = o2;
                case 6:
                    if (o0 == null) { block = 10; continue; }
                case 7:
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o0 = ((api.f2.BrowserHomeFragment$l) self).e;
                    arg1 = api.java.lang.String.valueOf(arg1);
                    ((api.f2.BrowserHomeFragment) o0).h0(arg1);
                    block = 11; continue;
                case 10:
                    arg1 = ((api.f2.BrowserHomeFragment$l) self).e;
                    arg1 = ((api.f2.BrowserSearchClearableFragment) arg1).getVm();
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).S(o2);
                case 11:
                    arg1 = ((api.f2.BrowserHomeFragment$l) self).e;
                    arg1 = ((api.f2.BrowserSearchClearableFragment) arg1).getSearch();
                    if (arg1 == null) { block = 13; continue; }
                case 12:
                    o0 = ((api.f2.BrowserHomeFragment$l) self).e;
                    ((api.f2.BrowserSearchClearableFragment) o0).L(arg1);
                case 13:
                    return;
            }
        }
    }

    /** beforeTextChanged(Ljava/lang/CharSequence;III)V */
    public static void beforeTextChanged(Object self, Object arg1, int start, int count, int after) throws Throwable {
        return;
    }

    /** onTextChanged(Ljava/lang/CharSequence;III)V */
    public static void onTextChanged(Object self, Object arg1, int start, int before, int count) throws Throwable {
        return;
    }
}
