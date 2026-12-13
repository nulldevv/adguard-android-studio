.class public Lr9/b;
.super Ljava/lang/Object;


# static fields
.field public static final a:Lr9/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lr9/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lr9/b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lr9/b;->a:Lr9/b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final b()Lr9/b;
    .locals 1

    .line 1
    sget-object v0, Lr9/b;->a:Lr9/b;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public a()Ls9/a;
    .locals 1

    .line 1
    new-instance v0, Lch/qos/logback/classic/util/LogbackMDCAdapter;

    .line 2
    .line 3
    invoke-direct {v0}, Lch/qos/logback/classic/util/LogbackMDCAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
