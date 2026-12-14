package O2;

/** ImportUiState.kt */
public final class i$j implements O2.i {
    public final O2.l a;

    public i$j(O2.l pendingImport) {
        kotlin.jvm.internal.p.g((Object) pendingImport, "pendingImport");
        this.a = pendingImport;
    }

    public final O2.l a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof O2.i$j;
            if (flag) {
                O2.i$j item = (O2.i$j) object;
                O2.l item2 = this.a;
                O2.l item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        O2.l item = this.a;
        return item.hashCode();
    }

    public String toString() {
        O2.l item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FinalizePermissionCheckAfterRestore(pendingImport=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
