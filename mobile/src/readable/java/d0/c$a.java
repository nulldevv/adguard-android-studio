package d0;

import X3.a;
import com.adguard.android.model.private_browser.SearchEngine;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** PrivateBrowserSettingsImpExData.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"},
    d2 = {"Ld0/c$a;", "LX3/a;", "Ld0/c;", "<init>", "()V", "c", "()Ld0/c;", "Lc4/a;", "view", "b", "(Lc4/a;)Ld0/c;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class c$a implements a {
    public c$a() {
    }

    public c$a(h value) {
        this();
    }

    public Object a(c4.a value) {
        return this.b(value);
    }

    public c b(c4.a view) {
        p.g(view, "view");
        String text = view.p(L.c.SearchEngine.getIdentifier());
        Object value = null;
        SearchEngine searchEngine = (SearchEngine)value;
        if (text != null) {
            SearchEngine[] values = SearchEngine.values();
            int number = values.length;
            int number2 = 0;

            while (true) {
                searchEngine = (SearchEngine)value;
                if (number2 >= number) {
                    break;
                }

                searchEngine = values[number2];
                if (p.b(searchEngine.name(), text)) {
                    break;
                }

                number2++;
            }
        }

        return new c(
            searchEngine,
            view.g(L.c.BrowserDefaultDialogWasShown.getIdentifier()),
            view.g(L.c.SearchSuggestionsEnabled.getIdentifier()),
            view.g(L.c.EnabledSearchSuggestionsDialogWasShown.getIdentifier()),
            view.g(L.c.CreateShortcutDialogWasShown.getIdentifier()),
            view.b(L.c.CountOfOpeningPrivateBrowser.getIdentifier()),
            view.g(L.c.CanShowCreateShortcutXiaomiDialog.getIdentifier())
        );
    }

    public final c c() {
        return new c(null, null, null, null, null, null, null);
    }
}
