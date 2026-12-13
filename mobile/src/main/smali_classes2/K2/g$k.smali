.class public final LK2/g$k;
.super Lkotlin/jvm/internal/r;
.source "TabAssistant.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK2/g;->P(Lcom/adguard/corelibs/proxy/ProxyFilter;Lcom/adguard/corelibs/network/OutboundProxyConfig;ILjava/lang/String;ZLkotlin/jvm/functions/Function1;Lv2/l;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
.field public final synthetic e:LK2/g;

.field public final synthetic i:Lcom/adguard/corelibs/proxy/ProxyFilter;

.field public final synthetic j:Lcom/adguard/corelibs/network/OutboundProxyConfig;

.field public final synthetic k:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lv2/p;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Lv2/l;

.field public final synthetic m:I

.field public final synthetic n:Ljava/lang/String;

.field public final synthetic o:Z


# direct methods
.method public constructor <init>(LK2/g;Lcom/adguard/corelibs/proxy/ProxyFilter;Lcom/adguard/corelibs/network/OutboundProxyConfig;Lkotlin/jvm/functions/Function1;Lv2/l;ILjava/lang/String;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK2/g;",
            "Lcom/adguard/corelibs/proxy/ProxyFilter;",
            "Lcom/adguard/corelibs/network/OutboundProxyConfig;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lv2/p;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lv2/l;",
            "I",
            "Ljava/lang/String;",
            "Z)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LK2/g$k;->e:LK2/g;

    .line 2
    .line 3
    iput-object p2, p0, LK2/g$k;->i:Lcom/adguard/corelibs/proxy/ProxyFilter;

    .line 4
    .line 5
    iput-object p3, p0, LK2/g$k;->j:Lcom/adguard/corelibs/network/OutboundProxyConfig;

    .line 6
    .line 7
    iput-object p4, p0, LK2/g$k;->k:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    iput-object p5, p0, LK2/g$k;->l:Lv2/l;

    .line 10
    .line 11
    iput p6, p0, LK2/g$k;->m:I

    .line 12
    .line 13
    iput-object p7, p0, LK2/g$k;->n:Ljava/lang/String;

    .line 14
    .line 15
    iput-boolean p8, p0, LK2/g$k;->o:Z

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LK2/g$k;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 9

    .line 2
    iget-object v0, p0, LK2/g$k;->e:LK2/g;

    invoke-static {v0}, LK2/g;->r(LK2/g;)Lv2/c;

    move-result-object v1

    iget-object v0, p0, LK2/g$k;->e:LK2/g;

    invoke-static {v0}, LK2/g;->x(LK2/g;)Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, LK2/g$k;->i:Lcom/adguard/corelibs/proxy/ProxyFilter;

    iget-object v4, p0, LK2/g$k;->j:Lcom/adguard/corelibs/network/OutboundProxyConfig;

    iget-object v0, p0, LK2/g$k;->e:LK2/g;

    invoke-static {v0}, LK2/g;->w(LK2/g;)Lkotlin/jvm/functions/Function2;

    move-result-object v5

    iget-object v0, p0, LK2/g$k;->e:LK2/g;

    invoke-static {v0}, LK2/g;->v(LK2/g;)Lkotlin/jvm/functions/Function2;

    move-result-object v6

    iget-object v7, p0, LK2/g$k;->k:Lkotlin/jvm/functions/Function1;

    iget-object v8, p0, LK2/g$k;->l:Lv2/l;

    invoke-virtual/range {v1 .. v8}, Lv2/c;->n(Ljava/lang/String;Lcom/adguard/corelibs/proxy/ProxyFilter;Lcom/adguard/corelibs/network/OutboundProxyConfig;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lv2/l;)Lv2/c$c;

    move-result-object v0

    .line 3
    iget-object v1, p0, LK2/g$k;->e:LK2/g;

    iget v2, p0, LK2/g$k;->m:I

    iget-object v3, p0, LK2/g$k;->n:Ljava/lang/String;

    iget-boolean v4, p0, LK2/g$k;->o:Z

    invoke-static {v1, v2, v0, v3, v4}, LK2/g;->A(LK2/g;ILv2/c$c;Ljava/lang/String;Z)V

    return-void
.end method
