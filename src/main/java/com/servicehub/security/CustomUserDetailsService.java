package com.servicehub.security;

import com.servicehub.entity.User;
import com.servicehub.repository.UserRepository;
import com.servicehub.worker.entity.Worker;
import com.servicehub.worker.repository.WorkerRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    private final WorkerRepository workerRepository;

    public CustomUserDetailsService(UserRepository userRepository,
                                    WorkerRepository workerRepository) {
        this.userRepository = userRepository;
        this.workerRepository = workerRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        // Search in Customer(User) table
        Optional<User> userOptional = userRepository.findByEmail(email);

        if (userOptional.isPresent()) {
            User user = userOptional.get();

            return new org.springframework.security.core.userdetails.User(
                    user.getEmail(),
                    user.getPassword(),
                    List.of(new SimpleGrantedAuthority(user.getRole().name()))
            );
        }

        // Search in Worker table
        Optional<Worker> workerOptional = workerRepository.findByEmail(email);

        if (workerOptional.isPresent()) {
            Worker worker = workerOptional.get();

            return new org.springframework.security.core.userdetails.User(
                    worker.getEmail(),
                    worker.getPassword(),
                    List.of(new SimpleGrantedAuthority("WORKER"))
            );
        }

        throw new UsernameNotFoundException("User not found with email: " + email);
    }
}