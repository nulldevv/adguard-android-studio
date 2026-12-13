package com.adguard.mobile.multikit.common.p300ui.stories;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Set;
import p292c5.StoryPauseReason;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.c, reason: use source file name */
/* JADX INFO: compiled from: StoryPlaybackState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/stories/c;", "", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "Lcom/adguard/mobile/multikit/common/ui/stories/c$a;", "Lcom/adguard/mobile/multikit/common/ui/stories/c$b;", "Lcom/adguard/mobile/multikit/common/ui/stories/c$c;", "Lcom/adguard/mobile/multikit/common/ui/stories/c$d;", "Lcom/adguard/mobile/multikit/common/ui/stories/c$e;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface StoryPlaybackState {

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.c$a */
    /* JADX INFO: compiled from: StoryPlaybackState.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/stories/c$a;", "Lcom/adguard/mobile/multikit/common/ui/stories/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class a implements StoryPlaybackState {

        /* JADX INFO: renamed from: a */
        public static final a f25410a = new a();

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return -499303517;
        }

        public String toString() {
            return "Active";
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.c$b */
    /* JADX INFO: compiled from: StoryPlaybackState.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/stories/c$b;", "Lcom/adguard/mobile/multikit/common/ui/stories/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class b implements StoryPlaybackState {

        /* JADX INFO: renamed from: a */
        public static final b f25411a = new b();

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return -433873399;
        }

        public String toString() {
            return "Closed";
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.c$c */
    /* JADX INFO: compiled from: StoryPlaybackState.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/stories/c$c;", "Lcom/adguard/mobile/multikit/common/ui/stories/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class c implements StoryPlaybackState {

        /* JADX INFO: renamed from: a */
        public static final c f25412a = new c();

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return 634355633;
        }

        public String toString() {
            return "Idle";
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.c$d, reason: from toString */
    /* JADX INFO: compiled from: StoryPlaybackState.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/stories/c$d;", "Lcom/adguard/mobile/multikit/common/ui/stories/c;", "", "Lc5/l;", "reasons", "<init>", "(Ljava/util/Set;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Set;", "getReasons", "()Ljava/util/Set;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Paused implements StoryPlaybackState {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Set<StoryPauseReason> reasons;

        /* JADX WARN: Multi-variable type inference failed */
        public Paused(Set<? extends StoryPauseReason> reasons) {
            Intrinsics3.m34267g(reasons, "reasons");
            this.reasons = reasons;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Paused) && Intrinsics3.m34262b(this.reasons, ((Paused) other).reasons);
        }

        public int hashCode() {
            return this.reasons.hashCode();
        }

        public String toString() {
            return "Paused(reasons=" + this.reasons + ")";
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.c$e */
    /* JADX INFO: compiled from: StoryPlaybackState.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/stories/c$e;", "Lcom/adguard/mobile/multikit/common/ui/stories/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class e implements StoryPlaybackState {

        /* JADX INFO: renamed from: a */
        public static final e f25414a = new e();

        public boolean equals(Object other) {
            return this == other || (other instanceof e);
        }

        public int hashCode() {
            return 217642800;
        }

        public String toString() {
            return "Transitioning";
        }
    }
}
