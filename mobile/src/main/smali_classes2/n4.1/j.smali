.class public final Ln4/j;
.super Ljava/lang/Object;
.source "MigrationRequisite.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00088F\u00a2\u0006\u0006\u001a\u0004\u0008\u0006\u0010\t\u00a8\u0006\u000b"
    }
    d2 = {
        "Ln4/j;",
        "",
        "Ll4/c;",
        "fsAdapter",
        "<init>",
        "(Ll4/c;)V",
        "a",
        "Ll4/c;",
        "Ll4/e;",
        "()Ll4/e;",
        "directoryToPutMigrationLock",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Ll4/c;


# direct methods
.method public constructor <init>(Ll4/c;)V
    .locals 1

    .line 1
    const-string v0, "fsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Ln4/j;->a:Ll4/c;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Ll4/e;
    .locals 1

    .line 1
    iget-object v0, p0, Ln4/j;->a:Ll4/c;

    .line 2
    .line 3
    invoke-interface {v0}, Ll4/c;->b()Ll4/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
