.class public abstract LA8/e;
.super LA8/O;
.source "StubTypes.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LA8/e$a;
    }
.end annotation


# static fields
.field public static final l:LA8/e$a;


# instance fields
.field public final i:LB8/n;

.field public final j:Z

.field public final k:Lt8/h;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LA8/e$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LA8/e$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LA8/e;->l:LA8/e$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LB8/n;Z)V
    .locals 1

    .line 1
    const-string v0, "originalTypeVariable"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LA8/O;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LA8/e;->i:LB8/n;

    .line 10
    .line 11
    iput-boolean p2, p0, LA8/e;->j:Z

    .line 12
    .line 13
    sget-object p2, LC8/g;->STUB_TYPE_SCOPE:LC8/g;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    filled-new-array {p1}, [Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {p2, p1}, LC8/k;->b(LC8/g;[Ljava/lang/String;)LC8/f;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, LA8/e;->k:Lt8/h;

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public H0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LA8/l0;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public I0()LA8/d0;
    .locals 1

    .line 1
    sget-object v0, LA8/d0;->i:LA8/d0$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LA8/d0$a;->i()LA8/d0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public K0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LA8/e;->j:Z

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic L0(LB8/g;)LA8/G;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA8/e;->U0(LB8/g;)LA8/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic N0(Z)LA8/w0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA8/e;->Q0(Z)LA8/O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic O0(LB8/g;)LA8/w0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA8/e;->U0(LB8/g;)LA8/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic P0(LA8/d0;)LA8/w0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA8/e;->R0(LA8/d0;)LA8/O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public Q0(Z)LA8/O;
    .locals 1

    .line 1
    invoke-virtual {p0}, LA8/e;->K0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    move-object p1, p0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0, p1}, LA8/e;->T0(Z)LA8/e;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :goto_0
    return-object p1
.end method

.method public R0(LA8/d0;)LA8/O;
    .locals 1

    .line 1
    const-string v0, "newAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final S0()LB8/n;
    .locals 1

    .line 1
    iget-object v0, p0, LA8/e;->i:LB8/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract T0(Z)LA8/e;
.end method

.method public U0(LB8/g;)LA8/e;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public p()Lt8/h;
    .locals 1

    .line 1
    iget-object v0, p0, LA8/e;->k:Lt8/h;

    .line 2
    .line 3
    return-object v0
.end method
