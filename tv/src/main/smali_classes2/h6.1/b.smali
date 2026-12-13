.class public final enum Lh6/b;
.super Ljava/lang/Enum;
.source "NotificationLite.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh6/b$a;,
        Lh6/b$c;,
        Lh6/b$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lh6/b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lh6/b;

.field public static final enum COMPLETE:Lh6/b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lh6/b;

    .line 2
    .line 3
    const-string v1, "COMPLETE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lh6/b;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lh6/b;->COMPLETE:Lh6/b;

    .line 10
    .line 11
    filled-new-array {v0}, [Lh6/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lh6/b;->$VALUES:[Lh6/b;

    .line 16
    .line 17
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static accept(Ljava/lang/Object;LX5/f;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "LX5/f<",
            "-TT;>;)Z"
        }
    .end annotation

    .line 6
    sget-object v0, Lh6/b;->COMPLETE:Lh6/b;

    const/4 v1, 0x1

    if-ne p0, v0, :cond_0

    .line 7
    invoke-interface {p1}, LX5/f;->a()V

    return v1

    .line 8
    :cond_0
    instance-of v0, p0, Lh6/b$b;

    if-eqz v0, :cond_1

    .line 9
    check-cast p0, Lh6/b$b;

    iget-object p0, p0, Lh6/b$b;->e:Ljava/lang/Throwable;

    invoke-interface {p1, p0}, LX5/f;->onError(Ljava/lang/Throwable;)V

    return v1

    .line 10
    :cond_1
    invoke-interface {p1, p0}, LX5/f;->c(Ljava/lang/Object;)V

    const/4 p0, 0x0

    return p0
.end method

.method public static accept(Ljava/lang/Object;Lq8/a;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "Lq8/a<",
            "-TT;>;)Z"
        }
    .end annotation

    .line 1
    sget-object v0, Lh6/b;->COMPLETE:Lh6/b;

    const/4 v1, 0x1

    if-ne p0, v0, :cond_0

    .line 2
    invoke-interface {p1}, Lq8/a;->a()V

    return v1

    .line 3
    :cond_0
    instance-of v0, p0, Lh6/b$b;

    if-eqz v0, :cond_1

    .line 4
    check-cast p0, Lh6/b$b;

    iget-object p0, p0, Lh6/b$b;->e:Ljava/lang/Throwable;

    invoke-interface {p1, p0}, Lq8/a;->onError(Ljava/lang/Throwable;)V

    return v1

    .line 5
    :cond_1
    invoke-interface {p1, p0}, Lq8/a;->c(Ljava/lang/Object;)V

    const/4 p0, 0x0

    return p0
.end method

.method public static acceptFull(Ljava/lang/Object;LX5/f;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "LX5/f<",
            "-TT;>;)Z"
        }
    .end annotation

    .line 8
    sget-object v0, Lh6/b;->COMPLETE:Lh6/b;

    const/4 v1, 0x1

    if-ne p0, v0, :cond_0

    .line 9
    invoke-interface {p1}, LX5/f;->a()V

    return v1

    .line 10
    :cond_0
    instance-of v0, p0, Lh6/b$b;

    if-eqz v0, :cond_1

    .line 11
    check-cast p0, Lh6/b$b;

    iget-object p0, p0, Lh6/b$b;->e:Ljava/lang/Throwable;

    invoke-interface {p1, p0}, LX5/f;->onError(Ljava/lang/Throwable;)V

    return v1

    .line 12
    :cond_1
    instance-of v0, p0, Lh6/b$a;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    .line 13
    check-cast p0, Lh6/b$a;

    iget-object p0, p0, Lh6/b$a;->e:LY5/b;

    invoke-interface {p1, p0}, LX5/f;->b(LY5/b;)V

    return v1

    .line 14
    :cond_2
    invoke-interface {p1, p0}, LX5/f;->c(Ljava/lang/Object;)V

    return v1
.end method

.method public static acceptFull(Ljava/lang/Object;Lq8/a;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "Lq8/a<",
            "-TT;>;)Z"
        }
    .end annotation

    .line 1
    sget-object v0, Lh6/b;->COMPLETE:Lh6/b;

    const/4 v1, 0x1

    if-ne p0, v0, :cond_0

    .line 2
    invoke-interface {p1}, Lq8/a;->a()V

    return v1

    .line 3
    :cond_0
    instance-of v0, p0, Lh6/b$b;

    if-eqz v0, :cond_1

    .line 4
    check-cast p0, Lh6/b$b;

    iget-object p0, p0, Lh6/b$b;->e:Ljava/lang/Throwable;

    invoke-interface {p1, p0}, Lq8/a;->onError(Ljava/lang/Throwable;)V

    return v1

    .line 5
    :cond_1
    instance-of v0, p0, Lh6/b$c;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    .line 6
    check-cast p0, Lh6/b$c;

    iget-object p0, p0, Lh6/b$c;->e:Lq8/b;

    invoke-interface {p1, p0}, Lq8/a;->b(Lq8/b;)V

    return v1

    .line 7
    :cond_2
    invoke-interface {p1, p0}, Lq8/a;->c(Ljava/lang/Object;)V

    return v1
.end method

.method public static complete()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lh6/b;->COMPLETE:Lh6/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static disposable(LY5/b;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lh6/b$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lh6/b$a;-><init>(LY5/b;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static error(Ljava/lang/Throwable;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lh6/b$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lh6/b$b;-><init>(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static getDisposable(Ljava/lang/Object;)LY5/b;
    .locals 0

    .line 1
    check-cast p0, Lh6/b$a;

    .line 2
    .line 3
    iget-object p0, p0, Lh6/b$a;->e:LY5/b;

    .line 4
    .line 5
    return-object p0
.end method

.method public static getError(Ljava/lang/Object;)Ljava/lang/Throwable;
    .locals 0

    .line 1
    check-cast p0, Lh6/b$b;

    .line 2
    .line 3
    iget-object p0, p0, Lh6/b$b;->e:Ljava/lang/Throwable;

    .line 4
    .line 5
    return-object p0
.end method

.method public static getSubscription(Ljava/lang/Object;)Lq8/b;
    .locals 0

    .line 1
    check-cast p0, Lh6/b$c;

    .line 2
    .line 3
    iget-object p0, p0, Lh6/b$c;->e:Lq8/b;

    .line 4
    .line 5
    return-object p0
.end method

.method public static getValue(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .line 1
    return-object p0
.end method

.method public static isComplete(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    sget-object v0, Lh6/b;->COMPLETE:Lh6/b;

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    :goto_0
    return p0
.end method

.method public static isDisposable(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    instance-of p0, p0, Lh6/b$a;

    .line 2
    .line 3
    return p0
.end method

.method public static isError(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    instance-of p0, p0, Lh6/b$b;

    .line 2
    .line 3
    return p0
.end method

.method public static isSubscription(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    instance-of p0, p0, Lh6/b$c;

    .line 2
    .line 3
    return p0
.end method

.method public static next(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    return-object p0
.end method

.method public static subscription(Lq8/b;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lh6/b$c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lh6/b$c;-><init>(Lq8/b;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lh6/b;
    .locals 1

    .line 1
    const-class v0, Lh6/b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lh6/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lh6/b;
    .locals 1

    .line 1
    sget-object v0, Lh6/b;->$VALUES:[Lh6/b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lh6/b;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lh6/b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "NotificationLite.Complete"

    .line 2
    .line 3
    return-object v0
.end method
