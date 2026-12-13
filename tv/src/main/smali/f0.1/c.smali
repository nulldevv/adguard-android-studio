.class public final Lf0/c;
.super Ljava/lang/Object;
.source "RequisiteForExport.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\r\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0004\u0008\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u000f\u0010\u0011R\u001d\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u0012\u001a\u0004\u0008\u000b\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Lf0/c;",
        "",
        "LJ/i;",
        "storage",
        "LJ/c;",
        "dataToExport",
        "",
        "LJ/a;",
        "categories",
        "<init>",
        "(LJ/i;LJ/c;Ljava/util/List;)V",
        "a",
        "LJ/i;",
        "c",
        "()LJ/i;",
        "b",
        "LJ/c;",
        "()LJ/c;",
        "Ljava/util/List;",
        "()Ljava/util/List;",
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
.field public final a:LJ/i;

.field public final b:LJ/c;

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LJ/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LJ/i;LJ/c;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ/i;",
            "LJ/c;",
            "Ljava/util/List<",
            "LJ/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "storage"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "dataToExport"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "categories"

    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lf0/c;->a:LJ/i;

    .line 21
    .line 22
    iput-object p2, p0, Lf0/c;->b:LJ/c;

    .line 23
    .line 24
    iput-object p3, p0, Lf0/c;->c:Ljava/util/List;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LJ/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf0/c;->c:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()LJ/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lf0/c;->b:LJ/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()LJ/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lf0/c;->a:LJ/i;

    .line 2
    .line 3
    return-object v0
.end method
