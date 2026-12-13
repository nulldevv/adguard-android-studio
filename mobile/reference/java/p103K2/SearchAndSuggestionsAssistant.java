package p103K2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.model.private_browser.SearchEngine;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p141O0.PrivateBrowserManager;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7._Collections;
import p367i7.Comparisons;
import p407m3.ScheduledWork;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor;
import p488t7.InterfaceC10177a;
import p505v2.SuggestionProvider;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: K2.d, reason: use source file name */
/* JADX INFO: compiled from: SearchAndSuggestionsAssistant.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 \u001b2\u00020\u0001:\u0001$B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\rH\u0004¢\u0006\u0004\b\u0015\u0010\u0011J\u0019\u0010\u0016\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H$¢\u0006\u0004\b\u0016\u0010\u000fJ'\u0010\u0019\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H$¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00172\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001d\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u00172\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010-\u001a\u00020(8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u00102\u001a\u00020\u00018\u0004X\u0084\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00107\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010/R\u0018\u0010:\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u00109¨\u0006;"}, m34209d2 = {"LK2/d;", "", "", Action.NAME_ATTRIBUTE, "LO0/a;", "privateBrowserManager", "Lv2/A;", "suggestionProvider", "Lm3/N;", "threading", "<init>", "(Ljava/lang/String;LO0/a;Lv2/A;Lm3/N;)V", "input", "Le7/E;", "q", "(Ljava/lang/String;)V", "o", "()V", "p", "searchQuery", "j", "f", "l", "", "suggestions", "n", "(Ljava/lang/String;Ljava/util/List;)V", "h", "(Ljava/lang/String;)Ljava/util/List;", "token", "m", "(Ljava/lang/String;Ljava/lang/Object;)V", "Lcom/adguard/android/model/private_browser/SearchEngine;", "searchEngine", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Lcom/adguard/android/model/private_browser/SearchEngine;)Ljava/util/List;", "a", "LO0/a;", "b", "Lv2/A;", "Lm3/L;", "c", "Lm3/L;", "g", "()Lm3/L;", "singleThread", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Object;", "k", "()Ljava/lang/Object;", "sync", "Lm3/P;", "e", "Lm3/P;", "background", "suggestionToken", "Lm3/H;", "Lm3/H;", "suggestionTask", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class SearchAndSuggestionsAssistant {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PrivateBrowserManager privateBrowserManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SuggestionProvider suggestionProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Object sync;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final WorkExecutor background;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Object suggestionToken;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public ScheduledWork suggestionTask;

    /* JADX INFO: renamed from: K2.d$b */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b<T> implements Comparator {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f6020e;

        public b(String str) {
            this.f6020e = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            String str = (String) t11;
            String str2 = (String) t10;
            return Comparisons.m29845d(Boolean.valueOf(StringsJVM.m8996x(Strings2.m9033W0(str, ".", str), this.f6020e, true)), Boolean.valueOf(StringsJVM.m8996x(Strings2.m9033W0(str2, ".", str2), this.f6020e, true)));
        }
    }

    /* JADX INFO: renamed from: K2.d$c */
    /* JADX INFO: compiled from: SearchAndSuggestionsAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f6022i;

        /* JADX INFO: renamed from: K2.d$c$a */
        /* JADX INFO: compiled from: SearchAndSuggestionsAssistant.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SearchAndSuggestionsAssistant f6023e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f6024i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Object f6025j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SearchAndSuggestionsAssistant searchAndSuggestionsAssistant, String str, Object obj) {
                super(0);
                this.f6023e = searchAndSuggestionsAssistant;
                this.f6024i = str;
                this.f6025j = obj;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f6023e.m7110m(this.f6024i, this.f6025j);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.f6022i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object sync = SearchAndSuggestionsAssistant.this.getSync();
            SearchAndSuggestionsAssistant searchAndSuggestionsAssistant = SearchAndSuggestionsAssistant.this;
            String str = this.f6022i;
            synchronized (sync) {
                try {
                    searchAndSuggestionsAssistant.mo7096l(str);
                    if (searchAndSuggestionsAssistant.privateBrowserManager.mo9090f3()) {
                        searchAndSuggestionsAssistant.m7104f();
                        if (str != null && str.length() != 0) {
                            Object obj = new Object();
                            searchAndSuggestionsAssistant.suggestionToken = obj;
                            searchAndSuggestionsAssistant.suggestionTask = searchAndSuggestionsAssistant.background.mo34930a(300L, new a(searchAndSuggestionsAssistant, str, obj));
                        }
                    }
                    Unit unit = Unit.f31232a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: K2.d$d */
    /* JADX INFO: compiled from: SearchAndSuggestionsAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {
        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object sync = SearchAndSuggestionsAssistant.this.getSync();
            SearchAndSuggestionsAssistant searchAndSuggestionsAssistant = SearchAndSuggestionsAssistant.this;
            synchronized (sync) {
                searchAndSuggestionsAssistant.privateBrowserManager.mo9097v8(true);
                Unit unit = Unit.f31232a;
            }
        }
    }

    /* JADX INFO: renamed from: K2.d$e */
    /* JADX INFO: compiled from: SearchAndSuggestionsAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object sync = SearchAndSuggestionsAssistant.this.getSync();
            SearchAndSuggestionsAssistant searchAndSuggestionsAssistant = SearchAndSuggestionsAssistant.this;
            synchronized (sync) {
                searchAndSuggestionsAssistant.privateBrowserManager.mo9092g4(true);
                Unit unit = Unit.f31232a;
            }
        }
    }

    /* JADX INFO: renamed from: K2.d$f */
    /* JADX INFO: compiled from: SearchAndSuggestionsAssistant.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f6029i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(0);
            this.f6029i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object sync = SearchAndSuggestionsAssistant.this.getSync();
            SearchAndSuggestionsAssistant searchAndSuggestionsAssistant = SearchAndSuggestionsAssistant.this;
            String str = this.f6029i;
            synchronized (sync) {
                searchAndSuggestionsAssistant.privateBrowserManager.mo9089e7(true);
                if (str != null && str.length() != 0) {
                    searchAndSuggestionsAssistant.m7108j(str);
                    Unit unit = Unit.f31232a;
                }
            }
        }
    }

    public SearchAndSuggestionsAssistant(String name, PrivateBrowserManager privateBrowserManager, SuggestionProvider suggestionProvider, Threading threading) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(privateBrowserManager, "privateBrowserManager");
        Intrinsics3.m34267g(suggestionProvider, "suggestionProvider");
        Intrinsics3.m34267g(threading, "threading");
        this.privateBrowserManager = privateBrowserManager;
        this.suggestionProvider = suggestionProvider;
        this.singleThread = threading.mo34954b(name);
        this.sync = new Object();
        this.background = threading.getBackground();
    }

    /* JADX INFO: renamed from: f */
    public final void m7104f() {
        ScheduledWork scheduledWork = this.suggestionTask;
        if (scheduledWork != null) {
            scheduledWork.cancel();
        }
        this.suggestionTask = null;
        this.suggestionToken = null;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final SerialWorkExecutor getSingleThread() {
        return this.singleThread;
    }

    /* JADX INFO: renamed from: h */
    public final List<String> m7106h(String searchQuery) {
        if (!this.privateBrowserManager.mo9090f3()) {
            return Collections4.m28624m();
        }
        if (searchQuery == null || searchQuery.length() == 0) {
            return Collections4.m28624m();
        }
        List<String> listMo9082C9 = this.privateBrowserManager.mo9082C9();
        ArrayList arrayList = new ArrayList();
        for (String str : listMo9082C9) {
            if (StringsJVM.m8986I(str, searchQuery, true)) {
                arrayList.add(str);
                if (arrayList.size() == 10) {
                    break;
                }
            }
        }
        return _Collections.m28187U0(_Collections.m28185S0(arrayList, new b(searchQuery)), 3);
    }

    /* JADX INFO: renamed from: i */
    public final List<String> m7107i(String searchQuery, SearchEngine searchEngine) {
        return (searchQuery == null || searchQuery.length() == 0) ? Collections4.m28624m() : this.suggestionProvider.mo39146a(searchEngine, searchQuery);
    }

    /* JADX INFO: renamed from: j */
    public final void m7108j(String searchQuery) {
        this.singleThread.mo34931d(new c(searchQuery));
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Object getSync() {
        return this.sync;
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo7096l(String searchQuery);

    /* JADX INFO: renamed from: m */
    public final void m7110m(String searchQuery, Object token) {
        List<String> listM7107i = this.privateBrowserManager.mo9090f3() ? m7107i(searchQuery, this.privateBrowserManager.mo9098x1()) : Collections4.m28624m();
        synchronized (this.sync) {
            if (this.suggestionToken != token) {
                return;
            }
            this.suggestionToken = null;
            this.suggestionTask = null;
            if (listM7107i.isEmpty()) {
                return;
            }
            mo7097n(searchQuery, listM7107i);
            Unit unit = Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: n */
    public abstract void mo7097n(String searchQuery, List<String> suggestions);

    /* JADX INFO: renamed from: o */
    public final void m7111o() {
        this.singleThread.mo34931d(new d());
    }

    /* JADX INFO: renamed from: p */
    public final void m7112p() {
        this.singleThread.mo34931d(new e());
    }

    /* JADX INFO: renamed from: q */
    public final void m7113q(String input) {
        this.singleThread.mo34931d(new f(input));
    }
}
