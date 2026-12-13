.class public final Ln4/i$d;
.super Lkotlin/jvm/internal/r;
.source "MigrationManagerImpl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln4/i;->l(Ljava/lang/String;I)Ljava/lang/String;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LU3/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LU3/e;",
        "Le7/E;",
        "a",
        "(LU3/e;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:I

.field public final synthetic j:Ln4/i;


# direct methods
.method public constructor <init>(Ljava/lang/String;ILn4/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ln4/i$d;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput p2, p0, Ln4/i$d;->i:I

    .line 4
    .line 5
    iput-object p3, p0, Ln4/i$d;->j:Ln4/i;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LU3/e;)V
    .locals 3

    .line 1
    const-string v0, "$this$tablePrinter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ln4/i$d;->e:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LU3/d;->h(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Ln4/i$d$a;

    .line 12
    .line 13
    iget v1, p0, Ln4/i$d;->i:I

    .line 14
    .line 15
    invoke-direct {v0, v1}, Ln4/i$d$a;-><init>(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 19
    .line 20
    .line 21
    new-instance v0, Ln4/i$d$b;

    .line 22
    .line 23
    iget-object v1, p0, Ln4/i$d;->j:Ln4/i;

    .line 24
    .line 25
    iget v2, p0, Ln4/i$d;->i:I

    .line 26
    .line 27
    invoke-direct {v0, v1, v2}, Ln4/i$d$b;-><init>(Ln4/i;I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LU3/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ln4/i$d;->a(LU3/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
