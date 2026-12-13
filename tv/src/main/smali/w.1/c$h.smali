.class public final Lw/c$h;
.super Lkotlin/jvm/internal/r;
.source "DnsFilteringManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw/c;->J2(Ljava/util/List;J)Lw/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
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
.field public final synthetic e:Lw/e;

.field public final synthetic i:Lw/c;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:J


# direct methods
.method public constructor <init>(Lw/e;Lw/c;Ljava/lang/String;J)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw/c$h;->e:Lw/e;

    .line 2
    .line 3
    iput-object p2, p0, Lw/c$h;->i:Lw/c;

    .line 4
    .line 5
    iput-object p3, p0, Lw/c$h;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-wide p4, p0, Lw/c$h;->k:J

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
    invoke-virtual {p0}, Lw/c$h;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, Lw/c$h;->e:Lw/e;

    iget-object v1, p0, Lw/c$h;->i:Lw/c;

    iget-object v2, p0, Lw/c$h;->j:Ljava/lang/String;

    iget-wide v3, p0, Lw/c$h;->k:J

    invoke-static {v1, v2, v3, v4}, Lw/c;->O0(Lw/c;Ljava/lang/String;J)Z

    move-result v1

    invoke-virtual {v0, v1}, Lw/e;->b(Z)V

    return-void
.end method
