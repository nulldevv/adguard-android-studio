package p145O4;

import java.util.concurrent.atomic.AtomicInteger;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: O4.f, reason: use source file name */
/* JADX INFO: compiled from: SpaceIdFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \n2\u00020\u0001:\u0002\u0005\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\b¨\u0006\u000b"}, m34209d2 = {"LO4/f;", "", "<init>", "()V", "LO4/e;", "a", "()LO4/e;", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "idCounter", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SpaceIdFactory {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AtomicInteger idCounter;

    /* JADX INFO: renamed from: O4.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SpaceIdFactory.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"LO4/f$a;", "", "<init>", "()V", "LO4/f;", "a", "()LO4/f;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final SpaceIdFactory m9229a() {
            return new SpaceIdFactory(null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: O4.f$b */
    /* JADX INFO: compiled from: SpaceIdFactory.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LO4/f$b;", "LO4/e;", "", "value", "<init>", "(I)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends SpaceId {
        public b(int i10) {
            super(i10);
        }
    }

    public /* synthetic */ SpaceIdFactory(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public final SpaceId m9228a() {
        return new b(this.idCounter.getAndIncrement());
    }

    public SpaceIdFactory() {
        this.idCounter = new AtomicInteger(0);
    }
}
