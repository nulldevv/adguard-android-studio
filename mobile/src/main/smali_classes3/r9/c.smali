.class public Lr9/c;
.super Ljava/lang/Object;


# static fields
.field public static final b:Lr9/c;


# instance fields
.field public final a:Lo9/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lr9/c;

    .line 2
    .line 3
    invoke-direct {v0}, Lr9/c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lr9/c;->b:Lr9/c;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lq9/b;

    .line 5
    .line 6
    invoke-direct {v0}, Lq9/b;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lr9/c;->a:Lo9/b;

    .line 10
    .line 11
    return-void
.end method

.method public static b()Lr9/c;
    .locals 1

    .line 1
    sget-object v0, Lr9/c;->b:Lr9/c;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public a()Lo9/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lr9/c;->a:Lo9/b;

    .line 2
    .line 3
    return-object v0
.end method
