package lowered.K2;

/** HomeTabAssistant.kt (K2.c) */
public final class HomeTabAssistant {
    /** LK2/c$a; */
    public static Object m;
    /** Landroid/content/Context; */
    public Object context;
    /** LO0/a; */
    public Object privateBrowserManager;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** LC5/b; */
    public Object configurationHolder;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.K2.HomeTabAssistant$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.K2.HomeTabAssistant$a) o0).$init(o1);
        api.K2.HomeTabAssistant.m = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LO0/a;Lg5/l;LC5/b;Lv2/A;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object privateBrowserManager, Object configurationLiveData, Object configurationHolder, Object suggestionProvider, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "privateBrowserManager";
        api.kotlin.jvm.internal.Intrinsics.g(privateBrowserManager, o0);
        o0 = "configurationLiveData";
        api.kotlin.jvm.internal.Intrinsics.g(configurationLiveData, o0);
        o0 = "configurationHolder";
        api.kotlin.jvm.internal.Intrinsics.g(configurationHolder, o0);
        o0 = "suggestionProvider";
        api.kotlin.jvm.internal.Intrinsics.g(suggestionProvider, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = "browser-home";
        ((api.K2.SearchAndSuggestionsAssistant) self).$init(o0, privateBrowserManager, suggestionProvider, threading);
        ((api.K2.HomeTabAssistant) self).context = context;
        ((api.K2.HomeTabAssistant) self).privateBrowserManager = privateBrowserManager;
        ((api.K2.HomeTabAssistant) self).configurationLiveData = configurationLiveData;
        ((api.K2.HomeTabAssistant) self).configurationHolder = configurationHolder;
        return;
    }

    /** r(LK2/c;)LC5/b; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.K2.HomeTabAssistant) arg1).configurationHolder;
        return arg1;
    }

    /** s(LK2/c;)Lg5/l; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.K2.HomeTabAssistant) arg1).configurationLiveData;
        return arg1;
    }

    /** t(LK2/c;)Landroid/content/Context; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.K2.HomeTabAssistant) arg1).context;
        return arg1;
    }

    /** u(LK2/c;)LO0/a; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.K2.HomeTabAssistant) arg1).privateBrowserManager;
        return arg1;
    }

    /** l(Ljava/lang/String;)V */
    public static void l(Object self, Object searchQuery) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (searchQuery != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                    block = 3; continue;
                case 2:
                    o0 = searchQuery;
                case 3:
                    o1 = ((api.K2.HomeTabAssistant) self).configurationHolder;
                    o2 = ((api.K2.HomeTabAssistant) self).privateBrowserManager;
                    i4 = ((api.O0.PrivateBrowserManager) o2).f3();
                    o6 = ((api.K2.SearchAndSuggestionsAssistant) self).h(searchQuery);
                    searchQuery = ((api.K2.HomeTabAssistant) self).configurationHolder;
                    searchQuery = ((api.C5.OptionalHolder) searchQuery).a();
                    i2 = (searchQuery instanceof api.K2.BrowserHomeConfiguration$b ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    searchQuery = bridge.Runtime.cast(searchQuery, api.K2.BrowserHomeConfiguration$b.class);
                    block = 6; continue;
                case 5:
                    searchQuery = o3;
                case 6:
                    i2 = 0;
                    o2 = null;
                    i5 = 1;
                    if (searchQuery == null) { block = 15; continue; }
                case 7:
                    searchQuery = ((api.K2.BrowserHomeConfiguration$b) searchQuery).a();
                    if (searchQuery == null) { block = 15; continue; }
                case 8:
                    searchQuery = api.f7.q.e0(searchQuery, i5);
                    if (searchQuery == null) { block = 15; continue; }
                case 9:
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                    searchQuery = ((api.java.lang.Iterable) searchQuery).iterator();
                case 10:
                    i8 = ((api.java.util.Iterator) searchQuery).hasNext();
                    if (i8 == 0) { block = 13; continue; }
                case 11:
                    o8 = ((api.java.util.Iterator) searchQuery).next();
                    o9 = o8;
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    i10 = 2;
                    i9 = api.N8.o.P(o9, o0, i2, i10, o3);
                    if (i9 == 0) { block = 10; continue; }
                case 12:
                    ((api.java.util.Collection) o7).add(o8);
                    block = 10; continue;
                case 13:
                    searchQuery = api.f7.q.I0(o7, o0);
                    if (searchQuery == null) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    searchQuery = api.f7.q.e(o0);
                case 16:
                    o0 = ((api.K2.HomeTabAssistant) self).privateBrowserManager;
                    o0 = ((api.O0.PrivateBrowserManager) o0).x1();
                    o7 = ((api.java.lang.Enum) o0).name();
                    o0 = ((api.K2.HomeTabAssistant) self).privateBrowserManager;
                    i0 = ((api.O0.PrivateBrowserManager) o0).g();
                    if (i0 != 0) { block = 20; continue; }
                case 17:
                    o0 = ((api.K2.HomeTabAssistant) self).privateBrowserManager;
                    i0 = ((api.O0.PrivateBrowserManager) o0).f3();
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i8 = i2;
                    block = 21; continue;
                case 20:
                    i8 = i5;
                case 21:
                    o0 = api.K2.BrowserHomeConfiguration$b.$allocate();
                    o3 = o0;
                    o5 = searchQuery;
                    ((api.K2.BrowserHomeConfiguration$b) o3).$init(i4, o5, o6, o7, i8);
                    ((api.C5.OptionalHolder) o1).e(o0);
                    searchQuery = ((api.K2.HomeTabAssistant) self).configurationLiveData;
                    o0 = ((api.K2.HomeTabAssistant) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) searchQuery).postValue(o0);
                    return;
            }
        }
    }

    /** n(Ljava/lang/String;Ljava/util/List;)V */
    public static void n(Object self, Object searchQuery, Object suggestions) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "suggestions";
                    api.kotlin.jvm.internal.Intrinsics.g(suggestions, o0);
                    o0 = ((api.K2.HomeTabAssistant) self).configurationHolder;
                    o1 = ((api.K2.HomeTabAssistant) self).privateBrowserManager;
                    i3 = ((api.O0.PrivateBrowserManager) o1).f3();
                    o5 = ((api.K2.SearchAndSuggestionsAssistant) self).h(searchQuery);
                    if (searchQuery != null) { block = 2; continue; }
                case 1:
                    searchQuery = "";
                case 2:
                    o4 = api.f7.q.I0(suggestions, searchQuery);
                    searchQuery = ((api.K2.HomeTabAssistant) self).privateBrowserManager;
                    searchQuery = ((api.O0.PrivateBrowserManager) searchQuery).x1();
                    o6 = ((api.java.lang.Enum) searchQuery).name();
                    searchQuery = ((api.K2.HomeTabAssistant) self).privateBrowserManager;
                    iA1 = ((api.O0.PrivateBrowserManager) searchQuery).g();
                    if (iA1 != 0) { block = 7; continue; }
                case 3:
                    searchQuery = ((api.K2.HomeTabAssistant) self).privateBrowserManager;
                    iA1 = ((api.O0.PrivateBrowserManager) searchQuery).f3();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    iA1 = 0;
                    searchQuery = null;
                case 6:
                    i7 = iA1;
                    block = 8; continue;
                case 7:
                    iA1 = 1;
                    block = 6; continue;
                case 8:
                    searchQuery = api.K2.BrowserHomeConfiguration$b.$allocate();
                    o2 = searchQuery;
                    ((api.K2.BrowserHomeConfiguration$b) o2).$init(i3, o4, o5, o6, i7);
                    ((api.C5.OptionalHolder) o0).e(searchQuery);
                    searchQuery = ((api.K2.HomeTabAssistant) self).configurationLiveData;
                    suggestions = ((api.K2.HomeTabAssistant) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) searchQuery).postValue(suggestions);
                    return;
            }
        }
    }

    /** v(I)V */
    public static void v(Object self, int tabsCount) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.SearchAndSuggestionsAssistant) self).getSingleThread();
        o1 = api.K2.HomeTabAssistant$b.$allocate();
        ((api.K2.HomeTabAssistant$b) o1).$init(self, tabsCount);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
