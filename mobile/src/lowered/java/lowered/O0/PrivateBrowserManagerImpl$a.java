package lowered.O0;

/** PrivateBrowserManagerImpl.kt (O0.b$a) */
public final class PrivateBrowserManagerImpl$a {
    /** Lcom/adguard/android/model/private_browser/SearchEngine; */
    public Object defaultSearchEngine;
    public boolean browserDefaultDialogWasShown;
    public boolean searchSuggestionsEnabled;
    public boolean enabledSearchSuggestionsDialogWasShown;
    public boolean createShortcutDialogWasShown;
    public int countOfOpeningPrivateBrowser;
    public boolean canShowCreateShortcutXiaomiDialog;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.com.adguard.android.model.private_browser.SearchEngine.DuckDuckGo;
        ((api.O0.PrivateBrowserManagerImpl$a) self).defaultSearchEngine = o0;
        i0 = 1;
        ((api.O0.PrivateBrowserManagerImpl$a) self).canShowCreateShortcutXiaomiDialog = i0;
        return;
    }

    /** a()Z */
    public static int getBrowserDefaultDialogWasShown(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.O0.PrivateBrowserManagerImpl$a) self).browserDefaultDialogWasShown;
        return i0;
    }

    /** b()Z */
    public static int getCanShowCreateShortcutXiaomiDialog(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.O0.PrivateBrowserManagerImpl$a) self).canShowCreateShortcutXiaomiDialog;
        return i0;
    }

    /** c()I */
    public static int getCountOfOpeningPrivateBrowser(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.O0.PrivateBrowserManagerImpl$a) self).countOfOpeningPrivateBrowser;
        return i0;
    }

    /** d()Z */
    public static int getCreateShortcutDialogWasShown(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.O0.PrivateBrowserManagerImpl$a) self).createShortcutDialogWasShown;
        return i0;
    }

    /** e()Lcom/adguard/android/model/private_browser/SearchEngine; */
    public static Object getDefaultSearchEngine(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O0.PrivateBrowserManagerImpl$a) self).defaultSearchEngine;
        return o0;
    }

    /** f()Z */
    public static int getEnabledSearchSuggestionsDialogWasShown(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.O0.PrivateBrowserManagerImpl$a) self).enabledSearchSuggestionsDialogWasShown;
        return i0;
    }

    /** g()Z */
    public static int getSearchSuggestionsEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.O0.PrivateBrowserManagerImpl$a) self).searchSuggestionsEnabled;
        return i0;
    }
}
