package p090K;

import p238a3.JsonSerializer2;
import p453u3.AndroidZipperFactory;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: K.h, reason: use source file name */
/* JADX INFO: compiled from: TimelinePointIdentificationAssistantImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \f2\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m19802d2 = {"LK/h;", "LK/g;", "Lu3/b;", "zipperFactory", "La3/c;", "jsonSerializer", "<init>", "(Lu3/b;La3/c;)V", "a", "Lu3/b;", "b", "La3/c;", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TimelinePointIdentificationAssistantImpl implements TimelinePointIdentificationAssistant {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f2522d = LoggerFactory.f1319a.m1582b(Reflection.m19809b(TimelinePointIdentificationAssistantImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AndroidZipperFactory zipperFactory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    public TimelinePointIdentificationAssistantImpl(AndroidZipperFactory zipperFactory, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(zipperFactory, "zipperFactory");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.zipperFactory = zipperFactory;
        this.jsonSerializer = jsonSerializer;
    }
}
