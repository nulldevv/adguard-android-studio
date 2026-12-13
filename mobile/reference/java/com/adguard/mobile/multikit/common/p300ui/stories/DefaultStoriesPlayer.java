package com.adguard.mobile.multikit.common.p300ui.stories;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.p562lifecycle.LiveData;
import androidx.p562lifecycle.MutableLiveData;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.stories.DefaultStoriesPlayer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p292c5.StoriesPlayer;
import p292c5.StoryPauseReason;
import p292c5.StoryPlaybackLiveData;
import p292c5.StoryPlaybackScheduler;
import p292c5.StoryPosition;
import p310d5.StoryGroupChangeDirection;
import p310d5.StoryViewerCloseReason;
import p310d5.StoryViewerDataSource;
import p310d5.StoryViewerObserver;
import p321e5.StoryGroupDescriptor;
import p321e5.StoryPageDescriptor;
import p321e5.StoryPlaybackSnapshot;
import p321e5.StoryViewerConfig;
import p321e5.StoryViewerContent;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Sets2;
import p334f7._Collections;
import p334f7._Sets;
import p343g5.RealTimeLiveData;
import p488t7.InterfaceC10177a;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.a, reason: use source file name */
/* JADX INFO: compiled from: DefaultStoriesPlayer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\u001aJ\u000f\u0010!\u001a\u00020\u0013H\u0002¢\u0006\u0004\b!\u0010\u0017J\u000f\u0010\"\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\"\u0010\u0017J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\u000bH\u0002¢\u0006\u0004\b(\u0010)J\u001d\u0010+\u001a\u00020\u00132\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130\nH\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0013H\u0002¢\u0006\u0004\b-\u0010\u0017J\u0019\u00100\u001a\u00020\u00132\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0013H\u0016¢\u0006\u0004\b2\u0010\u0017J\u0017\u00105\u001a\u00020\u00132\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u00132\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b7\u00106J\u000f\u00108\u001a\u00020\u0013H\u0016¢\u0006\u0004\b8\u0010\u0017J\u000f\u00109\u001a\u00020\u0013H\u0016¢\u0006\u0004\b9\u0010\u0017J\u0017\u0010;\u001a\u00020:2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0013H\u0016¢\u0006\u0004\b=\u0010\u0017J\u0017\u0010?\u001a\u00020\u00132\u0006\u00104\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010IR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR \u0010V\u001a\b\u0012\u0004\u0012\u00020S0R8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010T\u001a\u0004\bA\u0010UR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00110W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010XR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110R8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u0010T\u001a\u0004\bO\u0010UR \u0010]\u001a\b\u0012\u0004\u0012\u00020>0Z8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010[\u001a\u0004\bG\u0010\\R \u0010^\u001a\b\u0012\u0004\u0012\u00020\u001b0Z8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u0010[\u001a\u0004\bC\u0010\\R\u0016\u0010a\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010e\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010g\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010%R\u0016\u0010j\u001a\u00020h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010\u001dR \u0010n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\n0k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010q\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010t\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u001c\u0010x\u001a\b\u0012\u0004\u0012\u00020v0u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010mR\u0016\u0010z\u001a\u00020h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010\u001dR\u0016\u0010|\u001a\u00020h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010\u001dR\u001d\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u0002030}8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0017\u0010\u0081\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010%R\u0018\u0010\u0083\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010%R\u0017\u0010\u0084\u0001\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010sR\u0017\u0010\u0085\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010%R\u0016\u0010\u0087\u0001\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010)R\u0017\u0010\u008a\u0001\u001a\u00030\u0088\u00018VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bK\u0010\u0089\u0001R\u0015\u0010\u008b\u0001\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010)¨\u0006\u008c\u0001"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/stories/a;", "Lc5/h;", "Ld5/c;", "dataSource", "Ld5/d;", "observer", "Le5/d;", "config", "Lc5/o;", "scheduler", "Lkotlin/Function0;", "", "timeProvider", "<init>", "(Ld5/c;Ld5/d;Le5/d;Lc5/o;Lt7/a;)V", "", "request", "Le5/e;", "content", "Le7/E;", "H", "(Ljava/lang/Object;Le5/e;)V", "K", "()V", "revision", "E", "(J)V", "Ld5/a;", "direction", "I", "(Ld5/a;)V", "delayMs", "z", "A", "B", "Lcom/adguard/mobile/multikit/common/ui/stories/c;", "newState", "J", "(Lcom/adguard/mobile/multikit/common/ui/stories/c;)J", "C", "D", "()J", "effect", "x", "(Lt7/a;)V", "G", "Landroid/os/Bundle;", "arguments", "h", "(Landroid/os/Bundle;)V", "start", "Lc5/l;", "reason", "l", "(Lc5/l;)V", "j", "next", "previous", "", "k", "(Ld5/a;)Z", "e", "Ld5/b;", IntegerTokenConverter.CONVERTER_KEY, "(Ld5/b;)V", "a", "Ld5/c;", "b", "Ld5/d;", "c", "Le5/d;", DateTokenConverter.CONVERTER_KEY, "Lc5/o;", "Lt7/a;", "Lc5/n;", "f", "Lc5/n;", "_playback", "Landroid/os/Handler;", "g", "Landroid/os/Handler;", "mainHandler", "Landroidx/lifecycle/LiveData;", "Le5/c;", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "playback", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "_content", "Lg5/l;", "Lg5/l;", "()Lg5/l;", "closeEvents", "groupChangeRequests", "m", "Lcom/adguard/mobile/multikit/common/ui/stories/c;", "playbackState", "Lc5/p;", "n", "Lc5/p;", "position", "o", "publication", "", "p", "publicationDepth", "", "q", "Ljava/util/List;", "deferredEffects", "r", "Ljava/lang/Object;", "loadingRequest", "s", "Z", "pageShownPending", "", "Le5/a;", "t", "groups", "u", "groupIndex", "v", "pageIndex", "", "w", "Ljava/util/Set;", "pauseReasons", "timeLeftMs", "y", "timerStartedAtMs", "timerArmed", "timerGeneration", "F", "remainingMs", "", "()F", "pageProgress", "pageDurationMs", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DefaultStoriesPlayer implements StoriesPlayer {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public long timerGeneration;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final StoryViewerDataSource dataSource;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final StoryViewerObserver observer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final StoryViewerConfig config;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final StoryPlaybackScheduler scheduler;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final InterfaceC10177a<Long> timeProvider;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final StoryPlaybackLiveData _playback;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Handler mainHandler;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final LiveData<StoryPlaybackSnapshot> playback;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final MutableLiveData<StoryViewerContent> _content;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final LiveData<StoryViewerContent> content;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final RealTimeLiveData<StoryViewerCloseReason> closeEvents;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final RealTimeLiveData<StoryGroupChangeDirection> groupChangeRequests;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public StoryPlaybackState playbackState;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public StoryPosition position;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public long publication;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public int publicationDepth;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final List<InterfaceC10177a<Unit>> deferredEffects;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public Object loadingRequest;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public boolean pageShownPending;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public List<StoryGroupDescriptor> groups;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public int groupIndex;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public int pageIndex;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public Set<? extends StoryPauseReason> pauseReasons;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public long timeLeftMs;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public long timerStartedAtMs;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public boolean timerArmed;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.a$a */
    /* JADX INFO: compiled from: DefaultStoriesPlayer.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f25385e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DefaultStoriesPlayer f25386i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j10, DefaultStoriesPlayer defaultStoriesPlayer) {
            super(0);
            this.f25385e = j10;
            this.f25386i = defaultStoriesPlayer;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f25385e == this.f25386i.timerGeneration && this.f25386i.timerArmed && Intrinsics3.m34262b(this.f25386i.playbackState, StoryPlaybackState.a.f25410a)) {
                this.f25386i.timeLeftMs = 0L;
                this.f25386i.timerArmed = false;
                this.f25386i.next();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.a$b */
    /* JADX INFO: compiled from: DefaultStoriesPlayer.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f25388i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j10) {
            super(0);
            this.f25388i = j10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (DefaultStoriesPlayer.this.publication == this.f25388i) {
                StoryPlaybackState storyPlaybackState = DefaultStoriesPlayer.this.playbackState;
                StoryPlaybackState.a aVar = StoryPlaybackState.a.f25410a;
                if (Intrinsics3.m34262b(storyPlaybackState, aVar)) {
                    DefaultStoriesPlayer defaultStoriesPlayer = DefaultStoriesPlayer.this;
                    defaultStoriesPlayer.m24117z(defaultStoriesPlayer.timeLeftMs);
                    if (DefaultStoriesPlayer.this.publication == this.f25388i && Intrinsics3.m34262b(DefaultStoriesPlayer.this.playbackState, aVar)) {
                        DefaultStoriesPlayer.this.m24111G();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.a$c */
    /* JADX INFO: compiled from: DefaultStoriesPlayer.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Le5/e;", "content", "Le7/E;", "a", "(Le5/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<StoryViewerContent, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Object f25390i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Object obj) {
            super(1);
            this.f25390i = obj;
        }

        /* JADX INFO: renamed from: a */
        public final void m24118a(StoryViewerContent content) {
            Intrinsics3.m34267g(content, "content");
            DefaultStoriesPlayer.this.m24112H(this.f25390i, content);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StoryViewerContent storyViewerContent) {
            m24118a(storyViewerContent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.a$d */
    /* JADX INFO: compiled from: DefaultStoriesPlayer.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f25392i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ StoryPlaybackState f25393j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j10, StoryPlaybackState storyPlaybackState) {
            super(0);
            this.f25392i = j10;
            this.f25393j = storyPlaybackState;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (DefaultStoriesPlayer.this.publication == this.f25392i && Intrinsics3.m34262b(DefaultStoriesPlayer.this.playbackState, this.f25393j)) {
                DefaultStoriesPlayer.this.m24111G();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.a$e */
    /* JADX INFO: compiled from: DefaultStoriesPlayer.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f25395i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ StoryGroupChangeDirection f25396j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j10, StoryGroupChangeDirection storyGroupChangeDirection) {
            super(0);
            this.f25395i = j10;
            this.f25396j = storyGroupChangeDirection;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (DefaultStoriesPlayer.this.publication == this.f25395i && Intrinsics3.m34262b(DefaultStoriesPlayer.this.playbackState, StoryPlaybackState.e.f25414a)) {
                DefaultStoriesPlayer.this.mo16175b().setValue(this.f25396j);
            }
        }
    }

    public DefaultStoriesPlayer(StoryViewerDataSource dataSource, StoryViewerObserver storyViewerObserver, StoryViewerConfig config, StoryPlaybackScheduler scheduler, InterfaceC10177a<Long> timeProvider) {
        Intrinsics3.m34267g(dataSource, "dataSource");
        Intrinsics3.m34267g(config, "config");
        Intrinsics3.m34267g(scheduler, "scheduler");
        Intrinsics3.m34267g(timeProvider, "timeProvider");
        this.dataSource = dataSource;
        this.observer = storyViewerObserver;
        this.config = config;
        this.scheduler = scheduler;
        this.timeProvider = timeProvider;
        StoryPlaybackLiveData storyPlaybackLiveData = new StoryPlaybackLiveData();
        this._playback = storyPlaybackLiveData;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.playback = storyPlaybackLiveData;
        MutableLiveData<StoryViewerContent> mutableLiveData = new MutableLiveData<>();
        this._content = mutableLiveData;
        this.content = mutableLiveData;
        this.closeEvents = new RealTimeLiveData<>();
        this.groupChangeRequests = new RealTimeLiveData<>();
        this.playbackState = StoryPlaybackState.c.f25412a;
        this.deferredEffects = new ArrayList();
        this.groups = Collections4.m28624m();
        this.pauseReasons = Sets2.m28321d();
        this.timeLeftMs = config.getPageDurationMs();
    }

    /* JADX INFO: renamed from: y */
    public static final void m24104y(InterfaceC10177a effect) {
        Intrinsics3.m34267g(effect, "$effect");
        effect.invoke();
    }

    /* JADX INFO: renamed from: A */
    public final void m24105A() {
        this.timerGeneration++;
        this.scheduler.cancel();
        this.timerArmed = false;
    }

    /* JADX INFO: renamed from: B */
    public final void m24106B() {
        if (this.timerArmed) {
            long jM24110F = m24110F();
            m24105A();
            this.timeLeftMs = jM24110F;
        }
    }

    /* JADX INFO: renamed from: C */
    public final long m24107C(StoryPlaybackState newState) {
        this.position = new StoryPosition(this.groupIndex, this.pageIndex, this.groups.size());
        this.playbackState = newState;
        return m24108D();
    }

    /* JADX INFO: renamed from: D */
    public final long m24108D() {
        long j10 = this.publication + 1;
        this.publication = j10;
        this.publicationDepth++;
        try {
            this._playback.setValue(new StoryPlaybackSnapshot(this.position, this.playbackState));
            int i10 = this.publicationDepth - 1;
            this.publicationDepth = i10;
            if (i10 == 0 && !this._playback.m16188b()) {
                List listM28194Z0 = _Collections.m28194Z0(this.deferredEffects);
                this.deferredEffects.clear();
                Iterator it = listM28194Z0.iterator();
                while (it.hasNext()) {
                    ((InterfaceC10177a) it.next()).invoke();
                }
            }
            return j10;
        } catch (Throwable th) {
            this.publicationDepth--;
            throw th;
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m24109E(long revision) {
        m24116x(new b(revision));
    }

    /* JADX INFO: renamed from: F */
    public long m24110F() {
        return this.timerArmed ? _Ranges.m40820d(this.timeLeftMs - (this.timeProvider.invoke().longValue() - this.timerStartedAtMs), 0L) : this.timeLeftMs;
    }

    /* JADX INFO: renamed from: G */
    public final void m24111G() {
        StoryGroupDescriptor storyGroupDescriptor;
        List<StoryPageDescriptor> listM27617a;
        StoryPageDescriptor storyPageDescriptor;
        String pageKey;
        if (!this.pageShownPending || Intrinsics3.m34262b(this.playbackState, StoryPlaybackState.b.f25411a) || (storyGroupDescriptor = (StoryGroupDescriptor) _Collections.m28217o0(this.groups, this.groupIndex)) == null || (listM27617a = storyGroupDescriptor.m27617a()) == null || (storyPageDescriptor = (StoryPageDescriptor) _Collections.m28217o0(listM27617a, this.pageIndex)) == null || (pageKey = storyPageDescriptor.getPageKey()) == null) {
            return;
        }
        this.pageShownPending = false;
        StoryViewerObserver storyViewerObserver = this.observer;
        if (storyViewerObserver != null) {
            storyViewerObserver.mo26390a(this.groupIndex, this.pageIndex, pageKey);
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m24112H(Object request, StoryViewerContent content) {
        if (this.loadingRequest != request || Intrinsics3.m34262b(this.playbackState, StoryPlaybackState.b.f25411a)) {
            return;
        }
        this.loadingRequest = null;
        if (!content.m27624a().isEmpty()) {
            List<StoryGroupDescriptor> listM27624a = content.m27624a();
            if (!(listM27624a instanceof Collection) || !listM27624a.isEmpty()) {
                Iterator<T> it = listM27624a.iterator();
                while (it.hasNext()) {
                    if (((StoryGroupDescriptor) it.next()).m27617a().isEmpty()) {
                    }
                }
            }
            this.groups = content.m27624a();
            this.groupIndex = _Ranges.m40826j(content.getInitialGroupIndex(), 0, this.groups.size() - 1);
            this.pageIndex = 0;
            this.timeLeftMs = this.config.getPageDurationMs();
            m24107C(this.playbackState);
            if (Intrinsics3.m34262b(this.playbackState, StoryPlaybackState.b.f25411a)) {
                return;
            }
            this._content.setValue(content);
            return;
        }
        mo16182i(StoryViewerCloseReason.EmptyContent);
    }

    /* JADX INFO: renamed from: I */
    public final void m24113I(StoryGroupChangeDirection direction) {
        m24106B();
        m24116x(new e(m24114J(StoryPlaybackState.e.f25414a), direction));
    }

    /* JADX INFO: renamed from: J */
    public final long m24114J(StoryPlaybackState newState) {
        this.playbackState = newState;
        return m24108D();
    }

    /* JADX INFO: renamed from: K */
    public final void m24115K() {
        m24105A();
        this.timeLeftMs = this.config.getPageDurationMs();
        this.pageShownPending = true;
        m24109E(m24107C(StoryPlaybackState.a.f25410a));
    }

    @Override // p292c5.StoriesPlayer
    /* JADX INFO: renamed from: a */
    public LiveData<StoryPlaybackSnapshot> mo16174a() {
        return this.playback;
    }

    @Override // p292c5.StoriesPlayer
    /* JADX INFO: renamed from: b */
    public RealTimeLiveData<StoryGroupChangeDirection> mo16175b() {
        return this.groupChangeRequests;
    }

    @Override // p292c5.StoriesPlayer
    /* JADX INFO: renamed from: c */
    public long mo16176c() {
        return this.config.getPageDurationMs();
    }

    @Override // p292c5.StoriesPlayer
    /* JADX INFO: renamed from: d */
    public RealTimeLiveData<StoryViewerCloseReason> mo16177d() {
        return this.closeEvents;
    }

    @Override // p292c5.StoriesPlayer
    /* JADX INFO: renamed from: e */
    public void mo16178e() {
        if (Intrinsics3.m34262b(this.playbackState, StoryPlaybackState.b.f25411a) || Intrinsics3.m34262b(this.playbackState, StoryPlaybackState.c.f25412a)) {
            return;
        }
        if (this.timeLeftMs == 0 && !this.timerArmed) {
            this.timeLeftMs = this.config.getPageDurationMs();
        }
        StoryPlaybackState storyPlaybackState = this.playbackState;
        if (storyPlaybackState instanceof StoryPlaybackState.Paused) {
            mo16183j(StoryPauseReason.PagerDrag);
        } else if (Intrinsics3.m34262b(storyPlaybackState, StoryPlaybackState.e.f25414a)) {
            m24109E(m24114J(StoryPlaybackState.a.f25410a));
        }
    }

    @Override // p292c5.StoriesPlayer
    /* JADX INFO: renamed from: f */
    public float mo16179f() {
        if (this.config.getPageDurationMs() > 0) {
            return _Ranges.m40825i(1.0f - (m24110F() / this.config.getPageDurationMs()), 0.0f, 1.0f);
        }
        return 0.0f;
    }

    @Override // p292c5.StoriesPlayer
    /* JADX INFO: renamed from: g */
    public LiveData<StoryViewerContent> mo16180g() {
        return this.content;
    }

    @Override // p292c5.StoriesPlayer
    /* JADX INFO: renamed from: h */
    public void mo16181h(Bundle arguments) throws Exception {
        if ((!this.groups.isEmpty()) || this.loadingRequest != null || Intrinsics3.m34262b(this.playbackState, StoryPlaybackState.b.f25411a)) {
            return;
        }
        Object obj = new Object();
        this.loadingRequest = obj;
        try {
            this.dataSource.mo26389a(arguments, new c(obj));
        } catch (Exception e10) {
            if (this.loadingRequest != obj) {
                throw e10;
            }
            this.loadingRequest = null;
            mo16182i(StoryViewerCloseReason.EmptyContent);
        }
    }

    @Override // p292c5.StoriesPlayer
    /* JADX INFO: renamed from: i */
    public void mo16182i(StoryViewerCloseReason reason) {
        Intrinsics3.m34267g(reason, "reason");
        StoryPlaybackState storyPlaybackState = this.playbackState;
        StoryPlaybackState.b bVar = StoryPlaybackState.b.f25411a;
        if (Intrinsics3.m34262b(storyPlaybackState, bVar)) {
            return;
        }
        this.loadingRequest = null;
        this.pageShownPending = false;
        m24106B();
        m24105A();
        m24114J(bVar);
        mo16177d().setValue(reason);
        StoryViewerObserver storyViewerObserver = this.observer;
        if (storyViewerObserver != null) {
            storyViewerObserver.mo26391b(reason);
        }
    }

    @Override // p292c5.StoriesPlayer
    /* JADX INFO: renamed from: j */
    public void mo16183j(StoryPauseReason reason) {
        Intrinsics3.m34267g(reason, "reason");
        if (Intrinsics3.m34262b(this.playbackState, StoryPlaybackState.b.f25411a) || !this.pauseReasons.contains(reason)) {
            return;
        }
        Set<? extends StoryPauseReason> setM28328k = _Sets.m28328k(this.pauseReasons, reason);
        this.pauseReasons = setM28328k;
        if (this.playbackState instanceof StoryPlaybackState.Paused) {
            if (!setM28328k.isEmpty()) {
                m24114J(new StoryPlaybackState.Paused(this.pauseReasons));
            } else {
                m24109E(m24114J(StoryPlaybackState.a.f25410a));
            }
        }
    }

    @Override // p292c5.StoriesPlayer
    /* JADX INFO: renamed from: k */
    public boolean mo16184k(StoryGroupChangeDirection direction) {
        Intrinsics3.m34267g(direction, "direction");
        StoryPlaybackState storyPlaybackState = this.playbackState;
        if (!Intrinsics3.m34262b(storyPlaybackState, StoryPlaybackState.c.f25412a) && !Intrinsics3.m34262b(storyPlaybackState, StoryPlaybackState.b.f25411a)) {
            int i10 = direction == StoryGroupChangeDirection.Next ? this.groupIndex + 1 : this.groupIndex - 1;
            if (i10 >= 0 && i10 < this.groups.size()) {
                m24105A();
                this.groupIndex = i10;
                this.pageIndex = 0;
                this.timeLeftMs = this.config.getPageDurationMs();
                Set<? extends StoryPauseReason> setM28328k = _Sets.m28328k(this.pauseReasons, StoryPauseReason.PagerDrag);
                this.pauseReasons = setM28328k;
                this.pageShownPending = true;
                StoryPlaybackState paused = setM28328k.isEmpty() ? StoryPlaybackState.a.f25410a : new StoryPlaybackState.Paused(this.pauseReasons);
                long jM24107C = m24107C(paused);
                if (Intrinsics3.m34262b(paused, StoryPlaybackState.a.f25410a)) {
                    m24109E(jM24107C);
                } else {
                    m24116x(new d(jM24107C, paused));
                }
                return true;
            }
        }
        return false;
    }

    @Override // p292c5.StoriesPlayer
    /* JADX INFO: renamed from: l */
    public void mo16185l(StoryPauseReason reason) {
        Intrinsics3.m34267g(reason, "reason");
        if (Intrinsics3.m34262b(this.playbackState, StoryPlaybackState.b.f25411a) || this.pauseReasons.contains(reason)) {
            return;
        }
        this.pauseReasons = _Sets.m28330m(this.pauseReasons, reason);
        StoryPlaybackState storyPlaybackState = this.playbackState;
        if (Intrinsics3.m34262b(storyPlaybackState, StoryPlaybackState.a.f25410a) || Intrinsics3.m34262b(storyPlaybackState, StoryPlaybackState.e.f25414a)) {
            m24106B();
            m24114J(new StoryPlaybackState.Paused(this.pauseReasons));
        } else if (storyPlaybackState instanceof StoryPlaybackState.Paused) {
            m24114J(new StoryPlaybackState.Paused(this.pauseReasons));
        }
    }

    @Override // p292c5.StoriesPlayer
    public void next() {
        List<StoryPageDescriptor> listM27617a;
        if (Intrinsics3.m34262b(this.playbackState, StoryPlaybackState.a.f25410a)) {
            StoryGroupDescriptor storyGroupDescriptor = (StoryGroupDescriptor) _Collections.m28217o0(this.groups, this.groupIndex);
            if (storyGroupDescriptor == null || (listM27617a = storyGroupDescriptor.m27617a()) == null) {
                mo16182i(StoryViewerCloseReason.EmptyContent);
                return;
            }
            if (this.pageIndex < listM27617a.size() - 1) {
                this.pageIndex++;
                m24115K();
            } else if (this.groupIndex < this.groups.size() - 1) {
                m24113I(StoryGroupChangeDirection.Next);
            } else {
                mo16182i(StoryViewerCloseReason.ContentExhausted);
            }
        }
    }

    @Override // p292c5.StoriesPlayer
    public void previous() {
        if (Intrinsics3.m34262b(this.playbackState, StoryPlaybackState.a.f25410a)) {
            int i10 = this.pageIndex;
            if (i10 > 0) {
                this.pageIndex = i10 - 1;
                m24115K();
            } else if (this.groupIndex > 0) {
                m24113I(StoryGroupChangeDirection.Previous);
            } else {
                mo16182i(StoryViewerCloseReason.ContentExhausted);
            }
        }
    }

    @Override // p292c5.StoriesPlayer
    public void start() {
        if (!Intrinsics3.m34262b(this.playbackState, StoryPlaybackState.c.f25412a) || this.groups.isEmpty()) {
            return;
        }
        this.pageShownPending = true;
        StoryPlaybackState paused = this.pauseReasons.isEmpty() ? StoryPlaybackState.a.f25410a : new StoryPlaybackState.Paused(this.pauseReasons);
        long jM24114J = m24114J(paused);
        if (Intrinsics3.m34262b(paused, StoryPlaybackState.a.f25410a)) {
            m24109E(jM24114J);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m24116x(final InterfaceC10177a<Unit> effect) {
        if (this.publicationDepth > 0) {
            this.deferredEffects.add(effect);
        } else if (this._playback.m16188b()) {
            this.mainHandler.post(new Runnable() { // from class: c5.a
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultStoriesPlayer.m24104y(effect);
                }
            });
        } else {
            effect.invoke();
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m24117z(long delayMs) {
        m24105A();
        this.timerArmed = true;
        this.timerStartedAtMs = this.timeProvider.invoke().longValue();
        this.scheduler.mo16173a(_Ranges.m40820d(delayMs, 1L), new a(this.timerGeneration, this));
    }
}
