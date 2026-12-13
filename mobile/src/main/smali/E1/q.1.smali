.class public final LE1/q;
.super Ljava/lang/Object;
.source "FilteringPermissionsStorageImpl.kt"

# interfaces
.implements LE1/p;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR:\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000c8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0008\u0010\u0011\"\u0004\u0008\n\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "LE1/q;",
        "LE1/p;",
        "Lo4/b;",
        "prefsAdapter",
        "LX3/c;",
        "jsonSerializer",
        "<init>",
        "(Lo4/b;LX3/c;)V",
        "a",
        "Lo4/b;",
        "b",
        "LX3/c;",
        "",
        "Lz1/m;",
        "value",
        "c",
        "Ljava/util/List;",
        "()Ljava/util/List;",
        "(Ljava/util/List;)V",
        "filteringPermissionsList",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lo4/b;

.field public final b:LX3/c;

.field public c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Lz1/m;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lo4/b;LX3/c;)V
    .locals 1

    .line 1
    const-string v0, "prefsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "jsonSerializer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LE1/q;->a:Lo4/b;

    .line 15
    .line 16
    iput-object p2, p0, LE1/q;->b:LX3/c;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic c(LE1/q;)LX3/c;
    .locals 0

    .line 1
    iget-object p0, p0, LE1/q;->b:LX3/c;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lz1/m;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LE1/q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->FilteringPermissionsList:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/q;->c:Ljava/util/List;

    .line 6
    .line 7
    new-instance v3, LE1/q$a;

    .line 8
    .line 9
    invoke-direct {v3, p0}, LE1/q$a;-><init>(LE1/q;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1, v2, v3}, Lo4/b;->c(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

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

.method public b(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lz1/m;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LE1/q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->FilteringPermissionsList:Lz1/p;

    .line 4
    .line 5
    invoke-static {p1}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v2, LE1/q$b;

    .line 10
    .line 11
    invoke-direct {v2, p0}, LE1/q$b;-><init>(LE1/q;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1, p1, v2}, Lo4/b;->i(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
