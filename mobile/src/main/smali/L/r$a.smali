.class public final LL/r$a;
.super Lkotlin/jvm/internal/r;
.source "StorageImpExManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL/r;-><init>(LD1/a;La1/a;LK0/a;Lm/b;Ls/b;LH/x;LJ/i;Ln0/b;Lp0/a;LI0/d;LY0/c;LZ0/a;LC/d;Lcom/adguard/android/management/filtering/a;Ly/c;Lj1/c;Ll1/a;LO0/a;LW/c;LW/b;Lq4/a;Lm3/L;Lx5/g;LM/a;LM/g;LM/e;LM/c;LL/f;LL/k;LL/h;LL/e;LL/o;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:LL/r$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LL/r$a;

    .line 2
    .line 3
    invoke-direct {v0}, LL/r$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LL/r$a;->e:LL/r$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LL/r$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    invoke-static {}, LL/r;->x()LC3/n;

    move-result-object v0

    const-string v1, "Storage ImpEx manager is initialized"

    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    return-void
.end method
