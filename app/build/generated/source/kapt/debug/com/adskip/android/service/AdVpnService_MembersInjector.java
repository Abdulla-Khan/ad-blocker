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
public final class AdVpnService_MembersInjector implements MembersInjector<AdVpnService> {
  private final Provider<RuleEngine> ruleEngineProvider;

  private final Provider<EventLogger> eventLoggerProvider;

  public AdVpnService_MembersInjector(Provider<RuleEngine> ruleEngineProvider,
      Provider<EventLogger> eventLoggerProvider) {
    this.ruleEngineProvider = ruleEngineProvider;
    this.eventLoggerProvider = eventLoggerProvider;
  }

  public static MembersInjector<AdVpnService> create(Provider<RuleEngine> ruleEngineProvider,
      Provider<EventLogger> eventLoggerProvider) {
    return new AdVpnService_MembersInjector(ruleEngineProvider, eventLoggerProvider);
  }

  @Override
  public void injectMembers(AdVpnService instance) {
    injectRuleEngine(instance, ruleEngineProvider.get());
    injectEventLogger(instance, eventLoggerProvider.get());
  }

  @InjectedFieldSignature("com.adskip.android.service.AdVpnService.ruleEngine")
  public static void injectRuleEngine(AdVpnService instance, RuleEngine ruleEngine) {
    instance.ruleEngine = ruleEngine;
  }

  @InjectedFieldSignature("com.adskip.android.service.AdVpnService.eventLogger")
  public static void injectEventLogger(AdVpnService instance, EventLogger eventLogger) {
    instance.eventLogger = eventLogger;
  }
}
