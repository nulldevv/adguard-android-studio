package p423r3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Set;
import p323h3.DecodedValue;
import p323h3.StorageKey;
import p376m6.Unit;
import p444t4.Countable;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref3;

/* JADX INFO: renamed from: r3.b, reason: use source file name */
/* JADX INFO: compiled from: PreferencesAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0017\bf\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013JC\u0010\u0018\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0015*\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00018\u00002\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J;\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u001c\"\b\b\u0000\u0010\u0015*\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJC\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u001c\"\b\b\u0000\u0010\u0015*\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0016H\u0016¢\u0006\u0004\b\u001f\u0010 J1\u0010!\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0015*\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0016¢\u0006\u0004\b!\u0010\"JC\u0010$\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0015*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00018\u00002\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0016H&¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b(\u0010)J!\u0010*\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b*\u0010+J!\u0010,\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b,\u0010-J!\u0010.\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b.\u0010/J'\u00100\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0011H&¢\u0006\u0004\b0\u00101J+\u00102\u001a\u00020'\"\b\b\u0000\u0010\u0015*\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b2\u00103JA\u00105\u001a\u00020'\"\b\b\u0000\u0010\u0015*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010&\u001a\u0004\u0018\u00018\u00002\u0014\u00104\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0016H&¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011H&¢\u0006\u0004\b9\u0010:R \u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020'0\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006>"}, m19802d2 = {"Lr3/b;", "", "Lh3/c;", Action.KEY_ATTRIBUTE, "", "defaultValue", "a", "(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;", "", "p", "(Lh3/c;Ljava/lang/Integer;)Ljava/lang/Integer;", "", "e", "(Lh3/c;Ljava/lang/Long;)Ljava/lang/Long;", "", "c", "(Lh3/c;Ljava/lang/String;)Ljava/lang/String;", "", DateTokenConverter.CONVERTER_KEY, "(Lh3/c;Ljava/util/Set;)Ljava/util/Set;", "Lt4/e;", "T", "Lkotlin/Function1;", "converter", IntegerTokenConverter.CONVERTER_KEY, "(Lh3/c;Lt4/e;Lkotlin/jvm/functions/Function1;)Lt4/e;", "Lt4/e$a;", "companion", "Lh3/a;", "k", "(Lh3/c;Lt4/e$a;)Lh3/a;", "m", "(Lh3/c;Lkotlin/jvm/functions/Function1;)Lh3/a;", "j", "(Lh3/c;Lt4/e$a;)Lt4/e;", "deserializer", "o", "(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "value", "Lm6/E;", "q", "(Lh3/c;Ljava/lang/Boolean;)V", "n", "(Lh3/c;Ljava/lang/Integer;)V", "g", "(Lh3/c;Ljava/lang/Long;)V", "r", "(Lh3/c;Ljava/lang/String;)V", "f", "(Lh3/c;Ljava/util/Set;)V", "t", "(Lh3/c;Lt4/e;)V", "serializer", "s", "(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "b", "(Lh3/c;)Z", "l", "()Ljava/util/Set;", "h", "()Lkotlin/jvm/functions/Function1;", "storageChangedBlock", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface PreferencesAdapter {

    /* JADX INFO: renamed from: r3.b$a */
    /* JADX INFO: compiled from: PreferencesAdapter.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: r3.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PreferencesAdapter.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lt4/e;", "T", "", "code", "a", "(I)Lt4/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7872a<T> extends Lambda implements Function1<Integer, T> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Countable.a<T> f20070e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7872a(Countable.a<T> aVar) {
                super(1);
                this.f20070e = aVar;
            }

            /* JADX WARN: Incorrect return type in method signature: (I)TT; */
            /* JADX INFO: renamed from: a */
            public final Countable m23727a(int i9) {
                return Countable.a.ofOrNull$default(this.f20070e, i9, null, 2, null);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return m23727a(num.intValue());
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: r3.b$a$b */
        /* JADX INFO: compiled from: PreferencesAdapter.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lt4/e;", "T", "", "code", "a", "(I)Lt4/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b<T> extends Lambda implements Function1<Integer, T> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Countable.a<T> f20071e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Countable.a<T> aVar) {
                super(1);
                this.f20071e = aVar;
            }

            /* JADX WARN: Incorrect return type in method signature: (I)TT; */
            /* JADX INFO: renamed from: a */
            public final Countable m23728a(int i9) {
                return Countable.a.ofOrNull$default(this.f20071e, i9, null, 2, null);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return m23728a(num.intValue());
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: r3.b$a$c */
        /* JADX INFO: compiled from: PreferencesAdapter.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lt4/e;", "T", "", "code", "a", "(I)Lt4/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c<T> extends Lambda implements Function1<Integer, T> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref3<Integer> f20072e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<Integer, T> f20073i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(Ref3<Integer> ref3, Function1<? super Integer, ? extends T> function1) {
                super(1);
                this.f20072e = ref3;
                this.f20073i = function1;
            }

            /* JADX WARN: Incorrect return type in method signature: (I)TT; */
            /* JADX INFO: renamed from: a */
            public final Countable m23729a(int i9) {
                this.f20072e.f16745e = (T) Integer.valueOf(i9);
                return (Countable) this.f20073i.invoke(Integer.valueOf(i9));
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return m23729a(num.intValue());
            }
        }

        /* JADX INFO: renamed from: a */
        public static <T extends Countable> T m23724a(PreferencesAdapter preferencesAdapter, StorageKey key, Countable.a<T> companion) {
            Intrinsics.m19859f(key, "key");
            Intrinsics.m19859f(companion, "companion");
            return (T) preferencesAdapter.mo18788i(key, null, new C7872a(companion));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static <T extends Countable> DecodedValue<T, Integer> m23725b(PreferencesAdapter preferencesAdapter, StorageKey key, Function1<? super Integer, ? extends T> converter) {
            Intrinsics.m19859f(key, "key");
            Intrinsics.m19859f(converter, "converter");
            if (!preferencesAdapter.mo18781b(key)) {
                return DecodedValue.a.f13730a;
            }
            Ref3 ref3 = new Ref3();
            Countable countableMo18788i = preferencesAdapter.mo18788i(key, null, new c(ref3, converter));
            if (countableMo18788i != null) {
                return new DecodedValue.Recognized(countableMo18788i);
            }
            Integer num = (Integer) ref3.f16745e;
            return num != null ? new DecodedValue.Unrecognized(Integer.valueOf(num.intValue())) : DecodedValue.a.f13730a;
        }

        /* JADX INFO: renamed from: c */
        public static <T extends Countable> DecodedValue<T, Integer> m23726c(PreferencesAdapter preferencesAdapter, StorageKey key, Countable.a<T> companion) {
            Intrinsics.m19859f(key, "key");
            Intrinsics.m19859f(companion, "companion");
            return preferencesAdapter.mo18792m(key, new b(companion));
        }
    }

    /* JADX INFO: renamed from: a */
    Boolean mo18780a(StorageKey key, Boolean defaultValue);

    /* JADX INFO: renamed from: b */
    boolean mo18781b(StorageKey key);

    /* JADX INFO: renamed from: c */
    String mo18782c(StorageKey key, String defaultValue);

    /* JADX INFO: renamed from: d */
    Set<String> mo18783d(StorageKey key, Set<String> defaultValue);

    /* JADX INFO: renamed from: e */
    Long mo18784e(StorageKey key, Long defaultValue);

    /* JADX INFO: renamed from: f */
    void mo18785f(StorageKey key, Set<String> value);

    /* JADX INFO: renamed from: g */
    void mo18786g(StorageKey key, Long value);

    /* JADX INFO: renamed from: h */
    Function1<StorageKey, Unit> mo18787h();

    /* JADX INFO: renamed from: i */
    <T extends Countable> T mo18788i(StorageKey key, T defaultValue, Function1<? super Integer, ? extends T> converter);

    /* JADX INFO: renamed from: j */
    <T extends Countable> T mo18789j(StorageKey key, Countable.a<T> companion);

    /* JADX INFO: renamed from: k */
    <T extends Countable> DecodedValue<T, Integer> mo18790k(StorageKey key, Countable.a<T> companion);

    /* JADX INFO: renamed from: l */
    Set<StorageKey> mo18791l();

    /* JADX INFO: renamed from: m */
    <T extends Countable> DecodedValue<T, Integer> mo18792m(StorageKey key, Function1<? super Integer, ? extends T> converter);

    /* JADX INFO: renamed from: n */
    void mo18793n(StorageKey key, Integer value);

    /* JADX INFO: renamed from: o */
    <T> T mo18794o(StorageKey key, T defaultValue, Function1<? super String, ? extends T> deserializer);

    /* JADX INFO: renamed from: p */
    Integer mo18795p(StorageKey key, Integer defaultValue);

    /* JADX INFO: renamed from: q */
    void mo18796q(StorageKey key, Boolean value);

    /* JADX INFO: renamed from: r */
    void mo18797r(StorageKey key, String value);

    /* JADX INFO: renamed from: s */
    <T> void mo18798s(StorageKey key, T value, Function1<? super T, String> serializer);

    /* JADX INFO: renamed from: t */
    <T extends Countable> void mo18799t(StorageKey key, T value);
}
