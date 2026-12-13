package com.adguard.android.p298ui.preferences.catalog.flows;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.p561activity.result.ActivityResultCallback;
import androidx.p561activity.result.ActivityResultLauncher;
import androidx.p561activity.result.contract.ActivityResultContracts;
import androidx.p562lifecycle.DefaultLifecycleObserver;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.preferences.catalog.flows.FileExportFlow;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import java.util.ArrayList;
import p266a5.Snack;
import p266a5.Snack2;
import p281b5.ProgressSnackbarWrapper;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p334f7.MutableCollections;
import p337g.ExportShareExtensions;
import p407m3.Bus;
import p439p2.Kind;
import p440p3.Subscription2;
import p448q0.LogDataManager;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: FileExportFlow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001*B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010,R\"\u00102\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010\u00150\u00150.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00108\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R$\u0010B\u001a\u0012\u0012\u0004\u0012\u00020>0=j\b\u0012\u0004\u0012\u00020>`?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006C"}, m34209d2 = {"Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;", "", "Landroidx/fragment/app/Fragment;", "fragment", "Lp2/b;", "kind", "<init>", "(Landroidx/fragment/app/Fragment;Lp2/b;)V", "Le7/E;", "u", "()V", "Landroid/net/Uri;", "uri", "r", "(Landroid/net/Uri;)V", "", "percentage", "o", "(I)V", "", "success", "", "path", "p", "(ZLjava/lang/String;Landroid/net/Uri;)V", "t", "initialPercent", "Lb5/b;", "q", "(I)Lb5/b;", "l", "a", "Landroidx/fragment/app/Fragment;", "b", "Lp2/b;", "Lm3/e;", "c", "Le7/g;", "m", "()Lm3/e;", "bus", "Lq0/a;", DateTokenConverter.CONVERTER_KEY, "n", "()Lq0/a;", "logManager", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "e", "Landroidx/activity/result/ActivityResultLauncher;", "picker", "f", "Lb5/b;", "progress", "g", "Z", "isRunning", "Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$d;", "h", "Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$d;", "pendingResult", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/ArrayList;", "subscriptions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FileExportFlow {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Fragment fragment;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Kind kind;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Lazy5 logManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ActivityResultLauncher<String> picker;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public ProgressSnackbarWrapper progress;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isRunning;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public C6630d pendingResult;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$a */
    /* JADX INFO: compiled from: FileExportFlow.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6627a extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public C6627a(Object obj) {
            super(1, obj, FileExportFlow.class, "handleProgress", "handleProgress(I)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m23381b(int i10) {
            ((FileExportFlow) this.receiver).m23375o(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m23381b(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$b */
    /* JADX INFO: compiled from: FileExportFlow.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6628b extends FunctionReferenceImpl implements InterfaceC10191o<Boolean, String, Uri, Unit> {
        public C6628b(Object obj) {
            super(3, obj, FileExportFlow.class, "handleResult", "handleResult(ZLjava/lang/String;Landroid/net/Uri;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m23382b(boolean z9, String str, Uri uri) {
            ((FileExportFlow) this.receiver).m23376p(z9, str, uri);
        }

        @Override // p488t7.InterfaceC10191o
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str, Uri uri) {
            m23382b(bool.booleanValue(), str, uri);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$c */
    /* JADX INFO: compiled from: FileExportFlow.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Landroidx/lifecycle/LifecycleOwner;", "kotlin.jvm.PlatformType", "owner", "Le7/E;", "invoke", "(Landroidx/lifecycle/LifecycleOwner;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6629c extends Lambda implements Function1<LifecycleOwner, Unit> {
        public C6629c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LifecycleOwner lifecycleOwner) {
            invoke2(lifecycleOwner);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(LifecycleOwner lifecycleOwner) {
            if (lifecycleOwner == null) {
                FileExportFlow.this.m23372l();
                return;
            }
            C6630d c6630d = FileExportFlow.this.pendingResult;
            if (c6630d == null) {
                return;
            }
            FileExportFlow.this.pendingResult = null;
            FileExportFlow.this.m23379t(c6630d.getSuccess(), c6630d.getPath(), c6630d.getUri());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$d */
    /* JADX INFO: compiled from: FileExportFlow.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\n\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$d;", "", "", "success", "", "path", "Landroid/net/Uri;", "uri", "<init>", "(ZLjava/lang/String;Landroid/net/Uri;)V", "a", "Z", "b", "()Z", "Ljava/lang/String;", "()Ljava/lang/String;", "c", "Landroid/net/Uri;", "()Landroid/net/Uri;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6630d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean success;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String path;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Uri uri;

        public C6630d(boolean z9, String str, Uri uri) {
            this.success = z9;
            this.path = str;
            this.uri = uri;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$e */
    /* JADX INFO: compiled from: FileExportFlow.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6631e implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f24699a;

        public C6631e(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f24699a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f24699a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f24699a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$f */
    /* JADX INFO: compiled from: FileExportFlow.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6632f extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Unit> f24700e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6632f(InterfaceC10177a<Unit> interfaceC10177a) {
            super(1);
            this.f24700e = interfaceC10177a;
        }

        /* JADX INFO: renamed from: a */
        public final void m23386a(View it) {
            Intrinsics3.m34267g(it, "it");
            this.f24700e.invoke();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m23386a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$g */
    /* JADX INFO: compiled from: FileExportFlow.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6633g extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Unit> f24701e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6633g(InterfaceC10177a<Unit> interfaceC10177a) {
            super(1);
            this.f24701e = interfaceC10177a;
        }

        /* JADX INFO: renamed from: a */
        public final void m23387a(View it) {
            Intrinsics3.m34267g(it, "it");
            this.f24701e.invoke();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m23387a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$h */
    /* JADX INFO: compiled from: FileExportFlow.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "a", "()Le7/E;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6634h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Uri f24702e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FileExportFlow f24703i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f24704j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ View f24705k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6634h(Uri uri, FileExportFlow fileExportFlow, String str, View view) {
            super(0);
            this.f24702e = uri;
            this.f24703i = fileExportFlow;
            this.f24704j = str;
            this.f24705k = view;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Unit invoke() {
            Uri uri = this.f24702e;
            if (uri == null) {
                return null;
            }
            FileExportFlow fileExportFlow = this.f24703i;
            ExportShareExtensions.m28739b(fileExportFlow.fragment, this.f24704j, uri, FragmentExtensions.m23996e(fileExportFlow.fragment, fileExportFlow.kind.getShareTitleRes(), new Object[0], null, 4, null), this.f24705k, fileExportFlow.kind.getShareErrorRes());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$i */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6635i extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24706e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6635i(String str) {
            super(0);
            this.f24706e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f24706e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.preferences.catalog.flows.FileExportFlow$j */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6636j extends Lambda implements InterfaceC10177a<LogDataManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24707e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6636j(String str) {
            super(0);
            this.f24707e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, q0.a] */
        @Override // p488t7.InterfaceC10177a
        public final LogDataManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(LogDataManager.class), this.f24707e);
        }
    }

    public FileExportFlow(Fragment fragment, Kind kind) {
        Intrinsics3.m34267g(fragment, "fragment");
        Intrinsics3.m34267g(kind, "kind");
        this.fragment = fragment;
        this.kind = kind;
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C6635i(null));
        this.logManager = LazyJVM.m27662b(new C6636j(null));
        ActivityResultLauncher<String> activityResultLauncherRegisterForActivityResult = fragment.registerForActivityResult(new ActivityResultContracts.CreateDocument("*/*"), new ActivityResultCallback() { // from class: p2.a
            @Override // androidx.p561activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                FileExportFlow.m23371s(this.f39108a, (Uri) obj);
            }
        });
        Intrinsics3.m34266f(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.picker = activityResultLauncherRegisterForActivityResult;
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        MutableCollections.m28640C(arrayList, kind.mo37238k(m23373m(), new C6627a(this), new C6628b(this)));
        fragment.getViewLifecycleOwnerLiveData().observe(fragment, new C6631e(new C6629c()));
        fragment.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.adguard.android.ui.preferences.catalog.flows.FileExportFlow.4
            @Override // androidx.p562lifecycle.DefaultLifecycleObserver
            public void onDestroy(LifecycleOwner owner) {
                Intrinsics3.m34267g(owner, "owner");
                Bus.a.m35008c(FileExportFlow.this.m23373m(), FileExportFlow.this.subscriptions, false, 2, null);
            }
        });
    }

    /* JADX INFO: renamed from: s */
    public static final void m23371s(FileExportFlow this$0, Uri uri) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m23378r(uri);
    }

    /* JADX INFO: renamed from: l */
    public final void m23372l() {
        View view;
        ProgressSnackbarWrapper progressSnackbarWrapper = this.progress;
        if (progressSnackbarWrapper != null) {
            progressSnackbarWrapper.m15549a();
        }
        this.progress = null;
        if (!this.kind.getDisablesSourceView() || (view = this.fragment.getView()) == null) {
            return;
        }
        view.setEnabled(true);
    }

    /* JADX INFO: renamed from: m */
    public final Bus m23373m() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: n */
    public final LogDataManager m23374n() {
        return (LogDataManager) this.logManager.getValue();
    }

    /* JADX INFO: renamed from: o */
    public final void m23375o(int percentage) {
        if (percentage < 0 || percentage >= 100) {
            m23372l();
            return;
        }
        ProgressSnackbarWrapper progressSnackbarWrapperM23377q = this.progress;
        if (progressSnackbarWrapperM23377q == null && (progressSnackbarWrapperM23377q = m23377q(percentage)) == null) {
            return;
        }
        progressSnackbarWrapperM23377q.m15548f(percentage);
    }

    /* JADX INFO: renamed from: p */
    public final void m23376p(boolean success, String path, Uri uri) {
        View view;
        this.isRunning = false;
        if (this.kind.getDisablesSourceView() && (view = this.fragment.getView()) != null) {
            view.setEnabled(true);
        }
        if (this.fragment.getView() == null) {
            this.pendingResult = new C6630d(success, path, uri);
        } else {
            m23379t(success, path, uri);
        }
        m23373m().mo35004d(this.kind.m37234g());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public final ProgressSnackbarWrapper m23377q(int initialPercent) {
        ProgressSnackbarWrapper progressSnackbarWrapperM14355j;
        View view = this.fragment.getView();
        if (view == null || (progressSnackbarWrapperM14355j = ((Snack2) new Snack2(view).m14362r(this.kind.getProgressMessageRes())).m14355j()) == null) {
            return null;
        }
        progressSnackbarWrapperM14355j.m15547e(initialPercent);
        this.progress = progressSnackbarWrapperM14355j;
        return progressSnackbarWrapperM14355j;
    }

    /* JADX INFO: renamed from: r */
    public final void m23378r(Uri uri) {
        View view;
        Context context = this.fragment.getContext();
        if (context == null) {
            return;
        }
        if (uri == null) {
            this.isRunning = false;
            return;
        }
        if (this.kind.getDisablesSourceView() && (view = this.fragment.getView()) != null) {
            view.setEnabled(false);
        }
        this.kind.mo37229b(m23374n(), context, uri);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public final void m23379t(boolean success, String path, Uri uri) {
        View view = this.fragment.getView();
        if (view == null) {
            return;
        }
        if (!success) {
            ((Snack) new Snack(view).m14362r(this.kind.getFailureRes())).m14369y();
        } else {
            C6634h c6634h = new C6634h(uri, this, path, view);
            ((Snack) ((Snack) new Snack(view).m14378D(this.kind.getActionRes(), new C6632f(c6634h)).m14365u(FragmentExtensions.m23996e(this.fragment, this.kind.getSuccessRes(), new Object[]{path}, null, 4, null), new C6633g(c6634h))).m14356k(Level.TRACE_INT)).m14369y();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m23380u() {
        if (this.isRunning) {
            return;
        }
        this.isRunning = true;
        this.picker.launch(this.kind.mo37228a(m23374n()));
    }
}
