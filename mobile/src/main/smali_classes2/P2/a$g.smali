.class public final LP2/a$g;
.super Lkotlin/jvm/internal/r;
.source "LowLevelPreferencesBlockingModeViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP2/a;->m(Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP2/a$g$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;

.field public final synthetic i:LP2/a;

.field public final synthetic j:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;LP2/a;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP2/a$g;->e:Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;

    .line 2
    .line 3
    iput-object p2, p0, LP2/a$g;->i:LP2/a;

    .line 4
    .line 5
    iput-object p3, p0, LP2/a$g;->j:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LP2/a$g;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LP2/a$g;->e:Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;

    sget-object v1, LP2/a$g$a;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    const/4 v2, 0x2

    if-eq v0, v1, :cond_1

    if-eq v0, v2, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, LP2/a$g;->i:LP2/a;

    invoke-static {v0}, LP2/a;->b(LP2/a;)Ly/c;

    move-result-object v0

    iget-object v1, p0, LP2/a$g;->j:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    invoke-interface {v0, v1}, Ly/c;->n0(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V

    goto :goto_0

    .line 4
    :cond_1
    iget-object v0, p0, LP2/a$g;->i:LP2/a;

    invoke-static {v0}, LP2/a;->b(LP2/a;)Ly/c;

    move-result-object v0

    iget-object v1, p0, LP2/a$g;->j:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    invoke-interface {v0, v1}, Ly/c;->e1(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V

    .line 5
    :goto_0
    iget-object v0, p0, LP2/a$g;->i:LP2/a;

    iget-object v1, p0, LP2/a$g;->e:Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;

    const/4 v3, 0x0

    invoke-static {v0, v1, v3, v2, v3}, LP2/a;->k(LP2/a;Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;Lw3/c;ILjava/lang/Object;)V

    return-void
.end method
