package kr.swdl.foodingredientmanagement.user.service;

import kr.swdl.foodingredientmanagement.exception.ErrorDomain;
import kr.swdl.foodingredientmanagement.exception.NotFoundException;
import kr.swdl.foodingredientmanagement.user.dto.UserJoinRequestDTO;
import kr.swdl.foodingredientmanagement.user.repository.UserRepository;
import kr.swdl.foodingredientmanagement.user.entity.Users;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public void join(UserJoinRequestDTO request) {

        // 비밀번호 암호화
        String encodedPassword =
                passwordEncoder.encode(request.getPassword());

        // 회원 정보 생성
        Users user = new Users();

        user.setEmail(request.getEmail());
        user.setPassword(encodedPassword);
        user.setUserName(request.getUserName());

        // 선택한 권한 설정
        user.setRole(request.getRole());

        // DB 저장
        userRepository.save(user);
    }

    public String getRole(Long userId) {
        return userRepository.findById(userId).orElseThrow(() -> new NotFoundException(ErrorDomain.USER)).getRole();
    }
}
