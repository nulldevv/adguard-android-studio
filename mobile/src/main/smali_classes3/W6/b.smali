.class public final LW6/b;
.super LW6/a;
.source "ObservableObserveOn.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LW6/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LW6/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final i:LP6/g;

.field public final j:Z

.field public final k:I


# direct methods
.method public constructor <init>(LP6/e;LP6/g;ZI)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LP6/e<",
            "TT;>;",
            "LP6/g;",
            "ZI)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LW6/a;-><init>(LP6/e;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LW6/b;->i:LP6/g;

    .line 5
    .line 6
    iput-boolean p3, p0, LW6/b;->j:Z

    .line 7
    .line 8
    iput p4, p0, LW6/b;->k:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public j(LP6/f;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LP6/f<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LW6/b;->i:LP6/g;

    .line 2
    .line 3
    instance-of v1, v0, LY6/m;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LW6/a;->e:LP6/e;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LP6/e;->d(LP6/f;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0}, LP6/g;->c()LP6/g$b;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, LW6/a;->e:LP6/e;

    .line 18
    .line 19
    new-instance v2, LW6/b$a;

    .line 20
    .line 21
    iget-boolean v3, p0, LW6/b;->j:Z

    .line 22
    .line 23
    iget v4, p0, LW6/b;->k:I

    .line 24
    .line 25
    invoke-direct {v2, p1, v0, v3, v4}, LW6/b$a;-><init>(LP6/f;LP6/g$b;ZI)V

    .line 26
    .line 27
    .line 28
    invoke-interface {v1, v2}, LP6/e;->d(LP6/f;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    return-void
.end method
