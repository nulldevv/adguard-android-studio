package p020C;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p124M3.UpdatableModule;
import p200U.ExtensionsSettingsImpexParamsApplier;
import p200U.ExtensionsSettingsImpexParamsProvider;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C.d, reason: use source file name */
/* JADX INFO: compiled from: ExtensionsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0016\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0004:\u0017;<J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\rH&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001cH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u001cH&¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\rH&¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\rH&¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b&\u0010\bJ\u0017\u0010(\u001a\u00020'2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0006H&¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010,\u001a\u00020'H&¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0014H&¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b2\u0010\bR\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u001eR\u001c\u00109\u001a\u00020\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006="}, m34209d2 = {"LC/d;", "LM3/b;", "LU/e;", "LU/d;", "LC/a;", "extension", "Le7/E;", "X9", "(LC/a;)V", "LC/i;", "extensionsSettingsFromLink", "Aa", "(LC/i;)V", "", "source", "downloadUrl", "oldMetaJson", "LC/d$c;", "E4", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LC/d$c;", "", "fullFunctionalityAvailable", "LC/d$d;", "b", "(Z)LC/d$d;", Action.NAME_ATTRIBUTE, "R8", "(Ljava/lang/String;)Z", "", "I7", "()Ljava/util/List;", "z5", "url", "m9", "(Ljava/lang/String;)V", "LC/d$a;", "y9", "(Ljava/lang/String;)LC/d$a;", "i4", "", "g0", "(LC/a;)I", "Ka", "()V", "idx", "O3", "(LC/a;I)V", "enabled", "M0", "(LC/a;Z)V", "o1", "U8", "extensions", "V0", "()Z", "M8", "(Z)V", "extensionsEnabled", "a", "c", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface ExtensionsManager extends UpdatableModule, ExtensionsSettingsImpexParamsProvider, ExtensionsSettingsImpexParamsApplier {

    /* JADX INFO: renamed from: C.d$a */
    /* JADX INFO: compiled from: ExtensionsManager.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m34209d2 = {"LC/d$a;", "", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "LC/d$a$a;", "LC/d$a$b;", "LC/d$a$c;", "LC/d$a$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface a {

        /* JADX INFO: renamed from: C.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExtensionsManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LC/d$a$a;", "LC/d$a;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C10842a implements a {

            /* JADX INFO: renamed from: a */
            public static final C10842a f637a = new C10842a();
        }

        /* JADX INFO: renamed from: C.d$a$b */
        /* JADX INFO: compiled from: ExtensionsManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LC/d$a$b;", "LC/d$a;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b implements a {

            /* JADX INFO: renamed from: a */
            public static final b f638a = new b();
        }

        /* JADX INFO: renamed from: C.d$a$c */
        /* JADX INFO: compiled from: ExtensionsManager.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LC/d$a$c;", "LC/d$a;", "LC/a;", "extension", "<init>", "(LC/a;)V", "a", "LC/a;", "()LC/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c implements a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final Extension extension;

            public c(Extension extension) {
                Intrinsics3.m34267g(extension, "extension");
                this.extension = extension;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Extension getExtension() {
                return this.extension;
            }
        }

        /* JADX INFO: renamed from: C.d$a$d */
        /* JADX INFO: compiled from: ExtensionsManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LC/d$a$d;", "LC/d$a;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d implements a {

            /* JADX INFO: renamed from: a */
            public static final d f640a = new d();
        }
    }

    /* JADX INFO: renamed from: C.d$b */
    /* JADX INFO: compiled from: ExtensionsManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LC/d$b;", "", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final b f641a = new b();
    }

    /* JADX INFO: renamed from: C.d$c */
    /* JADX INFO: compiled from: ExtensionsManager.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m34209d2 = {"LC/d$c;", "", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "LC/d$c$a;", "LC/d$c$b;", "LC/d$c$c;", "LC/d$c$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface c {

        /* JADX INFO: renamed from: C.d$c$a */
        /* JADX INFO: compiled from: ExtensionsManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LC/d$c$a;", "LC/d$c;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements c {

            /* JADX INFO: renamed from: a */
            public static final a f642a = new a();
        }

        /* JADX INFO: renamed from: C.d$c$b */
        /* JADX INFO: compiled from: ExtensionsManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LC/d$c$b;", "LC/d$c;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b implements c {

            /* JADX INFO: renamed from: a */
            public static final b f643a = new b();
        }

        /* JADX INFO: renamed from: C.d$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExtensionsManager.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LC/d$c$c;", "LC/d$c;", "LC/a;", "extension", "<init>", "(LC/a;)V", "a", "LC/a;", "()LC/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C10843c implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final Extension extension;

            public C10843c(Extension extension) {
                Intrinsics3.m34267g(extension, "extension");
                this.extension = extension;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Extension getExtension() {
                return this.extension;
            }
        }

        /* JADX INFO: renamed from: C.d$c$d */
        /* JADX INFO: compiled from: ExtensionsManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LC/d$c$d;", "LC/d$c;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d implements c {

            /* JADX INFO: renamed from: a */
            public static final d f645a = new d();
        }
    }

    /* JADX INFO: renamed from: C.d$d, reason: from toString */
    /* JADX INFO: compiled from: ExtensionsManager.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"LC/d$d;", "", "", "LC/a;", "enabledExtensions", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ParamsForProtection {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Extension> enabledExtensions;

        public ParamsForProtection(List<Extension> enabledExtensions) {
            Intrinsics3.m34267g(enabledExtensions, "enabledExtensions");
            this.enabledExtensions = enabledExtensions;
        }

        /* JADX INFO: renamed from: a */
        public final List<Extension> m1049a() {
            return this.enabledExtensions;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ParamsForProtection) && Intrinsics3.m34262b(this.enabledExtensions, ((ParamsForProtection) other).enabledExtensions);
        }

        public int hashCode() {
            return this.enabledExtensions.hashCode();
        }

        public String toString() {
            return "ParamsForProtection(enabledExtensions=" + this.enabledExtensions + ")";
        }
    }

    /* JADX INFO: renamed from: Aa */
    void mo1029Aa(ExtensionsSettingsFromLink extensionsSettingsFromLink);

    /* JADX INFO: renamed from: E4 */
    c mo1030E4(String source, String downloadUrl, String oldMetaJson);

    /* JADX INFO: renamed from: I7 */
    List<Extension> mo1031I7();

    /* JADX INFO: renamed from: Ka */
    void mo1032Ka();

    /* JADX INFO: renamed from: M0 */
    void mo1033M0(Extension extension, boolean enabled);

    /* JADX INFO: renamed from: M8 */
    void mo1034M8(boolean z9);

    /* JADX INFO: renamed from: O3 */
    void mo1035O3(Extension extension, int idx);

    /* JADX INFO: renamed from: R8 */
    boolean mo1036R8(String name);

    /* JADX INFO: renamed from: U8 */
    List<Extension> mo1037U8();

    /* JADX INFO: renamed from: V0 */
    boolean mo1038V0();

    /* JADX INFO: renamed from: X9 */
    void mo1039X9(Extension extension);

    /* JADX INFO: renamed from: b */
    ParamsForProtection mo1040b(boolean fullFunctionalityAvailable);

    /* JADX INFO: renamed from: g0 */
    int mo1041g0(Extension extension);

    /* JADX INFO: renamed from: i4 */
    void mo1042i4(Extension extension);

    /* JADX INFO: renamed from: m9 */
    void mo1043m9(String url);

    /* JADX INFO: renamed from: o1 */
    void mo1044o1(Extension extension);

    /* JADX INFO: renamed from: y9 */
    a mo1045y9(String url);

    /* JADX INFO: renamed from: z5 */
    List<Extension> mo1046z5();
}
