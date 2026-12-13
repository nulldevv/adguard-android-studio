package io.sentry.android.replay.util;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: io.sentry.android.replay.util.o, reason: use source file name */
/* JADX INFO: compiled from: TextLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\tJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m19802d2 = {"Lio/sentry/android/replay/util/o;", "", "", "line", TypedValues.Cycle.S_WAVE_OFFSET, "", "b", "(II)F", "h", "(I)I", "g", "a", "c", DateTokenConverter.CONVERTER_KEY, "e", "()I", "lineCount", "f", "()Ljava/lang/Integer;", "dominantTextColor", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
public interface TextLayout {
    /* JADX INFO: renamed from: a */
    int mo17228a(int line);

    /* JADX INFO: renamed from: b */
    float mo17229b(int line, int offset);

    /* JADX INFO: renamed from: c */
    int mo17230c(int line);

    /* JADX INFO: renamed from: d */
    int mo17231d(int line);

    /* JADX INFO: renamed from: e */
    int mo17232e();

    /* JADX INFO: renamed from: f */
    Integer mo17233f();

    /* JADX INFO: renamed from: g */
    int mo17234g(int line);

    /* JADX INFO: renamed from: h */
    int mo17235h(int line);
}
