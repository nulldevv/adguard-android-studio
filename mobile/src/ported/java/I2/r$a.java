package I2;

/** DefaultSearchEngineViewModel.kt */
public final class r$a {
    public final java.util.List a;
    public final com.adguard.android.model.private_browser.SearchEngine b;

    public r$a(java.util.List engineList, com.adguard.android.model.private_browser.SearchEngine selectedEngine) {
        kotlin.jvm.internal.p.g((Object) engineList, "engineList");
        kotlin.jvm.internal.p.g((Object) selectedEngine, "selectedEngine");
        this.a = engineList;
        this.b = selectedEngine;
    }

    public final java.util.List a() {
        return this.a;
    }

    public final com.adguard.android.model.private_browser.SearchEngine b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.r$a;
            if (flag) {
                I2.r$a item = (I2.r$a) object;
                java.util.List list = this.a;
                java.util.List list2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                if (flag2) {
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
        java.util.List list = this.a;
        int value = list.hashCode();
        int value2 = (value * 31);
        com.adguard.android.model.private_browser.SearchEngine searchEngine = this.b;
        int value3 = searchEngine.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        java.util.List list = this.a;
        com.adguard.android.model.private_browser.SearchEngine searchEngine = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(engineList=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", selectedEngine=");
        stringBuilder.append((Object) searchEngine);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
