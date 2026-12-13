package p035D4;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.extension.ContextExtensions2;
import java.util.ArrayList;
import p323e7.Unit;
import p363i3.C8495b;
import p363i3.C8501h;
import p363i3.C8502i;
import p488t7.InterfaceC10177a;
import p538y3.ColorExtensions;
import p538y3.StyleExtensions;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: D4.g, reason: use source file name */
/* JADX INFO: compiled from: Buttons.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000 \u000f2\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003:\u0001+B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000f\u0010\u000eJ!\u0010\u0010\u001a\u00020\f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u0010\u0010\u000eJ\u001b\u0010\u0012\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\"\u0010\u001c\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001e\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0014\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\"\u0010\"\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\"\u0010*\u001a\u00020#8B@\u0002X\u0082\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b(\u0010)\u001a\u0004\b&\u0010'¨\u0006,"}, m34209d2 = {"LD4/g;", "Ljava/util/ArrayList;", "LD4/c;", "Lkotlin/collections/ArrayList;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "Lkotlin/Function1;", "LD4/e;", "Le7/E;", "block", "", "o", "(Lkotlin/jvm/functions/Function1;)Z", "m", "q", "Lkotlin/Function0;", "c", "(Lt7/a;)V", "e", "Landroid/content/Context;", IntegerTokenConverter.CONVERTER_KEY, "Z", "j", "()Z", "w", "(Z)V", "userOrder", "u", "buttonsAbove", "k", "g", "setEnableDividers", "enableDividers", "", "l", "I", "getCustomButtonOrder", "()I", "getCustomButtonOrder$annotations", "()V", "customButtonOrder", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Buttons3 extends ArrayList<Buttons> {

    /* JADX INFO: renamed from: n */
    public static final int f1065n = C8502i.f33313g;

    /* JADX INFO: renamed from: o */
    public static final int f1066o = C8502i.f33312f;

    /* JADX INFO: renamed from: p */
    public static final int f1067p = C8502i.f33311e;

    /* JADX INFO: renamed from: q */
    public static final int f1068q = C8501h.f33302b;

    /* JADX INFO: renamed from: r */
    public static final int f1069r = C8501h.f33301a;

    /* JADX INFO: renamed from: s */
    public static final int f1070s = C8495b.f33166t0;

    /* JADX INFO: renamed from: t */
    public static final int f1071t = C8495b.f33163s0;

    /* JADX INFO: renamed from: u */
    public static final int f1072u = C8495b.f33160r0;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean userOrder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean buttonsAbove;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean enableDividers;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int customButtonOrder;

    /* JADX INFO: renamed from: D4.g$b */
    /* JADX INFO: compiled from: Buttons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Buttons2, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Unit> f1078e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC10177a<Unit> interfaceC10177a) {
            super(1);
            this.f1078e = interfaceC10177a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m1776c(InterfaceC10177a block, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
            Intrinsics3.m34267g(block, "$block");
            Intrinsics3.m34267g(dialog, "dialog");
            Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
            block.invoke();
            dialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public final void m1777b(Buttons2 neutral) {
            Intrinsics3.m34267g(neutral, "$this$neutral");
            neutral.getText().m29804h(Buttons3.f1069r);
            final InterfaceC10177a<Unit> interfaceC10177a = this.f1078e;
            neutral.m1757e(new DialogInterface.b() { // from class: D4.h
                @Override // p539y4.DialogInterface.b
                /* JADX INFO: renamed from: a */
                public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                    Buttons3.b.m1776c(interfaceC10177a, (Dialog) dialogInterface, dialogProgressAnimation);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
            m1777b(buttons2);
            return Unit.f31232a;
        }
    }

    public Buttons3(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = ContextExtensions2.m23985e(StyleExtensions.m40395c(context, C8495b.f33086P), context, C8495b.f33088Q);
        this.customButtonOrder = 3;
    }

    /* JADX INFO: renamed from: r */
    public static final void m1760r(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
        Intrinsics3.m34267g(dialog, "dialog");
        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
        dialog.dismiss();
    }

    /* JADX INFO: renamed from: c */
    public final void m1761c(InterfaceC10177a<Unit> block) {
        Intrinsics3.m34267g(block, "block");
        m1770o(new b(block));
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Buttons) {
            return m1762d((Buttons) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public /* bridge */ boolean m1762d(Buttons buttons) {
        return super.contains(buttons);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getButtonsAbove() {
        return this.buttonsAbove;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getEnableDividers() {
        return this.enableDividers;
    }

    /* JADX INFO: renamed from: h */
    public /* bridge */ int m1765h() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Buttons) {
            return m1767k((Buttons) obj);
        }
        return -1;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getUserOrder() {
        return this.userOrder;
    }

    /* JADX INFO: renamed from: k */
    public /* bridge */ int m1767k(Buttons buttons) {
        return super.indexOf(buttons);
    }

    /* JADX INFO: renamed from: l */
    public /* bridge */ int m1768l(Buttons buttons) {
        return super.lastIndexOf(buttons);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Buttons) {
            return m1768l((Buttons) obj);
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m1769m(Function1<? super Buttons2, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        Context context = this.context;
        Buttons2 buttons2 = new Buttons2(context, f1067p, ColorExtensions.m40365a(context, f1072u), 2);
        block.invoke(buttons2);
        return add(buttons2.m1754b());
    }

    /* JADX INFO: renamed from: o */
    public final boolean m1770o(Function1<? super Buttons2, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        Context context = this.context;
        Buttons2 buttons2 = new Buttons2(context, f1066o, ColorExtensions.m40365a(context, f1071t), 1);
        block.invoke(buttons2);
        return add(buttons2.m1754b());
    }

    /* JADX INFO: renamed from: q */
    public final boolean m1771q(Function1<? super Buttons2, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        Context context = this.context;
        Buttons2 buttons2 = new Buttons2(context, f1065n, ColorExtensions.m40365a(context, f1070s), 0);
        buttons2.m1757e(new DialogInterface.b() { // from class: D4.f
            @Override // p539y4.DialogInterface.b
            /* JADX INFO: renamed from: a */
            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                Buttons3.m1760r((Dialog) dialogInterface, dialogProgressAnimation);
            }
        });
        buttons2.getText().m29804h(f1068q);
        block.invoke(buttons2);
        return add(buttons2.m1754b());
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Buttons) {
            return m1772t((Buttons) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return m1765h();
    }

    /* JADX INFO: renamed from: t */
    public /* bridge */ boolean m1772t(Buttons buttons) {
        return super.remove(buttons);
    }

    /* JADX INFO: renamed from: u */
    public final void m1773u(boolean z9) {
        this.buttonsAbove = z9;
    }

    /* JADX INFO: renamed from: w */
    public final void m1774w(boolean z9) {
        this.userOrder = z9;
    }
}
