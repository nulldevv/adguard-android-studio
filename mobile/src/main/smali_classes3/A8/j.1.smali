.class public final LA8/j;
.super LA8/b0;
.source "AnnotationsTypeAttribute.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LA8/b0<",
        "LA8/j;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LK7/g;


# direct methods
.method public constructor <init>(LK7/g;)V
    .locals 1

    .line 1
    const-string v0, "annotations"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LA8/b0;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LA8/j;->a:LK7/g;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic a(LA8/b0;)LA8/b0;
    .locals 0

    .line 1
    check-cast p1, LA8/j;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LA8/j;->d(LA8/j;)LA8/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public b()Lkotlin/reflect/KClass;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/reflect/KClass<",
            "+",
            "LA8/j;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, LA8/j;

    .line 2
    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public bridge synthetic c(LA8/b0;)LA8/b0;
    .locals 0

    .line 1
    check-cast p1, LA8/j;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LA8/j;->f(LA8/j;)LA8/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public d(LA8/j;)LA8/j;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-object p0

    .line 4
    :cond_0
    new-instance v0, LA8/j;

    .line 5
    .line 6
    iget-object v1, p0, LA8/j;->a:LK7/g;

    .line 7
    .line 8
    iget-object p1, p1, LA8/j;->a:LK7/g;

    .line 9
    .line 10
    invoke-static {v1, p1}, LK7/i;->a(LK7/g;LK7/g;)LK7/g;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-direct {v0, p1}, LA8/j;-><init>(LK7/g;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final e()LK7/g;
    .locals 1

    .line 1
    iget-object v0, p0, LA8/j;->a:LK7/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, LA8/j;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    check-cast p1, LA8/j;

    .line 8
    .line 9
    iget-object p1, p1, LA8/j;->a:LK7/g;

    .line 10
    .line 11
    iget-object v0, p0, LA8/j;->a:LK7/g;

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public f(LA8/j;)LA8/j;
    .locals 0

    .line 1
    invoke-static {p1, p0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    move-object p1, p0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    :goto_0
    return-object p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, LA8/j;->a:LK7/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
