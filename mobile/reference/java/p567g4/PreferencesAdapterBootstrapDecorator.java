package p567g4;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p320e4.DecodedValue;
import p320e4.StorageKey;
import p323e7.Unit;
import p331f4.StorageBootstrapper;
import p407m3.C9591k;
import p407m3.Threading;
import p430o4.PreferencesAdapter;
import p488t7.InterfaceC10177a;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: g4.a, reason: use source file name */
/* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 82\u00020\u0001:\u0001+B3\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ#\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J/\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010!2\u0006\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010!H\u0016¢\u0006\u0004\b\"\u0010#JC\u0010'\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010%*\u00020$2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00018\u00002\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005H\u0016¢\u0006\u0004\b'\u0010(JC\u0010+\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010%*\u00020)2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00018\u00002\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005H\u0016¢\u0006\u0004\b+\u0010,J!\u0010.\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b0\u00101J!\u00102\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b2\u00103J!\u00104\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b4\u00105J'\u00106\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010!H\u0016¢\u0006\u0004\b6\u00107J+\u00108\u001a\u00020\u0007\"\b\b\u0000\u0010%*\u00020$2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b8\u00109JA\u0010;\u001a\u00020\u0007\"\b\b\u0000\u0010%*\u00020)2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00018\u00002\u0014\u0010:\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u0005H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b=\u0010>J\u0015\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00120!H\u0016¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010AR\u0014\u0010D\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010CR&\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00070\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010E\u001a\u0004\bF\u0010G¨\u0006I"}, m34209d2 = {"Lg4/a;", "Lo4/b;", "adapter", "Lf4/a;", "bootstrapper", "Lkotlin/Function1;", "Lkotlin/Function0;", "Le7/E;", "runBootstrap", "<init>", "(Lo4/b;Lf4/a;Lkotlin/jvm/functions/Function1;)V", "Lm3/N;", "threading", "(Lo4/b;Lf4/a;Lm3/N;)V", "R", "block", "x", "(Lt7/a;)Ljava/lang/Object;", "Le4/c;", Action.KEY_ATTRIBUTE, "", "defaultValue", "s", "(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;", "", "h", "(Le4/c;Ljava/lang/Integer;)Ljava/lang/Integer;", "", "g", "(Le4/c;Ljava/lang/Long;)Ljava/lang/Long;", "", "n", "(Le4/c;Ljava/lang/String;)Ljava/lang/String;", "", "a", "(Le4/c;Ljava/util/Set;)Ljava/util/Set;", "Lx5/e;", "T", "converter", "r", "(Le4/c;Lx5/e;Lkotlin/jvm/functions/Function1;)Lx5/e;", "", "deserializer", "c", "(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "value", "m", "(Le4/c;Ljava/lang/Boolean;)V", "t", "(Le4/c;Ljava/lang/Integer;)V", "b", "(Le4/c;Ljava/lang/Long;)V", "j", "(Le4/c;Ljava/lang/String;)V", "o", "(Le4/c;Ljava/util/Set;)V", DateTokenConverter.CONVERTER_KEY, "(Le4/c;Lx5/e;)V", "serializer", IntegerTokenConverter.CONVERTER_KEY, "(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "l", "(Le4/c;)Z", "f", "()Ljava/util/Set;", "Lo4/b;", "Lm3/k;", "Lm3/k;", "latch", "Lkotlin/jvm/functions/Function1;", "e", "()Lkotlin/jvm/functions/Function1;", "storageChangedBlock", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PreferencesAdapterBootstrapDecorator implements PreferencesAdapter {

    /* JADX INFO: renamed from: e */
    public static final Logger2 f32234e = LoggerFactory.f756a.m1215b(Reflection.m34216b(PreferencesAdapterBootstrapDecorator.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter adapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final C9591k latch;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1<StorageKey, Unit> storageChangedBlock;

    /* JADX INFO: renamed from: g4.a$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lkotlin/Function0;", "Le7/E;", "it", "a", "(Lt7/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class Function0 extends Lambda implements Function1<InterfaceC10177a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Threading f32238e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Function0(Threading threading) {
            super(1);
            this.f32238e = threading;
        }

        /* JADX INFO: renamed from: a */
        public final void m28977a(InterfaceC10177a<Unit> it) {
            Intrinsics3.m34267g(it, "it");
            this.f32238e.getBackground().mo34931d(it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m28977a(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: g4.a$b */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StorageBootstrapper f32239e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PreferencesAdapterBootstrapDecorator f32240i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(StorageBootstrapper storageBootstrapper, PreferencesAdapterBootstrapDecorator preferencesAdapterBootstrapDecorator) {
            super(0);
            this.f32239e = storageBootstrapper;
            this.f32240i = preferencesAdapterBootstrapDecorator;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PreferencesAdapterBootstrapDecorator.f32234e.info("Initializing preferences adapter decorator...");
            this.f32239e.mo28160a();
            this.f32240i.latch.m35028c();
        }
    }

    /* JADX INFO: renamed from: g4.a$d */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class d extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f32242i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(StorageKey storageKey) {
            super(0);
            this.f32242i = storageKey;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(PreferencesAdapterBootstrapDecorator.this.adapter.mo9390l(this.f32242i));
        }
    }

    /* JADX INFO: renamed from: g4.a$e */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class e extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f32244i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Boolean f32245j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(StorageKey storageKey, Boolean bool) {
            super(0);
            this.f32244i = storageKey;
            this.f32245j = bool;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return PreferencesAdapterBootstrapDecorator.this.adapter.mo9397s(this.f32244i, this.f32245j);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: g4.a$f */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lx5/e;", "T", "a", "()Lx5/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f<T> extends Lambda implements InterfaceC10177a<T> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f32247i;

        /* JADX INFO: Incorrect field signature: TT; */
        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Countable f32248j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function1<Integer, T> f32249k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Incorrect types in method signature: (Lg4/a;Le4/c;TT;Lkotlin/jvm/functions/Function1<-Ljava/lang/Integer;+TT;>;)V */
        public f(StorageKey storageKey, Countable countable, Function1 function1) {
            super(0);
            this.f32247i = storageKey;
            this.f32248j = countable;
            this.f32249k = function1;
        }

        /* JADX WARN: Incorrect return type in method signature: ()TT; */
        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Countable invoke() {
            return PreferencesAdapterBootstrapDecorator.this.adapter.mo9396r(this.f32247i, this.f32248j, this.f32249k);
        }
    }

    /* JADX INFO: renamed from: g4.a$g */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Integer> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f32251i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Integer f32252j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(StorageKey storageKey, Integer num) {
            super(0);
            this.f32251i = storageKey;
            this.f32252j = num;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return PreferencesAdapterBootstrapDecorator.this.adapter.mo9386h(this.f32251i, this.f32252j);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: g4.a$h */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class h<T> extends Lambda implements InterfaceC10177a<T> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f32254i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ T f32255j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function1<String, T> f32256k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(StorageKey storageKey, T t10, Function1<? super String, ? extends T> function1) {
            super(0);
            this.f32254i = storageKey;
            this.f32255j = t10;
            this.f32256k = function1;
        }

        @Override // p488t7.InterfaceC10177a
        public final T invoke() {
            return (T) PreferencesAdapterBootstrapDecorator.this.adapter.mo9381c(this.f32254i, this.f32255j, this.f32256k);
        }
    }

    /* JADX INFO: renamed from: g4.a$i */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "Le4/c;", "a", "()Ljava/util/Set;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Set<? extends StorageKey>> {
        public i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<StorageKey> invoke() {
            return PreferencesAdapterBootstrapDecorator.this.adapter.mo9384f();
        }
    }

    /* JADX INFO: renamed from: g4.a$j */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Long;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Long> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f32259i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Long f32260j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(StorageKey storageKey, Long l10) {
            super(0);
            this.f32259i = storageKey;
            this.f32260j = l10;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return PreferencesAdapterBootstrapDecorator.this.adapter.mo9385g(this.f32259i, this.f32260j);
        }
    }

    /* JADX INFO: renamed from: g4.a$k */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class k extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f32262i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f32263j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(StorageKey storageKey, String str) {
            super(0);
            this.f32262i = storageKey;
            this.f32263j = str;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return PreferencesAdapterBootstrapDecorator.this.adapter.mo9392n(this.f32262i, this.f32263j);
        }
    }

    /* JADX INFO: renamed from: g4.a$l */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "", "a", "()Ljava/util/Set;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Set<? extends String>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f32265i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Set<String> f32266j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(StorageKey storageKey, Set<String> set) {
            super(0);
            this.f32265i = storageKey;
            this.f32266j = set;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<String> invoke() {
            return PreferencesAdapterBootstrapDecorator.this.adapter.mo9379a(this.f32265i, this.f32266j);
        }
    }

    /* JADX INFO: renamed from: g4.a$m */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f32268i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Boolean f32269j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(StorageKey storageKey, Boolean bool) {
            super(0);
            this.f32268i = storageKey;
            this.f32269j = bool;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PreferencesAdapterBootstrapDecorator.this.adapter.mo9391m(this.f32268i, this.f32269j);
        }
    }

    /* JADX INFO: renamed from: g4.a$n */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lx5/e;", "T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f32271i;

        /* JADX INFO: Incorrect field signature: TT; */
        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Countable f32272j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Incorrect types in method signature: (Lg4/a;Le4/c;TT;)V */
        public n(StorageKey storageKey, Countable countable) {
            super(0);
            this.f32271i = storageKey;
            this.f32272j = countable;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PreferencesAdapterBootstrapDecorator.this.adapter.mo9382d(this.f32271i, this.f32272j);
        }
    }

    /* JADX INFO: renamed from: g4.a$o */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f32274i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Integer f32275j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(StorageKey storageKey, Integer num) {
            super(0);
            this.f32274i = storageKey;
            this.f32275j = num;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PreferencesAdapterBootstrapDecorator.this.adapter.mo9398t(this.f32274i, this.f32275j);
        }
    }

    /* JADX INFO: renamed from: g4.a$p */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f32277i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ T f32278j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function1<T, String> f32279k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p(StorageKey storageKey, T t10, Function1<? super T, String> function1) {
            super(0);
            this.f32277i = storageKey;
            this.f32278j = t10;
            this.f32279k = function1;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PreferencesAdapterBootstrapDecorator.this.adapter.mo9387i(this.f32277i, this.f32278j, this.f32279k);
        }
    }

    /* JADX INFO: renamed from: g4.a$q */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f32281i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Long f32282j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(StorageKey storageKey, Long l10) {
            super(0);
            this.f32281i = storageKey;
            this.f32282j = l10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PreferencesAdapterBootstrapDecorator.this.adapter.mo9380b(this.f32281i, this.f32282j);
        }
    }

    /* JADX INFO: renamed from: g4.a$r */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f32284i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f32285j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(StorageKey storageKey, String str) {
            super(0);
            this.f32284i = storageKey;
            this.f32285j = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PreferencesAdapterBootstrapDecorator.this.adapter.mo9388j(this.f32284i, this.f32285j);
        }
    }

    /* JADX INFO: renamed from: g4.a$s */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f32287i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Set<String> f32288j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(StorageKey storageKey, Set<String> set) {
            super(0);
            this.f32287i = storageKey;
            this.f32288j = set;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PreferencesAdapterBootstrapDecorator.this.adapter.mo9393o(this.f32287i, this.f32288j);
        }
    }

    public PreferencesAdapterBootstrapDecorator(PreferencesAdapter preferencesAdapter, StorageBootstrapper storageBootstrapper, Function1<? super InterfaceC10177a<Unit>, Unit> function1) {
        this.adapter = preferencesAdapter;
        this.latch = new C9591k(1);
        this.storageChangedBlock = preferencesAdapter.mo9383e();
        function1.invoke(new b(storageBootstrapper, this));
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: a */
    public Set<String> mo9379a(StorageKey key, Set<String> defaultValue) {
        Intrinsics3.m34267g(key, "key");
        return (Set) m28976x(new l(key, defaultValue));
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: b */
    public void mo9380b(StorageKey key, Long value) {
        Intrinsics3.m34267g(key, "key");
        m28976x(new q(key, value));
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: c */
    public <T> T mo9381c(StorageKey key, T defaultValue, Function1<? super String, ? extends T> deserializer) {
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(deserializer, "deserializer");
        return (T) m28976x(new h(key, defaultValue, deserializer));
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: d */
    public <T extends Countable> void mo9382d(StorageKey key, T value) {
        Intrinsics3.m34267g(key, "key");
        m28976x(new n(key, value));
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: e */
    public Function1<StorageKey, Unit> mo9383e() {
        return this.storageChangedBlock;
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: f */
    public Set<StorageKey> mo9384f() {
        return (Set) m28976x(new i());
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: g */
    public Long mo9385g(StorageKey key, Long defaultValue) {
        Intrinsics3.m34267g(key, "key");
        return (Long) m28976x(new j(key, defaultValue));
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: h */
    public Integer mo9386h(StorageKey key, Integer defaultValue) {
        Intrinsics3.m34267g(key, "key");
        return (Integer) m28976x(new g(key, defaultValue));
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: i */
    public <T> void mo9387i(StorageKey key, T value, Function1<? super T, String> serializer) {
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(serializer, "serializer");
        m28976x(new p(key, value, serializer));
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: j */
    public void mo9388j(StorageKey key, String value) {
        Intrinsics3.m34267g(key, "key");
        m28976x(new r(key, value));
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: k */
    public <T extends Countable> DecodedValue<T, Integer> mo9389k(StorageKey storageKey, Function1<? super Integer, ? extends T> function1) {
        return PreferencesAdapter.a.m36303b(this, storageKey, function1);
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: l */
    public boolean mo9390l(StorageKey key) {
        Intrinsics3.m34267g(key, "key");
        return ((Boolean) m28976x(new d(key))).booleanValue();
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: m */
    public void mo9391m(StorageKey key, Boolean value) {
        Intrinsics3.m34267g(key, "key");
        m28976x(new m(key, value));
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: n */
    public String mo9392n(StorageKey key, String defaultValue) {
        Intrinsics3.m34267g(key, "key");
        return (String) m28976x(new k(key, defaultValue));
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: o */
    public void mo9393o(StorageKey key, Set<String> value) {
        Intrinsics3.m34267g(key, "key");
        m28976x(new s(key, value));
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: p */
    public <T extends Countable> T mo9394p(StorageKey storageKey, Countable.a<T> aVar) {
        return (T) PreferencesAdapter.a.m36302a(this, storageKey, aVar);
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: q */
    public <T extends Countable> DecodedValue<T, Integer> mo9395q(StorageKey storageKey, Countable.a<T> aVar) {
        return PreferencesAdapter.a.m36304c(this, storageKey, aVar);
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: r */
    public <T extends Countable> T mo9396r(StorageKey key, T defaultValue, Function1<? super Integer, ? extends T> converter) {
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(converter, "converter");
        return (T) m28976x(new f(key, defaultValue, converter));
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: s */
    public Boolean mo9397s(StorageKey key, Boolean defaultValue) {
        Intrinsics3.m34267g(key, "key");
        return (Boolean) m28976x(new e(key, defaultValue));
    }

    @Override // p430o4.PreferencesAdapter
    /* JADX INFO: renamed from: t */
    public void mo9398t(StorageKey key, Integer value) {
        Intrinsics3.m34267g(key, "key");
        m28976x(new o(key, value));
    }

    /* JADX INFO: renamed from: x */
    public final <R> R m28976x(InterfaceC10177a<? extends R> block) {
        this.latch.m35026a();
        return block.invoke();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreferencesAdapterBootstrapDecorator(PreferencesAdapter adapter, StorageBootstrapper bootstrapper, Threading threading) {
        this(adapter, bootstrapper, new Function0(threading));
        Intrinsics3.m34267g(adapter, "adapter");
        Intrinsics3.m34267g(bootstrapper, "bootstrapper");
        Intrinsics3.m34267g(threading, "threading");
    }
}
