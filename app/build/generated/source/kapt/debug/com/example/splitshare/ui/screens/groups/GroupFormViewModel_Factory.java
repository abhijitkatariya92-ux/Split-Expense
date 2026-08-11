package com.example.splitshare.ui.screens.groups;

import com.example.splitshare.data.repository.AuthRepository;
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
public final class GroupFormViewModel_Factory implements Factory<GroupFormViewModel> {
  private final Provider<GroupRepository> groupRepositoryProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  private GroupFormViewModel_Factory(Provider<GroupRepository> groupRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    this.groupRepositoryProvider = groupRepositoryProvider;
    this.authRepositoryProvider = authRepositoryProvider;
  }

  @Override
  public GroupFormViewModel get() {
    return newInstance(groupRepositoryProvider.get(), authRepositoryProvider.get());
  }

  public static GroupFormViewModel_Factory create(Provider<GroupRepository> groupRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    return new GroupFormViewModel_Factory(groupRepositoryProvider, authRepositoryProvider);
  }

  public static GroupFormViewModel newInstance(GroupRepository groupRepository,
      AuthRepository authRepository) {
    return new GroupFormViewModel(groupRepository, authRepository);
  }
}
