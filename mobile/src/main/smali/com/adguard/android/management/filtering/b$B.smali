.class public final Lcom/adguard/android/management/filtering/b$B;
.super Lkotlin/jvm/internal/r;
.source "FilteringManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/management/filtering/b;->w7(Ljava/util/List;Z)Lm3/s;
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


# instance fields
.field public final synthetic e:Lcom/adguard/android/management/filtering/b;

.field public final synthetic i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/filtering/b;Ljava/util/List;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/management/filtering/b;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/management/filtering/b$B;->e:Lcom/adguard/android/management/filtering/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/management/filtering/b$B;->i:Ljava/util/List;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/adguard/android/management/filtering/b$B;->j:Z

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/management/filtering/b$B;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$B;->e:Lcom/adguard/android/management/filtering/b;

    invoke-static {v0}, Lcom/adguard/android/management/filtering/b;->wb(Lcom/adguard/android/management/filtering/b;)LF/b;

    move-result-object v0

    new-instance v1, Lcom/adguard/android/management/filtering/b$B$a;

    iget-object v2, p0, Lcom/adguard/android/management/filtering/b$B;->e:Lcom/adguard/android/management/filtering/b;

    iget-object v3, p0, Lcom/adguard/android/management/filtering/b$B;->i:Ljava/util/List;

    iget-boolean v4, p0, Lcom/adguard/android/management/filtering/b$B;->j:Z

    invoke-direct {v1, v2, v3, v4}, Lcom/adguard/android/management/filtering/b$B$a;-><init>(Lcom/adguard/android/management/filtering/b;Ljava/util/List;Z)V

    invoke-virtual {v0, v1}, LF/b;->y(Lkotlin/jvm/functions/Function1;)V

    .line 3
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$B;->e:Lcom/adguard/android/management/filtering/b;

    invoke-static {v0}, Lcom/adguard/android/management/filtering/b;->wb(Lcom/adguard/android/management/filtering/b;)LF/b;

    move-result-object v0

    invoke-virtual {v0}, LF/b;->w()V

    return-void
.end method
