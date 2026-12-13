.class public interface abstract Lw/b;
.super Ljava/lang/Object;
.source "DnsFilteringManager.kt"

# interfaces
.implements LP/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lw/b$a;,
        Lw/b$b;,
        Lw/b$c;,
        Lw/b$d;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0010 \n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008!\u0008f\u0018\u00002\u00020\u00012\u00020\u0002:\u0003NJEJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u0008\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008\u0008\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008\t\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008\n\u0010\u0007J\u001f\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH&\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0011H&\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H&\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H&\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\'\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u001d2\u0006\u0010\u001b\u001a\u00020\r2\u0008\u0008\u0002\u0010\u001c\u001a\u00020\rH&\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ)\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\rH&\u00a2\u0006\u0004\u0008$\u0010%J\u0019\u0010&\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H&\u00a2\u0006\u0004\u0008&\u0010\'J\u0019\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010\u0012\u001a\u00020\u0011H&\u00a2\u0006\u0004\u0008)\u0010*J\u0019\u0010,\u001a\u0004\u0018\u00010\u00112\u0006\u0010+\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008,\u0010-J\u000f\u0010/\u001a\u00020.H&\u00a2\u0006\u0004\u0008/\u00100R\u001c\u00105\u001a\u00020\r8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00081\u00102\"\u0004\u00083\u00104R\u001c\u00108\u001a\u00020\r8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00086\u00102\"\u0004\u00087\u00104R\u001e\u0010=\u001a\u0004\u0018\u00010\u00118&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00089\u0010:\"\u0004\u0008;\u0010<R\"\u0010B\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u001d8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008>\u0010?\"\u0004\u0008@\u0010AR\u001a\u0010D\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u001d8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008C\u0010?R\u001c\u0010G\u001a\u00020\r8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008E\u00102\"\u0004\u0008F\u00104R\u001a\u0010I\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u001d8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008H\u0010?R\u001a\u0010K\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u001d8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008J\u0010?R\u001a\u0010M\u001a\u0008\u0012\u0004\u0012\u00020(0\u001d8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008L\u0010?\u00a8\u0006O"
    }
    d2 = {
        "Lw/b;",
        "LP/d;",
        "",
        "",
        "rule",
        "Lm6/E;",
        "t",
        "(Ljava/lang/String;)V",
        "j0",
        "D",
        "H",
        "Lg1/b;",
        "filterWithMeta",
        "",
        "enabled",
        "F1",
        "(Lg1/b;Z)V",
        "LL2/b;",
        "server",
        "k1",
        "(LL2/b;)LL2/b;",
        "",
        "id",
        "r1",
        "(I)V",
        "R0",
        "(LL2/b;)Z",
        "skipVpnInterfaces",
        "useFallbackDns",
        "",
        "E1",
        "(ZZ)Ljava/util/List;",
        "ipv6FilteringEnabled",
        "httpsFilteringEnabled",
        "http3FilteringEnabled",
        "Lw/b$d;",
        "O1",
        "(ZZZ)Lw/b$d;",
        "u0",
        "(I)Lg1/b;",
        "LL2/a;",
        "i1",
        "(LL2/b;)LL2/a;",
        "name",
        "H0",
        "(Ljava/lang/String;)LL2/b;",
        "Lw/b$c;",
        "I",
        "()Lw/b$c;",
        "R",
        "()Z",
        "W0",
        "(Z)V",
        "dnsModuleEnabled",
        "l0",
        "setDnsFilteringEnabled",
        "dnsFilteringEnabled",
        "g1",
        "()LL2/b;",
        "G0",
        "(LL2/b;)V",
        "selectedServer",
        "L",
        "()Ljava/util/List;",
        "setCustomServers",
        "(Ljava/util/List;)V",
        "customServers",
        "M0",
        "filtersWithMeta",
        "d",
        "U",
        "userFiltersEnabled",
        "a",
        "allUserRules",
        "c",
        "disabledUserRules",
        "p0",
        "providers",
        "b",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# virtual methods
.method public abstract D(Ljava/lang/String;)V
.end method

.method public abstract E1(ZZ)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract F1(Lg1/b;Z)V
.end method

.method public abstract G0(LL2/b;)V
.end method

.method public abstract H(Ljava/lang/String;)V
.end method

.method public abstract H0(Ljava/lang/String;)LL2/b;
.end method

.method public abstract I()Lw/b$c;
.end method

.method public abstract L()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LL2/b;",
            ">;"
        }
    .end annotation
.end method

.method public abstract M0()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lg1/b;",
            ">;"
        }
    .end annotation
.end method

.method public abstract O1(ZZZ)Lw/b$d;
.end method

.method public abstract R()Z
.end method

.method public abstract R0(LL2/b;)Z
.end method

.method public abstract U(Z)V
.end method

.method public abstract W0(Z)V
.end method

.method public abstract a()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract c()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract d()Z
.end method

.method public abstract g1()LL2/b;
.end method

.method public abstract i1(LL2/b;)LL2/a;
.end method

.method public abstract j0(Ljava/lang/String;)V
.end method

.method public abstract k1(LL2/b;)LL2/b;
.end method

.method public abstract l0()Z
.end method

.method public abstract p0()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LL2/a;",
            ">;"
        }
    .end annotation
.end method

.method public abstract r1(I)V
.end method

.method public abstract t(Ljava/lang/String;)V
.end method

.method public abstract u0(I)Lg1/b;
.end method
