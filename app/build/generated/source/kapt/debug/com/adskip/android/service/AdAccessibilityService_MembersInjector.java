package com.adskip.android.service;

import com.adskip.android.data.EventLogger;
import com.adskip.android.engine.RuleEngine;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class AdAccessibilityService_MembersInjector implements MembersInjector<AdAccessibilityService> {
  private final Provider<RuleEngine> ruleEngineProvider;

  private final Provider<EventLogger> eventLoggerProvider;

  public AdAccessibilityService_MembersInjector(Provider<RuleEngine> ruleEngineProvider,
      Provider<EventLogger> eventLoggerProvider) {
    this.ruleEngineProvider = ruleEngineProvider;
    this.eventLoggerProvider = eventLoggerProvider;
  }

  public static MembersInjector<AdAccessibilityService> create(
      Provider<RuleEngine> ruleEngineProvider, Provider<EventLogger> eventLoggerProvider) {
    return new AdAccessibilityService_MembersInjector(ruleEngineProvider, eventLoggerProvider);
  }

  @Override
  public void injectMembers(AdAccessibilityService instance) {
    injectRuleEngine(instance, ruleEngineProvider.get());
    injectEventLogger(instance, eventLoggerProvider.get());
  }

  @InjectedFieldSignature("com.adskip.android.service.AdAccessibilityService.ruleEngine")
  public static void injectRuleEngine(AdAccessibilityService instance, RuleEngine ruleEngine) {
    instance.ruleEngine = ruleEngine;
  }

  @InjectedFieldSignature("com.adskip.android.service.AdAccessibilityService.eventLogger")
  public static void injectEventLogger(AdAccessibilityService instance, EventLogger eventLogger) {
    instance.eventLogger = eventLogger;
  }
}
