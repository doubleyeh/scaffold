package com.mok.scaffold.modules.sys.service;

import com.mok.scaffold.common.service.CurdServiceImpl;
import com.mok.scaffold.modules.sys.entity.Authority;
import com.mok.scaffold.modules.sys.repository.AuthorityRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class AuthorityServiceImpl extends CurdServiceImpl<Authority, Long, AuthorityRepository>
    implements AuthorityService {

  private final AuthorityRepository repository;

  @Override
  public List<Authority> findNotDisabledList() {
    List<Authority> list = repository.findAll();
    return list.stream().filter(x -> !x.getDisabled()).collect(Collectors.toList());
  }
}
