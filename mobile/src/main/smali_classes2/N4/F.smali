.class public LN4/F;
.super LN4/Y;
.source "CustomSettingsHandler.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN4/F$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u000e\u0008\u0016\u0018\u00002\u00020\u0001:\u0001\nB\t\u0008\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J!\u0010\u0008\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u001a\u0010\u000e\u001a\u00020\u00058\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rR\"\u0010\u0016\u001a\u00020\u000f8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\"\u0004\u0008\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001a\"\u0004\u0008\u001b\u0010\u001cR\"\u0010 \u001a\u00020\u00178\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010\u0018\u001a\u0004\u0008\u001e\u0010\u001a\"\u0004\u0008\u001f\u0010\u001cR\"\u0010\"\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000c\u0010\u0018\u001a\u0004\u0008\n\u0010\u001a\"\u0004\u0008!\u0010\u001cR\"\u0010$\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0019\u0010\u0018\u001a\u0004\u0008\u0010\u0010\u001a\"\u0004\u0008#\u0010\u001c\u00a8\u0006%"
    }
    d2 = {
        "LN4/F;",
        "LN4/Y;",
        "<init>",
        "()V",
        "Lkotlin/Function1;",
        "LN4/F$a;",
        "Le7/E;",
        "block",
        "g",
        "(Lkotlin/jvm/functions/Function1;)V",
        "a",
        "LN4/F$a;",
        "e",
        "()LN4/F$a;",
        "searchHandler",
        "LO4/b;",
        "b",
        "LO4/b;",
        "c",
        "()LO4/b;",
        "i",
        "(LO4/b;)V",
        "primaryTransformStrategy",
        "",
        "Z",
        "f",
        "()Z",
        "setSynchronizationAllowed",
        "(Z)V",
        "synchronizationAllowed",
        "d",
        "j",
        "resetCacheWhenSpaceBecomeInactive",
        "h",
        "addAnchor",
        "setImmediateScrollOnFocus",
        "immediateScrollOnFocus",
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
.field public final a:LN4/F$a;

.field public b:LO4/b;

.field public c:Z

.field public d:Z

.field public e:Z

.field public f:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LN4/Y;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LN4/F$a;

    .line 5
    .line 6
    invoke-direct {v0}, LN4/F$a;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LN4/F;->a:LN4/F$a;

    .line 10
    .line 11
    sget-object v0, LO4/b;->GetActual:LO4/b;

    .line 12
    .line 13
    iput-object v0, p0, LN4/F;->b:LO4/b;

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, LN4/F;->c:Z

    .line 17
    .line 18
    iput-boolean v0, p0, LN4/F;->e:Z

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LN4/F;->e:Z

    .line 2
    .line 3
    return v0
.end method

.method public final b()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LN4/F;->f:Z

    .line 2
    .line 3
    return v0
.end method

.method public c()LO4/b;
    .locals 1

    .line 1
    iget-object v0, p0, LN4/F;->b:LO4/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LN4/F;->d:Z

    .line 2
    .line 3
    return v0
.end method

.method public final e()LN4/F$a;
    .locals 1

    .line 1
    iget-object v0, p0, LN4/F;->a:LN4/F$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LN4/F;->c:Z

    .line 2
    .line 3
    return v0
.end method

.method public final g(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LN4/F$a;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "block"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN4/F;->a:LN4/F$a;

    .line 7
    .line 8
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final h(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LN4/F;->e:Z

    .line 2
    .line 3
    return-void
.end method

.method public i(LO4/b;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LN4/F;->b:LO4/b;

    .line 7
    .line 8
    return-void
.end method

.method public j(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LN4/F;->d:Z

    .line 2
    .line 3
    return-void
.end method
