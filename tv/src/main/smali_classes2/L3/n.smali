.class public final LL3/n;
.super Landroidx/recyclerview/widget/ListAdapter;
.source "RecyclerAdapter.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LL3/n$b;,
        LL3/n$c;,
        LL3/n$d;,
        LL3/n$e;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/ListAdapter<",
        "LL3/p<",
        "*>;",
        "LL3/v;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0099\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010!\n\u0002\u0008\u0018\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003*\u0001D\u0018\u0000 \u001f2\u0012\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004<>?5BU\u0008\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\n0\t0\u0006\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0018\u0010\u000f\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00070\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011BC\u0008\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\n0\t0\u0006\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0010\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J-\u0010%\u001a\u00020\u00072\u0012\u0010\"\u001a\u000e\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0002\u0018\u00010!2\u0008\u0010$\u001a\u0004\u0018\u00010#H\u0016\u00a2\u0006\u0004\u0008%\u0010&J#\u0010%\u001a\u00020\u00072\u0012\u0010\"\u001a\u000e\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0002\u0018\u00010!H\u0016\u00a2\u0006\u0004\u0008%\u0010\'J3\u0010+\u001a\u00020\u00072\u0010\u0010)\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00020(2\u0010\u0010*\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00020(H\u0016\u00a2\u0006\u0004\u0008+\u0010,J\u001f\u0010.\u001a\u00020\u00072\u0010\u0010-\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00020!\u00a2\u0006\u0004\u0008.\u0010\'J\u000f\u0010/\u001a\u00020\u0015H\u0000\u00a2\u0006\u0004\u0008/\u00100J\u000f\u00101\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u00081\u00102J\u0017\u00103\u001a\u00020\u0015*\u0006\u0012\u0002\u0008\u00030\u0002H\u0002\u00a2\u0006\u0004\u00083\u00104J+\u00105\u001a\u000e\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0002\u0018\u00010!*\u000e\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0002\u0018\u00010!H\u0002\u00a2\u0006\u0004\u00085\u00106J\u001f\u00108\u001a\u00020\u0007*\u00020\u00032\n\u00107\u001a\u0006\u0012\u0002\u0008\u00030\u0002H\u0002\u00a2\u0006\u0004\u00088\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R\u001a\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008<\u0010=R \u0010\u000b\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\n0\t0\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010=R&\u0010\u000f\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00070\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008?\u0010@R\u0018\u0010C\u001a\u00060AR\u00020\u00008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00085\u0010BR\u0014\u0010F\u001a\u00020D8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u0010ER\u0017\u0010K\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008G\u0010H\u001a\u0004\u0008I\u0010JR\u001b\u0010O\u001a\u00060LR\u00020\u00008\u0006\u00a2\u0006\u000c\n\u0004\u0008I\u0010M\u001a\u0004\u0008G\u0010NR0\u0010S\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150Pj\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015`Q8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u0010RR\u0016\u0010W\u001a\u0004\u0018\u00010T8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008U\u0010VR\u0014\u0010Z\u001a\u00020X8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008U\u0010Y\u00a8\u0006["
    }
    d2 = {
        "LL3/n;",
        "Landroidx/recyclerview/widget/ListAdapter;",
        "LL3/p;",
        "LL3/v;",
        "LM3/c;",
        "recyclerDataManager",
        "Lkotlin/Function0;",
        "Lm6/E;",
        "updateDividers",
        "LU7/h;",
        "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;",
        "getViewHoldersToRebind",
        "",
        "addAnchor",
        "Lkotlin/Function1;",
        "runOnMain",
        "<init>",
        "(LM3/c;LB6/a;LB6/a;ZLkotlin/jvm/functions/Function1;)V",
        "Lp2/K;",
        "main",
        "(LM3/c;LB6/a;LB6/a;ZLp2/K;)V",
        "",
        "position",
        "getItemViewType",
        "(I)I",
        "Landroid/view/ViewGroup;",
        "parent",
        "viewType",
        "l",
        "(Landroid/view/ViewGroup;I)LL3/v;",
        "holder",
        "k",
        "(LL3/v;I)V",
        "",
        "list",
        "Ljava/lang/Runnable;",
        "commitCallback",
        "submitList",
        "(Ljava/util/List;Ljava/lang/Runnable;)V",
        "(Ljava/util/List;)V",
        "",
        "previousList",
        "currentList",
        "onCurrentListChanged",
        "(Ljava/util/List;Ljava/util/List;)V",
        "entities",
        "o",
        "i",
        "()I",
        "m",
        "()V",
        "n",
        "(LL3/p;)I",
        "e",
        "(Ljava/util/List;)Ljava/util/List;",
        "entity",
        "f",
        "(LL3/v;LL3/p;)V",
        "a",
        "LM3/c;",
        "b",
        "LB6/a;",
        "c",
        "d",
        "Lkotlin/jvm/functions/Function1;",
        "LL3/n$e;",
        "LL3/n$e;",
        "filter",
        "L3/n$c$a",
        "LL3/n$c$a;",
        "entitiesDiffer",
        "g",
        "Z",
        "h",
        "()Z",
        "hasAnchor",
        "LL3/n$d;",
        "LL3/n$d;",
        "()LL3/n$d;",
        "assistant",
        "Ljava/util/HashMap;",
        "Lkotlin/collections/HashMap;",
        "Ljava/util/HashMap;",
        "entityTypes",
        "LL3/b;",
        "j",
        "LL3/b;",
        "anchorEntity",
        "",
        "()Ljava/lang/String;",
        "typesKeys",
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
.field public static final k:LL3/n$c;

.field public static final l:LF2/a;


# instance fields
.field public final a:LM3/c;

.field public final b:LB6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB6/a<",
            "Lm6/E;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LB6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB6/a<",
            "LU7/h<",
            "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;",
            ">;>;"
        }
    .end annotation
