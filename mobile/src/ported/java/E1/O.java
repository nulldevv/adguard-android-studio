package E1;

/** PrivateBrowserSettingsStorageImpl.kt */
public final class O implements E1.N {
    public final o4.b a;
    public Boolean b;
    public Boolean c;
    public Boolean d;
    public Boolean e;
    public Integer f;
    public Boolean g;
    public Boolean h;

    public O(o4.b prefsAdapter) {
        kotlin.jvm.internal.p.g((Object) prefsAdapter, "prefsAdapter");
        this.a = prefsAdapter;
    }

    public Boolean A2() {
        o4.b item = this.a;
        z1.p item2 = z1.p.CanShowCreateShortcutXiaomiDialog;
        Boolean item3 = this.g;
        return item.s((e4.c) item2, item3);
    }

    public void A3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.CanShowCreateShortcutXiaomiDialog;
        item2.m((e4.c) item3, item);
    }

    public Boolean B3() {
        return this.h;
    }

    public void C3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.EnabledSearchSuggestionsDialogWasShown;
        item2.m((e4.c) item3, item);
    }

    public void D3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.SearchSuggestionsEnabled;
        item2.m((e4.c) item3, item);
    }

    public void E3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.CreateShortcutDialogWasShown;
        item2.m((e4.c) item3, item);
    }

    public void F3(Boolean item) {
        this.h = item;
    }

    public void G3(Boolean item) {
        o4.b item2 = this.a;
        z1.p item3 = z1.p.BrowserDefaultDialogWasShown;
        item2.m((e4.c) item3, item);
    }

    public Boolean S1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.CreateShortcutDialogWasShown;
        Boolean item3 = this.e;
        return item.s((e4.c) item2, item3);
    }

    public Boolean f3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.SearchSuggestionsEnabled;
        Boolean item3 = this.c;
        return item.s((e4.c) item2, item3);
    }

    public Boolean g() {
        o4.b item = this.a;
        z1.p item2 = z1.p.EnabledSearchSuggestionsDialogWasShown;
        Boolean item3 = this.d;
        return item.s((e4.c) item2, item3);
    }

    public Boolean o0() {
        o4.b item = this.a;
        z1.p item2 = z1.p.BrowserDefaultDialogWasShown;
        Boolean item3 = this.b;
        return item.s((e4.c) item2, item3);
    }

    public Integer v3() {
        o4.b item = this.a;
        z1.p item2 = z1.p.CountOfOpeningPrivateBrowser;
        Integer integer = this.f;
        return item.h((e4.c) item2, integer);
    }

    public com.adguard.android.model.private_browser.SearchEngine x1() {
        o4.b item = this.a;
        z1.p item2 = z1.p.SearchEngine;
        com.adguard.android.model.private_browser.SearchEngine.Companion companion = com.adguard.android.model.private_browser.SearchEngine.Companion;
        x5.e item3 = item.p((e4.c) item2, (x5.e$a) companion);
        return (com.adguard.android.model.private_browser.SearchEngine) item3;
    }

    public void y3(com.adguard.android.model.private_browser.SearchEngine searchEngine) {
        o4.b item = this.a;
        z1.p item2 = z1.p.SearchEngine;
        item.d((e4.c) item2, (x5.e) searchEngine);
    }

    public void z3(Integer integer) {
        o4.b item = this.a;
        z1.p item2 = z1.p.CountOfOpeningPrivateBrowser;
        item.t((e4.c) item2, integer);
    }
}
