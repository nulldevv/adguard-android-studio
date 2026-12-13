package p255Z4;

import android.app.Activity;
import android.os.Bundle;
import p363i3.C8500g;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Z4.e, reason: use source file name */
/* JADX INFO: compiled from: DefaultNavigationFragmentActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LZ4/e;", "LZ4/l;", "Lkotlin/Function1;", "Landroid/app/Activity;", "", "navGraphIdLambda", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "navGraphId", "(I)V", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "r", "(Landroid/os/Bundle;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class DefaultNavigationFragmentActivity extends NavigationFragmentActivity {

    /* JADX INFO: renamed from: Z4.e$a */
    /* JADX INFO: compiled from: DefaultNavigationFragmentActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/app/Activity;", "it", "", "a", "(Landroid/app/Activity;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Activity, Integer> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f12672e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10) {
            super(1);
            this.f12672e = i10;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(Activity it) {
            Intrinsics3.m34267g(it, "it");
            return Integer.valueOf(this.f12672e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultNavigationFragmentActivity(Function1<? super Activity, Integer> navGraphIdLambda) {
        super(navGraphIdLambda, 0, 2, (DefaultConstructorMarker) null);
        Intrinsics3.m34267g(navGraphIdLambda, "navGraphIdLambda");
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: r */
    public void mo11517r(Bundle savedInstanceState) {
        super.mo11517r(savedInstanceState);
        setContentView(C8500g.f33298x);
    }

    public DefaultNavigationFragmentActivity(int i10) {
        this(new a(i10));
    }
}
