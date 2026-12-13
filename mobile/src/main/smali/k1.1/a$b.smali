.class public final Lk1/a$b;
.super LM3/a;
.source "FiltersUpdater.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\'\u0010\u000c\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\n0\t0\u0008H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lk1/a$b;",
        "LM3/a;",
        "",
        "id",
        "",
        "forceFullUpdate",
        "<init>",
        "(Lk1/a;Ljava/lang/String;Z)V",
        "",
        "Lkotlin/Function0;",
        "Le7/n;",
        "LM3/d;",
        "z",
        "()Ljava/util/List;",
        "S2",
        "()Z",
        "g",
        "Z",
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
.field public final g:Z

.field public final synthetic h:Lk1/a;


# direct methods
.method public constructor <init>(Lk1/a;Ljava/lang/String;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z)V"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lk1/a$b;->h:Lk1/a;

    .line 2
    invoke-static {p1}, Lk1/a;->h(Lk1/a;)Lm3/N;

    move-result-object p1

    invoke-direct {p0, p2, p1}, LM3/a;-><init>(Ljava/lang/String;Lm3/N;)V

    .line 3
    iput-boolean p3, p0, Lk1/a$b;->g:Z

    return-void
.end method

.method public synthetic constructor <init>(Lk1/a;Ljava/lang/String;ZILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 4
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lk1/a$b;-><init>(Lk1/a;Ljava/lang/String;Z)V

    return-void
.end method

.method public static final synthetic O2(Lk1/a$b;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lk1/a$b;->S2()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic e2(Lk1/a$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lk1/a$b;->g:Z

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public final S2()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lk1/a$b;->h:Lk1/a;

    .line 2
    .line 3
    invoke-static {v0}, Lk1/a;->c(Lk1/a;)Ly/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ly/c;->d2()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lk1/a$b;->h:Lk1/a;

    .line 14
    .line 15
    invoke-static {v0}, Lk1/a;->c(Lk1/a;)Ly/c;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Ly/c;->i3()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    :goto_0
    return v0
.end method

.method public z()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lt7/a<",
            "Le7/n<",
            "LM3/d;",
            "Ljava/lang/Boolean;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lk1/a$b$a;

    .line 2
    .line 3
    iget-object v1, p0, Lk1/a$b;->h:Lk1/a;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lk1/a$b$a;-><init>(Lk1/a$b;Lk1/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lk1/a$b$b;

    .line 9
    .line 10
    iget-object v2, p0, Lk1/a$b;->h:Lk1/a;

    .line 11
    .line 12
    invoke-direct {v1, p0, v2}, Lk1/a$b$b;-><init>(Lk1/a$b;Lk1/a;)V

    .line 13
    .line 14
    .line 15
    const/4 v2, 0x2

    .line 16
    new-array v2, v2, [Lt7/a;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    aput-object v0, v2, v3

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    aput-object v1, v2, v0

    .line 23
    .line 24
    invoke-static {v2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    return-object v0
.end method
