package p557N4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.HashMap;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p026C5.C0280c;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: N4.e0, reason: use source file name */
/* JADX INFO: compiled from: UniversalViewHolder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0002\u000b\u000fB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R0\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t`\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00060\u000eR\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R!\u0010\u0018\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00140\u00138\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u001a"}, m34209d2 = {"LN4/e0;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parentView", "", "itemLayoutId", "<init>", "(Landroid/view/ViewGroup;I)V", "Ljava/util/HashMap;", "Landroid/view/View;", "Lkotlin/collections/HashMap;", "a", "Ljava/util/HashMap;", "viewsCache", "LN4/e0$a;", "b", "LN4/e0$a;", "()LN4/e0$a;", "assistant", "LC5/c;", "LN4/S;", "c", "LC5/c;", "()LC5/c;", "boundEntityHolder", DateTokenConverter.CONVERTER_KEY, "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UniversalViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e */
    public static final AsyncLoggerDecorator f7567e = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(UniversalViewHolder.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HashMap<Integer, View> viewsCache;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final a assistant;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final C0280c<AbstractC1350S<?>> boundEntityHolder;

    /* JADX INFO: renamed from: N4.e0$a */
    /* JADX INFO: compiled from: UniversalViewHolder.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\f\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m34209d2 = {"LN4/e0$a;", "", "<init>", "(LN4/e0;)V", "Landroid/view/View;", "V", "", "viewId", "b", "(I)Landroid/view/View;", "a", "()I", "adapterPosition", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final int m8777a() {
            return UniversalViewHolder.this.getAdapterPosition();
        }

        /* JADX INFO: renamed from: b */
        public final <V extends View> V m8778b(@IdRes int viewId) {
            V v10 = (V) UniversalViewHolder.this.viewsCache.get(Integer.valueOf(viewId));
            if (v10 != null) {
                return v10;
            }
            V v11 = (V) UniversalViewHolder.this.itemView.findViewById(viewId);
            if (v11 == null) {
                return null;
            }
            UniversalViewHolder universalViewHolder = UniversalViewHolder.this;
            universalViewHolder.viewsCache.put(Integer.valueOf(viewId), v11);
            return v11;
        }
    }

    /* JADX INFO: renamed from: N4.e0$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: UniversalViewHolder.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u0007*\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"LN4/e0$b;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "", "layoutId", "Landroid/view/View;", "b", "(Landroid/view/ViewGroup;I)Landroid/view/View;", "LC3/a;", "LOG", "LC3/a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final View m8780b(ViewGroup viewGroup, @LayoutRes int i10) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i10, viewGroup, false);
            Intrinsics3.m34266f(viewInflate, "inflate(...)");
            return viewInflate;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UniversalViewHolder(ViewGroup parentView, @LayoutRes int i10) {
        super(INSTANCE.m8780b(parentView, i10));
        Intrinsics3.m34267g(parentView, "parentView");
        this.viewsCache = new HashMap<>();
        this.assistant = new a();
        this.boundEntityHolder = new C0280c<>(null);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final a getAssistant() {
        return this.assistant;
    }

    /* JADX INFO: renamed from: c */
    public final C0280c<AbstractC1350S<?>> m8776c() {
        return this.boundEntityHolder;
    }
}
