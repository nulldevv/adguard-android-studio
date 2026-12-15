package Z;

import a3.a;
import com.adguard.android.model.private_browser.SearchEngine;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** PrivateBrowserSettingsImpExData.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"},
    d2 = {"LZ/b$a;", "La3/a;", "LZ/b;", "<init>", "()V", "c", "()LZ/b;", "Lf3/a;", "view", "b", "(Lf3/a;)LZ/b;", "base_tvRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class b$a implements a {
    public b$a() {
    }

    public b$a(h value) {
        this();
    }

    public Object a(f3.a value) {
        return this.b(value);
    }

    public b b(f3.a view) {
        p.f(view, "view");
        String text = view.o(J.b.SearchEngine.getIdentifier());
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
                if (p.a(searchEngine.name(), text)) {
                    break;
                }

                number2++;
            }
        }

        return new b(
            searchEngine,
            view.g(J.b.BrowserDefaultDialogWasShown.getIdentifier()),
            view.g(J.b.SearchSuggestionsEnabled.getIdentifier()),
            view.g(J.b.EnabledSearchSuggestionsDialogWasShown.getIdentifier()),
            view.g(J.b.CreateShortcutDialogWasShown.getIdentifier()),
            view.b(J.b.CountOfOpeningPrivateBrowser.getIdentifier()),
            view.g(J.b.CanShowCreateShortcutXiaomiDialog.getIdentifier())
        );
    }

    public final b c() {
        return new b(null, null, null, null, null, null, null);
    }
}
