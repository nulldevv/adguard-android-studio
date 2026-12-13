package p505v2;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: v2.o, reason: use source file name */
/* JADX INFO: compiled from: PageLoadingState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0007\tB\u001b\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n\u0082\u0001\u0002\u000b\f¨\u0006\r"}, m34209d2 = {"Lv2/o;", "", "", "url", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Lv2/o$a;", "Lv2/o$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class PageLoadingState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String url;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String title;

    /* JADX INFO: renamed from: v2.o$a */
    /* JADX INFO: compiled from: PageLoadingState.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lv2/o$a;", "Lv2/o;", "", "url", "title", "", "progress", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "c", "I", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends PageLoadingState {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final int progress;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String url, String str, int i10) {
            super(url, str, null);
            Intrinsics3.m34267g(url, "url");
            this.progress = i10;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getProgress() {
            return this.progress;
        }
    }

    /* JADX INFO: renamed from: v2.o$b */
    /* JADX INFO: compiled from: PageLoadingState.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lv2/o$b;", "Lv2/o;", "", "url", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends PageLoadingState {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String url, String str) {
            super(url, str, null);
            Intrinsics3.m34267g(url, "url");
        }
    }

    public /* synthetic */ PageLoadingState(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public PageLoadingState(String str, String str2) {
        this.url = str;
        this.title = str2;
    }
}
