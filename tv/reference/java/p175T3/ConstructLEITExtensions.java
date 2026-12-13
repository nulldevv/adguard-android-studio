package p175T3;

import android.view.KeyEvent;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructLEIT;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: T3.b, reason: use source file name */
/* JADX INFO: compiled from: ConstructLEITExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "Lkotlin/Function0;", "Lm6/E;", "block", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LB6/a;)V", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ConstructLEITExtensions {

    /* JADX INFO: renamed from: T3.b$a */
    /* JADX INFO: compiled from: ConstructLEITExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"", "actionId", "Landroid/view/KeyEvent;", "<anonymous parameter 1>", "", "a", "(ILandroid/view/KeyEvent;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<Integer, KeyEvent, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a<Unit> f5465e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0107a<Unit> interfaceC0107a) {
            super(2);
            this.f5465e = interfaceC0107a;
        }

        /* JADX INFO: renamed from: a */
        public final Boolean m6309a(int i9, KeyEvent keyEvent) {
            if (i9 != 6) {
                return Boolean.FALSE;
            }
            this.f5465e.invoke();
            return Boolean.TRUE;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Boolean mo26418invoke(Integer num, KeyEvent keyEvent) {
            return m6309a(num.intValue(), keyEvent);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m6308a(ConstructLEIT constructLEIT, InterfaceC0107a<Unit> block) {
        Intrinsics.m19859f(constructLEIT, "<this>");
        Intrinsics.m19859f(block, "block");
        constructLEIT.m12270n(new a(block));
    }
}
