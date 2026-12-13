package com.adguard.mobile.multikit.common.utils;

import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: CommonNativeJniLoader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0005\u0010\u0003J$\u0010\t\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006H\u0082 ¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/utils/CommonNativeJniLoader;", "", "<init>", "()V", "Lm6/E;", "nativeInitialize", "Lkotlin/Function1;", "", "errorCallback", "nativeSetErrorCallback", "(Lkotlin/jvm/functions/Function1;)V", "LF2/n;", "a", "LF2/n;", "log", "b", "Lkotlin/jvm/functions/Function1;", "errorLoggerCallback", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class CommonNativeJniLoader {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Logger2 log = LoggerFactory.f1319a.m1582b(Reflection.m19809b(CommonNativeJniLoader.class));

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<String, Unit> errorLoggerCallback;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader$a */
    /* JADX INFO: compiled from: CommonNativeJniLoader.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "errorMessage", "Lm6/E;", "a", "(Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4456a extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader$a$a */
        /* JADX INFO: compiled from: CommonNativeJniLoader.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class a extends Lambda implements InterfaceC0107a<String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f11262e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(0);
                this.f11262e = str;
            }

            @Override // p016B6.InterfaceC0107a
            public final String invoke() {
                return "Native JNI error: " + this.f11262e;
            }
        }

        public C4456a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m12479a(String errorMessage) {
            Intrinsics.m19859f(errorMessage, "errorMessage");
            CommonNativeJniLoader.this.log.mo1490b(new a(errorMessage));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m12479a(str);
            return Unit.f18551a;
        }
    }

    public CommonNativeJniLoader() {
        C4456a c4456a = new C4456a();
        this.errorLoggerCallback = c4456a;
        try {
            System.loadLibrary("common_native_jni");
            nativeInitialize();
            nativeSetErrorCallback(c4456a);
        } catch (Throwable th) {
            this.log.error("The error occurred while loading 'common_native_jni' lib", th);
        }
    }

    private final native void nativeInitialize();

    private final native void nativeSetErrorCallback(Function1<? super String, Unit> errorCallback);
}
