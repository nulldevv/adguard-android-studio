.class public abstract Ll9/l;
.super Ll9/m;
.source "LeafNode.java"


# static fields
.field public static final k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ll9/m;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public j:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Ll9/l;->k:Ljava/util/List;

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ll9/m;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public R()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll9/m;->u()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Ll9/l;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public S(Ll9/m;)Ll9/l;
    .locals 1

    .line 1
    invoke-super {p0, p1}, Ll9/m;->l(Ll9/m;)Ll9/m;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ll9/l;

    .line 6
    .line 7
    invoke-virtual {p0}, Ll9/l;->q()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Ll9/l;->j:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Ll9/b;

    .line 16
    .line 17
    invoke-virtual {v0}, Ll9/b;->k()Ll9/b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p1, Ll9/l;->j:Ljava/lang/Object;

    .line 22
    .line 23
    :cond_0
    return-object p1
.end method

.method public final T()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Ll9/l;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Ll9/l;->j:Ljava/lang/Object;

    .line 8
    .line 9
    new-instance v1, Ll9/b;

    .line 10
    .line 11
    invoke-direct {v1}, Ll9/b;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Ll9/l;->j:Ljava/lang/Object;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Ll9/m;->u()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v0, Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v1, v2, v0}, Ll9/b;->B(Ljava/lang/String;Ljava/lang/String;)Ll9/b;

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public a(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ll9/l;->T()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Ll9/m;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public c(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {p1}, Lj9/d;->j(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ll9/l;->q()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Ll9/m;->u()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iget-object p1, p0, Ll9/l;->j:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p1, Ljava/lang/String;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const-string p1, ""

    .line 26
    .line 27
    :goto_0
    return-object p1

    .line 28
    :cond_1
    invoke-super {p0, p1}, Ll9/m;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method

.method public d(Ljava/lang/String;Ljava/lang/String;)Ll9/m;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll9/l;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ll9/m;->u()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iput-object p2, p0, Ll9/l;->j:Ljava/lang/Object;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0}, Ll9/l;->T()V

    .line 21
    .line 22
    .line 23
    invoke-super {p0, p1, p2}, Ll9/m;->d(Ljava/lang/String;Ljava/lang/String;)Ll9/m;

    .line 24
    .line 25
    .line 26
    :goto_0
    return-object p0
.end method

.method public final e()Ll9/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll9/l;->T()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Ll9/l;->j:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast v0, Ll9/b;

    .line 7
    .line 8
    return-object v0
.end method

.method public f()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll9/m;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ll9/m;->B()Ll9/m;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ll9/m;->f()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-string v0, ""

    .line 17
    .line 18
    :goto_0
    return-object v0
.end method

.method public i()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public bridge synthetic l(Ll9/m;)Ll9/m;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ll9/l;->S(Ll9/m;)Ll9/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public m(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public n()Ll9/m;
    .locals 0

    .line 1
    return-object p0
.end method

.method public o()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ll9/m;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Ll9/l;->k:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public p(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Ll9/l;->T()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Ll9/m;->p(Ljava/lang/String;)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    return p1
.end method

.method public final q()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/l;->j:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v0, v0, Ll9/b;

    .line 4
    .line 5
    return v0
.end method
