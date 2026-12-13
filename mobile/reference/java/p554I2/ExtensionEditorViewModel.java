package p554I2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p020C.Extension;
import p020C.ExtensionMeta;
import p020C.ExtensionsManager;
import p094J3.EventsManager;
import p126M5.UiStateViewModel;
import p139N8.Indent;
import p139N8.StringsJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p407m3.Threading;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p528x3.StringExtensions3;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I2.v, reason: use source file name */
/* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u0000 82\b\u0012\u0004\u0012\u00020\u00020\u0001:\b9:;<1368B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u000fJ\r\u0010\u0018\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0011J\u0015\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u000fJ\u000f\u0010\u001e\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\"\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u00022\u0006\u0010!\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010*\u001a\u00020)2\u0006\u0010$\u001a\u00020\u00192\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020'2\u0006\u0010,\u001a\u00020\u0013H\u0002¢\u0006\u0004\b-\u0010.J\u0013\u0010/\u001a\u00020\u000b*\u00020\u0013H\u0002¢\u0006\u0004\b/\u00100R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00104¨\u0006="}, m34209d2 = {"LI2/v;", "LM5/b;", "LI2/v$b;", "LC/d;", "extensionsManager", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(LC/d;LJ3/t;Lm3/N;)V", "", "source", "Le7/E;", "H", "(Ljava/lang/String;)V", "G", "()V", "extensionName", "LI2/v$e;", "extensionType", "D", "(Ljava/lang/String;LI2/v$e;)V", "A", "x", "LC/a;", "extension", "C", "(LC/a;)V", "F", "k", "()LI2/v$b;", "previousConfiguration", "configuration", "l", "(LI2/v$b;LI2/v$b;)V", "parsedExtension", "E", "(LC/a;LI2/v$b;)LI2/v$b;", "LI2/v$d;", "mode", "", "B", "(LC/a;LI2/v$d;)Z", "type", "z", "(LI2/v$d;LI2/v$e;)Ljava/lang/String;", "y", "(LI2/v$e;)Ljava/lang/String;", "e", "LC/d;", "f", "Ljava/lang/String;", "initialSource", "g", "currentSource", "h", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ExtensionEditorViewModel extends UiStateViewModel<Configuration> {

    /* JADX INFO: renamed from: i */
    public static final Logger2 f5140i = LoggerFactory.f756a.m1215b(Reflection.m34216b(ExtensionEditorViewModel.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ExtensionsManager extensionsManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public String initialSource;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String currentSource;

    /* JADX INFO: renamed from: I2.v$b, reason: from toString */
    /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
    @Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b#\u0010\u000f\"\u0004\b%\u0010&R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)\"\u0004\b*\u0010+R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010,\u001a\u0004\b\u001d\u0010-\"\u0004\b.\u0010/¨\u00060"}, m34209d2 = {"LI2/v$b;", "LM5/b$a;", "LI2/v$d;", "mode", "LI2/v$e;", "type", "", "source", "LI2/v$g;", "state", "LI2/v$f;", "notifyAction", "<init>", "(LI2/v$d;LI2/v$e;Ljava/lang/String;LI2/v$g;LI2/v$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LI2/v$d;", "()LI2/v$d;", "f", "(LI2/v$d;)V", "b", "LI2/v$e;", "e", "()LI2/v$e;", "j", "(LI2/v$e;)V", "c", "Ljava/lang/String;", "h", "(Ljava/lang/String;)V", DateTokenConverter.CONVERTER_KEY, "LI2/v$g;", "()LI2/v$g;", IntegerTokenConverter.CONVERTER_KEY, "(LI2/v$g;)V", "LI2/v$f;", "()LI2/v$f;", "g", "(LI2/v$f;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration implements UiStateViewModel.a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public d mode;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public e type;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public String source;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public g state;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public f notifyAction;

        public Configuration(d mode, e type, String source, g state, f fVar) {
            Intrinsics3.m34267g(mode, "mode");
            Intrinsics3.m34267g(type, "type");
            Intrinsics3.m34267g(source, "source");
            Intrinsics3.m34267g(state, "state");
            this.mode = mode;
            this.type = type;
            this.source = source;
            this.state = state;
            this.notifyAction = fVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final d getMode() {
            return this.mode;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final f getNotifyAction() {
            return this.notifyAction;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final g getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final e getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return Intrinsics3.m34262b(this.mode, configuration.mode) && this.type == configuration.type && Intrinsics3.m34262b(this.source, configuration.source) && Intrinsics3.m34262b(this.state, configuration.state) && Intrinsics3.m34262b(this.notifyAction, configuration.notifyAction);
        }

        /* JADX INFO: renamed from: f */
        public final void m6154f(d dVar) {
            Intrinsics3.m34267g(dVar, "<set-?>");
            this.mode = dVar;
        }

        /* JADX INFO: renamed from: g */
        public final void m6155g(f fVar) {
            this.notifyAction = fVar;
        }

        /* JADX INFO: renamed from: h */
        public final void m6156h(String str) {
            Intrinsics3.m34267g(str, "<set-?>");
            this.source = str;
        }

        public int hashCode() {
            int iHashCode = ((((((this.mode.hashCode() * 31) + this.type.hashCode()) * 31) + this.source.hashCode()) * 31) + this.state.hashCode()) * 31;
            f fVar = this.notifyAction;
            return iHashCode + (fVar == null ? 0 : fVar.hashCode());
        }

        /* JADX INFO: renamed from: i */
        public final void m6157i(g gVar) {
            Intrinsics3.m34267g(gVar, "<set-?>");
            this.state = gVar;
        }

        /* JADX INFO: renamed from: j */
        public final void m6158j(e eVar) {
            Intrinsics3.m34267g(eVar, "<set-?>");
            this.type = eVar;
        }

        public String toString() {
            return "Configuration(mode=" + this.mode + ", type=" + this.type + ", source=" + this.source + ", state=" + this.state + ", notifyAction=" + this.notifyAction + ")";
        }
    }

    /* JADX INFO: renamed from: I2.v$c */
    /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"LI2/v$c;", "", "<init>", "(Ljava/lang/String;I)V", "UnsupportedUserStyle", "ParseError", "NameTooLong", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum c {
        UnsupportedUserStyle,
        ParseError,
        NameTooLong;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: I2.v$d */
    /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/v$d;", "", "a", "b", "LI2/v$d$a;", "LI2/v$d$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface d {

        /* JADX INFO: renamed from: I2.v$d$a */
        /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/v$d$a;", "LI2/v$d;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements d {

            /* JADX INFO: renamed from: a */
            public static final a f5149a = new a();
        }

        /* JADX INFO: renamed from: I2.v$d$b */
        /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LI2/v$d$b;", "LI2/v$d;", "", Action.NAME_ATTRIBUTE, "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b implements d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String name;

            public b(String name) {
                Intrinsics3.m34267g(name, "name");
                this.name = name;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getName() {
                return this.name;
            }
        }
    }

    /* JADX INFO: renamed from: I2.v$e */
    /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/v$e;", "", "<init>", "(Ljava/lang/String;I)V", "Userscript", "Userstyle", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum e {
        Userscript,
        Userstyle;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<e> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: I2.v$f */
    /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m34209d2 = {"LI2/v$f;", "", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "LI2/v$f$a;", "LI2/v$f$b;", "LI2/v$f$c;", "LI2/v$f$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface f {

        /* JADX INFO: renamed from: I2.v$f$a, reason: from toString */
        /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
        @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"LI2/v$f$a;", "LI2/v$f;", "LC/a;", "extension", "<init>", "(LC/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LC/a;", "()LC/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class DuplicateName implements f {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final Extension extension;

            public DuplicateName(Extension extension) {
                Intrinsics3.m34267g(extension, "extension");
                this.extension = extension;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Extension getExtension() {
                return this.extension;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DuplicateName) && Intrinsics3.m34262b(this.extension, ((DuplicateName) other).extension);
            }

            public int hashCode() {
                return this.extension.hashCode();
            }

            public String toString() {
                return "DuplicateName(extension=" + this.extension + ")";
            }
        }

        /* JADX INFO: renamed from: I2.v$f$b */
        /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LI2/v$f$b;", "LI2/v$f;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class b implements f {

            /* JADX INFO: renamed from: a */
            public static final b f5152a = new b();

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return -1036821356;
            }

            public String toString() {
                return "GoBack";
            }
        }

        /* JADX INFO: renamed from: I2.v$f$c */
        /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LI2/v$f$c;", "LI2/v$f;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class c implements f {

            /* JADX INFO: renamed from: a */
            public static final c f5153a = new c();

            public boolean equals(Object other) {
                return this == other || (other instanceof c);
            }

            public int hashCode() {
                return -1669586881;
            }

            public String toString() {
                return "SaveFailed";
            }
        }

        /* JADX INFO: renamed from: I2.v$f$d */
        /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LI2/v$f$d;", "LI2/v$f;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class d implements f {

            /* JADX INFO: renamed from: a */
            public static final d f5154a = new d();

            public boolean equals(Object other) {
                return this == other || (other instanceof d);
            }

            public int hashCode() {
                return -564626182;
            }

            public String toString() {
                return "UnsavedChanges";
            }
        }
    }

    /* JADX INFO: renamed from: I2.v$g */
    /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m34209d2 = {"LI2/v$g;", "", "a", "b", "c", "LI2/v$g$a;", "LI2/v$g$b;", "LI2/v$g$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface g {

        /* JADX INFO: renamed from: I2.v$g$a */
        /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LI2/v$g$a;", "LI2/v$g;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class a implements g {

            /* JADX INFO: renamed from: a */
            public static final a f5155a = new a();

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -1759038927;
            }

            public String toString() {
                return "Editing";
            }
        }

        /* JADX INFO: renamed from: I2.v$g$b, reason: from toString */
        /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
        @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"LI2/v$g$b;", "LI2/v$g;", "LI2/v$c;", "error", "<init>", "(LI2/v$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LI2/v$c;", "()LI2/v$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class SourceError implements g {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final c error;

            public SourceError(c error) {
                Intrinsics3.m34267g(error, "error");
                this.error = error;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final c getError() {
                return this.error;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SourceError) && this.error == ((SourceError) other).error;
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            public String toString() {
                return "SourceError(error=" + this.error + ")";
            }
        }

        /* JADX INFO: renamed from: I2.v$g$c, reason: from toString */
        /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
        @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\t¨\u0006\u0017"}, m34209d2 = {"LI2/v$g$c;", "LI2/v$g;", "LI2/v$h;", "kind", "", "extensionName", "<init>", "(LI2/v$h;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LI2/v$h;", "b", "()LI2/v$h;", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Success implements g {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final h kind;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final String extensionName;

            public Success(h kind, String str) {
                Intrinsics3.m34267g(kind, "kind");
                this.kind = kind;
                this.extensionName = str;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getExtensionName() {
                return this.extensionName;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final h getKind() {
                return this.kind;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return this.kind == success.kind && Intrinsics3.m34262b(this.extensionName, success.extensionName);
            }

            public int hashCode() {
                int iHashCode = this.kind.hashCode() * 31;
                String str = this.extensionName;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "Success(kind=" + this.kind + ", extensionName=" + this.extensionName + ")";
            }

            public /* synthetic */ Success(h hVar, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(hVar, (i10 & 2) != 0 ? null : str);
            }
        }
    }

    /* JADX INFO: renamed from: I2.v$h */
    /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/v$h;", "", "<init>", "(Ljava/lang/String;I)V", "Replace", "Save", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum h {
        Replace,
        Save;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<h> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: I2.v$i */
    /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class i {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5159a;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.Userscript.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.Userstyle.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f5159a = iArr;
        }
    }

    /* JADX INFO: renamed from: I2.v$j */
    /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: I2.v$j$a */
        /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LI2/v$b;", "configuration", "a", "(LI2/v$b;)LI2/v$b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Configuration, Configuration> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ExtensionEditorViewModel f5161e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ExtensionEditorViewModel extensionEditorViewModel) {
                super(1);
                this.f5161e = extensionEditorViewModel;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configuration invoke(Configuration configuration) {
                Intrinsics3.m34267g(configuration, "configuration");
                configuration.m6155g(null);
                return ExtensionEditorViewModel.m6125m(this.f5161e, configuration);
            }
        }

        public j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExtensionEditorViewModel.this.m7884g().m28164d(new a(ExtensionEditorViewModel.this));
        }
    }

    /* JADX INFO: renamed from: I2.v$k */
    /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f5163i;

        /* JADX INFO: renamed from: I2.v$k$a */
        /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LI2/v$b;", "configuration", "a", "(LI2/v$b;)LI2/v$b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Configuration, Configuration> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f5164e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ExtensionEditorViewModel f5165i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, ExtensionEditorViewModel extensionEditorViewModel) {
                super(1);
                this.f5164e = str;
                this.f5165i = extensionEditorViewModel;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configuration invoke(Configuration configuration) {
                Intrinsics3.m34267g(configuration, "configuration");
                boolean zM8997y = StringsJVM.m8997y(this.f5164e);
                this.f5165i.currentSource = this.f5164e;
                if (!(!Intrinsics3.m34262b(Indent.m8965g(this.f5165i.initialSource), Indent.m8965g(this.f5164e))) || zM8997y || (configuration.getState() instanceof g.SourceError)) {
                    configuration.m6155g(f.b.f5152a);
                } else {
                    configuration.m6156h(this.f5164e);
                    configuration.m6155g(f.d.f5154a);
                }
                return ExtensionEditorViewModel.m6125m(this.f5165i, configuration);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str) {
            super(0);
            this.f5163i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExtensionEditorViewModel.this.m7884g().m28164d(new a(this.f5163i, ExtensionEditorViewModel.this));
        }
    }

    /* JADX INFO: renamed from: I2.v$l */
    /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Extension f5167i;

        /* JADX INFO: renamed from: I2.v$l$a */
        /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LI2/v$b;", "configuration", "a", "(LI2/v$b;)LI2/v$b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Configuration, Configuration> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Extension f5168e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ExtensionEditorViewModel f5169i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Extension extension, ExtensionEditorViewModel extensionEditorViewModel) {
                super(1);
                this.f5168e = extension;
                this.f5169i = extensionEditorViewModel;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configuration invoke(Configuration configuration) {
                String name;
                Object next;
                Intrinsics3.m34267g(configuration, "configuration");
                Object obj = null;
                configuration.m6155g(null);
                d mode = configuration.getMode();
                if (Intrinsics3.m34262b(mode, d.a.f5149a)) {
                    name = this.f5168e.getMeta().getName();
                    if (name == null) {
                        name = "";
                    }
                } else {
                    if (!(mode instanceof d.b)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    name = ((d.b) mode).getName();
                }
                ExtensionEditorViewModel.f5140i.info("Overwriting extension with name " + name + " to " + this.f5168e.getMeta().getName());
                List<Extension> listMo1037U8 = this.f5169i.extensionsManager.mo1037U8();
                Extension extension = this.f5168e;
                Iterator<T> it = listMo1037U8.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics3.m34262b(extension.getMeta().getName(), ((Extension) next).getMeta().getName()));
                Extension extension2 = (Extension) next;
                if (extension2 != null) {
                    this.f5169i.extensionsManager.mo1041g0(extension2);
                }
                for (Object obj2 : this.f5169i.extensionsManager.mo1037U8()) {
                    if (Intrinsics3.m34262b(name, ((Extension) obj2).getMeta().getName())) {
                        obj = obj2;
                        break;
                    }
                }
                Extension extension3 = (Extension) obj;
                if (extension3 != null) {
                    this.f5169i.extensionsManager.mo1041g0(extension3);
                }
                this.f5169i.extensionsManager.mo1039X9(this.f5168e);
                configuration.m6157i(new g.Success(h.Replace, this.f5168e.getMeta().getName()));
                return ExtensionEditorViewModel.m6125m(this.f5169i, configuration);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Extension extension) {
            super(0);
            this.f5167i = extension;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExtensionEditorViewModel.this.m7884g().m28164d(new a(this.f5167i, ExtensionEditorViewModel.this));
        }
    }

    /* JADX INFO: renamed from: I2.v$m */
    /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f5170e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ e f5171i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ExtensionEditorViewModel f5172j;

        /* JADX INFO: renamed from: I2.v$m$a */
        /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LI2/v$b;", "it", "a", "(LI2/v$b;)LI2/v$b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Configuration, Configuration> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ d f5173e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ e f5174i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ExtensionEditorViewModel f5175j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(d dVar, e eVar, ExtensionEditorViewModel extensionEditorViewModel) {
                super(1);
                this.f5173e = dVar;
                this.f5174i = eVar;
                this.f5175j = extensionEditorViewModel;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configuration invoke(Configuration configuration) {
                return new Configuration(this.f5173e, this.f5174i, this.f5175j.currentSource, g.a.f5155a, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, e eVar, ExtensionEditorViewModel extensionEditorViewModel) {
            super(0);
            this.f5170e = str;
            this.f5171i = eVar;
            this.f5172j = extensionEditorViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExtensionEditorViewModel.f5140i.info("Providing configuration for " + this.f5170e + ", " + this.f5171i);
            String str = this.f5170e;
            d bVar = str != null ? new d.b(str) : d.a.f5149a;
            if (StringsJVM.m8997y(this.f5172j.currentSource) || StringsJVM.m8997y(this.f5172j.initialSource)) {
                ExtensionEditorViewModel extensionEditorViewModel = this.f5172j;
                extensionEditorViewModel.initialSource = extensionEditorViewModel.m6148z(bVar, this.f5171i);
                ExtensionEditorViewModel extensionEditorViewModel2 = this.f5172j;
                extensionEditorViewModel2.currentSource = extensionEditorViewModel2.initialSource;
            }
            this.f5172j.m7884g().m28161a(new a(bVar, this.f5171i, this.f5172j));
        }
    }

    /* JADX INFO: renamed from: I2.v$n */
    /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f5177i;

        /* JADX INFO: renamed from: I2.v$n$a */
        /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LI2/v$b;", "configuration", "a", "(LI2/v$b;)LI2/v$b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Configuration, Configuration> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f5178e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ExtensionEditorViewModel f5179i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, ExtensionEditorViewModel extensionEditorViewModel) {
                super(1);
                this.f5178e = str;
                this.f5179i = extensionEditorViewModel;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configuration invoke(Configuration configuration) {
                Object next;
                Extension extension;
                ExtensionMeta meta;
                String downloadUrl;
                Intrinsics3.m34267g(configuration, "configuration");
                configuration.m6156h(this.f5178e);
                configuration.m6155g(null);
                d mode = configuration.getMode();
                if (Intrinsics3.m34262b(mode, d.a.f5149a)) {
                    extension = null;
                } else {
                    if (!(mode instanceof d.b)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Iterator<T> it = this.f5179i.extensionsManager.mo1037U8().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics3.m34262b(((Extension) next).getMeta().getName(), ((d.b) mode).getName()));
                    extension = (Extension) next;
                }
                ExtensionsManager.c cVarMo1030E4 = this.f5179i.extensionsManager.mo1030E4(this.f5178e, (extension == null || (meta = extension.getMeta()) == null || (downloadUrl = meta.getDownloadUrl()) == null) ? null : (String) StringExtensions3.m39841e(downloadUrl), extension != null ? extension.getMetaInJson() : null);
                ExtensionEditorViewModel.f5140i.debug("Extension parse result: " + cVarMo1030E4);
                if (Intrinsics3.m34262b(cVarMo1030E4, ExtensionsManager.c.b.f643a)) {
                    configuration.m6157i(new g.SourceError(c.ParseError));
                } else if (Intrinsics3.m34262b(cVarMo1030E4, ExtensionsManager.c.d.f645a)) {
                    configuration.m6157i(new g.SourceError(c.UnsupportedUserStyle));
                } else if (Intrinsics3.m34262b(cVarMo1030E4, ExtensionsManager.c.a.f642a)) {
                    configuration.m6157i(new g.SourceError(c.NameTooLong));
                } else if (cVarMo1030E4 instanceof ExtensionsManager.c.C10843c) {
                    ExtensionsManager.c.C10843c c10843c = (ExtensionsManager.c.C10843c) cVarMo1030E4;
                    if (this.f5179i.m6137B(c10843c.getExtension(), configuration.getMode())) {
                        configuration.m6157i(g.a.f5155a);
                        configuration.m6155g(new f.DuplicateName(c10843c.getExtension()));
                    } else {
                        this.f5179i.m6140E(c10843c.getExtension(), configuration);
                    }
                }
                return ExtensionEditorViewModel.m6125m(this.f5179i, configuration);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(String str) {
            super(0);
            this.f5177i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExtensionEditorViewModel.f5140i.info("Saving extension");
            ExtensionEditorViewModel.this.m7884g().m28164d(new a(this.f5177i, ExtensionEditorViewModel.this));
        }
    }

    /* JADX INFO: renamed from: I2.v$o */
    /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: I2.v$o$a */
        /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LI2/v$b;", "configuration", "a", "(LI2/v$b;)LI2/v$b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Configuration, Configuration> {

            /* JADX INFO: renamed from: e */
            public static final a f5181e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configuration invoke(Configuration configuration) {
                Intrinsics3.m34267g(configuration, "configuration");
                return configuration;
            }
        }

        public o() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExtensionEditorViewModel.this.m7884g().m28164d(a.f5181e);
        }
    }

    /* JADX INFO: renamed from: I2.v$p */
    /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f5183i;

        /* JADX INFO: renamed from: I2.v$p$a */
        /* JADX INFO: compiled from: ExtensionEditorViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LI2/v$b;", "configuration", "a", "(LI2/v$b;)LI2/v$b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Configuration, Configuration> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ExtensionEditorViewModel f5184e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f5185i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ExtensionEditorViewModel extensionEditorViewModel, String str) {
                super(1);
                this.f5184e = extensionEditorViewModel;
                this.f5185i = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configuration invoke(Configuration configuration) {
                Intrinsics3.m34267g(configuration, "configuration");
                this.f5184e.currentSource = this.f5185i;
                configuration.m6156h(this.f5185i);
                return ExtensionEditorViewModel.m6125m(this.f5184e, configuration);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(String str) {
            super(0);
            this.f5183i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExtensionEditorViewModel.this.m7884g().m28164d(new a(ExtensionEditorViewModel.this, this.f5183i));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtensionEditorViewModel(ExtensionsManager extensionsManager, EventsManager eventsManager, Threading threading) {
        super(eventsManager, "extension-editor", threading);
        Intrinsics3.m34267g(extensionsManager, "extensionsManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.extensionsManager = extensionsManager;
        this.initialSource = "";
        this.currentSource = "";
    }

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ Configuration m6125m(ExtensionEditorViewModel extensionEditorViewModel, Configuration configuration) {
        return extensionEditorViewModel.m7882c(configuration);
    }

    /* JADX INFO: renamed from: A */
    public final void m6136A(String source) {
        Intrinsics3.m34267g(source, "source");
        getSerial().mo34931d(new k(source));
    }

    /* JADX INFO: renamed from: B */
    public final boolean m6137B(Extension parsedExtension, d mode) {
        String name = parsedExtension.getMeta().getName();
        if (name == null) {
            name = "";
        }
        if (Intrinsics3.m34262b(mode, d.a.f5149a)) {
            return this.extensionsManager.mo1036R8(name);
        }
        if (mode instanceof d.b) {
            return !Intrinsics3.m34262b(name, ((d.b) mode).getName()) && this.extensionsManager.mo1036R8(name);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: C */
    public final void m6138C(Extension extension) {
        Intrinsics3.m34267g(extension, "extension");
        getSerial().mo34931d(new l(extension));
    }

    /* JADX INFO: renamed from: D */
    public final void m6139D(String extensionName, e extensionType) {
        Intrinsics3.m34267g(extensionType, "extensionType");
        getSerial().mo34931d(new m(extensionName, extensionType, this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E */
    public final Configuration m6140E(Extension parsedExtension, Configuration configuration) {
        String name = parsedExtension.getMeta().getName();
        if (name == null) {
            name = "";
        }
        d mode = configuration.getMode();
        int i10 = 2;
        Object obj = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        if (Intrinsics3.m34262b(mode, d.a.f5149a)) {
            if (this.extensionsManager.mo1036R8(name)) {
                configuration.m6157i(g.a.f5155a);
                configuration.m6155g(new f.DuplicateName(parsedExtension));
            } else {
                configuration.m6157i(new g.Success(h.Save, objArr4 == true ? 1 : 0, i10, objArr3 == true ? 1 : 0));
                this.extensionsManager.mo1039X9(parsedExtension);
            }
        } else if (mode instanceof d.b) {
            String name2 = ((d.b) mode).getName();
            if (!(!Intrinsics3.m34262b(name, name2))) {
                configuration.m6157i(new g.Success(h.Save, objArr2 == true ? 1 : 0, i10, objArr == true ? 1 : 0));
                this.extensionsManager.mo1044o1(parsedExtension);
                return m7882c(configuration);
            }
            if (this.extensionsManager.mo1036R8(name)) {
                configuration.m6157i(g.a.f5155a);
                configuration.m6155g(new f.DuplicateName(parsedExtension));
                return m7882c(configuration);
            }
            for (Object obj2 : this.extensionsManager.mo1037U8()) {
                if (Intrinsics3.m34262b(((Extension) obj2).getMeta().getName(), name2)) {
                    obj = obj2;
                    break;
                }
            }
            Extension extension = (Extension) obj;
            if (extension != null) {
                this.extensionsManager.mo1041g0(extension);
            }
            this.extensionsManager.mo1039X9(parsedExtension);
            configuration.m6157i(new g.Success(h.Save, name));
        }
        return m7882c(configuration);
    }

    /* JADX INFO: renamed from: F */
    public final void m6141F(String source) {
        Intrinsics3.m34267g(source, "source");
        getSerial().mo34931d(new n(source));
    }

    /* JADX INFO: renamed from: G */
    public final void m6142G() {
        getSerial().mo34931d(new o());
    }

    /* JADX INFO: renamed from: H */
    public final void m6143H(String source) {
        Intrinsics3.m34267g(source, "source");
        getSerial().mo34931d(new p(source));
    }

    @Override // p126M5.UiStateViewModel
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Configuration mo5657d() {
        return new Configuration(d.a.f5149a, e.Userscript, "", g.a.f5155a, null);
    }

    @Override // p126M5.UiStateViewModel
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void mo5658e(Configuration previousConfiguration, Configuration configuration) {
        Intrinsics3.m34267g(configuration, "configuration");
        super.mo5658e(previousConfiguration, configuration);
        if (previousConfiguration != null) {
            configuration.m6154f(previousConfiguration.getMode());
            configuration.m6158j(previousConfiguration.getType());
            configuration.m6157i(previousConfiguration.getState());
            configuration.m6155g(previousConfiguration.getNotifyAction());
        }
        configuration.m6156h(this.currentSource);
    }

    /* JADX INFO: renamed from: x */
    public final void m6146x() {
        getSerial().mo34931d(new j());
    }

    /* JADX INFO: renamed from: y */
    public final String m6147y(e eVar) {
        int i10 = i.f5159a[eVar.ordinal()];
        if (i10 == 1) {
            return "// ==UserScript==\n// @name New userscript\n// @version 1.0\n// ==/UserScript==\nfunction main() {\n// Do something...\n}\nmain();\n";
        }
        if (i10 == 2) {
            return "/* ==UserStyle==\n@name New userstyle\n@version 1.0\n==/UserStyle== */\nbody {\n/* No styles yet... */\n}";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: z */
    public final String m6148z(d mode, e type) {
        Object next;
        String strM6147y;
        String str = this.initialSource;
        if (!StringsJVM.m8997y(str)) {
            return str;
        }
        if (Intrinsics3.m34262b(mode, d.a.f5149a)) {
            strM6147y = m6147y(type);
        } else {
            if (!(mode instanceof d.b)) {
                throw new NoWhenBranchMatchedException();
            }
            Iterator<T> it = this.extensionsManager.mo1037U8().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics3.m34262b(((Extension) next).getMeta().getName(), ((d.b) mode).getName()));
            Extension extension = (Extension) next;
            if (extension == null || (strM6147y = extension.getSource()) == null) {
                strM6147y = m6147y(type);
            }
        }
        return strM6147y;
    }
}
