.class public final Lb7/e$a;
.super Lkotlin/jvm/internal/r;
.source "JavaAnnotationMapper.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb7/e;-><init>(Lh7/a;Ld7/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ljava/util/Map<",
        "Lq7/f;",
        "+",
        "Lw7/v;",
        ">;>;"
    }
.end annotation


# static fields
.field public static final e:Lb7/e$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lb7/e$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lb7/e$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lb7/e$a;->e:Lb7/e$a;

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
    invoke-virtual {p0}, Lb7/e$a;->invoke()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lq7/f;",
            "Lw7/v;",
            ">;"
        }
    .end annotation

    .line 2
    sget-object v0, Lb7/c;->a:Lb7/c;

    invoke-virtual {v0}, Lb7/c;->b()Lq7/f;

    move-result-object v0

    new-instance v1, Lw7/v;

    const-string v2, "Deprecated in Java"

    invoke-direct {v1, v2}, Lw7/v;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v1}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    move-result-object v0

    invoke-static {v0}, Ln6/L;->e(Lm6/n;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method
