.class public final Ly/d$c$a;
.super Lkotlin/jvm/internal/r;
.source "DnsFilteringManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ly/d$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lcom/adguard/dnslibs/proxy/DnsProxySettings;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lcom/adguard/dnslibs/proxy/DnsProxySettings;",
        "kotlin.jvm.PlatformType",
        "a",
        "()Lcom/adguard/dnslibs/proxy/DnsProxySettings;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:Ly/d$c$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ly/d$c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ly/d$c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ly/d$c$a;->e:Ly/d$c$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a()Lcom/adguard/dnslibs/proxy/DnsProxySettings;
    .locals 1

    .line 1
    invoke-static {}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->getDefault()Lcom/adguard/dnslibs/proxy/DnsProxySettings;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ly/d$c$a;->a()Lcom/adguard/dnslibs/proxy/DnsProxySettings;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
