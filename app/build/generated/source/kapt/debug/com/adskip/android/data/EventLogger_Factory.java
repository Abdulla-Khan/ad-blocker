package com.adskip.android.data;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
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
    "deprecation"
})
public final class EventLogger_Factory implements Factory<EventLogger> {
  @Override
  public EventLogger get() {
    return newInstance();
  }

  public static EventLogger_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static EventLogger newInstance() {
    return new EventLogger();
  }

  private static final class InstanceHolder {
    private static final EventLogger_Factory INSTANCE = new EventLogger_Factory();
  }
}
