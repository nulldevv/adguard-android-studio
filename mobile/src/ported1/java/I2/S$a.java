package I2;

/** PrivateBrowserSettingsViewModel.kt */
public final class S$a {
    public final boolean a;
    public final com.adguard.android.model.private_browser.SearchEngine b;

    public S$a(boolean flag, com.adguard.android.model.private_browser.SearchEngine selectedEngine) {
        kotlin.jvm.internal.p.g((Object) selectedEngine, "selectedEngine");
        this.a = flag;
        this.b = selectedEngine;
    }

    public final boolean a() {
        return this.a;
    }

    public final com.adguard.android.model.private_browser.SearchEngine b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.S$a;
            if (flag) {
                I2.S$a item = (I2.S$a) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    com.adguard.android.model.private_browser.SearchEngine searchEngine = this.b;
                    com.adguard.android.model.private_browser.SearchEngine searchEngine2 = item.b;
                    if (searchEngine == searchEngine2) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        boolean flag = this.a;
        int value = Boolean.hashCode(flag);
        int value2 = (value * 31);
        com.adguard.android.model.private_browser.SearchEngine searchEngine = this.b;
        int value3 = searchEngine.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        boolean flag = this.a;
        com.adguard.android.model.private_browser.SearchEngine searchEngine = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(searchSuggestionsEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", selectedEngine=");
        stringBuilder.append((Object) searchEngine);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
