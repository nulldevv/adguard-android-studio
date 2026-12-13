package p041E4;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E4.b, reason: use source file name */
/* JADX INFO: compiled from: RootState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, m19802d2 = {"LE4/b;", "", "<init>", "()V", "a", "b", "c", "LE4/b$a;", "LE4/b$c;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class RootState {

    /* JADX INFO: renamed from: E4.b$a */
    /* JADX INFO: compiled from: RootState.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"LE4/b$a;", "LE4/b;", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a extends RootState {

        /* JADX INFO: renamed from: a */
        public static final a f974a = new a();

        public a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: E4.b$b */
    /* JADX INFO: compiled from: RootState.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004"}, m19802d2 = {"LE4/b$b;", "", "a", "LE4/b$b$a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface b {

        /* JADX INFO: renamed from: E4.b$b$a */
        /* JADX INFO: compiled from: RootState.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"LE4/b$b$a;", "LE4/b$b;", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a implements b {

            /* JADX INFO: renamed from: a */
            public static final a f975a = new a();
        }
    }

    /* JADX INFO: renamed from: E4.b$c */
    /* JADX INFO: compiled from: RootState.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"LE4/b$c;", "LE4/b;", "LE4/b$b;", "rootType", "<init>", "(LE4/b$b;)V", "a", "LE4/b$b;", "getRootType", "()LE4/b$b;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c extends RootState {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final b rootType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b rootType) {
            super(null);
            Intrinsics.m19859f(rootType, "rootType");
            this.rootType = rootType;
        }
    }

    public RootState() {
    }

    public /* synthetic */ RootState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
