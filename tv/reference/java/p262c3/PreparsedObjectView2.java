package p262c3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.serialization.json.driver.DeserializedJsonViewDriver;
import com.adguard.mobile.multikit.common.serialization.json.driver.JsonerDriver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import p197V7.StringNumberConversions;
import p197V7.Strings2;
import p238a3.JsonDeserializable;
import p303f3.DeserializedJsonView;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: c3.d, reason: use source file name */
/* JADX INFO: compiled from: PreparsedObjectView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 -2\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\u000f\u001a\u00020\u00022\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ3\u0010\"\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\u000f\u001a\u00020\u00022\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000 H\u0016¢\u0006\u0004\b\"\u0010#J5\u0010%\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010$\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\u000f\u001a\u00020\u00022\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0016¢\u0006\u0004\b%\u0010&J3\u0010'\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\u000f\u001a\u00020\u00022\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0016¢\u0006\u0004\b'\u0010&J9\u0010)\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\u000f\u001a\u00020\u00022\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000 H\u0016¢\u0006\u0004\b)\u0010*J\u0011\u0010+\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b+\u0010,J\u0011\u0010-\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b-\u0010.J%\u0010/\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0016¢\u0006\u0004\b/\u00100J+\u00101\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001b2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000 H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0018H\u0016¢\u0006\u0004\b3\u00104J\u0011\u00105\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b5\u0010,J1\u00106\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$\"\u0004\b\u0000\u0010\u001b2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000 H\u0016¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\b\u0012\u0004\u0012\u00020\u00020$H\u0016¢\u0006\u0004\b8\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010;R0\u0010?\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0<j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b`=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010>¨\u0006@"}, m19802d2 = {"Lc3/d;", "Lf3/a;", "", "packed", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;", "jsonerDriver", "<init>", "(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;)V", "Lc3/b;", "entry", "s", "(Lc3/b;)Ljava/lang/String;", "r", "(Lc3/b;)Lf3/a;", "q", Action.KEY_ATTRIBUTE, "o", "(Ljava/lang/String;)Ljava/lang/String;", "", "b", "(Ljava/lang/String;)Ljava/lang/Integer;", "", "a", "(Ljava/lang/String;)Ljava/lang/Long;", "", "g", "(Ljava/lang/String;)Ljava/lang/Boolean;", "T", "La3/a;", "deserializable", "p", "(Ljava/lang/String;La3/a;)Ljava/lang/Object;", "Lkotlin/Function1;", "block", "k", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "t", "(Ljava/lang/String;La3/a;)Ljava/util/List;", "f", "iterator", "m", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "e", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Integer;", "l", "(La3/a;)Ljava/lang/Object;", "j", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "n", "()Z", "c", "h", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "Ljava/lang/String;", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "fields", "jsoner_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PreparsedObjectView2 implements DeserializedJsonView {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String packed;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonerDriver jsonerDriver;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final HashMap<String, PreparsedObjectView> fields;

    /* JADX INFO: renamed from: c3.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PreparsedObjectView.kt */
    @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"Lc3/d$a;", "", "<init>", "()V", "", "packed", "Ljava/util/HashMap;", "Lc3/b;", "Lkotlin/collections/HashMap;", "a", "(Ljava/lang/String;)Ljava/util/HashMap;", "jsoner_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final HashMap<String, PreparsedObjectView> m10233a(String packed) {
            int i9;
            int i10;
            Intrinsics.m19859f(packed, "packed");
            HashMap<String, PreparsedObjectView> map = new HashMap<>(((((packed.length() / 17) + 1) * 4) / 3) + 1);
            int i11 = 0;
            while (i11 < packed.length()) {
                int iCharAt = 0;
                while (i11 < packed.length() && packed.charAt(i11) != ':') {
                    iCharAt = (iCharAt * 10) + (packed.charAt(i11) - '0');
                    i11++;
                }
                if (i11 >= packed.length()) {
                    break;
                }
                int i12 = i11 + 1;
                int i13 = iCharAt + i12;
                String strSubstring = packed.substring(i12, i13);
                Intrinsics.m19858e(strSubstring, "substring(...)");
                int iCharAt2 = 0;
                while (i13 < packed.length() && packed.charAt(i13) != ':') {
                    iCharAt2 = (iCharAt2 * 10) + (packed.charAt(i13) - '0');
                    i13++;
                }
                if (i13 >= packed.length()) {
                    break;
                }
                int i14 = i13 + 1;
                char cCharAt = packed.charAt(i14);
                char cCharAt2 = iCharAt2 > 1 ? packed.charAt(i13 + 2) : (char) 0;
                int i15 = i14 + iCharAt2;
                int iCharAt3 = 0;
                while (i15 < packed.length() && packed.charAt(i15) != ':') {
                    iCharAt3 = (iCharAt3 * 10) + (packed.charAt(i15) - '0');
                    i15++;
                }
                if (i15 >= packed.length() || (i10 = iCharAt3 + (i9 = i15 + 1)) > packed.length()) {
                    break;
                }
                map.put(strSubstring, new PreparsedObjectView(cCharAt, cCharAt2, i9, i10));
                i11 = i10;
            }
            return map;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: c3.d$b */
    /* JADX INFO: compiled from: PreparsedObjectView.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"T", "Lf3/a;", "it", "a", "(Lf3/a;)Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b<T> extends Lambda implements Function1<DeserializedJsonView, T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ JsonDeserializable<T> f8506e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(JsonDeserializable<T> jsonDeserializable) {
            super(1);
            this.f8506e = jsonDeserializable;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final T invoke(DeserializedJsonView it) {
            Intrinsics.m19859f(it, "it");
            return (T) it.mo10218l(this.f8506e);
        }
    }

    public PreparsedObjectView2(String packed, JsonerDriver jsonerDriver) {
        Intrinsics.m19859f(packed, "packed");
        Intrinsics.m19859f(jsonerDriver, "jsonerDriver");
        this.packed = packed;
        this.jsonerDriver = jsonerDriver;
        this.fields = INSTANCE.m10233a(packed);
    }

    /* JADX INFO: renamed from: r */
    private final DeserializedJsonView m10229r(PreparsedObjectView entry) {
        DeserializedJsonViewDriver deserializedJsonViewDriverM11823b;
        char typeFirst = entry.getTypeFirst();
        if (typeFirst == 'P') {
            char typeSecond = entry.getTypeSecond();
            if (typeSecond == 'O') {
                return new PreparsedObjectView2(m10230s(entry), this.jsonerDriver);
            }
            if (typeSecond == 'A') {
                return PreparsedArrayView.INSTANCE.m10226b(m10230s(entry), this.jsonerDriver);
            }
            return null;
        }
        String str = "";
        if (typeFirst == 'O') {
            DeserializedJsonViewDriver deserializedJsonViewDriverM11823b2 = this.jsonerDriver.m11823b(m10230s(entry));
            if (deserializedJsonViewDriverM11823b2 == null) {
                return null;
            }
            try {
                String strM11821d = deserializedJsonViewDriverM11823b2.m11821d();
                if (strM11821d != null) {
                    str = strM11821d;
                }
                return new PreparsedObjectView2(str, this.jsonerDriver);
            } finally {
                deserializedJsonViewDriverM11823b2.m11818a();
            }
        }
        if (typeFirst != 'A') {
            if (typeFirst == 'N') {
                return null;
            }
            return new PreparsedPrimitiveView(entry, this.packed);
        }
        if (entry.getTypeSecond() != 0 || (deserializedJsonViewDriverM11823b = this.jsonerDriver.m11823b(m10230s(entry))) == null) {
            return null;
        }
        try {
            String strM11820c = deserializedJsonViewDriverM11823b.m11820c();
            if (strM11820c != null) {
                str = strM11820c;
            }
            return PreparsedArrayView.INSTANCE.m10226b(str, this.jsonerDriver);
        } finally {
            deserializedJsonViewDriverM11823b.m11818a();
        }
    }

    /* JADX INFO: renamed from: s */
    private final String m10230s(PreparsedObjectView entry) {
        String strSubstring = this.packed.substring(entry.getValueStart(), entry.getValueEnd());
        Intrinsics.m19858e(strSubstring, "substring(...)");
        return strSubstring;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: a */
    public Long mo10207a(String key) {
        Intrinsics.m19859f(key, "key");
        PreparsedObjectView preparsedObjectView = this.fields.get(key);
        if (preparsedObjectView == null || preparsedObjectView.getTypeFirst() == 'N') {
            return null;
        }
        return StringNumberConversions.m7122o(m10230s(preparsedObjectView));
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: b */
    public Integer mo10208b(String key) {
        Intrinsics.m19859f(key, "key");
        PreparsedObjectView preparsedObjectView = this.fields.get(key);
        if (preparsedObjectView == null || preparsedObjectView.getTypeFirst() == 'N') {
            return null;
        }
        return StringNumberConversions.m7120m(m10230s(preparsedObjectView));
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: c */
    public String mo10209c() {
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: d */
    public Integer mo10210d() {
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: e */
    public String mo10211e() {
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: f */
    public <T> List<T> mo10212f(String key, JsonDeserializable<T> deserializable) {
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(deserializable, "deserializable");
        List<T> listM10232t = m10232t(key, deserializable);
        if (listM10232t != null) {
            return _Collections.m21920j0(listM10232t);
        }
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: g */
    public Boolean mo10213g(String key) {
        Intrinsics.m19859f(key, "key");
        PreparsedObjectView preparsedObjectView = this.fields.get(key);
        if (preparsedObjectView == null || preparsedObjectView.getTypeFirst() == 'N') {
            return null;
        }
        return Strings2.m7189b1(m10230s(preparsedObjectView));
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: h */
    public <T> List<T> mo10214h(Function1<? super DeserializedJsonView, ? extends T> iterator) {
        Intrinsics.m19859f(iterator, "iterator");
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: i */
    public List<String> mo10215i() {
        Set<String> setKeySet = this.fields.keySet();
        Intrinsics.m19858e(setKeySet, "<get-keys>(...)");
        return _Collections.m21902Z0(setKeySet);
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: j */
    public <T> T mo10216j(Function1<? super DeserializedJsonView, ? extends T> block) {
        Intrinsics.m19859f(block, "block");
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: k */
    public <T> T mo10217k(String key, Function1<? super DeserializedJsonView, ? extends T> block) {
        DeserializedJsonView deserializedJsonViewM10229r;
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(block, "block");
        PreparsedObjectView preparsedObjectView = this.fields.get(key);
        if (preparsedObjectView == null || preparsedObjectView.getTypeFirst() == 'N' || (deserializedJsonViewM10229r = m10229r(preparsedObjectView)) == null) {
            return null;
        }
        return block.invoke(deserializedJsonViewM10229r);
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: l */
    public <T> T mo10218l(JsonDeserializable<T> deserializable) {
        Intrinsics.m19859f(deserializable, "deserializable");
        return null;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: m */
    public <T> List<T> mo10219m(String key, Function1<? super DeserializedJsonView, ? extends T> iterator) {
        DeserializedJsonView deserializedJsonViewM10231q;
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(iterator, "iterator");
        PreparsedObjectView preparsedObjectView = this.fields.get(key);
        if (preparsedObjectView == null || preparsedObjectView.getTypeFirst() == 'N' || (deserializedJsonViewM10231q = m10231q(preparsedObjectView)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (deserializedJsonViewM10231q.mo10220n()) {
            arrayList.add(iterator.invoke(deserializedJsonViewM10231q));
        }
        return arrayList;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: n */
    public boolean mo10220n() {
        return false;
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: o */
    public String mo10221o(String key) {
        Intrinsics.m19859f(key, "key");
        PreparsedObjectView preparsedObjectView = this.fields.get(key);
        if (preparsedObjectView == null || preparsedObjectView.getTypeFirst() == 'N') {
            return null;
        }
        return m10230s(preparsedObjectView);
    }

    @Override // p303f3.DeserializedJsonView
    /* JADX INFO: renamed from: p */
    public <T> T mo10222p(String key, JsonDeserializable<T> deserializable) {
        DeserializedJsonView deserializedJsonViewM10229r;
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(deserializable, "deserializable");
        PreparsedObjectView preparsedObjectView = this.fields.get(key);
        if (preparsedObjectView == null || preparsedObjectView.getTypeFirst() == 'N' || (deserializedJsonViewM10229r = m10229r(preparsedObjectView)) == null) {
            return null;
        }
        return deserializable.mo7a(deserializedJsonViewM10229r);
    }

    /* JADX INFO: renamed from: q */
    public final DeserializedJsonView m10231q(PreparsedObjectView entry) {
        char typeFirst = entry.getTypeFirst();
        if (typeFirst == 'P') {
            if (entry.getTypeSecond() == 'A') {
                return PreparsedArrayView.INSTANCE.m10226b(m10230s(entry), this.jsonerDriver);
            }
            return null;
        }
        if (typeFirst != 'A') {
            return null;
        }
        if (entry.getTypeSecond() != 0) {
            return PreparsedArrayView.INSTANCE.m10225a(entry.getTypeSecond(), m10230s(entry), this.jsonerDriver);
        }
        DeserializedJsonViewDriver deserializedJsonViewDriverM11823b = this.jsonerDriver.m11823b(m10230s(entry));
        if (deserializedJsonViewDriverM11823b == null) {
            return null;
        }
        try {
            String strM11820c = deserializedJsonViewDriverM11823b.m11820c();
            if (strM11820c == null) {
                strM11820c = "";
            }
            return PreparsedArrayView.INSTANCE.m10226b(strM11820c, this.jsonerDriver);
        } finally {
            deserializedJsonViewDriverM11823b.m11818a();
        }
    }

    /* JADX INFO: renamed from: t */
    public <T> List<T> m10232t(String key, JsonDeserializable<T> deserializable) {
        Intrinsics.m19859f(key, "key");
        Intrinsics.m19859f(deserializable, "deserializable");
        return mo10219m(key, new b(deserializable));
    }
}
