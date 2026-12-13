.class public final synthetic LV0/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic e:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV0/c;->e:Lkotlin/jvm/functions/Function1;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LV0/c;->e:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    check-cast p1, [B

    .line 4
    .line 5
    invoke-static {v0, p1}, LV0/d;->f(Lkotlin/jvm/functions/Function1;[B)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
