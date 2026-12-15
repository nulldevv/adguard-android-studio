package lowered.K2;

/** SearchAndSuggestionsAssistant.kt (K2.d) */
public abstract class SearchAndSuggestionsAssistant {
    /** LK2/d$a; */
    public static Object h;
    /** LO0/a; */
    public Object privateBrowserManager;
    /** Lv2/A; */
    public Object suggestionProvider;
    /** Lm3/L; */
    public Object singleThread;
    /** Ljava/lang/Object; */
    public Object sync;
    /** Lm3/P; */
    public Object background;
    /** Ljava/lang/Object; */
    public Object suggestionToken;
    /** Lm3/H; */
    public Object suggestionTask;

    /** l(Ljava/lang/String;)V */
    public abstract void l(String searchQuery);

    /** n(Ljava/lang/String;Ljava/util/List;)V */
    public abstract void n(String searchQuery, Object suggestions);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.K2.SearchAndSuggestionsAssistant$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.K2.SearchAndSuggestionsAssistant$a) o0).$init(o1);
        api.K2.SearchAndSuggestionsAssistant.h = o0;
        return;
    }

    /** <init>(Ljava/lang/String;LO0/a;Lv2/A;Lm3/N;)V */
    public static void initialize(Object self, Object name, Object privateBrowserManager, Object suggestionProvider, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "privateBrowserManager";
        api.kotlin.jvm.internal.Intrinsics.g(privateBrowserManager, o0);
        o0 = "suggestionProvider";
        api.kotlin.jvm.internal.Intrinsics.g(suggestionProvider, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.K2.SearchAndSuggestionsAssistant) self).privateBrowserManager = privateBrowserManager;
        ((api.K2.SearchAndSuggestionsAssistant) self).suggestionProvider = suggestionProvider;
        name = ((api.m3.Threading) threading).b(name);
        ((api.K2.SearchAndSuggestionsAssistant) self).singleThread = name;
        name = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) name).$init();
        ((api.K2.SearchAndSuggestionsAssistant) self).sync = name;
        name = ((api.m3.Threading) threading).getBackground();
        ((api.K2.SearchAndSuggestionsAssistant) self).background = name;
        return;
    }

    /** a(LK2/d;)Lm3/P; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.K2.SearchAndSuggestionsAssistant) arg1).background;
        return arg1;
    }

    /** b(LK2/d;)LO0/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.K2.SearchAndSuggestionsAssistant) arg1).privateBrowserManager;
        return arg1;
    }

    /** c(LK2/d;Ljava/lang/String;Ljava/lang/Object;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.K2.SearchAndSuggestionsAssistant) arg1).m(arg2, arg3);
        return;
    }

    /** d(LK2/d;Lm3/H;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.K2.SearchAndSuggestionsAssistant) arg1).suggestionTask = arg2;
        return;
    }

    /** e(LK2/d;Ljava/lang/Object;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.K2.SearchAndSuggestionsAssistant) arg1).suggestionToken = arg2;
        return;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K2.SearchAndSuggestionsAssistant) self).suggestionTask;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.m3.ScheduledWork) o0).cancel();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.K2.SearchAndSuggestionsAssistant) self).suggestionTask = o0;
                    ((api.K2.SearchAndSuggestionsAssistant) self).suggestionToken = o0;
                    return;
            }
        }
    }

    /** g()Lm3/L; */
    public static Object getSingleThread(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K2.SearchAndSuggestionsAssistant) self).singleThread;
        return o0;
    }

    /** h(Ljava/lang/String;)Ljava/util/List; */
    public static Object h(Object self, Object searchQuery) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K2.SearchAndSuggestionsAssistant) self).privateBrowserManager;
                    i0 = ((api.O0.PrivateBrowserManager) o0).f3();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    searchQuery = api.f7.q.m();
                    return searchQuery;
                case 2:
                    if (searchQuery == null) { block = 10; continue; }
                case 3:
                    i0 = ((api.java.lang.CharSequence) searchQuery).length();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    o0 = ((api.K2.SearchAndSuggestionsAssistant) self).privateBrowserManager;
                    o0 = ((api.O0.PrivateBrowserManager) o0).C9();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i4 = 1;
                    i3 = api.N8.o.I(o3, searchQuery, i4);
                    if (i3 == 0) { block = 6; continue; }
                case 8:
                    ((api.java.util.List) o1).add(o2);
                    i2 = ((api.java.util.List) o1).size();
                    i3 = 10;
                    if (i2 != i3) { block = 6; continue; }
                case 9:
                    o0 = api.K2.Comparisons$b.$allocate();
                    ((api.K2.Comparisons$b) o0).$init(searchQuery);
                    searchQuery = api.f7.q.S0(o1, o0);
                    i0 = 3;
                    searchQuery = api.f7.q.U0(searchQuery, i0);
                    return searchQuery;
                case 10:
                    searchQuery = api.f7.q.m();
                    return searchQuery;
            }
        }
    }

    /** i(Ljava/lang/String;Lcom/adguard/android/model/private_browser/SearchEngine;)Ljava/util/List; */
    public static Object i(Object self, Object searchQuery, Object searchEngine) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (searchQuery == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) searchQuery).length();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.K2.SearchAndSuggestionsAssistant) self).suggestionProvider;
                    searchQuery = ((api.v2.SuggestionProvider) o0).a(searchEngine, searchQuery);
                    return searchQuery;
                case 4:
                    searchQuery = api.f7.q.m();
                    return searchQuery;
            }
        }
    }

    /** j(Ljava/lang/String;)V */
    public static void j(Object self, Object searchQuery) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.SearchAndSuggestionsAssistant) self).singleThread;
        o1 = api.K2.SearchAndSuggestionsAssistant$c.$allocate();
        ((api.K2.SearchAndSuggestionsAssistant$c) o1).$init(self, searchQuery);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** k()Ljava/lang/Object; */
    public static Object getSync(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K2.SearchAndSuggestionsAssistant) self).sync;
        return o0;
    }

    /** m(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void m(Object self, Object searchQuery, Object token) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K2.SearchAndSuggestionsAssistant) self).privateBrowserManager;
                    i0 = ((api.O0.PrivateBrowserManager) o0).f3();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.K2.SearchAndSuggestionsAssistant) self).privateBrowserManager;
                    o0 = ((api.O0.PrivateBrowserManager) o0).x1();
                    o0 = ((api.K2.SearchAndSuggestionsAssistant) self).i(searchQuery, o0);
                    block = 3; continue;
                case 2:
                    o0 = api.f7.q.m();
                case 3:
                    o1 = ((api.K2.SearchAndSuggestionsAssistant) self).sync;
                    bridge.Runtime.lock(o1);
                case 4:
                    try {
                        o2 = ((api.K2.SearchAndSuggestionsAssistant) self).suggestionToken;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 5:
                    if (o2 == token) { block = 7; continue; }
                case 6:
                    bridge.Runtime.unlock(o1);
                    return;
                case 7:
                    iA2 = 0;
                    token = null;
                case 8:
                    try {
                        ((api.K2.SearchAndSuggestionsAssistant) self).suggestionToken = token;
                        ((api.K2.SearchAndSuggestionsAssistant) self).suggestionTask = token;
                        iA2 = ((api.java.util.List) o0).isEmpty();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 9:
                    if (iA2 == 0) { block = 11; continue; }
                case 10:
                    bridge.Runtime.unlock(o1);
                    return;
                case 11:
                    try {
                        ((api.K2.SearchAndSuggestionsAssistant) self).n(searchQuery, o0);
                        searchQuery = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(o1);
                    return;
                case 13:
                    searchQuery = caughtError;
                    bridge.Runtime.unlock(o1);
                    throw (Throwable) searchQuery;
            }
        }
    }

    /** o()V */
    public static void o(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.SearchAndSuggestionsAssistant) self).singleThread;
        o1 = api.K2.SearchAndSuggestionsAssistant$d.$allocate();
        ((api.K2.SearchAndSuggestionsAssistant$d) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.SearchAndSuggestionsAssistant) self).singleThread;
        o1 = api.K2.SearchAndSuggestionsAssistant$e.$allocate();
        ((api.K2.SearchAndSuggestionsAssistant$e) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** q(Ljava/lang/String;)V */
    public static void q(Object self, Object input) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K2.SearchAndSuggestionsAssistant) self).singleThread;
        o1 = api.K2.SearchAndSuggestionsAssistant$f.$allocate();
        ((api.K2.SearchAndSuggestionsAssistant$f) o1).$init(self, input);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
