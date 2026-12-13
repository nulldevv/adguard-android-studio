.class public final Le6/b;
.super Le6/a;
.source "ObservableObserveOn.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le6/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Le6/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final i:LX5/g;

.field public final j:Z

.field public final k:I


# direct methods
.method public constructor <init>(LX5/e;LX5/g;ZI)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX5/e<",
            "TT;>;",
            "LX5/g;",
            "ZI)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Le6/a;-><init>(LX5/e;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Le6/b;->i:LX5/g;

    .line 5
    .line 6
    iput-boolean p3, p0, Le6/b;->j:Z

    .line 7
    .line 8
    iput p4, p0, Le6/b;->k:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public j(LX5/f;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX5/f<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Le6/b;->i:LX5/g;

    .line 2
    .line 3
    instance-of v1, v0, Lg6/m;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Le6/a;->e:LX5/e;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LX5/e;->d(LX5/f;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0}, LX5/g;->c()LX5/g$b;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Le6/a;->e:LX5/e;

    .line 18
    .line 19
    new-instance v2, Le6/b$a;

    .line 20
    .line 21
    iget-boolean v3, p0, Le6/b;->j:Z

    .line 22
    .line 23
    iget v4, p0, Le6/b;->k:I

    .line 24
    .line 25
    invoke-direct {v2, p1, v0, v3, v4}, Le6/b$a;-><init>(LX5/f;LX5/g$b;ZI)V

    .line 26
    .line 27
    .line 28
    invoke-interface {v1, v2}, LX5/e;->d(LX5/f;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    return-void
.end method
