.class public final LC4/g;
.super LC4/h;
.source "SceneDialogPackager.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC4/g$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0002\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0017R\u0016\u0010\r\u001a\u0004\u0018\u00010\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001c"
    }
    d2 = {
        "LC4/g;",
        "LC4/h;",
        "Landroid/app/Activity;",
        "activity",
        "",
        "name",
        "Ly4/f;",
        "themeStrategy",
        "Lm3/e;",
        "bus",
        "Ly4/e;",
        "dialogLaunchGuard",
        "",
        "sourceViewHash",
        "<init>",
        "(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Lm3/e;Ly4/e;Ljava/lang/Integer;)V",
        "Ly4/q;",
        "v",
        "()Ly4/q;",
        "t",
        "Ly4/f;",
        "u",
        "Lm3/e;",
        "Ly4/e;",
        "w",
        "Ljava/lang/Integer;",
        "x",
        "b",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final x:LC4/g$b;

.field public static final y:LC3/n;

.field public static final z:Le7/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Le7/g<",
            "Lm3/L;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final t:Ly4/f;

.field public final u:Lm3/e;

.field public final v:Ly4/e;

.field public final w:Ljava/lang/Integer;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LC4/g$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LC4/g$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LC4/g;->x:LC4/g$b;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, LC4/g;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LC4/g;->y:LC3/n;

    .line 22
    .line 23
    sget-object v0, LC4/g$a;->e:LC4/g$a;

    .line 24
    .line 25
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, LC4/g;->z:Le7/g;

    .line 30
    .line 31
    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Lm3/e;Ly4/e;Ljava/lang/Integer;)V
    .locals 1

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "name"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "themeStrategy"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "bus"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "dialogLaunchGuard"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0, p1, p2, p4}, LC4/h;-><init>(Landroid/app/Activity;Ljava/lang/String;Lm3/e;)V

    .line 27
    .line 28
    .line 29
    iput-object p3, p0, LC4/g;->t:Ly4/f;

    .line 30
    .line 31
    iput-object p4, p0, LC4/g;->u:Lm3/e;

    .line 32
    .line 33
    iput-object p5, p0, LC4/g;->v:Ly4/e;

    .line 34
    .line 35
    iput-object p6, p0, LC4/g;->w:Ljava/lang/Integer;

    .line 36
    .line 37
    return-void
.end method

.method public static final synthetic p(LC4/g;)Lm3/e;
    .locals 0

    .line 1
    iget-object p0, p0, LC4/g;->u:Lm3/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic q(LC4/g;)Ly4/e;
    .locals 0

    .line 1
    iget-object p0, p0, LC4/g;->v:Ly4/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic r()LC3/n;
    .locals 1

    .line 1
    sget-object v0, LC4/g;->y:LC3/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic s()Le7/g;
    .locals 1

    .line 1
    sget-object v0, LC4/g;->z:Le7/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic t(LC4/g;)Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, LC4/g;->w:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic u(LC4/g;)Ly4/f;
    .locals 0

    .line 1
    iget-object p0, p0, LC4/g;->t:Ly4/f;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final v()Ly4/q;
    .locals 3

    .line 1
    new-instance v0, Ly4/q;

    .line 2
    .line 3
    invoke-direct {v0}, Ly4/q;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LC4/g;->x:LC4/g$b;

    .line 7
    .line 8
    invoke-static {v1}, LC4/g$b;->a(LC4/g$b;)Lm3/L;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v2, LC4/g$c;

    .line 13
    .line 14
    invoke-direct {v2, p0, v0}, LC4/g$c;-><init>(LC4/g;Ly4/q;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v1, v2}, Lm3/P;->d(Lt7/a;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method
