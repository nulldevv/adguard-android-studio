package p472s2;

import android.os.Bundle;
import androidx.core.os.Bundle2;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.model.Card;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p080I.HomeStoryCardsManager;
import p094J3.EventEntity2;
import p094J3.EventPageView2;
import p094J3.EventRefPage;
import p094J3.EventsManager;
import p292c5.StoryViewerIntegration;
import p310d5.StoryViewerCloseReason;
import p310d5.StoryViewerDataSource;
import p310d5.StoryViewerObserver;
import p321e5.StoryGroupDescriptor;
import p321e5.StoryPageDescriptor;
import p321e5.StoryViewerContent;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p528x3.BundleExtensions;
import p528x3.CollectionExtensions;
import p544z.EventName2;
import p544z.EventRefererPage;
import p552z7._Ranges;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: s2.p, reason: use source file name */
/* JADX INFO: compiled from: StoriesViewerSetup.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u0016B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m34209d2 = {"Ls2/p;", "", "LJ3/t;", "eventsManager", "LI/a;", "homeStoryCardsManager", "Ls2/m;", "groupMapper", "<init>", "(LJ3/t;LI/a;Ls2/m;)V", "Lc5/r;", "e", "()Lc5/r;", "Ls2/q;", "story", "", "", "Ls2/r;", "storiesArgs", "Landroid/os/Bundle;", "f", "(Ls2/q;Ljava/util/Map;)Landroid/os/Bundle;", "a", "LJ3/t;", "b", "LI/a;", "c", "Ls2/m;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StoriesViewerSetup {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final EventsManager eventsManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final HomeStoryCardsManager homeStoryCardsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final StoriesGroupMapper groupMapper;

    /* JADX INFO: renamed from: s2.p$a */
    /* JADX INFO: compiled from: StoriesViewerSetup.kt */
    @Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001dR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#¨\u0006'"}, m34209d2 = {"Ls2/p$a;", "Ld5/d;", "<init>", "(Ls2/p;)V", "Landroid/os/Bundle;", "viewerArguments", "Lkotlin/Function1;", "Le5/e;", "Le7/E;", "onReady", "c", "(Landroid/os/Bundle;Lkotlin/jvm/functions/Function1;)V", "", "groupIndex", "pageIndex", "", "pageKey", "a", "(IILjava/lang/String;)V", "Ld5/b;", "reason", "b", "(Ld5/b;)V", DateTokenConverter.CONVERTER_KEY, "(II)V", "Ls2/o;", "Ls2/o;", "viewedTracker", "LJ3/k;", "LJ3/k;", "initialRefPage", "lastPageRef", "currentPageRef", "", "e", "Z", "viewerActive", "f", "rejectingLoad", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class a implements StoryViewerObserver {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public StoriesViewedTracker viewedTracker;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public EventRefPage initialRefPage;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public EventRefPage lastPageRef;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public EventRefPage currentPageRef;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public boolean viewerActive;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public boolean rejectingLoad;

        public a() {
        }

        @Override // p310d5.StoryViewerObserver
        /* JADX INFO: renamed from: a */
        public void mo26390a(int groupIndex, int pageIndex, String pageKey) {
            Intrinsics3.m34267g(pageKey, "pageKey");
            if (this.viewedTracker == null) {
                return;
            }
            m37924d(groupIndex, pageIndex);
            EventRefPage eventRefPageM37934a = StoryPageRefs.f39739a.m37934a(pageKey);
            this.currentPageRef = eventRefPageM37934a;
            if (eventRefPageM37934a == null) {
                return;
            }
            EventsManager eventsManager = StoriesViewerSetup.this.eventsManager;
            String title = eventRefPageM37934a.getTitle();
            EventRefPage eventRefPage = this.lastPageRef;
            if (eventRefPage == null) {
                eventRefPage = this.initialRefPage;
            }
            eventsManager.mo6793b(new EventPageView2(title, eventRefPage != null ? eventRefPage.getTitle() : null));
            this.lastPageRef = eventRefPageM37934a;
        }

        @Override // p310d5.StoryViewerObserver
        /* JADX INFO: renamed from: b */
        public void mo26391b(StoryViewerCloseReason reason) {
            Intrinsics3.m34267g(reason, "reason");
            if (this.rejectingLoad) {
                return;
            }
            if (reason == StoryViewerCloseReason.CloseButton) {
                EventRefPage eventRefPage = this.currentPageRef;
                EventRefererPage eventRefererPage = EventRefererPage.CrossPromoStoryModal;
                if (eventRefPage == eventRefererPage) {
                    StoriesViewerSetup.this.eventsManager.mo6794c(new EventEntity2(EventName2.CloseCrossPromoStoryClick.getEventName(), eventRefererPage.getTitle()));
                }
            }
            this.viewerActive = false;
            this.viewedTracker = null;
            this.initialRefPage = null;
            this.lastPageRef = null;
            this.currentPageRef = null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: c */
        public final void m37923c(Bundle viewerArguments, Function1<? super StoryViewerContent, Unit> onReady) {
            Intrinsics3.m34267g(onReady, "onReady");
            Object[] objArr = 0;
            if (this.viewerActive) {
                this.rejectingLoad = true;
                try {
                    onReady.invoke(new StoryViewerContent(Collections4.m28624m(), 0));
                    return;
                } finally {
                    this.rejectingLoad = false;
                }
            }
            this.viewerActive = true;
            Serializable serializable = viewerArguments != null ? viewerArguments.getSerializable("arg_strategies") : null;
            ArrayList arrayList = (ArrayList) CollectionExtensions.m39815b(serializable instanceof ArrayList ? (ArrayList) serializable : null);
            if (arrayList == null || viewerArguments == null) {
                onReady.invoke(new StoryViewerContent(Collections4.m28624m(), 0));
                return;
            }
            this.initialRefPage = BundleExtensions.m39800f(viewerArguments);
            this.lastPageRef = null;
            this.currentPageRef = null;
            Serializable serializable2 = viewerArguments.getSerializable("arg_stories_args");
            HashMap map = serializable2 instanceof HashMap ? (HashMap) serializable2 : null;
            Serializable serializable3 = viewerArguments.getSerializable("arg_current_strategy");
            StoriesStrategy storiesStrategy = serializable3 instanceof StoriesStrategy ? (StoriesStrategy) serializable3 : null;
            int iM40819c = storiesStrategy != null ? _Ranges.m40819c(arrayList.indexOf(storiesStrategy), 0) : 0;
            List<List<Story>> listMo37898a = StoriesViewerSetup.this.groupMapper.mo37898a(arrayList);
            StoriesViewerSetup storiesViewerSetup = StoriesViewerSetup.this;
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listMo37898a, 10));
            Iterator<T> it = listMo37898a.iterator();
            while (it.hasNext()) {
                List<Story> list = (List) it.next();
                ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(list, 10));
                for (Story story : list) {
                    String name = StoryFragments.m37930a(story).getName();
                    Intrinsics3.m34266f(name, "getName(...)");
                    arrayList3.add(new StoryPageDescriptor(name, storiesViewerSetup.m37922f(story, map)));
                }
                arrayList2.add(new StoryGroupDescriptor(arrayList3));
            }
            ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(listMo37898a, 10));
            Iterator<T> it2 = listMo37898a.iterator();
            while (it2.hasNext()) {
                arrayList4.add(Integer.valueOf(((List) it2.next()).size()));
            }
            this.viewedTracker = new StoriesViewedTracker(arrayList, arrayList4);
            onReady.invoke(new StoryViewerContent(arrayList2, iM40819c));
        }

        /* JADX INFO: renamed from: d */
        public final void m37924d(int groupIndex, int pageIndex) {
            Card cardM37915a;
            StoriesViewedTracker storiesViewedTracker = this.viewedTracker;
            if (storiesViewedTracker == null || (cardM37915a = storiesViewedTracker.m37915a(groupIndex, pageIndex)) == null) {
                return;
            }
            StoriesViewerSetup.this.homeStoryCardsManager.mo4505a(cardM37915a);
        }
    }

    /* JADX INFO: renamed from: s2.p$b */
    /* JADX INFO: compiled from: StoriesViewerSetup.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39731a;

        static {
            int[] iArr = new int[Story.values().length];
            try {
                iArr[Story.StatisticsAdsBlocked.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Story.StatisticsTrackersBlocked.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Story.StatisticsSavedData.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Story.UnlockAdvancedFeatures.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f39731a = iArr;
        }
    }

    /* JADX INFO: renamed from: s2.p$c */
    /* JADX INFO: compiled from: StoriesViewerSetup.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c implements StoryViewerDataSource, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ a f39732a;

        public c(a aVar) {
            this.f39732a = aVar;
        }

        @Override // p310d5.StoryViewerDataSource
        /* JADX INFO: renamed from: a */
        public final void mo26389a(Bundle bundle, Function1<? super StoryViewerContent, Unit> p10) {
            Intrinsics3.m34267g(p10, "p1");
            this.f39732a.m37923c(bundle, p10);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof StoryViewerDataSource) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(2, this.f39732a, a.class, "loadContent", "loadContent(Landroid/os/Bundle;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    public StoriesViewerSetup(EventsManager eventsManager, HomeStoryCardsManager homeStoryCardsManager, StoriesGroupMapper groupMapper) {
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(homeStoryCardsManager, "homeStoryCardsManager");
        Intrinsics3.m34267g(groupMapper, "groupMapper");
        this.eventsManager = eventsManager;
        this.homeStoryCardsManager = homeStoryCardsManager;
        this.groupMapper = groupMapper;
    }

    /* JADX INFO: renamed from: e */
    public final StoryViewerIntegration m37921e() {
        a aVar = new a();
        return new StoryViewerIntegration(new c(aVar), aVar, null, 4, null);
    }

    /* JADX INFO: renamed from: f */
    public final Bundle m37922f(Story story, Map<String, ? extends StoryArgs> storiesArgs) {
        StoryArgs.b bVar;
        StoryArgs storyArgs;
        int i10 = b.f39731a[story.ordinal()];
        if (i10 == 1) {
            bVar = StoryArgs.b.AdsBlockedArgKey;
        } else if (i10 == 2) {
            bVar = StoryArgs.b.TrackersBlockedArgKey;
        } else if (i10 == 3) {
            bVar = StoryArgs.b.SavedDataArgKey;
        } else {
            if (i10 != 4) {
                return null;
            }
            bVar = StoryArgs.b.UnlockFeaturesArgKey;
        }
        if (storiesArgs == null || (storyArgs = storiesArgs.get(bVar.name())) == null) {
            return null;
        }
        if (storyArgs instanceof StoryArgs.AdsBlocked) {
            return Bundle2.bundleOf(Tuples3.m27680a("arg_count", Long.valueOf(((StoryArgs.AdsBlocked) storyArgs).getCount())));
        }
        if (storyArgs instanceof StoryArgs.TrackersBlocked) {
            return Bundle2.bundleOf(Tuples3.m27680a("arg_count", Long.valueOf(((StoryArgs.TrackersBlocked) storyArgs).getCount())));
        }
        if (storyArgs instanceof StoryArgs.SavedData) {
            return Bundle2.bundleOf(Tuples3.m27680a("arg_bytes", Long.valueOf(((StoryArgs.SavedData) storyArgs).getBytes())));
        }
        if (storyArgs instanceof StoryArgs.UnlockFeatures) {
            return Bundle2.bundleOf(Tuples3.m27680a("arg_unlock_button_variant", ((StoryArgs.UnlockFeatures) storyArgs).getVariant()));
        }
        throw new NoWhenBranchMatchedException();
    }

    public /* synthetic */ StoriesViewerSetup(EventsManager eventsManager, HomeStoryCardsManager homeStoryCardsManager, StoriesGroupMapper storiesGroupMapper, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(eventsManager, homeStoryCardsManager, (i10 & 4) != 0 ? new DefaultStoriesGroupMapper() : storiesGroupMapper);
    }
}
