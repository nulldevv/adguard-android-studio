package com.adguard.flm.protobuf;

import com.squareup.wire.AbstractC7871q;
import com.squareup.wire.EnumAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.adguard.flm.protobuf.RawRequestProxyMode, still in use, count: 1, list:
  (r0v0 com.adguard.flm.protobuf.RawRequestProxyMode A[DONT_INLINE]) from 0x003c: CONSTRUCTOR 
  (r1v7 kotlin.reflect.KClass A[DONT_INLINE])
  (r2v4 com.squareup.wire.y A[DONT_INLINE])
  (r0v0 com.adguard.flm.protobuf.RawRequestProxyMode A[DONT_INLINE])
 A[MD:(kotlin.reflect.KClass<com.adguard.flm.protobuf.RawRequestProxyMode>, com.squareup.wire.y, com.adguard.flm.protobuf.RawRequestProxyMode):void (m), WRAPPED] (LINE:61) call: com.adguard.flm.protobuf.RawRequestProxyMode$Companion$ADAPTER$1.<init>(kotlin.reflect.KClass, com.squareup.wire.y, com.adguard.flm.protobuf.RawRequestProxyMode):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(Unknown Source)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: RawRequestProxyMode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m34209d2 = {"Lcom/adguard/flm/protobuf/RawRequestProxyMode;", "", "Lcom/squareup/wire/z;", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "USE_SYSTEM_PROXY", "NO_PROXY", "USE_CUSTOM_PROXY", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RawRequestProxyMode implements WireEnum {
    USE_SYSTEM_PROXY(0),
    NO_PROXY(1),
    USE_CUSTOM_PROXY(2);

    public static final AbstractC7871q<RawRequestProxyMode> ADAPTER;
    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: RawRequestProxyMode.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lcom/adguard/flm/protobuf/RawRequestProxyMode$Companion;", "", "<init>", "()V", "", "value", "Lcom/adguard/flm/protobuf/RawRequestProxyMode;", "fromValue", "(I)Lcom/adguard/flm/protobuf/RawRequestProxyMode;", "Lcom/squareup/wire/q;", "ADAPTER", "Lcom/squareup/wire/q;", "flm_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        @JvmPlatformAnnotations
        public final RawRequestProxyMode fromValue(int value) {
            if (value == 0) {
                return RawRequestProxyMode.USE_SYSTEM_PROXY;
            }
            if (value == 1) {
                return RawRequestProxyMode.NO_PROXY;
            }
            if (value != 2) {
                return null;
            }
            return RawRequestProxyMode.USE_CUSTOM_PROXY;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        final KClass kClassM34216b = Reflection.m34216b(RawRequestProxyMode.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new EnumAdapter<RawRequestProxyMode>(kClassM34216b, syntax, rawRequestProxyMode) { // from class: com.adguard.flm.protobuf.RawRequestProxyMode$Companion$ADAPTER$1
            @Override // com.squareup.wire.EnumAdapter
            public RawRequestProxyMode fromValue(int value) {
                return RawRequestProxyMode.INSTANCE.fromValue(value);
            }
        };
    }

    private RawRequestProxyMode(int i10) {
        super(str, i);
        this.value = i10;
    }

    @JvmPlatformAnnotations
    public static final RawRequestProxyMode fromValue(int i10) {
        return INSTANCE.fromValue(i10);
    }

    public static EnumEntries<RawRequestProxyMode> getEntries() {
        return $ENTRIES;
    }

    public static RawRequestProxyMode valueOf(String str) {
        return (RawRequestProxyMode) Enum.valueOf(RawRequestProxyMode.class, str);
    }

    public static RawRequestProxyMode[] values() {
        return (RawRequestProxyMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
