.class public LM7/s$b;
.super Ljava/lang/Object;
.source "LazySubstitutingClassDescriptor.java"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM7/s;->t0()LJ7/i0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function1<",
        "LA8/O;",
        "LA8/O;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LM7/s;


# direct methods
.method public constructor <init>(LM7/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM7/s$b;->e:LM7/s;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(LA8/O;)LA8/O;
    .locals 1

    .line 1
    iget-object v0, p0, LM7/s$b;->e:LM7/s;

    .line 2
    .line 3
    invoke-static {v0, p1}, LM7/s;->G0(LM7/s;LA8/O;)LA8/O;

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
    check-cast p1, LA8/O;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LM7/s$b;->a(LA8/O;)LA8/O;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
