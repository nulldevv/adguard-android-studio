package androidx.core.util;

import p426r6.Continuation;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: androidx.core.util.AndroidXConsumerKt, reason: use source file name */
/* JADX INFO: compiled from: AndroidXConsumer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"T", "Lr6/d;", "Landroidx/core/util/Consumer;", "asAndroidXConsumer", "(Lr6/d;)Landroidx/core/util/Consumer;", "core-ktx_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class AndroidXConsumer {
    public static final <T> Consumer<T> asAndroidXConsumer(Continuation<? super T> continuation) {
        return new ContinuationConsumer(continuation);
    }
}
