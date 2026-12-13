.class public final LA8/f$b$a;
.super Lkotlin/jvm/internal/r;
.source "AbstractTypeChecker.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LA8/f$b;->a(LA8/g0$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LA8/g0;

.field public final synthetic i:LE8/o;

.field public final synthetic j:LE8/j;

.field public final synthetic k:LE8/j;


# direct methods
.method public constructor <init>(LA8/g0;LE8/o;LE8/j;LE8/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA8/f$b$a;->e:LA8/g0;

    .line 2
    .line 3
    iput-object p2, p0, LA8/f$b$a;->i:LE8/o;

    .line 4
    .line 5
    iput-object p3, p0, LA8/f$b$a;->j:LE8/j;

    .line 6
    .line 7
    iput-object p4, p0, LA8/f$b$a;->k:LE8/j;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Boolean;
    .locals 4

    .line 1
    sget-object v0, LA8/f;->a:LA8/f;

    iget-object v1, p0, LA8/f$b$a;->e:LA8/g0;

    iget-object v2, p0, LA8/f$b$a;->i:LE8/o;

    iget-object v3, p0, LA8/f$b$a;->j:LE8/j;

    invoke-interface {v2, v3}, LE8/o;->k0(LE8/j;)LE8/k;

    move-result-object v2

    iget-object v3, p0, LA8/f$b$a;->k:LE8/j;

    invoke-virtual {v0, v1, v2, v3}, LA8/f;->q(LA8/g0;LE8/k;LE8/j;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 2
    invoke-virtual {p0}, LA8/f$b$a;->invoke()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
