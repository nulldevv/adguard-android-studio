package p292c5;

import android.os.Bundle;
import androidx.p562lifecycle.LiveData;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p310d5.StoryGroupChangeDirection;
import p310d5.StoryViewerCloseReason;
import p321e5.StoryPlaybackSnapshot;
import p321e5.StoryViewerContent;
import p343g5.RealTimeLiveData;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: c5.h, reason: use source file name */
/* JADX INFO: compiled from: StoriesPlayer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0004H&¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H&¢\u0006\u0004\b\u0015\u0010\bJ\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001cR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00160!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010#R\u0014\u0010*\u001a\u00020'8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, m34209d2 = {"Lc5/h;", "", "Landroid/os/Bundle;", "arguments", "Le7/E;", "h", "(Landroid/os/Bundle;)V", "start", "()V", "Lc5/l;", "reason", "l", "(Lc5/l;)V", "j", "next", "previous", "Ld5/a;", "direction", "", "k", "(Ld5/a;)Z", "e", "Ld5/b;", IntegerTokenConverter.CONVERTER_KEY, "(Ld5/b;)V", "Landroidx/lifecycle/LiveData;", "Le5/c;", "a", "()Landroidx/lifecycle/LiveData;", "playback", "Le5/e;", "g", "content", "Lg5/l;", DateTokenConverter.CONVERTER_KEY, "()Lg5/l;", "closeEvents", "b", "groupChangeRequests", "", "f", "()F", "pageProgress", "", "c", "()J", "pageDurationMs", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface StoriesPlayer {
    /* JADX INFO: renamed from: a */
    LiveData<StoryPlaybackSnapshot> mo16174a();

    /* JADX INFO: renamed from: b */
    RealTimeLiveData<StoryGroupChangeDirection> mo16175b();

    /* JADX INFO: renamed from: c */
    long mo16176c();

    /* JADX INFO: renamed from: d */
    RealTimeLiveData<StoryViewerCloseReason> mo16177d();

    /* JADX INFO: renamed from: e */
    void mo16178e();

    /* JADX INFO: renamed from: f */
    float mo16179f();

    /* JADX INFO: renamed from: g */
    LiveData<StoryViewerContent> mo16180g();

    /* JADX INFO: renamed from: h */
    void mo16181h(Bundle arguments);

    /* JADX INFO: renamed from: i */
    void mo16182i(StoryViewerCloseReason reason);

    /* JADX INFO: renamed from: j */
    void mo16183j(StoryPauseReason reason);

    /* JADX INFO: renamed from: k */
    boolean mo16184k(StoryGroupChangeDirection direction);

    /* JADX INFO: renamed from: l */
    void mo16185l(StoryPauseReason reason);

    void next();

    void previous();

    void start();
}
