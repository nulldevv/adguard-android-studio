.class public final LS6/j;
.super Ljava/lang/Object;
.source "BuiltInAnnotationDescriptor.kt"

# interfaces
.implements LS6/c;


# instance fields
.field public final a:LO6/h;

.field public final b:Lq7/c;

.field public final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lq7/f;",
            "Lw7/g<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final d:Z

.field public final e:Lm6/g;


# direct methods
.method public constructor <init>(LO6/h;Lq7/c;Ljava/util/Map;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO6/h;",
            "Lq7/c;",
            "Ljava/util/Map<",
            "Lq7/f;",
            "+",
            "Lw7/g<",
            "*>;>;Z)V"
        }
    .end annotation

    const-string v0, "builtIns"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fqName"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "allValueArguments"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LS6/j;->a:LO6/h;

    .line 3
    iput-object p2, p0, LS6/j;->b:Lq7/c;

    .line 4
    iput-object p3, p0, LS6/j;->c:Ljava/util/Map;

    .line 5
    iput-boolean p4, p0, LS6/j;->d:Z

    .line 6
    sget-object p1, Lm6/k;->PUBLICATION:Lm6/k;

    new-instance p2, LS6/j$a;

    invoke-direct {p2, p0}, LS6/j$a;-><init>(LS6/j;)V

    invoke-static {p1, p2}, Lm6/h;->b(Lm6/k;LB6/a;)Lm6/g;

    move-result-object p1

    iput-object p1, p0, LS6/j;->e:Lm6/g;

    return-void
.end method

.method public synthetic constructor <init>(LO6/h;Lq7/c;Ljava/util/Map;ZILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 7
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, LS6/j;-><init>(LO6/h;Lq7/c;Ljava/util/Map;Z)V

    return-void
.end method

.method public static final synthetic b(LS6/j;)LO6/h;
    .locals 0

    .line 1
    iget-object p0, p0, LS6/j;->a:LO6/h;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lq7/f;",
            "Lw7/g<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LS6/j;->c:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Lq7/c;
    .locals 1

    .line 1
    iget-object v0, p0, LS6/j;->b:Lq7/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSource()LR6/b0;
    .locals 2

    .line 1
    sget-object v0, LR6/b0;->a:LR6/b0;

    .line 2
    .line 3
    const-string v1, "NO_SOURCE"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public getType()LI7/G;
    .locals 2

    .line 1
    iget-object v0, p0, LS6/j;->e:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getValue(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, LI7/G;

    .line 13
    .line 14
    return-object v0
.end method
