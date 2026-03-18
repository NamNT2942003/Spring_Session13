package com.example.spring_session13.security;

import com.example.spring_session13.model.User;
import com.example.spring_session13.repository.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;

@Service // Bắt buộc phải có để Spring quản lý class này như một Bean
public class UserDetailServiceCustom implements UserDetailsService {

    private final UserRepository userRepository;

    // Inject UserRepository thông qua constructor (Best Practice)
    // Nếu lười viết constructor, bạn có thể dùng @RequiredArgsConstructor của Lombok trên đầu class
    public UserDetailServiceCustom(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. Tìm user trong database
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy người dùng với username: " + username));

        // 2. Chuyển đổi Role (String) từ database sang GrantedAuthority của Spring Security
        // Giả sử mỗi user có 1 role. Nếu có nhiều role (ví dụ List<Role>), bạn sẽ dùng vòng lặp map ra một danh sách.
        Collection<GrantedAuthority> authorities = Collections.singletonList(
                new SimpleGrantedAuthority(user.getRole())
        );

        // 3. Trả về đối tượng UserPrincipal (đã implement UserDetails)
        return new UserPrincipal(user, authorities);
    }
}