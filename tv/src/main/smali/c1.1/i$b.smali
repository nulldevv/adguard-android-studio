.class public final Lc1/i$b;
.super Lkotlin/jvm/internal/r;
.source "SupporterKit.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc1/i;-><init>(LF2/n;LB6/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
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
.field public final synthetic e:Lc1/i;


# direct methods
.method public constructor <init>(Lc1/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lc1/i$b;->e:Lc1/i;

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
    invoke-virtual {p0}, Lc1/i$b;->invoke()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/lang/String;
    .locals 3

    .line 2
    iget-object v0, p0, Lc1/i$b;->e:Lc1/i;

    new-instance v1, Lc1/i$b$a;

    invoke-direct {v1, v0}, Lc1/i$b$a;-><init>(Lc1/i;)V

    const-string v2, "/system/bin/ip6tables"

    invoke-virtual {v0, v2, v1}, Lc1/i;->g(Ljava/lang/String;LB6/a;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
