package p229Z3;

import android.os.Handler;
import android.os.Looper;
import androidx.p516lifecycle.LiveData;
import androidx.p516lifecycle.MutableLiveData;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p070H6._Ranges;
import p239a4.StoryViewerCloseReason;
import p239a4.StoryViewerDataSource;
import p239a4.StoryViewerObserver;
import p253b4.StoryPlaybackSnapshot;
import p253b4.StoryViewerConfig;
import p263c4.RealTimeLiveData;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.Sets2;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Z3.a, reason: use source file name */
/* JADX INFO: compiled from: DefaultStoriesPlayer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R \u0010-\u001a\b\u0012\u0004\u0012\u00020(0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00100R \u00104\u001a\b\u0012\u0004\u0012\u00020/0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u0010*\u001a\u0004\b3\u0010,R \u00109\u001a\b\u0012\u0004\u0012\u00020\u0019058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b$\u00108R \u0010<\u001a\b\u0012\u0004\u0012\u00020/058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u00107\u001a\u0004\b;\u00108R\u0016\u0010?\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER \u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001c\u0010T\u001a\b\u0012\u0004\u0012\u00020/0R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010IR\u001c\u0010X\u001a\b\u0012\u0004\u0012\u00020/0U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010Z\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010AR\u0016\u0010\\\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010AR\u0016\u0010^\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010PR\u0016\u0010`\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010AR\u0014\u0010a\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0018¨\u0006b"}, m19802d2 = {"LZ3/a;", "LZ3/g;", "La4/b;", "dataSource", "La4/c;", "observer", "Lb4/b;", "config", "LZ3/j;", "scheduler", "Lkotlin/Function0;", "", "timeProvider", "<init>", "(La4/b;La4/c;Lb4/b;LZ3/j;LB6/a;)V", "Lm6/E;", "b", "()V", "c", "LZ3/k;", "newState", "g", "(LZ3/k;)J", DateTokenConverter.CONVERTER_KEY, "()J", "La4/a;", "reason", "a", "(La4/a;)V", "Lb4/b;", "LZ3/j;", "LB6/a;", "LZ3/i;", "LZ3/i;", "_playback", "Landroid/os/Handler;", "e", "Landroid/os/Handler;", "mainHandler", "Landroidx/lifecycle/LiveData;", "Lb4/a;", "f", "Landroidx/lifecycle/LiveData;", "getPlayback", "()Landroidx/lifecycle/LiveData;", "playback", "Landroidx/lifecycle/MutableLiveData;", "", "Landroidx/lifecycle/MutableLiveData;", "_content", "h", "getContent", "content", "Lc4/h;", IntegerTokenConverter.CONVERTER_KEY, "Lc4/h;", "()Lc4/h;", "closeEvents", "j", "getGroupChangeRequests", "groupChangeRequests", "k", "LZ3/k;", "playbackState", "l", "J", "publication", "", "m", "I", "publicationDepth", "", "n", "Ljava/util/List;", "deferredEffects", "o", "Ljava/lang/Object;", "loadingRequest", "", "p", "Z", "pageShownPending", "", "q", "groups", "", "r", "Ljava/util/Set;", "pauseReasons", "s", "timeLeftMs", "t", "timerStartedAtMs", "u", "timerArmed", "v", "timerGeneration", "remainingMs", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DefaultStoriesPlayer implements StoriesPlayer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final StoryViewerConfig config;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final StoryPlaybackScheduler scheduler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC0107a<Long> timeProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final StoryPlaybackLiveData _playback;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Handler mainHandler;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final LiveData<StoryPlaybackSnapshot> playback;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final MutableLiveData<Object> _content;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final LiveData<Object> content;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final RealTimeLiveData<StoryViewerCloseReason> closeEvents;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final RealTimeLiveData<Object> groupChangeRequests;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public StoryPlaybackState playbackState;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public long publication;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int publicationDepth;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final List<InterfaceC0107a<Unit>> deferredEffects;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Object loadingRequest;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public boolean pageShownPending;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public List<Object> groups;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public Set<Object> pauseReasons;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public long timeLeftMs;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public long timerStartedAtMs;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public boolean timerArmed;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public long timerGeneration;

    public DefaultStoriesPlayer(StoryViewerDataSource dataSource, StoryViewerObserver storyViewerObserver, StoryViewerConfig config, StoryPlaybackScheduler scheduler, InterfaceC0107a<Long> timeProvider) {
        Intrinsics.m19859f(dataSource, "dataSource");
        Intrinsics.m19859f(config, "config");
        Intrinsics.m19859f(scheduler, "scheduler");
        Intrinsics.m19859f(timeProvider, "timeProvider");
        this.config = config;
        this.scheduler = scheduler;
        this.timeProvider = timeProvider;
        StoryPlaybackLiveData storyPlaybackLiveData = new StoryPlaybackLiveData();
        this._playback = storyPlaybackLiveData;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.playback = storyPlaybackLiveData;
        MutableLiveData<Object> mutableLiveData = new MutableLiveData<>();
        this._content = mutableLiveData;
        this.content = mutableLiveData;
        this.closeEvents = new RealTimeLiveData<>();
        this.groupChangeRequests = new RealTimeLiveData<>();
        this.playbackState = StoryPlaybackState.b.f6840a;
        this.deferredEffects = new ArrayList();
        this.groups = Collections5.m22325m();
        this.pauseReasons = Sets2.m22029d();
        this.timeLeftMs = config.getPageDurationMs();
    }

    @Override // p229Z3.StoriesPlayer
    /* JADX INFO: renamed from: a */
    public void mo8436a(StoryViewerCloseReason reason) {
        Intrinsics.m19859f(reason, "reason");
        StoryPlaybackState storyPlaybackState = this.playbackState;
        StoryPlaybackState.a aVar = StoryPlaybackState.a.f6839a;
        if (Intrinsics.m19854a(storyPlaybackState, aVar)) {
            return;
        }
        this.loadingRequest = null;
        this.pageShownPending = false;
        m8438c();
        m8437b();
        m8442g(aVar);
        m8440e().setValue(reason);
    }

    /* JADX INFO: renamed from: b */
    public final void m8437b() {
        this.timerGeneration++;
        this.scheduler.cancel();
        this.timerArmed = false;
    }

    /* JADX INFO: renamed from: c */
    public final void m8438c() {
        if (this.timerArmed) {
            long jM8441f = m8441f();
            m8437b();
            this.timeLeftMs = jM8441f;
        }
    }

    /* JADX INFO: renamed from: d */
    public final long m8439d() {
        long j9 = this.publication + 1;
        this.publication = j9;
        this.publicationDepth++;
        try {
            this._playback.setValue(new StoryPlaybackSnapshot(null, this.playbackState));
            int i9 = this.publicationDepth - 1;
            this.publicationDepth = i9;
            if (i9 == 0 && !this._playback.m8445b()) {
                List listM21902Z0 = _Collections.m21902Z0(this.deferredEffects);
                this.deferredEffects.clear();
                Iterator it = listM21902Z0.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0107a) it.next()).invoke();
                }
            }
            return j9;
        } catch (Throwable th) {
            this.publicationDepth--;
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public RealTimeLiveData<StoryViewerCloseReason> m8440e() {
        return this.closeEvents;
    }

    /* JADX INFO: renamed from: f */
    public long m8441f() {
        return this.timerArmed ? _Ranges.m2280d(this.timeLeftMs - (this.timeProvider.invoke().longValue() - this.timerStartedAtMs), 0L) : this.timeLeftMs;
    }

    /* JADX INFO: renamed from: g */
    public final long m8442g(StoryPlaybackState newState) {
        this.playbackState = newState;
        return m8439d();
    }
}
