package p063G2;

import android.view.KeyEvent;
import com.adguard.android.p298ui.view.ConstructIEII;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: G2.b, reason: use source file name */
/* JADX INFO: compiled from: ConstructIEIIExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/view/ConstructIEII;", "Lkotlin/Function0;", "Le7/E;", "block", "a", "(Lcom/adguard/android/ui/view/ConstructIEII;Lt7/a;)V", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ConstructIEIIExtensions {

    /* JADX INFO: renamed from: G2.b$a */
    /* JADX INFO: compiled from: ConstructIEIIExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "actionId", "Landroid/view/KeyEvent;", "<anonymous parameter 1>", "", "a", "(ILandroid/view/KeyEvent;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<Integer, KeyEvent, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Unit> f2601e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC10177a<Unit> interfaceC10177a) {
            super(2);
            this.f2601e = interfaceC10177a;
        }

        /* JADX INFO: renamed from: a */
        public final Boolean m3747a(int i10, KeyEvent keyEvent) {
            boolean z9;
            if (i10 == 6) {
                this.f2601e.invoke();
                z9 = true;
            } else {
                z9 = false;
            }
            return Boolean.valueOf(z9);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Boolean mo40893invoke(Integer num, KeyEvent keyEvent) {
            return m3747a(num.intValue(), keyEvent);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m3746a(ConstructIEII constructIEII, InterfaceC10177a<Unit> block) {
        Intrinsics3.m34267g(constructIEII, "<this>");
        Intrinsics3.m34267g(block, "block");
        constructIEII.m23422t(new a(block));
    }
}
