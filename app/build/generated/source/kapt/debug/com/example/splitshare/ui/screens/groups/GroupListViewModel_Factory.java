package com.example.splitshare.ui.screens.groups;

import com.example.splitshare.data.repository.AuthRepository;
import com.example.splitshare.data.repository.ExpenseRepository;
import com.example.splitshare.data.repository.GroupRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class GroupListViewModel_Factory implements Factory<GroupListViewModel> {
  private final Provider<GroupRepository> groupRepositoryProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<ExpenseRepository> expenseRepositoryProvider;

  private GroupListViewModel_Factory(Provider<GroupRepository> groupRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<ExpenseRepository> expenseRepositoryProvider) {
    this.groupRepositoryProvider = groupRepositoryProvider;
    this.authRepositoryProvider = authRepositoryProvider;
    this.expenseRepositoryProvider = expenseRepositoryProvider;
  }

  @Override
  public GroupListViewModel get() {
    return newInstance(groupRepositoryProvider.get(), authRepositoryProvider.get(), expenseRepositoryProvider.get());
  }

  public static GroupListViewModel_Factory create(Provider<GroupRepository> groupRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<ExpenseRepository> expenseRepositoryProvider) {
    return new GroupListViewModel_Factory(groupRepositoryProvider, authRepositoryProvider, expenseRepositoryProvider);
  }

  public static GroupListViewModel newInstance(GroupRepository groupRepository,
      AuthRepository authRepository, ExpenseRepository expenseRepository) {
    return new GroupListViewModel(groupRepository, authRepository, expenseRepository);
  }
}
