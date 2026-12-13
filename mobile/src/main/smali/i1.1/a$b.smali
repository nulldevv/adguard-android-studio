.class public final Li1/a$b;
.super Lkotlin/jvm/internal/r;
.source "IPv4RoutingSupporter.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li1/a;-><init>(LC3/n;Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n\u00a2\u0006\u0002\u0008\u0002"
    }
    d2 = {
        "<anonymous>",
        "",
        "invoke"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final synthetic e:Li1/a;


# direct methods
.method public constructor <init>(Li1/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li1/a$b;->e:Li1/a;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Li1/a$b;->invoke()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/lang/String;
    .locals 3

    .line 2
    iget-object v0, p0, Li1/a$b;->e:Li1/a;

    invoke-static {v0}, Li1/a;->b(Li1/a;)Li1/i;

    move-result-object v0

    new-instance v1, Li1/a$b$a;

    iget-object v2, p0, Li1/a$b;->e:Li1/a;

    invoke-direct {v1, v2}, Li1/a$b$a;-><init>(Li1/a;)V

    const-string v2, "/system/bin/iptables"

    invoke-virtual {v0, v2, v1}, Li1/i;->g(Ljava/lang/String;Lt7/a;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
