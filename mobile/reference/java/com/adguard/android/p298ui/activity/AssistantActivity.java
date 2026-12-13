package com.adguard.android.p298ui.activity;

import android.content.res.Resources;
import android.os.Bundle;
import android.util.TypedValue;
import androidx.navigation.Activity;
import androidx.navigation.NavController;
import androidx.p561activity.ComponentActivity;
import androidx.p562lifecycle.ViewModelLazy;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p255Z4.NavigationFragmentActivity;
import p315e.C7986b;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7993i;
import p323e7.Lazy5;
import p488t7.InterfaceC10177a;
import p506v3.ViewModelFactory;
import p554I2.AssistantViewModel;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AssistantActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\f\u0010\u000bR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/android/ui/activity/AssistantActivity;", "LZ4/l;", "<init>", "()V", "", "R", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "onCreate", "(Landroid/os/Bundle;)V", "r", "LI2/m;", "v", "Le7/g;", "getVm", "()LI2/m;", "vm", "w", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AssistantActivity extends NavigationFragmentActivity {

    /* JADX INFO: renamed from: x */
    public static final AsyncLoggerDecorator f16105x = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(AssistantActivity.class)));

    /* JADX INFO: renamed from: y */
    public static final int f16106y = C7986b.f27280a;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.AssistantActivity$b */
    /* JADX INFO: compiled from: ActivityExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/c", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4529b extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16108e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4529b(String str) {
            super(0);
            this.f16108e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f16108e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.AssistantActivity$c */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/a", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4530c extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ComponentActivity f16109e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4530c(ComponentActivity componentActivity) {
            super(0);
            this.f16109e = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return this.f16109e.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.AssistantActivity$d */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/b", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4531d extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f16110e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ComponentActivity f16111i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4531d(InterfaceC10177a interfaceC10177a, ComponentActivity componentActivity) {
            super(0);
            this.f16110e = interfaceC10177a;
            this.f16111i = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f16110e;
            return (interfaceC10177a == null || (creationExtras = (CreationExtras) interfaceC10177a.invoke()) == null) ? this.f16111i.getDefaultViewModelCreationExtras() : creationExtras;
        }
    }

    public AssistantActivity() {
        super(C7993i.f28501a, 0, 2, (DefaultConstructorMarker) null);
        this.vm = new ViewModelLazy(Reflection.m34216b(AssistantViewModel.class), new C4530c(this), new C4529b(null), new C4531d(null, this));
    }

    /* JADX INFO: renamed from: R */
    private final boolean m17192R() {
        TypedValue typedValue = new TypedValue();
        Resources.Theme theme = getApplicationContext().getTheme();
        int i10 = f16106y;
        if (theme.resolveAttribute(i10, typedValue, true)) {
            setTheme(typedValue.data);
            return true;
        }
        f16105x.warn("Can't resolve the " + i10 + " attribute, finish and return");
        return false;
    }

    @Override // p195T4.SymbioticActivity, androidx.fragment.app.FragmentActivity, androidx.p561activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        requestWindowFeature(1);
        super.onCreate(savedInstanceState);
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: r */
    public void mo11517r(Bundle savedInstanceState) {
        super.mo11517r(savedInstanceState);
        if (!m17192R()) {
            finish();
            return;
        }
        setContentView(C7991g.f28301b);
        NavController navControllerFindNavController = Activity.findNavController(this, C7990f.f27732P6);
        navControllerFindNavController.setGraph(navControllerFindNavController.getNavInflater().inflate(C7993i.f28501a), getIntent().getExtras());
    }
}
