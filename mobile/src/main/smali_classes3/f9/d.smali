.class public Lf9/d;
.super Ljava/lang/Object;
.source "Parser.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf9/d$b;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lg9/e;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lh9/a;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lf9/c;

.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lf9/e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lf9/d$b;)V
    .locals 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, Lf9/d$b;->a(Lf9/d$b;)Ljava/util/List;

    move-result-object v0

    invoke-static {p1}, Lf9/d$b;->b(Lf9/d$b;)Ljava/util/Set;

    move-result-object v1

    invoke-static {v0, v1}, Lb9/h;->m(Ljava/util/List;Ljava/util/Set;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lf9/d;->a:Ljava/util/List;

    .line 4
    invoke-static {p1}, Lf9/d$b;->c(Lf9/d$b;)Lf9/c;

    move-result-object v0

    iput-object v0, p0, Lf9/d;->c:Lf9/c;

    .line 5
    invoke-static {p1}, Lf9/d$b;->d(Lf9/d$b;)Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, Lf9/d;->d:Ljava/util/List;

    .line 6
    invoke-static {p1}, Lf9/d$b;->e(Lf9/d$b;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lf9/d;->b:Ljava/util/List;

    .line 7
    new-instance v1, Lb9/m;

    .line 8
    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object v2

    invoke-direct {v1, p1, v2}, Lb9/m;-><init>(Ljava/util/List;Ljava/util/Map;)V

    .line 9
    invoke-interface {v0, v1}, Lf9/c;->a(Lf9/b;)Lf9/a;

    return-void
.end method

.method public synthetic constructor <init>(Lf9/d$b;Lf9/d$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lf9/d;-><init>(Lf9/d$b;)V

    return-void
.end method


# virtual methods
.method public final a()Lb9/h;
    .locals 4

    .line 1
    new-instance v0, Lb9/h;

    .line 2
    .line 3
    iget-object v1, p0, Lf9/d;->a:Ljava/util/List;

    .line 4
    .line 5
    iget-object v2, p0, Lf9/d;->c:Lf9/c;

    .line 6
    .line 7
    iget-object v3, p0, Lf9/d;->b:Ljava/util/List;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3}, Lb9/h;-><init>(Ljava/util/List;Lf9/c;Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public b(Ljava/lang/String;)Le9/r;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lf9/d;->a()Lb9/h;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lb9/h;->v(Ljava/lang/String;)Le9/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lf9/d;->c(Le9/r;)Le9/r;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 17
    .line 18
    const-string v0, "input must not be null"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1
.end method

.method public final c(Le9/r;)Le9/r;
    .locals 2

    .line 1
    iget-object v0, p0, Lf9/d;->d:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lf9/e;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lf9/e;->a(Le9/r;)Le9/r;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-object p1
.end method
