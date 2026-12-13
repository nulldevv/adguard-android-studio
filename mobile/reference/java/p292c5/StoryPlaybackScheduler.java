package p292c5;

import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: c5.o, reason: use source file name */
/* JADX INFO: compiled from: StoryPlaybackScheduler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lc5/o;", "", "", "delayMs", "Lkotlin/Function0;", "Le7/E;", "action", "a", "(JLt7/a;)V", "cancel", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface StoryPlaybackScheduler {
    /* JADX INFO: renamed from: a */
    void mo16173a(long delayMs, InterfaceC10177a<Unit> action);

    void cancel();
}
