package p461r2;

import android.view.View;
import androidx.annotation.LayoutRes;
import com.adguard.android.p298ui.view.ConstructTTTS;
import p323e7.Unit;
import p461r2.C10057b;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p557N4.AbstractC1350S;
import p557N4.RecyclerAdapter;
import p557N4.UniversalViewHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: r2.b */
/* JADX INFO: compiled from: RecyclerEntities.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0016\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B{\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012&\u0010\f\u001a\"\u0012\b\u0012\u00060\u0006R\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u00060\tR\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lr2/b;", "T", "LN4/S;", "", "layoutId", "Lkotlin/Function3;", "LN4/e0$a;", "LN4/e0;", "Lcom/adguard/android/ui/view/ConstructTTTS;", "LN4/P$b;", "LN4/P;", "Le7/E;", "bindViewHolder", "Lkotlin/Function0;", "copy", "Lkotlin/Function1;", "", "areItemsTheSame", "areContentsTheSame", "<init>", "(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public class C10057b<T extends C10057b<T>> extends AbstractC1350S<T> {

    /* JADX INFO: renamed from: r2.b$a */
    /* JADX INFO: compiled from: RecyclerEntities.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\n\u001a\u00020\t\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00060\u0002R\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006R\u00020\u0007H\n¢\u0006\u0004\b\n\u0010\u000b"}, m34209d2 = {"Lr2/b;", "T", "LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10191o<UniversalViewHolder.a, ConstructTTTS, RecyclerAdapter.b, Unit> f39536e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC10191o<? super UniversalViewHolder.a, ? super ConstructTTTS, ? super RecyclerAdapter.b, Unit> interfaceC10191o) {
            super(3);
            this.f39536e = interfaceC10191o;
        }

        /* JADX INFO: renamed from: a */
        public final void m37724a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b assistant) {
            Intrinsics3.m34267g(aVar, "$this$null");
            Intrinsics3.m34267g(view, "view");
            Intrinsics3.m34267g(assistant, "assistant");
            ConstructTTTS constructTTTS = view instanceof ConstructTTTS ? (ConstructTTTS) view : null;
            if (constructTTTS != null) {
                this.f39536e.invoke(aVar, constructTTTS, assistant);
            }
        }

        @Override // p488t7.InterfaceC10191o
        public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
            m37724a(aVar, view, bVar);
            return Unit.f31232a;
        }
    }

    public /* synthetic */ C10057b(int i10, InterfaceC10191o interfaceC10191o, InterfaceC10177a interfaceC10177a, Function1 function1, Function1 function2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, interfaceC10191o, (i11 & 4) != 0 ? null : interfaceC10177a, (i11 & 8) != 0 ? null : function1, (i11 & 16) != 0 ? null : function2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10057b(@LayoutRes int i10, InterfaceC10191o<? super UniversalViewHolder.a, ? super ConstructTTTS, ? super RecyclerAdapter.b, Unit> bindViewHolder, InterfaceC10177a<? extends T> interfaceC10177a, Function1<? super T, Boolean> function1, Function1<? super T, Boolean> function2) {
        super(i10, new a(bindViewHolder), interfaceC10177a, function1, function2, false, 32, null);
        Intrinsics3.m34267g(bindViewHolder, "bindViewHolder");
    }
}
