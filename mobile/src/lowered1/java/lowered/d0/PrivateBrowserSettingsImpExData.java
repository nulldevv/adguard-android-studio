package lowered.d0;

/** PrivateBrowserSettingsImpExData.kt (d0.c) */
public final class PrivateBrowserSettingsImpExData {
    /** Ld0/c$a; */
    public static Object o;
    /** Lcom/adguard/android/model/private_browser/SearchEngine; */
    public Object searchEngine;
    /** Ljava/lang/Boolean; */
    public Object browserDefaultDialogWasShown;
    /** Ljava/lang/Boolean; */
    public Object searchSuggestionsEnabled;
    /** Ljava/lang/Boolean; */
    public Object enabledSearchSuggestionsDialogWasShown;
    /** Ljava/lang/Boolean; */
    public Object createShortcutDialogWasShown;
    /** Ljava/lang/Integer; */
    public Object countOfOpeningPrivateBrowser;
    /** Ljava/lang/Boolean; */
    public Object canShowCreateShortcutXiaomiDialog;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.d0.PrivateBrowserSettingsImpExData$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.d0.PrivateBrowserSettingsImpExData$a) o0).$init(o1);
        api.d0.PrivateBrowserSettingsImpExData.o = o0;
        return;
    }

    /** <init>(Lcom/adguard/android/model/private_browser/SearchEngine;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object searchEngine, Object browserDefaultDialogWasShown, Object searchSuggestionsEnabled, Object enabledSearchSuggestionsDialogWasShown, Object createShortcutDialogWasShown, Object countOfOpeningPrivateBrowser, Object canShowCreateShortcutXiaomiDialog) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.d0.PrivateBrowserSettingsImpExData) self).searchEngine = searchEngine;
        ((api.d0.PrivateBrowserSettingsImpExData) self).browserDefaultDialogWasShown = browserDefaultDialogWasShown;
        ((api.d0.PrivateBrowserSettingsImpExData) self).searchSuggestionsEnabled = searchSuggestionsEnabled;
        ((api.d0.PrivateBrowserSettingsImpExData) self).enabledSearchSuggestionsDialogWasShown = enabledSearchSuggestionsDialogWasShown;
        ((api.d0.PrivateBrowserSettingsImpExData) self).createShortcutDialogWasShown = createShortcutDialogWasShown;
        ((api.d0.PrivateBrowserSettingsImpExData) self).countOfOpeningPrivateBrowser = countOfOpeningPrivateBrowser;
        ((api.d0.PrivateBrowserSettingsImpExData) self).canShowCreateShortcutXiaomiDialog = canShowCreateShortcutXiaomiDialog;
        return;
    }

    /** a()Ljava/lang/Boolean; */
    public static Object getBrowserDefaultDialogWasShown(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d0.PrivateBrowserSettingsImpExData) self).browserDefaultDialogWasShown;
        return o0;
    }

    /** b()Ljava/lang/Boolean; */
    public static Object getCanShowCreateShortcutXiaomiDialog(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d0.PrivateBrowserSettingsImpExData) self).canShowCreateShortcutXiaomiDialog;
        return o0;
    }

    /** c()Ljava/lang/Integer; */
    public static Object getCountOfOpeningPrivateBrowser(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d0.PrivateBrowserSettingsImpExData) self).countOfOpeningPrivateBrowser;
        return o0;
    }

    /** d()Ljava/lang/Boolean; */
    public static Object getCreateShortcutDialogWasShown(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d0.PrivateBrowserSettingsImpExData) self).createShortcutDialogWasShown;
        return o0;
    }

    /** e()Ljava/lang/Boolean; */
    public static Object getEnabledSearchSuggestionsDialogWasShown(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d0.PrivateBrowserSettingsImpExData) self).enabledSearchSuggestionsDialogWasShown;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.d0.PrivateBrowserSettingsImpExData ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.d0.PrivateBrowserSettingsImpExData.class);
                    o1 = ((api.d0.PrivateBrowserSettingsImpExData) self).searchEngine;
                    o3 = ((api.d0.PrivateBrowserSettingsImpExData) other).searchEngine;
                    if (o1 == o3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.d0.PrivateBrowserSettingsImpExData) self).browserDefaultDialogWasShown;
                    o3 = ((api.d0.PrivateBrowserSettingsImpExData) other).browserDefaultDialogWasShown;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.d0.PrivateBrowserSettingsImpExData) self).searchSuggestionsEnabled;
                    o3 = ((api.d0.PrivateBrowserSettingsImpExData) other).searchSuggestionsEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.d0.PrivateBrowserSettingsImpExData) self).enabledSearchSuggestionsDialogWasShown;
                    o3 = ((api.d0.PrivateBrowserSettingsImpExData) other).enabledSearchSuggestionsDialogWasShown;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.d0.PrivateBrowserSettingsImpExData) self).createShortcutDialogWasShown;
                    o3 = ((api.d0.PrivateBrowserSettingsImpExData) other).createShortcutDialogWasShown;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.d0.PrivateBrowserSettingsImpExData) self).countOfOpeningPrivateBrowser;
                    o3 = ((api.d0.PrivateBrowserSettingsImpExData) other).countOfOpeningPrivateBrowser;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.d0.PrivateBrowserSettingsImpExData) self).canShowCreateShortcutXiaomiDialog;
                    other = ((api.d0.PrivateBrowserSettingsImpExData) other).canShowCreateShortcutXiaomiDialog;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    return i0;
            }
        }
    }

    /** f()Lcom/adguard/android/model/private_browser/SearchEngine; */
    public static Object getSearchEngine(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d0.PrivateBrowserSettingsImpExData) self).searchEngine;
        return o0;
    }

    /** g()Ljava/lang/Boolean; */
    public static Object getSearchSuggestionsEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.d0.PrivateBrowserSettingsImpExData) self).searchSuggestionsEnabled;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.d0.PrivateBrowserSettingsImpExData) self).searchEngine;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.d0.PrivateBrowserSettingsImpExData) self).browserDefaultDialogWasShown;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.d0.PrivateBrowserSettingsImpExData) self).searchSuggestionsEnabled;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.d0.PrivateBrowserSettingsImpExData) self).enabledSearchSuggestionsDialogWasShown;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.d0.PrivateBrowserSettingsImpExData) self).createShortcutDialogWasShown;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.d0.PrivateBrowserSettingsImpExData) self).countOfOpeningPrivateBrowser;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    i2 = i1;
                    block = 18; continue;
                case 17:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 18:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.d0.PrivateBrowserSettingsImpExData) self).canShowCreateShortcutXiaomiDialog;
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 21:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = ((api.d0.PrivateBrowserSettingsImpExData) self).searchEngine;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.L.DataKey.SearchEngine;
                    o1 = ((api.L.DataKey) o1).getIdentifier();
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                case 2:
                    o0 = api.L.DataKey.BrowserDefaultDialogWasShown;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.d0.PrivateBrowserSettingsImpExData) self).browserDefaultDialogWasShown;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.SearchSuggestionsEnabled;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.d0.PrivateBrowserSettingsImpExData) self).searchSuggestionsEnabled;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.EnabledSearchSuggestionsDialogWasShown;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.d0.PrivateBrowserSettingsImpExData) self).enabledSearchSuggestionsDialogWasShown;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.CreateShortcutDialogWasShown;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.d0.PrivateBrowserSettingsImpExData) self).createShortcutDialogWasShown;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    o0 = api.L.DataKey.CountOfOpeningPrivateBrowser;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.d0.PrivateBrowserSettingsImpExData) self).countOfOpeningPrivateBrowser;
                    ((api.c4.SerializedJsonView) view).j(o0, o1);
                    o0 = api.L.DataKey.CanShowCreateShortcutXiaomiDialog;
                    o0 = ((api.L.DataKey) o0).getIdentifier();
                    o1 = ((api.d0.PrivateBrowserSettingsImpExData) self).canShowCreateShortcutXiaomiDialog;
                    ((api.c4.SerializedJsonView) view).o(o0, o1);
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = ((api.d0.PrivateBrowserSettingsImpExData) self).searchEngine;
        o1 = ((api.d0.PrivateBrowserSettingsImpExData) self).browserDefaultDialogWasShown;
        o2 = ((api.d0.PrivateBrowserSettingsImpExData) self).searchSuggestionsEnabled;
        o3 = ((api.d0.PrivateBrowserSettingsImpExData) self).enabledSearchSuggestionsDialogWasShown;
        o4 = ((api.d0.PrivateBrowserSettingsImpExData) self).createShortcutDialogWasShown;
        o5 = ((api.d0.PrivateBrowserSettingsImpExData) self).countOfOpeningPrivateBrowser;
        o6 = ((api.d0.PrivateBrowserSettingsImpExData) self).canShowCreateShortcutXiaomiDialog;
        o7 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o7).$init();
        o8 = "PrivateBrowserSettingsImpExData(searchEngine=";
        ((api.java.lang.StringBuilder) o7).append(o8);
        ((api.java.lang.StringBuilder) o7).append$2(o0);
        o0 = ", browserDefaultDialogWasShown=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o1);
        o0 = ", searchSuggestionsEnabled=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o2);
        o0 = ", enabledSearchSuggestionsDialogWasShown=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o3);
        o0 = ", createShortcutDialogWasShown=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o4);
        o0 = ", countOfOpeningPrivateBrowser=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o5);
        o0 = ", canShowCreateShortcutXiaomiDialog=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o6);
        o0 = ")";
        ((api.java.lang.StringBuilder) o7).append(o0);
        o0 = ((api.java.lang.StringBuilder) o7).$toString();
        return o0;
    }
}
