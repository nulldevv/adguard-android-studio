.class public final Lt1/K;
.super Ljava/lang/Object;
.source "OutboundProxySettingsStorageImpl.kt"

# interfaces
.implements Lt1/J;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR.\u0010\u0014\u001a\u0004\u0018\u00010\u000c2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\"\u0004\u0008\u0012\u0010\u0013R:\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0017\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001a\"\u0004\u0008\u000e\u0010\u001bR.\u0010#\u001a\u0004\u0018\u00010\u001d2\u0008\u0010\r\u001a\u0004\u0018\u00010\u001d8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010\u001e\u001a\u0004\u0008\u001f\u0010 \"\u0004\u0008!\u0010\"R.\u0010%\u001a\u0004\u0018\u00010\u000c2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008!\u0010\u000f\u001a\u0004\u0008\u0008\u0010\u0011\"\u0004\u0008$\u0010\u0013R:\u0010\'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u00152\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u00158V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0019\u0010\u0018\u001a\u0004\u0008\n\u0010\u001a\"\u0004\u0008\u0017\u0010\u001b\u00a8\u0006("
    }
    d2 = {
        "Lt1/K;",
        "Lt1/J;",
        "Lr3/b;",
        "prefsAdapter",
        "La3/c;",
        "jsonSerializer",
        "<init>",
        "(Lr3/b;La3/c;)V",
        "a",
        "Lr3/b;",
        "b",
        "La3/c;",
        "",
        "value",
        "c",
        "Ljava/lang/Boolean;",
        "s",
        "()Ljava/lang/Boolean;",
        "e",
        "(Ljava/lang/Boolean;)V",
        "outboundProxyEnabled",
        "",
        "LC0/c;",
        "d",
        "Ljava/util/List;",
        "g",
        "()Ljava/util/List;",
        "(Ljava/util/List;)V",
        "proxies",
        "",
        "Ljava/lang/Integer;",
        "h",
        "()Ljava/lang/Integer;",
        "f",
        "(Ljava/lang/Integer;)V",
        "selectedProxyId",
        "setAllowToFilterDnsRequests",
        "allowToFilterDnsRequests",
        "Lo1/n;",
        "outboundProxyPermissionsList",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lr3/b;

.field public final b:La3/c;

.field public c:Ljava/lang/Boolean;

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LC0/c;",
            ">;"
        }
    .end annotation
.end field

.field public e:Ljava/lang/Integer;

.field public f:Ljava/lang/Boolean;

.field public g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Lo1/n;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lr3/b;La3/c;)V
    .locals 1

    .line 1
    const-string v0, "prefsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "jsonSerializer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lt1/K;->a:Lr3/b;

    .line 15
    .line 16
    iput-object p2, p0, Lt1/K;->b:La3/c;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic i(Lt1/K;)La3/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lt1/K;->b:La3/c;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/K;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->OutboundProxyAllowToFilterDnsRequests:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/K;->f:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public b()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lo1/n;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt1/K;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->OutboundProxyPermissionsList:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/K;->g:Ljava/util/List;

    .line 6
    .line 7
    new-instance v3, Lt1/K$a;

    .line 8
    .line 9
    invoke-direct {v3, p0}, Lt1/K$a;-><init>(Lt1/K;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1, v2, v3}, Lr3/b;->o(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/util/List;

    .line 17
    .line 18
    return-object v0
.end method

.method public c(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LC0/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt1/K;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->Proxies:Lo1/p;

    .line 4
    .line 5
    new-instance v2, Lt1/K$d;

    .line 6
    .line 7
    invoke-direct {v2, p0}, Lt1/K$d;-><init>(Lt1/K;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1, p1, v2}, Lr3/b;->s(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public d(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lo1/n;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt1/K;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->OutboundProxyPermissionsList:Lo1/p;

    .line 4
    .line 5
    new-instance v2, Lt1/K$b;

    .line 6
    .line 7
    invoke-direct {v2, p0}, Lt1/K$b;-><init>(Lt1/K;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1, p1, v2}, Lr3/b;->s(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public e(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lt1/K;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->OutboundProxyEnabled:Lo1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lr3/b;->q(Lh3/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public f(Ljava/lang/Integer;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lt1/K;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->SelectedProxyId:Lo1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lr3/b;->n(Lh3/c;Ljava/lang/Integer;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public g()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LC0/c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt1/K;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->Proxies:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/K;->d:Ljava/util/List;

    .line 6
    .line 7
    new-instance v3, Lt1/K$c;

    .line 8
    .line 9
    invoke-direct {v3, p0}, Lt1/K$c;-><init>(Lt1/K;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1, v2, v3}, Lr3/b;->o(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/util/List;

    .line 17
    .line 18
    return-object v0
.end method

.method public h()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/K;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->SelectedProxyId:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/K;->e:Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->p(Lh3/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public s()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/K;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->OutboundProxyEnabled:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/K;->c:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
