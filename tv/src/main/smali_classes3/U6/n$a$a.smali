.class public LU6/n$a$a;
.super Ljava/lang/Object;
.source "EnumEntrySyntheticClassDescriptor.java"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LU6/n$a;-><init>(LU6/n;LH7/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function1<",
        "Lq7/f;",
        "Ljava/util/Collection<",
        "+",
        "LR6/a0;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LU6/n;

.field public final synthetic i:LU6/n$a;


# direct methods
.method public constructor <init>(LU6/n$a;LU6/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU6/n$a$a;->i:LU6/n$a;

    .line 2
    .line 3
    iput-object p2, p0, LU6/n$a$a;->e:LU6/n;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lq7/f;)Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/f;",
            ")",
            "Ljava/util/Collection<",
            "+",
            "LR6/a0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LU6/n$a$a;->i:LU6/n$a;

    .line 2
    .line 3
    invoke-static {v0, p1}, LU6/n$a;->i(LU6/n$a;Lq7/f;)Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lq7/f;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LU6/n$a$a;->a(Lq7/f;)Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
