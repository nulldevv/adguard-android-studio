package p225W4;

import android.content.ClipData;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.OnReceiveContentListener;
import androidx.core.view.ViewCompat;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: W4.c, reason: use source file name */
/* JADX INFO: compiled from: ConstructLEITExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "Lkotlin/Function0;", "Le7/E;", "block", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lt7/a;)V", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "c", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ConstructLEITExtensions {

    /* JADX INFO: renamed from: W4.c$a */
    /* JADX INFO: compiled from: ConstructLEITExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "actionId", "Landroid/view/KeyEvent;", "<anonymous parameter 1>", "", "a", "(ILandroid/view/KeyEvent;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<Integer, KeyEvent, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Unit> f11721e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC10177a<Unit> interfaceC10177a) {
            super(2);
            this.f11721e = interfaceC10177a;
        }

        /* JADX INFO: renamed from: a */
        public final Boolean m12995a(int i10, KeyEvent keyEvent) {
            if (i10 != 6) {
                return Boolean.FALSE;
            }
            this.f11721e.invoke();
            return Boolean.TRUE;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Boolean mo40893invoke(Integer num, KeyEvent keyEvent) {
            return m12995a(num.intValue(), keyEvent);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m12992b(ConstructLEIT constructLEIT, InterfaceC10177a<Unit> block) {
        Intrinsics3.m34267g(constructLEIT, "<this>");
        Intrinsics3.m34267g(block, "block");
        constructLEIT.m24366x(new a(block));
    }

    /* JADX INFO: renamed from: c */
    public static final ConstructEditText m12993c(ConstructLEIT constructLEIT) {
        Intrinsics3.m34267g(constructLEIT, "<this>");
        final ConstructEditText editTextView = constructLEIT.getEditTextView();
        if (editTextView == null) {
            return null;
        }
        ViewCompat.setOnReceiveContentListener(editTextView, new String[]{"text/html"}, new OnReceiveContentListener() { // from class: W4.b
            @Override // androidx.core.view.OnReceiveContentListener
            public final ContentInfoCompat onReceiveContent(View view, ContentInfoCompat contentInfoCompat) {
                return ConstructLEITExtensions.m12994d(editTextView, view, contentInfoCompat);
            }
        });
        return editTextView;
    }

    /* JADX INFO: renamed from: d */
    public static final ContentInfoCompat m12994d(ConstructEditText this_apply, View view, ContentInfoCompat contentInfo) {
        ClipData.Item itemAt;
        Intrinsics3.m34267g(this_apply, "$this_apply");
        Intrinsics3.m34267g(view, "<anonymous parameter 0>");
        Intrinsics3.m34267g(contentInfo, "contentInfo");
        ClipData clip = contentInfo.getClip();
        if (clip.getItemCount() <= 0) {
            clip = null;
        }
        CharSequence charSequenceCoerceToText = (clip == null || (itemAt = clip.getItemAt(0)) == null) ? null : itemAt.coerceToText(this_apply.getContext());
        if (charSequenceCoerceToText == null) {
            return contentInfo;
        }
        Editable text = this_apply.getText();
        if (text != null) {
            text.replace(Math.min(this_apply.getSelectionStart(), this_apply.getSelectionEnd()), Math.max(this_apply.getSelectionStart(), this_apply.getSelectionEnd()), charSequenceCoerceToText);
        }
        return null;
    }
}
