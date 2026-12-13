package io.sentry.android.replay;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.sentry.android.replay.t, reason: use source file name */
/* JADX INFO: compiled from: ModifierExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m34209d2 = {"Lio/sentry/android/replay/t;", "", "<init>", "()V", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "", "b", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "a", "()Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "SentryPrivacy", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class ModifierExtensions {

    /* JADX INFO: renamed from: a */
    public static final ModifierExtensions f35018a = new ModifierExtensions();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final SemanticsPropertyKey<String> SentryPrivacy = new SemanticsPropertyKey<>("SentryPrivacy", a.f35021e);

    /* JADX INFO: renamed from: c */
    public static final int f35020c = SemanticsPropertyKey.$stable;

    /* JADX INFO: renamed from: io.sentry.android.replay.t$a */
    /* JADX INFO: compiled from: ModifierExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "parentValue", "<anonymous parameter 1>", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class a extends Lambda implements Function2<String, String, String> {

        /* JADX INFO: renamed from: e */
        public static final a f35021e = new a();

        public a() {
            super(2);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String mo40893invoke(String str, String str2) {
            Intrinsics3.m34267g(str2, "<anonymous parameter 1>");
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public final SemanticsPropertyKey<String> m31399a() {
        return SentryPrivacy;
    }
}
