.class public final Ll8/c$i;
.super Lkotlin/jvm/internal/r;
.source "DescriptorRenderer.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll8/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ll8/f;",
        "Le7/E;",
        ">;"
    }
.end annotation


# static fields
.field public static final e:Ll8/c$i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ll8/c$i;

    .line 2
    .line 3
    invoke-direct {v0}, Ll8/c$i;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ll8/c$i;->e:Ll8/c$i;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a(Ll8/f;)V
    .locals 2

    .line 1
    const-string v0, "$this$withOptions"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-interface {p1, v0}, Ll8/f;->e(Z)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lf7/V;->d()Ljava/util/Set;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {p1, v0}, Ll8/f;->d(Ljava/util/Set;)V

    .line 15
    .line 16
    .line 17
    sget-object v0, Ll8/b$b;->a:Ll8/b$b;

    .line 18
    .line 19
    invoke-interface {p1, v0}, Ll8/f;->l(Ll8/b;)V

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    invoke-interface {p1, v0}, Ll8/f;->p(Z)V

    .line 24
    .line 25
    .line 26
    sget-object v1, Ll8/k;->NONE:Ll8/k;

    .line 27
    .line 28
    invoke-interface {p1, v1}, Ll8/f;->a(Ll8/k;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p1, v0}, Ll8/f;->j(Z)V

    .line 32
    .line 33
    .line 34
    invoke-interface {p1, v0}, Ll8/f;->i(Z)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p1, v0}, Ll8/f;->g(Z)V

    .line 38
    .line 39
    .line 40
    invoke-interface {p1, v0}, Ll8/f;->c(Z)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ll8/f;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ll8/c$i;->a(Ll8/f;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
