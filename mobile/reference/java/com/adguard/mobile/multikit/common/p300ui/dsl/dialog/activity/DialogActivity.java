package com.adguard.mobile.multikit.common.p300ui.dsl.dialog.activity;

import android.content.Intent;
import androidx.p561activity.ComponentActivity;
import androidx.p562lifecycle.ViewModelLazy;
import java.io.Serializable;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p323e7.Lazy5;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p506v3.ActivityExtensions3;
import p506v3.ActivityViewModelLazy4;
import p506v3.ActivityViewModelLazy5;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p539y4.DialogType;
import p555I4.DialogViewModel6;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: DialogActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001\u0013B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\u0005J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/DialogActivity;", "Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;", "Ly4/b;", "LI4/g;", "<init>", "()V", "Le7/E;", "dismiss", "X", "Landroid/content/Intent;", "intent", "", "h0", "(Landroid/content/Intent;)Z", "a0", "", "V", "()I", "z", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class DialogActivity extends AbstractDialogActivity<Dialog, DialogViewModel6> implements Dialog {

    /* JADX INFO: renamed from: A */
    public static final AsyncLoggerDecorator f25166A = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(DialogActivity.class)));

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$a */
    /* JADX INFO: compiled from: DialogActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/activity/ComponentActivity;", "Le7/g;", "LI4/g;", "a", "(Landroidx/activity/ComponentActivity;)Le7/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6830a extends Lambda implements Function1<ComponentActivity, Lazy5<? extends DialogViewModel6>> {

        /* JADX INFO: renamed from: e */
        public static final C6830a f25168e = new C6830a();

        public C6830a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Lazy5<DialogViewModel6> invoke(ComponentActivity componentActivity) {
            Intrinsics3.m34267g(componentActivity, "$this$null");
            return new ViewModelLazy(Reflection.m34216b(DialogViewModel6.class), new ActivityViewModelLazy4(componentActivity), new ActivityExtensions3(null), new ActivityViewModelLazy5(null, componentActivity));
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$c */
    /* JADX INFO: compiled from: DialogActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6832c extends Lambda implements InterfaceC10177a<Unit> {
        public C6832c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DialogInterface.c<Dialog> cVarM6296o = DialogActivity.this.m23899W().m6296o();
            if (cVarM6296o != null) {
                cVarM6296o.mo698a(DialogActivity.this);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$d */
    /* JADX INFO: compiled from: DialogActivity.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6833d extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
        public C6833d(Object obj) {
            super(0, obj, DialogActivity.class, "dismiss", "dismiss()V", 0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((DialogActivity) this.receiver).dismiss();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$e */
    /* JADX INFO: compiled from: DialogActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6834e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$e$a */
        /* JADX INFO: compiled from: DialogActivity.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DialogActivity f25171e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DialogActivity dialogActivity) {
                super(0);
                this.f25171e = dialogActivity;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                DialogInterface.c<Dialog> cVarM6296o = this.f25171e.m23899W().m6296o();
                if (cVarM6296o != null) {
                    cVarM6296o.mo698a(this.f25171e);
                }
            }
        }

        public C6834e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DialogActivity dialogActivity = DialogActivity.this;
            dialogActivity.m23896O(0L, new a(dialogActivity));
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$f */
    /* JADX INFO: compiled from: DialogActivity.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6835f extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
        public C6835f(Object obj) {
            super(0, obj, DialogActivity.class, "dismiss", "dismiss()V", 0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((DialogActivity) this.receiver).dismiss();
        }
    }

    public DialogActivity() {
        super(C6830a.f25168e);
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.dsl.dialog.activity.AbstractDialogActivity
    /* JADX INFO: renamed from: V */
    public int mo23875V() {
        return m23899W().m6295n().getLayoutId();
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.dsl.dialog.activity.AbstractDialogActivity
    /* JADX INFO: renamed from: X */
    public void mo23876X() {
        dismiss();
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.dsl.dialog.activity.AbstractDialogActivity
    /* JADX INFO: renamed from: a0 */
    public void mo23877a0() {
        m23899W().m6295n().mo138t(m23898U(), this, new C6833d(this), new C6834e());
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.dsl.dialog.activity.AbstractDialogActivity, p539y4.DialogInterface
    public void dismiss() {
        AbstractDialogActivity.m23890P(this, 0L, new C6832c(), 1, null);
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.dsl.dialog.activity.AbstractDialogActivity
    /* JADX INFO: renamed from: h0 */
    public boolean mo23878h0(Intent intent) {
        Intrinsics3.m34267g(intent, "intent");
        m23899W().m6299r(new C6835f(this));
        if (m23899W().mo6282i()) {
            return true;
        }
        long longExtra = intent.getLongExtra("timestamp", -1L);
        AsyncLoggerDecorator asyncLoggerDecorator = f25166A;
        asyncLoggerDecorator.debug("Dialog Confirmation code is " + longExtra);
        Serializable serializableExtra = intent.getSerializableExtra("dialog_type");
        DialogType dialogType = null;
        DialogType dialogType2 = serializableExtra instanceof DialogType ? (DialogType) serializableExtra : null;
        if (dialogType2 != null) {
            asyncLoggerDecorator.debug("Requested dialog type is " + dialogType2);
            dialogType = dialogType2;
        }
        if (longExtra == -1 || dialogType == null) {
            return m23899W().mo6282i();
        }
        m23899W().m6283j(intent.getStringExtra("dialog_name"));
        m23899W().m6298q(longExtra, dialogType, this);
        return true;
    }
}
