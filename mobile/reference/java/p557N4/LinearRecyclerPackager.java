package p557N4;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.adguard.mobile.multikit.common.p300ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager;
import p323e7.NoWhenBranchMatchedException;
import p407m3.Bus;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N4.J, reason: use source file name */
/* JADX INFO: compiled from: LinearRecyclerPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"LN4/J;", "LN4/a;", "Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "LN4/T;", "orientation", "Lm3/e;", "bus", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lm3/e;)V", "LN4/P;", "adapter", "S", "(LN4/P;)Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;", "k", "Landroidx/recyclerview/widget/RecyclerView;", "l", "LN4/T;", "m", "Lm3/e;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LinearRecyclerPackager extends AbstractRecyclerPackager<LinearRecyclerLayoutManager> {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final RecyclerView recycler;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final RecyclerOrientation orientation;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: N4.J$a */
    /* JADX INFO: compiled from: LinearRecyclerPackager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f7402a;

        static {
            int[] iArr = new int[RecyclerOrientation.values().length];
            try {
                iArr[RecyclerOrientation.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecyclerOrientation.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f7402a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearRecyclerPackager(RecyclerView recycler, RecyclerOrientation orientation, Bus bus) {
        super(recycler, bus);
        Intrinsics3.m34267g(recycler, "recycler");
        Intrinsics3.m34267g(orientation, "orientation");
        Intrinsics3.m34267g(bus, "bus");
        this.recycler = recycler;
        this.orientation = orientation;
        this.bus = bus;
    }

    @Override // p557N4.AbstractRecyclerPackager
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public LinearRecyclerLayoutManager mo8582k(RecyclerAdapter adapter) {
        Intrinsics3.m34267g(adapter, "adapter");
        int i10 = a.f7402a[this.orientation.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        Context context = this.recycler.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        LinearRecyclerLayoutManager linearRecyclerLayoutManager = new LinearRecyclerLayoutManager(context, i11);
        linearRecyclerLayoutManager.m23952i(adapter.getHasAnchor());
        return linearRecyclerLayoutManager;
    }
}
