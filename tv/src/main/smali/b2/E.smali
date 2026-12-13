.class public final Lb2/E;
.super Landroidx/lifecycle/ViewModel;
.source "TvSuccessLicenseOrTrialActivatedViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb2/E$a;,
        Lb2/E$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u0000 \r2\u00020\u0001:\u0002\u000f\u0011B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0015\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u001d\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u001b\u00a8\u0006\u001d"
    }
    d2 = {
        "Lb2/E;",
        "Landroidx/lifecycle/ViewModel;",
        "LE0/a;",
        "plusManager",
        "LB4/f;",
        "localization",
        "Lp2/M;",
        "threading",
        "<init>",
        "(LE0/a;LB4/f;Lp2/M;)V",
        "LP1/a;",
        "strategy",
        "Lm6/E;",
        "e",
        "(LP1/a;)V",
        "a",
        "LE0/a;",
        "b",
        "LB4/f;",
        "Lc4/h;",
        "Lb2/E$b;",
        "c",
        "Lc4/h;",
        "d",
        "()Lc4/h;",
        "configurationLiveData",
        "Lp2/K;",
        "Lp2/K;",
        "singleThread",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:Lb2/E$a;

.field public static final f:LF2/n;


# instance fields
.field public final a:LE0/a;

.field public final b:LB4/f;

.field public final c:Lc4/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc4/h<",
            "Lb2/E$b;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lp2/K;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lb2/E$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lb2/E$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lb2/E;->e:Lb2/E$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, Lb2/E;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lb2/E;->f:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(LE0/a;LB4/f;Lp2/M;)V
    .locals 1

    .line 1
    const-string v0, "plusManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "localization"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string/jumbo v0, "threading"

    .line 12
    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0}, Landroidx/lifecycle/ViewModel;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lb2/E;->a:LE0/a;

    .line 21
    .line 22
    iput-object p2, p0, Lb2/E;->b:LB4/f;

    .line 23
    .line 24
    new-instance p1, Lc4/h;

    .line 25
    .line 26
    invoke-direct {p1}, Lc4/h;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lb2/E;->c:Lc4/h;

    .line 30
    .line 31
    const-string/jumbo p1, "tv-success-license-or-trial-activated-view-model"

    .line 32
    .line 33
    .line 34
    invoke-interface {p3, p1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lb2/E;->d:Lp2/K;

    .line 39
    .line 40
    return-void
.end method

.method public static final synthetic a()LF2/n;
    .locals 1

    .line 1
    sget-object v0, Lb2/E;->f:LF2/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic b(Lb2/E;)LB4/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lb2/E;->b:LB4/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(Lb2/E;)LE0/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lb2/E;->a:LE0/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final d()Lc4/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc4/h<",
            "Lb2/E$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb2/E;->c:Lc4/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e(LP1/a;)V
    .locals 2

    .line 1
    const-string/jumbo v0, "strategy"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lb2/E;->d:Lp2/K;

    .line 8
    .line 9
    new-instance v1, Lb2/E$c;

    .line 10
    .line 11
    invoke-direct {v1, p0, p1}, Lb2/E$c;-><init>(Lb2/E;LP1/a;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
