package t1;

/** PrivateBrowserSettingsStorageImpl.kt */
public final class O implements t1.N {
    public final r3.b a;
    public Boolean b;
    public Boolean c;
    public Boolean d;
    public Boolean e;
    public Integer f;
    public Boolean g;

    public O(r3.b prefsAdapter) {
        kotlin.jvm.internal.p.f((Object) prefsAdapter, "prefsAdapter");
        this.a = prefsAdapter;
    }

    public Boolean a() {
        r3.b item = this.a;
        o1.p item2 = o1.p.EnabledSearchSuggestionsDialogWasShown;
        Boolean item3 = this.d;
        return item.a((h3.c) item2, item3);
    }

    public Boolean b() {
        r3.b item = this.a;
        o1.p item2 = o1.p.BrowserDefaultDialogWasShown;
        Boolean item3 = this.b;
        return item.a((h3.c) item2, item3);
    }

    public com.adguard.android.model.private_browser.SearchEngine c() {
        r3.b item = this.a;
        o1.p item2 = o1.p.SearchEngine;
        com.adguard.android.model.private_browser.SearchEngine.Companion companion = com.adguard.android.model.private_browser.SearchEngine.Companion;
        t4.e item3 = item.j((h3.c) item2, (t4.e$a) companion);
        return (com.adguard.android.model.private_browser.SearchEngine) item3;
    }

    public Boolean d() {
        r3.b item = this.a;
        o1.p item2 = o1.p.CreateShortcutDialogWasShown;
        Boolean item3 = this.e;
        return item.a((h3.c) item2, item3);
    }

    public Boolean e() {
        r3.b item = this.a;
        o1.p item2 = o1.p.CanShowCreateShortcutXiaomiDialog;
        Boolean item3 = this.g;
        return item.a((h3.c) item2, item3);
    }

    public Boolean f() {
        r3.b item = this.a;
        o1.p item2 = o1.p.SearchSuggestionsEnabled;
        Boolean item3 = this.c;
        return item.a((h3.c) item2, item3);
    }

    public Integer g() {
        r3.b item = this.a;
        o1.p item2 = o1.p.CountOfOpeningPrivateBrowser;
        Integer integer = this.f;
        return item.p((h3.c) item2, integer);
    }
}
