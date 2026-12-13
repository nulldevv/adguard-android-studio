package p413q3;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q3.b, reason: use source file name */
/* JADX INFO: compiled from: AdaptationResult.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m19802d2 = {"Lq3/b;", "", "<init>", "()V", "a", "b", "c", "Lq3/b$a;", "Lq3/b$b;", "Lq3/b$c;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class AdaptationResult {

    /* JADX INFO: renamed from: q3.b$a */
    /* JADX INFO: compiled from: AdaptationResult.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lq3/b$a;", "Lq3/b;", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a extends AdaptationResult {

        /* JADX INFO: renamed from: a */
        public static final a f19660a = new a();

        public a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: q3.b$b */
    /* JADX INFO: compiled from: AdaptationResult.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lq3/b$b;", "Lq3/b;", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b extends AdaptationResult {

        /* JADX INFO: renamed from: a */
        public static final b f19661a = new b();

        public b() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: q3.b$c */
    /* JADX INFO: compiled from: AdaptationResult.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"Lq3/b$c;", "Lq3/b;", "", "description", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getDescription", "()Ljava/lang/String;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c extends AdaptationResult {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String description;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String description) {
            super(null);
            Intrinsics.m19859f(description, "description");
            this.description = description;
        }
    }

    public AdaptationResult() {
    }

    public /* synthetic */ AdaptationResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
