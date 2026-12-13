package p419n4;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: n4.b, reason: use source file name */
/* JADX INFO: compiled from: AdaptationResult.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m34209d2 = {"Ln4/b;", "", "<init>", "()V", "a", "b", "c", "Ln4/b$a;", "Ln4/b$b;", "Ln4/b$c;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AdaptationResult {

    /* JADX INFO: renamed from: n4.b$a */
    /* JADX INFO: compiled from: AdaptationResult.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Ln4/b$a;", "Ln4/b;", "<init>", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends AdaptationResult {

        /* JADX INFO: renamed from: a */
        public static final a f37562a = new a();

        public a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: n4.b$b */
    /* JADX INFO: compiled from: AdaptationResult.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Ln4/b$b;", "Ln4/b;", "<init>", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends AdaptationResult {

        /* JADX INFO: renamed from: a */
        public static final b f37563a = new b();

        public b() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: n4.b$c */
    /* JADX INFO: compiled from: AdaptationResult.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Ln4/b$c;", "Ln4/b;", "", "description", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getDescription", "()Ljava/lang/String;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends AdaptationResult {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String description;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String description) {
            super(null);
            Intrinsics3.m34267g(description, "description");
            this.description = description;
        }
    }

    public AdaptationResult() {
    }

    public /* synthetic */ AdaptationResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
