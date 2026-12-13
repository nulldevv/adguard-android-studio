package p164Q3;

import ch.qos.logback.core.joran.action.Action;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Q3.e, reason: use source file name and from toString */
/* JADX INFO: compiled from: HttpFilePart.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m34209d2 = {"LQ3/e;", "", "", Action.NAME_ATTRIBUTE, "fileName", "path", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "http_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class HttpFilePart {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String fileName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String path;

    public HttpFilePart(String name, String fileName, String path) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(fileName, "fileName");
        Intrinsics3.m34267g(path, "path");
        this.name = name;
        this.fileName = fileName;
        this.path = path;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HttpFilePart)) {
            return false;
        }
        HttpFilePart httpFilePart = (HttpFilePart) other;
        return Intrinsics3.m34262b(this.name, httpFilePart.name) && Intrinsics3.m34262b(this.fileName, httpFilePart.fileName) && Intrinsics3.m34262b(this.path, httpFilePart.path);
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.fileName.hashCode()) * 31) + this.path.hashCode();
    }

    public String toString() {
        return "HttpFilePart(name=" + this.name + ", fileName=" + this.fileName + ", path=" + this.path + ")";
    }
}
