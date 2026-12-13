package com.adguard.kit.integration;

import android.os.Bundle;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p003A2.BundleExtensions;
import p016B6.InterfaceC0107a;
import p342j2.Utils3;
import p376m6.Unit;
import p402p2.KitReportingExecution;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: com.adguard.kit.integration.a, reason: use source file name */
/* JADX INFO: compiled from: Listener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 \u00142\u00020\u0001:\u0001\"BS\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\f\u0010\rB[\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\n\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\f\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00062\b\b\u0001\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\b2\b\b\u0001\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\b2\b\b\u0001\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR&\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, m19802d2 = {"Lcom/adguard/kit/integration/a;", "Lcom/adguard/kit/integration/c$a;", "Lp2/K;", "singleThread", "Lkotlin/Function1;", "", "Landroid/os/Bundle;", "provideBundleSync", "Lm6/E;", "onQueryDataChanged", "Lkotlin/Function2;", "onBundleReceived", "<init>", "(Lp2/K;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "", "prefixForSingleThread", "Lp2/M;", "threading", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lp2/M;)V", "query", "g", "(B)Landroid/os/Bundle;", "h0", "(B)V", "bundle", "v", "(BLandroid/os/Bundle;)V", "c", "Lp2/K;", DateTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "e", "f", "Lkotlin/jvm/functions/Function2;", "a", "android_apps_integration_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Listener2 extends MegazordListener.a {

    /* JADX INFO: renamed from: h */
    public static final Logger2 f10691h = LoggerFactory.f1319a.m1582b(Reflection.m19809b(Listener2.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function1<Byte, Bundle> provideBundleSync;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Function1<Byte, Unit> onQueryDataChanged;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Function2<Byte, Bundle, Unit> onBundleReceived;

    /* JADX INFO: renamed from: com.adguard.kit.integration.a$b */
    /* JADX INFO: compiled from: Listener.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ byte f10697i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Bundle f10698j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(byte b9, Bundle bundle) {
            super(0);
            this.f10697i = b9;
            this.f10698j = bundle;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Listener2.f10691h.info("Request 'react to received bundle' is starting to process...");
            Listener2.this.onBundleReceived.mo26418invoke(Byte.valueOf(this.f10697i), this.f10698j);
            Listener2.f10691h.info("Request processing is finished");
        }
    }

    /* JADX INFO: renamed from: com.adguard.kit.integration.a$c */
    /* JADX INFO: compiled from: Listener.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ byte f10700i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(byte b9) {
            super(0);
            this.f10700i = b9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Listener2.f10691h.info("Request 'react to query data changed' is starting to process...");
            Listener2.this.onQueryDataChanged.invoke(Byte.valueOf(this.f10700i));
            Listener2.f10691h.info("Request processing is finished");
        }
    }

    /* JADX INFO: renamed from: com.adguard.kit.integration.a$d */
    /* JADX INFO: compiled from: Listener.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "Landroid/os/Bundle;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class d extends Lambda implements InterfaceC0107a<Bundle> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ byte f10702i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(byte b9) {
            super(0);
            this.f10702i = b9;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Bundle invoke() {
            Listener2.f10691h.info("Request 'provide bundle synchronously' is starting to process...");
            Bundle bundle = (Bundle) Listener2.this.provideBundleSync.invoke(Byte.valueOf(this.f10702i));
            Listener2.f10691h.info("Request processing if finished");
            return bundle;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Listener2(SerialWorkExecutor serialWorkExecutor, Function1<? super Byte, Bundle> function1, Function1<? super Byte, Unit> function2, Function2<? super Byte, ? super Bundle, Unit> function3) {
        this.singleThread = serialWorkExecutor;
        this.provideBundleSync = function1;
        this.onQueryDataChanged = function2;
        this.onBundleReceived = function3;
    }

    @Override // com.adguard.kit.integration.MegazordListener
    /* JADX INFO: renamed from: g */
    public Bundle mo11778g(byte query) {
        f10691h.info("Request 'provide bundle synchronously' received, query: " + ((int) query) + " (" + Utils3.m18776a(Byte.valueOf(query)) + ")");
        return (Bundle) KitReportingExecution.m23081a(this.singleThread, new d(query));
    }

    @Override // com.adguard.kit.integration.MegazordListener
    /* JADX INFO: renamed from: h0 */
    public void mo11779h0(byte query) {
        f10691h.info("Request 'react to query data changed' received, query: " + ((int) query) + " (" + Utils3.m18776a(Byte.valueOf(query)) + ")");
        KitReportingExecution.m23081a(this.singleThread, new c(query));
    }

    @Override // com.adguard.kit.integration.MegazordListener
    /* JADX INFO: renamed from: v */
    public void mo11780v(byte query, Bundle bundle) {
        Intrinsics.m19859f(bundle, "bundle");
        f10691h.info("Request 'react to received bundle' received, query: query: (" + Utils3.m18776a(Byte.valueOf(query)) + "); bundle keys: " + BundleExtensions.m72d(bundle));
        KitReportingExecution.m23081a(this.singleThread, new b(query, bundle));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Listener2(String prefixForSingleThread, Function1<? super Byte, Bundle> provideBundleSync, Function1<? super Byte, Unit> onQueryDataChanged, Function2<? super Byte, ? super Bundle, Unit> onBundleReceived, Threading threading) {
        this(threading.mo22973b(prefixForSingleThread + "-listener"), provideBundleSync, onQueryDataChanged, onBundleReceived);
        Intrinsics.m19859f(prefixForSingleThread, "prefixForSingleThread");
        Intrinsics.m19859f(provideBundleSync, "provideBundleSync");
        Intrinsics.m19859f(onQueryDataChanged, "onQueryDataChanged");
        Intrinsics.m19859f(onBundleReceived, "onBundleReceived");
        Intrinsics.m19859f(threading, "threading");
    }
}
