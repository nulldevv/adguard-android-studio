package p215X7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p267c8.MainDispatchers;
import p298e8.Dispatcher;
import p298e8.Dispatcher2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.T, reason: use source file name */
/* JADX INFO: compiled from: Dispatchers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\f\u0010\bR \u0010\u0011\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0006\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u0005\u0010\bR\u001a\u0010\u0015\u001a\u00020\u00128FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u000b\u0010\u0013¨\u0006\u0016"}, m19802d2 = {"LX7/T;", "", "<init>", "()V", "LX7/D;", "b", "LX7/D;", "a", "()LX7/D;", "getDefault$annotations", "Default", "c", "getUnconfined", "getUnconfined$annotations", "Unconfined", DateTokenConverter.CONVERTER_KEY, "getIO$annotations", "IO", "LX7/x0;", "()LX7/x0;", "getMain$annotations", "Main", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class Dispatchers {

    /* JADX INFO: renamed from: a */
    public static final Dispatchers f6430a = new Dispatchers();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final CoroutineDispatcher Default = Dispatcher2.f13099n;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final CoroutineDispatcher Unconfined = Unconfined.f6418e;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final CoroutineDispatcher IO = Dispatcher.f13097i;

    /* JADX INFO: renamed from: a */
    public static final CoroutineDispatcher m7875a() {
        return Default;
    }

    /* JADX INFO: renamed from: b */
    public static final CoroutineDispatcher m7876b() {
        return IO;
    }

    /* JADX INFO: renamed from: c */
    public static final MainCoroutineDispatcher m7877c() {
        return MainDispatchers.dispatcher;
    }
}
