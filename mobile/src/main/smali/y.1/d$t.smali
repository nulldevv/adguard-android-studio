.class public final Ly/d$t;
.super Lkotlin/jvm/internal/r;
.source "DnsFilteringManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly/d;->Qb(Ljava/util/List;J)Ly/h;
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
.field public final synthetic e:Ly/i;

.field public final synthetic i:Ly/d;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:J


# direct methods
.method public constructor <init>(Ly/i;Ly/d;Ljava/lang/String;J)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly/d$t;->e:Ly/i;

    .line 2
    .line 3
    iput-object p2, p0, Ly/d$t;->i:Ly/d;

    .line 4
    .line 5
    iput-object p3, p0, Ly/d$t;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-wide p4, p0, Ly/d$t;->k:J

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ly/d$t;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, Ly/d$t;->e:Ly/i;

    iget-object v1, p0, Ly/d$t;->i:Ly/d;

    iget-object v2, p0, Ly/d$t;->j:Ljava/lang/String;

    iget-wide v3, p0, Ly/d$t;->k:J

    invoke-static {v1, v2, v3, v4}, Ly/d;->D(Ly/d;Ljava/lang/String;J)Z

    move-result v1

    invoke-virtual {v0, v1}, Ly/i;->b(Z)V

    return-void
.end method
