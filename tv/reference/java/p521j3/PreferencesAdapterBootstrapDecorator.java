package p521j3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p323h3.DecodedValue;
import p323h3.StorageKey;
import p333i3.StorageBootstrapper;
import p376m6.Unit;
import p402p2.C6869j;
import p402p2.Threading;
import p423r3.PreferencesAdapter;
import p444t4.Countable;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: j3.a, reason: use source file name */
/* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\u001fB3\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ#\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J/\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010!2\u0006\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010!H\u0016¢\u0006\u0004\b\"\u0010#JC\u0010'\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010%*\u00020$2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00018\u00002\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005H\u0016¢\u0006\u0004\b'\u0010(JC\u0010+\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010%*\u00020)2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00018\u00002\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005H\u0016¢\u0006\u0004\b+\u0010,J!\u0010.\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b0\u00101J!\u00102\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b2\u00103J!\u00104\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b4\u00105J'\u00106\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010!H\u0016¢\u0006\u0004\b6\u00107J+\u00108\u001a\u00020\u0007\"\b\b\u0000\u0010%*\u00020$2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b8\u00109JA\u0010;\u001a\u00020\u0007\"\b\b\u0000\u0010%*\u00020)2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00018\u00002\u0014\u0010:\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u0005H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b=\u0010>J\u0015\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00120!H\u0016¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010AR\u0014\u0010D\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010CR&\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00070\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010E\u001a\u0004\bF\u0010G¨\u0006I"}, m19802d2 = {"Lj3/a;", "Lr3/b;", "adapter", "Li3/a;", "bootstrapper", "Lkotlin/Function1;", "Lkotlin/Function0;", "Lm6/E;", "runBootstrap", "<init>", "(Lr3/b;Li3/a;Lkotlin/jvm/functions/Function1;)V", "Lp2/M;", "threading", "(Lr3/b;Li3/a;Lp2/M;)V", "R", "block", "x", "(LB6/a;)Ljava/lang/Object;", "Lh3/c;", Action.KEY_ATTRIBUTE, "", "defaultValue", "a", "(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;", "", "p", "(Lh3/c;Ljava/lang/Integer;)Ljava/lang/Integer;", "", "e", "(Lh3/c;Ljava/lang/Long;)Ljava/lang/Long;", "", "c", "(Lh3/c;Ljava/lang/String;)Ljava/lang/String;", "", DateTokenConverter.CONVERTER_KEY, "(Lh3/c;Ljava/util/Set;)Ljava/util/Set;", "Lt4/e;", "T", "converter", IntegerTokenConverter.CONVERTER_KEY, "(Lh3/c;Lt4/e;Lkotlin/jvm/functions/Function1;)Lt4/e;", "", "deserializer", "o", "(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "value", "q", "(Lh3/c;Ljava/lang/Boolean;)V", "n", "(Lh3/c;Ljava/lang/Integer;)V", "g", "(Lh3/c;Ljava/lang/Long;)V", "r", "(Lh3/c;Ljava/lang/String;)V", "f", "(Lh3/c;Ljava/util/Set;)V", "t", "(Lh3/c;Lt4/e;)V", "serializer", "s", "(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "b", "(Lh3/c;)Z", "l", "()Ljava/util/Set;", "Lr3/b;", "Lp2/j;", "Lp2/j;", "latch", "Lkotlin/jvm/functions/Function1;", "h", "()Lkotlin/jvm/functions/Function1;", "storageChangedBlock", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PreferencesAdapterBootstrapDecorator implements PreferencesAdapter {

    /* JADX INFO: renamed from: e */
    public static final Logger2 f16180e = LoggerFactory.f1319a.m1582b(Reflection.m19809b(PreferencesAdapterBootstrapDecorator.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter adapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final C6869j latch;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1<StorageKey, Unit> storageChangedBlock;

    /* JADX INFO: renamed from: j3.a$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lkotlin/Function0;", "Lm6/E;", "it", "a", "(LB6/a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class Function0 extends Lambda implements Function1<InterfaceC0107a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Threading f16184e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Function0(Threading threading) {
            super(1);
            this.f16184e = threading;
        }

        /* JADX INFO: renamed from: a */
        public final void m18801a(InterfaceC0107a<Unit> it) {
            Intrinsics.m19859f(it, "it");
            this.f16184e.getBackground().mo22949a(it);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC0107a<? extends Unit> interfaceC0107a) {
            m18801a(interfaceC0107a);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: j3.a$b */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StorageBootstrapper f16185e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PreferencesAdapterBootstrapDecorator f16186i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(StorageBootstrapper storageBootstrapper, PreferencesAdapterBootstrapDecorator preferencesAdapterBootstrapDecorator) {
            super(0);
            this.f16185e = storageBootstrapper;
            this.f16186i = preferencesAdapterBootstrapDecorator;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PreferencesAdapterBootstrapDecorator.f16180e.info("Initializing preferences adapter decorator...");
            this.f16185e.mo15617a();
            this.f16186i.latch.m23045c();
        }
    }

    /* JADX INFO: renamed from: j3.a$d */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class d extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f16188i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(StorageKey storageKey) {
            super(0);
            this.f16188i = storageKey;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(PreferencesAdapterBootstrapDecorator.this.adapter.mo18781b(this.f16188i));
        }
    }

    /* JADX INFO: renamed from: j3.a$e */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class e extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f16190i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Boolean f16191j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(StorageKey storageKey, Boolean bool) {
            super(0);
            this.f16190i = storageKey;
            this.f16191j = bool;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return PreferencesAdapterBootstrapDecorator.this.adapter.mo18780a(this.f16190i, this.f16191j);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: j3.a$f */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lt4/e;", "T", "a", "()Lt4/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f<T> extends Lambda implements InterfaceC0107a<T> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f16193i;

        /* JADX INFO: Incorrect field signature: TT; */
        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Countable f16194j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function1<Integer, T> f16195k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Incorrect types in method signature: (Lj3/a;Lh3/c;TT;Lkotlin/jvm/functions/Function1<-Ljava/lang/Integer;+TT;>;)V */
        public f(StorageKey storageKey, Countable countable, Function1 function1) {
            super(0);
            this.f16193i = storageKey;
            this.f16194j = countable;
            this.f16195k = function1;
        }

        /* JADX WARN: Incorrect return type in method signature: ()TT; */
        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Countable invoke() {
            return PreferencesAdapterBootstrapDecorator.this.adapter.mo18788i(this.f16193i, this.f16194j, this.f16195k);
        }
    }

    /* JADX INFO: renamed from: j3.a$g */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"", "a", "()Ljava/lang/Integer;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<Integer> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f16197i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Integer f16198j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(StorageKey storageKey, Integer num) {
            super(0);
            this.f16197i = storageKey;
            this.f16198j = num;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return PreferencesAdapterBootstrapDecorator.this.adapter.mo18795p(this.f16197i, this.f16198j);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: j3.a$h */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class h<T> extends Lambda implements InterfaceC0107a<T> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f16200i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ T f16201j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function1<String, T> f16202k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(StorageKey storageKey, T t9, Function1<? super String, ? extends T> function1) {
            super(0);
            this.f16200i = storageKey;
            this.f16201j = t9;
            this.f16202k = function1;
        }

        @Override // p016B6.InterfaceC0107a
        public final T invoke() {
            return (T) PreferencesAdapterBootstrapDecorator.this.adapter.mo18794o(this.f16200i, this.f16201j, this.f16202k);
        }
    }

    /* JADX INFO: renamed from: j3.a$i */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"", "Lh3/c;", "a", "()Ljava/util/Set;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC0107a<Set<? extends StorageKey>> {
        public i() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<StorageKey> invoke() {
            return PreferencesAdapterBootstrapDecorator.this.adapter.mo18791l();
        }
    }

    /* JADX INFO: renamed from: j3.a$j */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"", "a", "()Ljava/lang/Long;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC0107a<Long> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f16205i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Long f16206j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(StorageKey storageKey, Long l9) {
            super(0);
            this.f16205i = storageKey;
            this.f16206j = l9;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return PreferencesAdapterBootstrapDecorator.this.adapter.mo18784e(this.f16205i, this.f16206j);
        }
    }

    /* JADX INFO: renamed from: j3.a$k */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class k extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f16208i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f16209j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(StorageKey storageKey, String str) {
            super(0);
            this.f16208i = storageKey;
            this.f16209j = str;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return PreferencesAdapterBootstrapDecorator.this.adapter.mo18782c(this.f16208i, this.f16209j);
        }
    }

    /* JADX INFO: renamed from: j3.a$l */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"", "", "a", "()Ljava/util/Set;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC0107a<Set<? extends String>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f16211i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Set<String> f16212j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(StorageKey storageKey, Set<String> set) {
            super(0);
            this.f16211i = storageKey;
            this.f16212j = set;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<String> invoke() {
            return PreferencesAdapterBootstrapDecorator.this.adapter.mo18783d(this.f16211i, this.f16212j);
        }
    }

    /* JADX INFO: renamed from: j3.a$m */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f16214i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Boolean f16215j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(StorageKey storageKey, Boolean bool) {
            super(0);
            this.f16214i = storageKey;
            this.f16215j = bool;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PreferencesAdapterBootstrapDecorator.this.adapter.mo18796q(this.f16214i, this.f16215j);
        }
    }

    /* JADX INFO: renamed from: j3.a$n */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lt4/e;", "T", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f16217i;

        /* JADX INFO: Incorrect field signature: TT; */
        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Countable f16218j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Incorrect types in method signature: (Lj3/a;Lh3/c;TT;)V */
        public n(StorageKey storageKey, Countable countable) {
            super(0);
            this.f16217i = storageKey;
            this.f16218j = countable;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PreferencesAdapterBootstrapDecorator.this.adapter.mo18799t(this.f16217i, this.f16218j);
        }
    }

    /* JADX INFO: renamed from: j3.a$o */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f16220i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Integer f16221j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(StorageKey storageKey, Integer num) {
            super(0);
            this.f16220i = storageKey;
            this.f16221j = num;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PreferencesAdapterBootstrapDecorator.this.adapter.mo18793n(this.f16220i, this.f16221j);
        }
    }

    /* JADX INFO: renamed from: j3.a$p */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "T", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f16223i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ T f16224j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function1<T, String> f16225k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p(StorageKey storageKey, T t9, Function1<? super T, String> function1) {
            super(0);
            this.f16223i = storageKey;
            this.f16224j = t9;
            this.f16225k = function1;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PreferencesAdapterBootstrapDecorator.this.adapter.mo18798s(this.f16223i, this.f16224j, this.f16225k);
        }
    }

    /* JADX INFO: renamed from: j3.a$q */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f16227i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Long f16228j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(StorageKey storageKey, Long l9) {
            super(0);
            this.f16227i = storageKey;
            this.f16228j = l9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PreferencesAdapterBootstrapDecorator.this.adapter.mo18786g(this.f16227i, this.f16228j);
        }
    }

    /* JADX INFO: renamed from: j3.a$r */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class r extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f16230i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f16231j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(StorageKey storageKey, String str) {
            super(0);
            this.f16230i = storageKey;
            this.f16231j = str;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PreferencesAdapterBootstrapDecorator.this.adapter.mo18797r(this.f16230i, this.f16231j);
        }
    }

    /* JADX INFO: renamed from: j3.a$s */
    /* JADX INFO: compiled from: PreferencesAdapterBootstrapDecorator.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class s extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageKey f16233i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Set<String> f16234j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(StorageKey storageKey, Set<String> set) {
            super(0);
            this.f16233i = storageKey;
            this.f16234j = set;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PreferencesAdapterBootstrapDecorator.this.adapter.mo18785f(this.f16233i, this.f16234j);
        }
    }

    public PreferencesAdapterBootstrapDecorator(PreferencesAdapter preferencesAdapter, StorageBootstrapper storageBootstrapper, Function1<? super InterfaceC0107a<Unit>, Unit> function1) {
        this.adapter = preferencesAdapter;
        this.latch = new C6869j(1);
        this.storageChangedBlock = preferencesAdapter.mo18787h();
        function1.invoke(new b(storageBootstrapper, this));
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: a */
    public Boolean mo18780a(StorageKey key, Boolean defaultValue) {
        Intrinsics.m19859f(key, "key");
        return (Boolean) m18800x(new e(key, defaultValue));
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: b */
    public boolean mo18781b(StorageKey key) {
        Intrinsics.m19859f(key, "key");
        return ((Boolean) m18800x(new d(key))).booleanValue();
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: c */
    public String mo18782c(StorageKey key, String defaultValue) {
        Intrinsics.m19859f(key, "key");
        return (String) m18800x(new k(key, defaultValue));
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: d */
    public Set<String> mo18783d(StorageKey key, Set<String> defaultValue) {
        Intrinsics.m19859f(key, "key");
        return (Set) m18800x(new l(key, defaultValue));
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: e */
    public Long mo18784e(StorageKey key, Long defaultValue) {
        Intrinsics.m19859f(key, "key");
        return (Long) m18800x(new j(key, defaultValue));
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: f */
    public void mo18785f(StorageKey key, Set<String> value) {
        Intrinsics.m19859f(key, "key");
        m18800x(new s(key, value));
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: g */
    public void mo18786g(StorageKey key, Long value) {
        Intrinsics.m19859f(key, "key");
        m18800x(new q(key, value));
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: h */
    public Function1<StorageKey, Unit> mo18787h() {
        return this.storageChangedBlock;
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: i */
    public <T extends Countable> T mo18788i(StorageKey key, T defaultValue, Function1<? super Integer, ? extends T> converter) {
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(converter, "converter");
        return (T) m18800x(new f(key, defaultValue, converter));
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: j */
    public <T extends Countable> T mo18789j(StorageKey storageKey, Countable.a<T> aVar) {
        return (T) PreferencesAdapter.a.m23724a(this, storageKey, aVar);
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: k */
    public <T extends Countable> DecodedValue<T, Integer> mo18790k(StorageKey storageKey, Countable.a<T> aVar) {
        return PreferencesAdapter.a.m23726c(this, storageKey, aVar);
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: l */
    public Set<StorageKey> mo18791l() {
        return (Set) m18800x(new i());
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: m */
    public <T extends Countable> DecodedValue<T, Integer> mo18792m(StorageKey storageKey, Function1<? super Integer, ? extends T> function1) {
        return PreferencesAdapter.a.m23725b(this, storageKey, function1);
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: n */
    public void mo18793n(StorageKey key, Integer value) {
        Intrinsics.m19859f(key, "key");
        m18800x(new o(key, value));
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: o */
    public <T> T mo18794o(StorageKey key, T defaultValue, Function1<? super String, ? extends T> deserializer) {
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(deserializer, "deserializer");
        return (T) m18800x(new h(key, defaultValue, deserializer));
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: p */
    public Integer mo18795p(StorageKey key, Integer defaultValue) {
        Intrinsics.m19859f(key, "key");
        return (Integer) m18800x(new g(key, defaultValue));
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: q */
    public void mo18796q(StorageKey key, Boolean value) {
        Intrinsics.m19859f(key, "key");
        m18800x(new m(key, value));
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: r */
    public void mo18797r(StorageKey key, String value) {
        Intrinsics.m19859f(key, "key");
        m18800x(new r(key, value));
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: s */
    public <T> void mo18798s(StorageKey key, T value, Function1<? super T, String> serializer) {
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(serializer, "serializer");
        m18800x(new p(key, value, serializer));
    }

    @Override // p423r3.PreferencesAdapter
    /* JADX INFO: renamed from: t */
    public <T extends Countable> void mo18799t(StorageKey key, T value) {
        Intrinsics.m19859f(key, "key");
        m18800x(new n(key, value));
    }

    /* JADX INFO: renamed from: x */
    public final <R> R m18800x(InterfaceC0107a<? extends R> block) {
        this.latch.m23043a();
        return block.invoke();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreferencesAdapterBootstrapDecorator(PreferencesAdapter adapter, StorageBootstrapper bootstrapper, Threading threading) {
        this(adapter, bootstrapper, new Function0(threading));
        Intrinsics.m19859f(adapter, "adapter");
        Intrinsics.m19859f(bootstrapper, "bootstrapper");
        Intrinsics.m19859f(threading, "threading");
    }
}
