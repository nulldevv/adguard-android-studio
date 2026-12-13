package p511L3;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager;
import p376m6.NoWhenBranchMatchedException;
import p402p2.Bus;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L3.k, reason: use source file name */
/* JADX INFO: compiled from: LinearRecyclerPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"LL3/k;", "LL3/a;", "Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "LL3/q;", "orientation", "Lp2/e;", "bus", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;LL3/q;Lp2/e;)V", "LL3/n;", "adapter", "A", "(LL3/n;)Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;", "h", "Landroidx/recyclerview/widget/RecyclerView;", IntegerTokenConverter.CONVERTER_KEY, "LL3/q;", "j", "Lp2/e;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LinearRecyclerPackager extends AbstractRecyclerPackager<LinearRecyclerLayoutManager> {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final RecyclerView recycler;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final RecyclerOrientation orientation;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: L3.k$a */
    /* JADX INFO: compiled from: LinearRecyclerPackager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2905a;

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
            f2905a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearRecyclerPackager(RecyclerView recycler, RecyclerOrientation orientation, Bus bus) {
        super(recycler, bus);
        Intrinsics.m19859f(recycler, "recycler");
        Intrinsics.m19859f(orientation, "orientation");
        Intrinsics.m19859f(bus, "bus");
        this.recycler = recycler;
        this.orientation = orientation;
        this.bus = bus;
    }

    @Override // p511L3.AbstractRecyclerPackager
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public LinearRecyclerLayoutManager mo3505g(RecyclerAdapter adapter) {
        Intrinsics.m19859f(adapter, "adapter");
        int i9 = a.f2905a[this.orientation.ordinal()];
        int i10 = 1;
        if (i9 == 1) {
            i10 = 0;
        } else if (i9 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        Context context = this.recycler.getContext();
        Intrinsics.m19858e(context, "getContext(...)");
        LinearRecyclerLayoutManager linearRecyclerLayoutManager = new LinearRecyclerLayoutManager(context, i10);
        linearRecyclerLayoutManager.m12017i(adapter.getHasAnchor());
        return linearRecyclerLayoutManager;
    }
}
