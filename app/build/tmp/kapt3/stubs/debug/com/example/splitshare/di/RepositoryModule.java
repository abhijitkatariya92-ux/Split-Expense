package com.example.splitshare.di;

@dagger.Module()
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\'J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\rH\'\u00a8\u0006\u000e"}, d2 = {"Lcom/example/splitshare/di/RepositoryModule;", "", "<init>", "()V", "bindExpenseRepository", "Lcom/example/splitshare/data/repository/ExpenseRepository;", "impl", "Lcom/example/splitshare/data/repository/ExpenseRepositoryImpl;", "bindGroupRepository", "Lcom/example/splitshare/data/repository/GroupRepository;", "Lcom/example/splitshare/data/repository/GroupRepositoryImpl;", "bindAuthRepository", "Lcom/example/splitshare/data/repository/AuthRepository;", "Lcom/example/splitshare/data/repository/AuthRepositoryImpl;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public abstract class RepositoryModule {
    
    public RepositoryModule() {
        super();
    }
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.splitshare.data.repository.ExpenseRepository bindExpenseRepository(@org.jetbrains.annotations.NotNull()
    com.example.splitshare.data.repository.ExpenseRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.splitshare.data.repository.GroupRepository bindGroupRepository(@org.jetbrains.annotations.NotNull()
    com.example.splitshare.data.repository.GroupRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.splitshare.data.repository.AuthRepository bindAuthRepository(@org.jetbrains.annotations.NotNull()
    com.example.splitshare.data.repository.AuthRepositoryImpl impl);
}