.end field

.field public final d:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "LB6/a<",
            "Lm6/E;",
            ">;",
            "Lm6/E;",
            ">;"
        }
    .end annotation
.end field

.field public final e:LL3/n$e;

.field public final f:LL3/n$c$a;

.field public final g:Z

.field public final h:LL3/n$d;

.field public final i:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final j:LL3/b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LL3/n$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LL3/n$c;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LL3/n;->k:LL3/n$c;

    .line 8
    .line 9
    new-instance v0, LF2/a;

    .line 10
    .line 11
    sget-object v1, LF2/q;->a:LF2/q;

    .line 12
    .line 13
    const-class v2, LL3/n;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LF2/a;-><init>(LF2/n;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, LL3/n;->l:LF2/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(LM3/c;LB6/a;LB6/a;ZLkotlin/jvm/functions/Function1;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM3/c;",
            "LB6/a<",
            "Lm6/E;",
            ">;",
            "LB6/a<",
            "+",
            "LU7/h<",
            "+",
            "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;",
            ">;>;Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LB6/a<",
            "Lm6/E;",
            ">;",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, LL3/n;->k:LL3/n$c;

    invoke-static {v0}, LL3/n$c;->a(LL3/n$c;)LL3/n$c$a;

    move-result-object v1

    invoke-direct {p0, v1}, Landroidx/recyclerview/widget/ListAdapter;-><init>(Landroidx/recyclerview/widget/DiffUtil$ItemCallback;)V

    .line 2
    iput-object p1, p0, LL3/n;->a:LM3/c;

    .line 3
    iput-object p2, p0, LL3/n;->b:LB6/a;

    .line 4
    iput-object p3, p0, LL3/n;->c:LB6/a;

    .line 5
    iput-object p5, p0, LL3/n;->d:Lkotlin/jvm/functions/Function1;

    .line 6
    new-instance p2, LL3/n$e;

    invoke-direct {p2, p0}, LL3/n$e;-><init>(LL3/n;)V

    iput-object p2, p0, LL3/n;->e:LL3/n$e;

    .line 7
    invoke-static {v0}, LL3/n$c;->a(LL3/n$c;)LL3/n$c$a;

    move-result-object p2

    iput-object p2, p0, LL3/n;->f:LL3/n$c$a;

    .line 8
    iput-boolean p4, p0, LL3/n;->g:Z

    .line 9
    new-instance p2, LL3/n$d;

    invoke-direct {p2, p0}, LL3/n$d;-><init>(LL3/n;)V

    iput-object p2, p0, LL3/n;->h:LL3/n$d;

    .line 10
    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    iput-object p2, p0, LL3/n;->i:Ljava/util/HashMap;

    if-eqz p4, :cond_0

    .line 11
    new-instance p2, LL3/b;

    invoke-direct {p2}, LL3/b;-><init>()V

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    iput-object p2, p0, LL3/n;->j:LL3/b;

    .line 12
    invoke-virtual {p1}, LM3/c;->e()Ljava/util/List;

    move-result-object p1

    invoke-virtual {p0, p1}, LL3/n;->submitList(Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(LM3/c;LB6/a;LB6/a;ZLp2/K;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM3/c;",
            "LB6/a<",
            "Lm6/E;",
            ">;",
            "LB6/a<",
            "+",
            "LU7/h<",
            "+",
            "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;",
            ">;>;Z",
            "Lp2/K;",
            ")V"
        }
    .end annotation

    const-string v0, "recyclerDataManager"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "updateDividers"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "getViewHoldersToRebind"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "main"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    new-instance v6, LL3/n$a;

    invoke-direct {v6, p5}, LL3/n$a;-><init>(Lp2/K;)V

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    invoke-direct/range {v1 .. v6}, LL3/n;-><init>(LM3/c;LB6/a;LB6/a;ZLkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public static synthetic a(LL3/n;)V
    .locals 0

    .line 1
    invoke-static {p0}, LL3/n;->p(LL3/n;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic b(LL3/n;)LL3/b;
    .locals 0

    .line 1
    iget-object p0, p0, LL3/n;->j:LL3/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c()LL3/n$c;
    .locals 1

    .line 1
    sget-object v0, LL3/n;->k:LL3/n$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic d(LL3/n;)LM3/c;
    .locals 0

    .line 1
    iget-object p0, p0, LL3/n;->a:LM3/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final p(LL3/n;)V
    .locals 3

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LL3/n;->l:LF2/a;

    .line 7
    .line 8
    :try_start_0
    iget-object v1, p0, LL3/n;->b:LB6/a;

    .line 9
    .line 10
    invoke-interface {v1}, LB6/a;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    const-string v2, "The error occurred while updating dividers"

    .line 16
    .line 17
    invoke-interface {v0, v2, v1}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    sget-object v0, LL3/n;->l:LF2/a;

    .line 21
    .line 22
    :try_start_1
    invoke-virtual {p0}, LL3/n;->m()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :catchall_1
    move-exception p0

    .line 27
    const-string v1, "The error occurred while rebinding view holders "

    .line 28
    .line 29
    invoke-interface {v0, v1, p0}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    :goto_1
    return-void
.end method


# virtual methods
.method public final e(Ljava/util/List;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LL3/p<",
            "*>;>;)",
            "Ljava/util/List<",
            "LL3/p<",
            "*>;>;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, LL3/n;->j:LL3/b;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    invoke-static {p1}, Ln6/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v0, 0x0

    .line 20
    iget-object v1, p0, LL3/n;->j:LL3/b;

    .line 21
    .line 22
    invoke-interface {p1, v0, v1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :cond_2
    :goto_0
    return-object p1
.end method

.method public final f(LL3/v;LL3/p;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL3/v;",
            "LL3/p<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LL3/v;->b()Ly4/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, Ly4/c;->b(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p2}, LL3/p;->c()LB6/o;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-virtual {p1}, LL3/v;->a()LL3/v$a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;->itemView:Landroid/view/View;

    .line 17
    .line 18
    const-string v1, "itemView"

    .line 19
    .line 20
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, LL3/n;->h:LL3/n$d;

    .line 24
    .line 25
    invoke-interface {p2, v0, p1, v1}, LB6/o;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final g()LL3/n$d;
    .locals 1

    .line 1
    iget-object v0, p0, LL3/n;->h:LL3/n$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public getItemViewType(I)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/ListAdapter;->getCurrentList()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "getCurrentList(...)"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0, p1}, Ln6/q;->p0(Ljava/util/List;I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, LL3/p;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, p1}, LL3/n;->n(LL3/p;)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    :goto_0
    return p1
.end method

.method public final h()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LL3/n;->g:Z

    .line 2
    .line 3
    return v0
.end method

.method public final i()I
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/ListAdapter;->getCurrentList()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "getCurrentList(...)"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    move-object v3, v2

    .line 30
    check-cast v3, LL3/p;

    .line 31
    .line 32
    invoke-virtual {v3}, LL3/p;->f()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_0

    .line 37
    .line 38
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    return v0
.end method

.method public final j()Ljava/lang/String;
    .locals 10

    .line 1
    iget-object v0, p0, LL3/n;->i:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v0, "<get-keys>(...)"

    .line 8
    .line 9
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sget-object v7, LL3/n$j;->e:LL3/n$j;

    .line 13
    .line 14
    const/16 v8, 0x1f

    .line 15
    .line 16
    const/4 v9, 0x0

    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    const/4 v5, 0x0

    .line 21
    const/4 v6, 0x0

    .line 22
    invoke-static/range {v1 .. v9}, Ln6/q;->v0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    return-object v0
.end method

.method public k(LL3/v;I)V
    .locals 2

    .line 1
    const-string v0, "holder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/recyclerview/widget/ListAdapter;->getCurrentList()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "getCurrentList(...)"

    .line 11
    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0, p2}, Ln6/q;->p0(Ljava/util/List;I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, LL3/p;

    .line 20
    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    sget-object p1, LL3/n;->l:LF2/a;

    .line 24
    .line 25
    new-instance v0, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v1, "The recycler entity not found by position "

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p1, p2}, LF2/a;->warn(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    invoke-virtual {p0, p1, v0}, LL3/n;->f(LL3/v;LL3/p;)V

    .line 47
    .line 48
    .line 49
    iget-object p2, p1, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;->itemView:Landroid/view/View;

    .line 50
    .line 51
    new-instance v1, LL3/n$f;

    .line 52
    .line 53
    invoke-direct {v1, v0, p0, p1}, LL3/n$f;-><init>(LL3/p;LL3/n;LL3/v;)V

    .line 54
    .line 55
    .line 56
    invoke-static {p2, v1}, Landroidx/core/view/ViewCompat;->setAccessibilityDelegate(Landroid/view/View;Landroidx/core/view/AccessibilityDelegateCompat;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public l(Landroid/view/ViewGroup;I)LL3/v;
    .locals 3

    .line 1
    const-string v0, "parent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LL3/n;->i:Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/Integer;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    new-instance v0, LL3/v;

    .line 25
    .line 26
    invoke-direct {v0, p1, p2}, LL3/v;-><init>(Landroid/view/ViewGroup;I)V

    .line 27
    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 31
    .line 32
    invoke-virtual {p0}, LL3/n;->j()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-instance v1, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    const-string v2, "Entity type not found by its ID "

    .line 42
    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string p2, ", current type IDs: "

    .line 50
    .line 51
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p1
.end method

.method public final m()V
    .locals 5

    .line 1
    iget-object v0, p0, LL3/n;->c:LB6/a;

    .line 2
    .line 3
    invoke-interface {v0}, LB6/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LU7/h;

    .line 8
    .line 9
    sget-object v1, LL3/n$g;->e:LL3/n$g;

    .line 10
    .line 11
    invoke-static {v0, v1}, LU7/k;->z(LU7/h;Lkotlin/jvm/functions/Function1;)LU7/h;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, LL3/n$h;

    .line 16
    .line 17
    invoke-direct {v1, p0}, LL3/n$h;-><init>(LL3/n;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0, v1}, LU7/k;->p(LU7/h;Lkotlin/jvm/functions/Function1;)LU7/h;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v1, LL3/n$i;->e:LL3/n$i;

    .line 25
    .line 26
    invoke-static {v0, v1}, LU7/k;->p(LU7/h;Lkotlin/jvm/functions/Function1;)LU7/h;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-interface {v0}, LU7/h;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_3

    .line 39
    .line 40
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, LL3/v;

    .line 45
    .line 46
    invoke-virtual {p0}, Landroidx/recyclerview/widget/ListAdapter;->getCurrentList()Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    const-string v3, "getCurrentList(...)"

    .line 51
    .line 52
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;->getAdapterPosition()I

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    invoke-static {v2, v3}, Ln6/q;->p0(Ljava/util/List;I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    check-cast v2, LL3/p;

    .line 64
    .line 65
    if-nez v2, :cond_1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    invoke-virtual {v1}, LL3/v;->b()Ly4/c;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-virtual {v3}, Ly4/c;->a()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    check-cast v3, LL3/p;

    .line 77
    .line 78
    if-nez v3, :cond_2

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    if-eq v3, v2, :cond_0

    .line 82
    .line 83
    iget-object v4, p0, LL3/n;->f:LL3/n$c$a;

    .line 84
    .line 85
    invoke-virtual {v4, v3, v2}, LL3/n$c$a;->a(LL3/p;LL3/p;)Z

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    if-eqz v3, :cond_0

    .line 90
    .line 91
    invoke-virtual {p0, v1, v2}, LL3/n;->f(LL3/v;LL3/p;)V

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_3
    return-void
.end method

.method public final n(LL3/p;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL3/p<",
            "*>;)I"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, LL3/n;->i:Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-virtual {p1}, LL3/p;->e()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-interface {v2, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    return v0
.end method

.method public final o(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LL3/p<",
            "*>;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "entities"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LL3/m;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LL3/m;-><init>(LL3/n;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, v0}, LL3/n;->submitList(Ljava/util/List;Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public bridge synthetic onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V
    .locals 0

    .line 1
    check-cast p1, LL3/v;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LL3/n;->k(LL3/v;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LL3/n;->l(Landroid/view/ViewGroup;I)LL3/v;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public onCurrentListChanged(Ljava/util/List;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LL3/p<",
            "*>;>;",
            "Ljava/util/List<",
            "LL3/p<",
            "*>;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "previousList"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "currentList"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/ListAdapter;->onCurrentListChanged(Ljava/util/List;Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public submitList(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LL3/p<",
            "*>;>;)V"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1}, LL3/n;->e(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    invoke-super {p0, p1}, Landroidx/recyclerview/widget/ListAdapter;->submitList(Ljava/util/List;)V

    return-void
.end method

.method public submitList(Ljava/util/List;Ljava/lang/Runnable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LL3/p<",
            "*>;>;",
            "Ljava/lang/Runnable;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LL3/n;->e(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/ListAdapter;->submitList(Ljava/util/List;Ljava/lang/Runnable;)V

    return-void
.end method
