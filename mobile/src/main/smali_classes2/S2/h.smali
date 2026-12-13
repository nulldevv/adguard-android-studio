.class public final LS2/h;
.super Landroidx/lifecycle/ViewModel;
.source "RoutingModeViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS2/h$a;,
        LS2/h$b;,
        LS2/h$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u0000 \t2\u00020\u0001:\u0003\u0016\u001b\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00082\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R#\u0010\u001f\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001a0\u00190\u00188\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001eR\u001a\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010 R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010#\u00a8\u0006%"
    }
    d2 = {
        "LS2/h;",
        "Landroidx/lifecycle/ViewModel;",
        "LY0/c;",
        "protectionSettingsManager",
        "Lm3/N;",
        "threading",
        "<init>",
        "(LY0/c;Lm3/N;)V",
        "Le7/E;",
        "e",
        "()V",
        "Lcom/adguard/android/storage/RoutingMode;",
        "routingMode",
        "g",
        "(Lcom/adguard/android/storage/RoutingMode;)V",
        "",
        "port",
        "f",
        "(I)V",
        "",
        "c",
        "(Ljava/lang/Integer;)Z",
        "a",
        "LY0/c;",
        "Lg5/l;",
        "LC5/b;",
        "LS2/h$b;",
        "b",
        "Lg5/l;",
        "d",
        "()Lg5/l;",
        "liveData",
        "LC5/b;",
        "configurationHolder",
        "Lm3/L;",
        "Lm3/L;",
        "singleThread",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:LS2/h$a;


# instance fields
.field public final a:LY0/c;

.field public final b:Lg5/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lg5/l<",
            "LC5/b<",
            "LS2/h$b;",
            ">;>;"
        }
    .end annotation
.end field

.field public final c:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LS2/h$b;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lm3/L;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LS2/h$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LS2/h$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LS2/h;->e:LS2/h$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LY0/c;Lm3/N;)V
    .locals 2

    .line 1
    const-string v0, "protectionSettingsManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "threading"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Landroidx/lifecycle/ViewModel;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LS2/h;->a:LY0/c;

    .line 15
    .line 16
    new-instance p1, Lg5/l;

    .line 17
    .line 18
    invoke-direct {p1}, Lg5/l;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, LS2/h;->b:Lg5/l;

    .line 22
    .line 23
    new-instance p1, LC5/b;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    const/4 v1, 0x1

    .line 27
    invoke-direct {p1, v0, v1, v0}, LC5/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, LS2/h;->c:LC5/b;

    .line 31
    .line 32
    const-string p1, "routing-mode-view-model"

    .line 33
    .line 34
    invoke-interface {p2, p1}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, LS2/h;->d:Lm3/L;

    .line 39
    .line 40
    return-void
.end method

.method public static final synthetic a(LS2/h;)LC5/b;
    .locals 0

    .line 1
    iget-object p0, p0, LS2/h;->c:LC5/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b(LS2/h;)LY0/c;
    .locals 0

    .line 1
    iget-object p0, p0, LS2/h;->a:LY0/c;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final c(Ljava/lang/Integer;)Z
    .locals 5

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return p1

    .line 5
    :cond_0
    new-instance v0, Lz7/k;

    .line 6
    .line 7
    const-wide/16 v1, 0x51

    .line 8
    .line 9
    const-wide/32 v3, 0xffff

    .line 10
    .line 11
    .line 12
    invoke-direct {v0, v1, v2, v3, v4}, Lz7/k;-><init>(JJ)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-static {v0, p1}, Lz7/l;->o(Lz7/e;I)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    return p1
.end method

.method public final d()Lg5/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg5/l<",
            "LC5/b<",
            "LS2/h$b;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LS2/h;->b:Lg5/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()V
    .locals 2

    .line 1
    iget-object v0, p0, LS2/h;->d:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LS2/h$d;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LS2/h$d;-><init>(LS2/h;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final f(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LS2/h;->d:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LS2/h$e;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LS2/h$e;-><init>(LS2/h;I)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final g(Lcom/adguard/android/storage/RoutingMode;)V
    .locals 2

    .line 1
    const-string v0, "routingMode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS2/h;->d:Lm3/L;

    .line 7
    .line 8
    new-instance v1, LS2/h$f;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, LS2/h$f;-><init>(LS2/h;Lcom/adguard/android/storage/RoutingMode;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
