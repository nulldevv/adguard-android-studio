.class public final LK7/j;
.super Ljava/lang/Object;
.source "BuiltInAnnotationDescriptor.kt"

# interfaces
.implements LK7/c;


# instance fields
.field public final a:LG7/h;

.field public final b:Li8/c;

.field public final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Li8/f;",
            "Lo8/g<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final d:Z

.field public final e:Le7/g;


# direct methods
.method public constructor <init>(LG7/h;Li8/c;Ljava/util/Map;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG7/h;",
            "Li8/c;",
            "Ljava/util/Map<",
            "Li8/f;",
            "+",
            "Lo8/g<",
            "*>;>;Z)V"
        }
    .end annotation

    const-string v0, "builtIns"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fqName"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "allValueArguments"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LK7/j;->a:LG7/h;

    .line 3
    iput-object p2, p0, LK7/j;->b:Li8/c;

    .line 4
    iput-object p3, p0, LK7/j;->c:Ljava/util/Map;

    .line 5
    iput-boolean p4, p0, LK7/j;->d:Z

    .line 6
    sget-object p1, Le7/k;->PUBLICATION:Le7/k;

    new-instance p2, LK7/j$a;

    invoke-direct {p2, p0}, LK7/j$a;-><init>(LK7/j;)V

    invoke-static {p1, p2}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    move-result-object p1

    iput-object p1, p0, LK7/j;->e:Le7/g;

    return-void
.end method

.method public synthetic constructor <init>(LG7/h;Li8/c;Ljava/util/Map;ZILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 7
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, LK7/j;-><init>(LG7/h;Li8/c;Ljava/util/Map;Z)V

    return-void
.end method

.method public static final synthetic b(LK7/j;)LG7/h;
    .locals 0

    .line 1
    iget-object p0, p0, LK7/j;->a:LG7/h;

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
            "Li8/f;",
            "Lo8/g<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK7/j;->c:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Li8/c;
    .locals 1

    .line 1
    iget-object v0, p0, LK7/j;->b:Li8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSource()LJ7/b0;
    .locals 2

    .line 1
    sget-object v0, LJ7/b0;->a:LJ7/b0;

    .line 2
    .line 3
    const-string v1, "NO_SOURCE"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public getType()LA8/G;
    .locals 2

    .line 1
    iget-object v0, p0, LK7/j;->e:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getValue(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, LA8/G;

    .line 13
    .line 14
    return-object v0
.end method
