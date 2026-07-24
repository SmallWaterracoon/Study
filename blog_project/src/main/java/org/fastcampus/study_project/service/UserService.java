package org.fastcampus.study_project.service;

import lombok.RequiredArgsConstructor;
import org.fastcampus.study_project.domain.User;
import org.fastcampus.study_project.dto.AddUserRequest;
import org.fastcampus.study_project.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserService {

    private UserRepository userRepository;
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    public Long save(AddUserRequest dto) {
        return userRepository.save(User.builder().email(dto.getEmail())
                .password(bCryptPasswordEncoder.encode(dto.getPassword())).build()).getId();
    }


}
