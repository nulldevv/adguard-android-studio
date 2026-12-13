package p511L3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.HashMap;
import p494y4.C7577c;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: L3.v, reason: use source file name */
/* JADX INFO: compiled from: UniversalViewHolder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0002\u000b\u000fB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R0\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t`\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00060\u000eR\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\u0011R!\u0010\u0018\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00140\u00138\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u000f\u0010\u0017¨\u0006\u001a"}, m19802d2 = {"LL3/v;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parentView", "", "itemLayoutId", "<init>", "(Landroid/view/ViewGroup;I)V", "Ljava/util/HashMap;", "Landroid/view/View;", "Lkotlin/collections/HashMap;", "a", "Ljava/util/HashMap;", "viewsCache", "LL3/v$a;", "b", "LL3/v$a;", "()LL3/v$a;", "assistant", "Ly4/c;", "LL3/p;", "c", "Ly4/c;", "()Ly4/c;", "boundEntityHolder", DateTokenConverter.CONVERTER_KEY, "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class UniversalViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e */
    public static final AsyncLoggerDecorator f2941e = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(UniversalViewHolder.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HashMap<Integer, View> viewsCache;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final a assistant;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final C7577c<RecyclerEntities3<?>> boundEntityHolder;

    /* JADX INFO: renamed from: L3.v$a */
    /* JADX INFO: compiled from: UniversalViewHolder.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m19802d2 = {"LL3/v$a;", "", "<init>", "(LL3/v;)V", "", "a", "()I", "adapterPosition", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final int m3596a() {
            return UniversalViewHolder.this.getAdapterPosition();
        }
    }

    /* JADX INFO: renamed from: L3.v$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: UniversalViewHolder.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u0007*\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"LL3/v$b;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "", "layoutId", "Landroid/view/View;", "b", "(Landroid/view/ViewGroup;I)Landroid/view/View;", "LF2/a;", "LOG", "LF2/a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final View m3598b(ViewGroup viewGroup, @LayoutRes int i9) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i9, viewGroup, false);
            Intrinsics.m19858e(viewInflate, "inflate(...)");
            return viewInflate;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UniversalViewHolder(ViewGroup parentView, @LayoutRes int i9) {
        super(INSTANCE.m3598b(parentView, i9));
        Intrinsics.m19859f(parentView, "parentView");
        this.viewsCache = new HashMap<>();
        this.assistant = new a();
        this.boundEntityHolder = new C7577c<>(null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getAssistant() {
        return this.assistant;
    }

    /* JADX INFO: renamed from: b */
    public final C7577c<RecyclerEntities3<?>> m3595b() {
        return this.boundEntityHolder;
    }
}
