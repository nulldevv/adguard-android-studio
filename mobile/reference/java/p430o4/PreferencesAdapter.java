package p430o4;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Set;
import p320e4.DecodedValue;
import p320e4.StorageKey;
import p323e7.Unit;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;

/* JADX INFO: renamed from: o4.b, reason: use source file name */
/* JADX INFO: compiled from: PreferencesAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0017\bf\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013JC\u0010\u0018\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0015*\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00018\u00002\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J;\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u001c\"\b\b\u0000\u0010\u0015*\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJC\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u001c\"\b\b\u0000\u0010\u0015*\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0016H\u0016¢\u0006\u0004\b\u001f\u0010 J1\u0010!\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0015*\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0016¢\u0006\u0004\b!\u0010\"JC\u0010$\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0015*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00018\u00002\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0016H&¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b(\u0010)J!\u0010*\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b*\u0010+J!\u0010,\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b,\u0010-J!\u0010.\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b.\u0010/J'\u00100\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0011H&¢\u0006\u0004\b0\u00101J+\u00102\u001a\u00020'\"\b\b\u0000\u0010\u0015*\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b2\u00103JA\u00105\u001a\u00020'\"\b\b\u0000\u0010\u0015*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00018\u00002\u0014\u00104\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0016H&¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011H&¢\u0006\u0004\b9\u0010:R \u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020'0\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006>"}, m34209d2 = {"Lo4/b;", "", "Le4/c;", Action.KEY_ATTRIBUTE, "", "defaultValue", "s", "(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;", "", "h", "(Le4/c;Ljava/lang/Integer;)Ljava/lang/Integer;", "", "g", "(Le4/c;Ljava/lang/Long;)Ljava/lang/Long;", "", "n", "(Le4/c;Ljava/lang/String;)Ljava/lang/String;", "", "a", "(Le4/c;Ljava/util/Set;)Ljava/util/Set;", "Lx5/e;", "T", "Lkotlin/Function1;", "converter", "r", "(Le4/c;Lx5/e;Lkotlin/jvm/functions/Function1;)Lx5/e;", "Lx5/e$a;", "companion", "Le4/a;", "q", "(Le4/c;Lx5/e$a;)Le4/a;", "k", "(Le4/c;Lkotlin/jvm/functions/Function1;)Le4/a;", "p", "(Le4/c;Lx5/e$a;)Lx5/e;", "deserializer", "c", "(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "value", "Le7/E;", "m", "(Le4/c;Ljava/lang/Boolean;)V", "t", "(Le4/c;Ljava/lang/Integer;)V", "b", "(Le4/c;Ljava/lang/Long;)V", "j", "(Le4/c;Ljava/lang/String;)V", "o", "(Le4/c;Ljava/util/Set;)V", DateTokenConverter.CONVERTER_KEY, "(Le4/c;Lx5/e;)V", "serializer", IntegerTokenConverter.CONVERTER_KEY, "(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "l", "(Le4/c;)Z", "f", "()Ljava/util/Set;", "e", "()Lkotlin/jvm/functions/Function1;", "storageChangedBlock", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface PreferencesAdapter {

    /* JADX INFO: renamed from: o4.b$a */
    /* JADX INFO: compiled from: PreferencesAdapter.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: o4.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PreferencesAdapter.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lx5/e;", "T", "", "code", "a", "(I)Lx5/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11669a<T> extends Lambda implements Function1<Integer, T> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Countable.a<T> f38776e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11669a(Countable.a<T> aVar) {
                super(1);
                this.f38776e = aVar;
            }

            /* JADX WARN: Incorrect return type in method signature: (I)TT; */
            /* JADX INFO: renamed from: a */
            public final Countable m36305a(int i10) {
                return Countable.a.ofOrNull$default(this.f38776e, i10, null, 2, null);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return m36305a(num.intValue());
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: o4.b$a$b */
        /* JADX INFO: compiled from: PreferencesAdapter.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lx5/e;", "T", "", "code", "a", "(I)Lx5/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b<T> extends Lambda implements Function1<Integer, T> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Countable.a<T> f38777e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Countable.a<T> aVar) {
                super(1);
                this.f38777e = aVar;
            }

            /* JADX WARN: Incorrect return type in method signature: (I)TT; */
            /* JADX INFO: renamed from: a */
            public final Countable m36306a(int i10) {
                return Countable.a.ofOrNull$default(this.f38777e, i10, null, 2, null);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return m36306a(num.intValue());
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: o4.b$a$c */
        /* JADX INFO: compiled from: PreferencesAdapter.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lx5/e;", "T", "", "code", "a", "(I)Lx5/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c<T> extends Lambda implements Function1<Integer, T> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<Integer> f38778e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<Integer, T> f38779i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(Ref4<Integer> ref4, Function1<? super Integer, ? extends T> function1) {
                super(1);
                this.f38778e = ref4;
                this.f38779i = function1;
            }

            /* JADX WARN: Incorrect return type in method signature: (I)TT; */
            /* JADX INFO: renamed from: a */
            public final Countable m36307a(int i10) {
                this.f38778e.f36707e = (T) Integer.valueOf(i10);
                return (Countable) this.f38779i.invoke(Integer.valueOf(i10));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return m36307a(num.intValue());
            }
        }

        /* JADX INFO: renamed from: a */
        public static <T extends Countable> T m36302a(PreferencesAdapter preferencesAdapter, StorageKey key, Countable.a<T> companion) {
            Intrinsics3.m34267g(key, "key");
            Intrinsics3.m34267g(companion, "companion");
            return (T) preferencesAdapter.mo9396r(key, null, new C11669a(companion));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static <T extends Countable> DecodedValue<T, Integer> m36303b(PreferencesAdapter preferencesAdapter, StorageKey key, Function1<? super Integer, ? extends T> converter) {
            Intrinsics3.m34267g(key, "key");
            Intrinsics3.m34267g(converter, "converter");
            if (!preferencesAdapter.mo9390l(key)) {
                return DecodedValue.a.f31203a;
            }
            Ref4 ref4 = new Ref4();
            Countable countableMo9396r = preferencesAdapter.mo9396r(key, null, new c(ref4, converter));
            if (countableMo9396r != null) {
                return new DecodedValue.Recognized(countableMo9396r);
            }
            Integer num = (Integer) ref4.f36707e;
            return num != null ? new DecodedValue.Unrecognized(Integer.valueOf(num.intValue())) : DecodedValue.a.f31203a;
        }

        /* JADX INFO: renamed from: c */
        public static <T extends Countable> DecodedValue<T, Integer> m36304c(PreferencesAdapter preferencesAdapter, StorageKey key, Countable.a<T> companion) {
            Intrinsics3.m34267g(key, "key");
            Intrinsics3.m34267g(companion, "companion");
            return preferencesAdapter.mo9389k(key, new b(companion));
        }
    }

    /* JADX INFO: renamed from: a */
    Set<String> mo9379a(StorageKey key, Set<String> defaultValue);

    /* JADX INFO: renamed from: b */
    void mo9380b(StorageKey key, Long value);

    /* JADX INFO: renamed from: c */
    <T> T mo9381c(StorageKey key, T defaultValue, Function1<? super String, ? extends T> deserializer);

    /* JADX INFO: renamed from: d */
    <T extends Countable> void mo9382d(StorageKey key, T value);

    /* JADX INFO: renamed from: e */
    Function1<StorageKey, Unit> mo9383e();

    /* JADX INFO: renamed from: f */
    Set<StorageKey> mo9384f();

    /* JADX INFO: renamed from: g */
    Long mo9385g(StorageKey key, Long defaultValue);

    /* JADX INFO: renamed from: h */
    Integer mo9386h(StorageKey key, Integer defaultValue);

    /* JADX INFO: renamed from: i */
    <T> void mo9387i(StorageKey key, T value, Function1<? super T, String> serializer);

    /* JADX INFO: renamed from: j */
    void mo9388j(StorageKey key, String value);

    /* JADX INFO: renamed from: k */
    <T extends Countable> DecodedValue<T, Integer> mo9389k(StorageKey key, Function1<? super Integer, ? extends T> converter);

    /* JADX INFO: renamed from: l */
    boolean mo9390l(StorageKey key);

    /* JADX INFO: renamed from: m */
    void mo9391m(StorageKey key, Boolean value);

    /* JADX INFO: renamed from: n */
    String mo9392n(StorageKey key, String defaultValue);

    /* JADX INFO: renamed from: o */
    void mo9393o(StorageKey key, Set<String> value);

    /* JADX INFO: renamed from: p */
    <T extends Countable> T mo9394p(StorageKey key, Countable.a<T> companion);

    /* JADX INFO: renamed from: q */
    <T extends Countable> DecodedValue<T, Integer> mo9395q(StorageKey key, Countable.a<T> companion);

    /* JADX INFO: renamed from: r */
    <T extends Countable> T mo9396r(StorageKey key, T defaultValue, Function1<? super Integer, ? extends T> converter);

    /* JADX INFO: renamed from: s */
    Boolean mo9397s(StorageKey key, Boolean defaultValue);

    /* JADX INFO: renamed from: t */
    void mo9398t(StorageKey key, Integer value);
}
