package com.mok.scaffold.config;

// @Configuration
// @Slf4j
// public class UserAuditor implements AuditorAware<String> {
//  @Override
//  public @NonNull Optional<String> getCurrentAuditor() {
//    UserDetails user;
//    try {
//      user = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//      return Optional.ofNullable(user.getUsername());
//    } catch (Exception e) {
//      return Optional.empty();
//    }
//  }
// }
