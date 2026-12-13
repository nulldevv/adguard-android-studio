.class public interface abstract LI0/d;
.super Ljava/lang/Object;
.source "OutboundProxyManager.kt"

# interfaces
.implements Lb0/c;
.implements Lb0/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI0/d$a;,
        LI0/d$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0010 \n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0018\u0008f\u0018\u00002\u00020\u00012\u00020\u0002:\u0002F\u0006J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u0008H&\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0008H&\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u0006\u0012\u0002\u0008\u00030\u00122\u0006\u0010\u000f\u001a\u00020\u0008H&\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\u0008H&\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H&\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H&\u00a2\u0006\u0004\u0008\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0017H&\u00a2\u0006\u0004\u0008\u001b\u0010\u0019J\u0013\u0010\u001c\u001a\u0006\u0012\u0002\u0008\u00030\u0012H&\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0017H&\u00a2\u0006\u0004\u0008\u001e\u0010\u0019J\u001f\u0010!\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u0008H&\u00a2\u0006\u0004\u0008!\u0010\"J\u001f\u0010$\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008$\u0010%J#\u0010\'\u001a\u0006\u0012\u0002\u0008\u00030\u00122\u0006\u0010\u000f\u001a\u00020\u00082\u0006\u0010&\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008\'\u0010(J)\u0010+\u001a\u0006\u0012\u0002\u0008\u00030\u00122\u000c\u0010*\u001a\u0008\u0012\u0004\u0012\u00020\u00080)2\u0006\u0010&\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008+\u0010,J\u000f\u0010-\u001a\u00020\u0017H&\u00a2\u0006\u0004\u0008-\u0010\u0019J\u000f\u0010.\u001a\u00020\u0003H&\u00a2\u0006\u0004\u0008.\u0010\u000eJ\u0019\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010\u001f\u001a\u00020\nH&\u00a2\u0006\u0004\u00080\u00101R\u0016\u00104\u001a\u0004\u0018\u00010\n8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u00082\u00103R\u001c\u00108\u001a\u00020\u00038&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00085\u0010\u000e\"\u0004\u00086\u00107R\u001c\u0010;\u001a\u00020\u00038&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00089\u0010\u000e\"\u0004\u0008:\u00107R\"\u0010@\u001a\u0008\u0012\u0004\u0012\u00020\n0)8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008<\u0010=\"\u0004\u0008>\u0010?R\u001e\u0010E\u001a\u0004\u0018\u00010\u00088&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008A\u0010B\"\u0004\u0008C\u0010D\u00a8\u0006G"
    }
    d2 = {
        "LI0/d;",
        "Lb0/c;",
        "Lb0/b;",
        "",
        "integrationEnabled",
        "LI0/d$b;",
        "b",
        "(Z)LI0/d$b;",
        "",
        "id",
        "LI0/c;",
        "N7",
        "(I)LI0/c;",
        "F4",
        "()Z",
        "uid",
        "S4",
        "(I)Z",
        "Lm3/s;",
        "V8",
        "(I)Lm3/s;",
        "n9",
        "(I)I",
        "Le7/E;",
        "n6",
        "()V",
        "Ea",
        "C4",
        "f6",
        "()Lm3/s;",
        "Ma",
        "outboundProxy",
        "position",
        "O6",
        "(LI0/c;I)V",
        "select",
        "E7",
        "(LI0/c;Z)V",
        "processThroughOutboundProxy",
        "j9",
        "(IZ)Lm3/s;",
        "",
        "uids",
        "S6",
        "(Ljava/util/List;Z)Lm3/s;",
        "Va",
        "f4",
        "Lcom/adguard/corelibs/proxy/ProxyUtils$TestProxyStatus;",
        "P4",
        "(LI0/c;)Lcom/adguard/corelibs/proxy/ProxyUtils$TestProxyStatus;",
        "h5",
        "()LI0/c;",
        "selectedProxy",
        "k",
        "Ga",
        "(Z)V",
        "allowToFilterDnsRequests",
        "f0",
        "s8",
        "outboundProxyEnabled",
        "p2",
        "()Ljava/util/List;",
        "setProxies",
        "(Ljava/util/List;)V",
        "proxies",
        "getSelectedProxyId",
        "()Ljava/lang/Integer;",
        "w1",
        "(Ljava/lang/Integer;)V",
        "selectedProxyId",
        "a",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# virtual methods
.method public abstract C4()V
.end method

.method public abstract E7(LI0/c;Z)V
.end method

.method public abstract Ea()V
.end method

.method public abstract F4()Z
.end method

.method public abstract Ga(Z)V
.end method

.method public abstract Ma()V
.end method

.method public abstract N7(I)LI0/c;
.end method

.method public abstract O6(LI0/c;I)V
.end method

.method public abstract P4(LI0/c;)Lcom/adguard/corelibs/proxy/ProxyUtils$TestProxyStatus;
.end method

.method public abstract S4(I)Z
.end method

.method public abstract S6(Ljava/util/List;Z)Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;Z)",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract V8(I)Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract Va()V
.end method

.method public abstract b(Z)LI0/d$b;
.end method

.method public abstract f0()Z
.end method

.method public abstract f4()Z
.end method

.method public abstract f6()Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract h5()LI0/c;
.end method

.method public abstract j9(IZ)Lm3/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZ)",
            "Lm3/s<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract k()Z
.end method

.method public abstract n6()V
.end method

.method public abstract n9(I)I
.end method

.method public abstract p2()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LI0/c;",
            ">;"
        }
    .end annotation
.end method

.method public abstract s8(Z)V
.end method

.method public abstract w1(Ljava/lang/Integer;)V
.end method
