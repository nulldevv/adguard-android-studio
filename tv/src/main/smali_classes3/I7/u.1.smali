.class public final LI7/u;
.super LI7/o0;
.source "DisjointKeysUnionTypeSubstitution.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI7/u$a;
    }
.end annotation


# static fields
.field public static final e:LI7/u$a;


# instance fields
.field public final c:LI7/o0;

.field public final d:LI7/o0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LI7/u$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LI7/u$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LI7/u;->e:LI7/u$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LI7/o0;LI7/o0;)V
    .locals 0

    .line 2
    invoke-direct {p0}, LI7/o0;-><init>()V

    .line 3
    iput-object p1, p0, LI7/u;->c:LI7/o0;

    .line 4
    iput-object p2, p0, LI7/u;->d:LI7/o0;

    return-void
.end method

.method public synthetic constructor <init>(LI7/o0;LI7/o0;Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LI7/u;-><init>(LI7/o0;LI7/o0;)V

    return-void
.end method

.method public static final i(LI7/o0;LI7/o0;)LI7/o0;
    .locals 1
    .annotation runtime LA6/b;
    .end annotation

    .line 1
    sget-object v0, LI7/u;->e:LI7/u$a;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, LI7/u$a;->a(LI7/o0;LI7/o0;)LI7/o0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    iget-object v0, p0, LI7/u;->c:LI7/o0;

    .line 2
    .line 3
    invoke-virtual {v0}, LI7/o0;->a()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LI7/u;->d:LI7/o0;

    .line 10
    .line 11
    invoke-virtual {v0}, LI7/o0;->a()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 21
    :goto_1
    return v0
.end method

.method public b()Z
    .locals 1

    .line 1
    iget-object v0, p0, LI7/u;->c:LI7/o0;

    .line 2
    .line 3
    invoke-virtual {v0}, LI7/o0;->b()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LI7/u;->d:LI7/o0;

    .line 10
    .line 11
    invoke-virtual {v0}, LI7/o0;->b()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 21
    :goto_1
    return v0
.end method

.method public d(LS6/g;)LS6/g;
    .locals 2

    .line 1
    const-string v0, "annotations"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI7/u;->d:LI7/o0;

    .line 7
    .line 8
    iget-object v1, p0, LI7/u;->c:LI7/o0;

    .line 9
    .line 10
    invoke-virtual {v1, p1}, LI7/o0;->d(LS6/g;)LS6/g;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {v0, p1}, LI7/o0;->d(LS6/g;)LS6/g;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public e(LI7/G;)LI7/l0;
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI7/u;->c:LI7/o0;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LI7/o0;->e(LI7/G;)LI7/l0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, LI7/u;->d:LI7/o0;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, LI7/o0;->e(LI7/G;)LI7/l0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :cond_0
    return-object v0
.end method

.method public f()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public g(LI7/G;LI7/x0;)LI7/G;
    .locals 2

    .line 1
    const-string v0, "topLevelType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "position"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LI7/u;->d:LI7/o0;

    .line 12
    .line 13
    iget-object v1, p0, LI7/u;->c:LI7/o0;

    .line 14
    .line 15
    invoke-virtual {v1, p1, p2}, LI7/o0;->g(LI7/G;LI7/x0;)LI7/G;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {v0, p1, p2}, LI7/o0;->g(LI7/G;LI7/x0;)LI7/G;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method
