package com.example.splitshare.domain.usecase;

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
public final class CalculateGroupBalancesUseCase_Factory implements Factory<CalculateGroupBalancesUseCase> {
  private final Provider<ExpenseRepository> expenseRepositoryProvider;

  private final Provider<GroupRepository> groupRepositoryProvider;

  private CalculateGroupBalancesUseCase_Factory(
      Provider<ExpenseRepository> expenseRepositoryProvider,
      Provider<GroupRepository> groupRepositoryProvider) {
    this.expenseRepositoryProvider = expenseRepositoryProvider;
    this.groupRepositoryProvider = groupRepositoryProvider;
  }

  @Override
  public CalculateGroupBalancesUseCase get() {
    return newInstance(expenseRepositoryProvider.get(), groupRepositoryProvider.get());
  }

  public static CalculateGroupBalancesUseCase_Factory create(
      Provider<ExpenseRepository> expenseRepositoryProvider,
      Provider<GroupRepository> groupRepositoryProvider) {
    return new CalculateGroupBalancesUseCase_Factory(expenseRepositoryProvider, groupRepositoryProvider);
  }

  public static CalculateGroupBalancesUseCase newInstance(ExpenseRepository expenseRepository,
      GroupRepository groupRepository) {
    return new CalculateGroupBalancesUseCase(expenseRepository, groupRepository);
  }
}
