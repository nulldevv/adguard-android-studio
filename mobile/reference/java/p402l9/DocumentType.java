package p402l9;

import ch.qos.logback.core.joran.action.Action;
import java.io.IOException;
import p380j9.Validate;
import p391k9.StringUtil2;

/* JADX INFO: renamed from: l9.g, reason: use source file name */
/* JADX INFO: compiled from: DocumentType.java */
/* JADX INFO: loaded from: classes3.dex */
public class DocumentType extends LeafNode {
    public DocumentType(String str, String str2, String str3) {
        Validate.m33220j(str);
        Validate.m33220j(str2);
        Validate.m33220j(str3);
        mo34738d(Action.NAME_ATTRIBUTE, str);
        mo34738d("publicId", str2);
        mo34738d("systemId", str3);
        m34737W();
    }

    /* JADX INFO: renamed from: U */
    public final boolean m34735U(String str) {
        return !StringUtil2.m34196f(mo34701c(str));
    }

    /* JADX INFO: renamed from: V */
    public void m34736V(String str) {
        if (str != null) {
            mo34738d("pubSysKey", str);
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m34737W() {
        if (m34735U("publicId")) {
            mo34738d("pubSysKey", "PUBLIC");
        } else if (m34735U("systemId")) {
            mo34738d("pubSysKey", "SYSTEM");
        }
    }

    @Override // p402l9.LeafNode, p402l9.Node3
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ String mo34700a(String str) {
        return super.mo34700a(str);
    }

    @Override // p402l9.LeafNode, p402l9.Node3
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ String mo34701c(String str) {
        return super.mo34701c(str);
    }

    @Override // p402l9.LeafNode, p402l9.Node3
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ Node3 mo34738d(String str, String str2) {
        return super.mo34738d(str, str2);
    }

    @Override // p402l9.LeafNode, p402l9.Node3
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ String mo34702f() {
        return super.mo34702f();
    }

    @Override // p402l9.LeafNode, p402l9.Node3
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ int mo34703i() {
        return super.mo34703i();
    }

    @Override // p402l9.LeafNode, p402l9.Node3
    /* JADX INFO: renamed from: n */
    public /* bridge */ /* synthetic */ Node3 mo34704n() {
        return super.mo34704n();
    }

    @Override // p402l9.LeafNode, p402l9.Node3
    /* JADX INFO: renamed from: p */
    public /* bridge */ /* synthetic */ boolean mo34705p(String str) {
        return super.mo34705p(str);
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: u */
    public String mo34693u() {
        return "#doctype";
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: y */
    public void mo34694y(Appendable appendable, int i10, Document2.a aVar) throws IOException {
        if (aVar.m34733k() != Document2.a.EnumC11613a.html || m34735U("publicId") || m34735U("systemId")) {
            appendable.append("<!DOCTYPE");
        } else {
            appendable.append("<!doctype");
        }
        if (m34735U(Action.NAME_ATTRIBUTE)) {
            appendable.append(" ").append(mo34701c(Action.NAME_ATTRIBUTE));
        }
        if (m34735U("pubSysKey")) {
            appendable.append(" ").append(mo34701c("pubSysKey"));
        }
        if (m34735U("publicId")) {
            appendable.append(" \"").append(mo34701c("publicId")).append('\"');
        }
        if (m34735U("systemId")) {
            appendable.append(" \"").append(mo34701c("systemId")).append('\"');
        }
        appendable.append('>');
    }

    @Override // p402l9.Node3
    /* JADX INFO: renamed from: z */
    public void mo34695z(Appendable appendable, int i10, Document2.a aVar) {
    }
}
